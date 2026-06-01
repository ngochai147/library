package iuh.fit.edu.library.borrow.application.service;

import iuh.fit.edu.library.borrow.domain.event.BookOverdueEvent;
import iuh.fit.edu.library.borrow.domain.event.BookReturnedEvent;
import iuh.fit.edu.library.borrow.domain.event.BorrowBookSuccessEvent;
import iuh.fit.edu.library.borrow.domain.event.BorrowRenewedEvent;
import iuh.fit.edu.library.borrow.domain.event.BorrowRequestApprovedEvent;
import iuh.fit.edu.library.borrow.domain.event.BorrowRequestCreatedEvent;
import iuh.fit.edu.library.borrow.domain.exception.BorrowConditionNotMetException;
import iuh.fit.edu.library.borrow.domain.exception.BorrowRecordNotFoundException;
import iuh.fit.edu.library.borrow.domain.exception.BorrowRequestNotFoundException;
import iuh.fit.edu.library.borrow.domain.exception.RenewLimitExceededException;
import iuh.fit.edu.library.borrow.domain.factory.BorrowRecordFactory;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequest;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequestStatus;
import iuh.fit.edu.library.borrow.domain.model.BorrowableBook;
import iuh.fit.edu.library.borrow.domain.model.BorrowingStudent;
import iuh.fit.edu.library.borrow.domain.model.LibraryPolicy;
import iuh.fit.edu.library.borrow.domain.repository.BorrowBookRepository;
import iuh.fit.edu.library.borrow.domain.repository.BorrowRecordRepository;
import iuh.fit.edu.library.borrow.domain.repository.BorrowRequestRepository;
import iuh.fit.edu.library.borrow.domain.repository.BorrowStudentRepository;
import iuh.fit.edu.library.borrow.domain.repository.LibraryPolicyRepository;
import iuh.fit.edu.library.borrow.domain.specification.BorrowContext;
import iuh.fit.edu.library.borrow.domain.specification.CanBorrowBookSpecification;
import iuh.fit.edu.library.borrow.domain.state.BorrowRecordState;
import iuh.fit.edu.library.borrow.domain.state.BorrowRecordStateFactory;
import iuh.fit.edu.library.shared.exception.BusinessRuleException;
import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

/**
 * Default {@link BorrowService} implementation. Orchestrates domain models,
 * specifications, factory, state transitions and domain events.
 */
@Service
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRequestRepository borrowRequestRepository;
    private final BorrowRecordRepository borrowRecordRepository;
    private final BorrowBookRepository borrowBookRepository;
    private final BorrowStudentRepository borrowStudentRepository;
    private final LibraryPolicyRepository libraryPolicyRepository;
    private final ApplicationEventPublisher eventPublisher;

    public BorrowServiceImpl(BorrowRequestRepository borrowRequestRepository,
                             BorrowRecordRepository borrowRecordRepository,
                             BorrowBookRepository borrowBookRepository,
                             BorrowStudentRepository borrowStudentRepository,
                             LibraryPolicyRepository libraryPolicyRepository,
                             ApplicationEventPublisher eventPublisher) {
        this.borrowRequestRepository = borrowRequestRepository;
        this.borrowRecordRepository = borrowRecordRepository;
        this.borrowBookRepository = borrowBookRepository;
        this.borrowStudentRepository = borrowStudentRepository;
        this.libraryPolicyRepository = libraryPolicyRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public BorrowRequest createRequest(Long studentId, Long bookId) {
        if (borrowRequestRepository.existsPendingByStudentAndBook(studentId, bookId)) {
            throw new BusinessRuleException("A pending borrow request already exists for this book");
        }

        Instant now = Instant.now();
        BorrowContext context = buildBorrowContext(studentId, bookId, now);
        new CanBorrowBookSpecification().check(context);

        BorrowRequest request = new BorrowRequest(
                null, studentId, bookId, BorrowRequestStatus.PENDING, now);
        BorrowRequest saved = borrowRequestRepository.save(request);

        eventPublisher.publishEvent(new BorrowRequestCreatedEvent(
                saved.getId(), saved.getStudentId(), saved.getBookId(), now));
        return saved;
    }

    @Override
    @Transactional
    public BorrowRecord approveRequest(Long requestId, Long librarianId) {
        BorrowRequest request = borrowRequestRepository.findById(requestId)
                .orElseThrow(() -> new BorrowRequestNotFoundException(requestId));

        Instant now = Instant.now();
        BorrowContext context = buildBorrowContext(request.getStudentId(), request.getBookId(), now);
        new CanBorrowBookSpecification().check(context);

        // Reserve a copy atomically; if no copy was free the condition no longer holds.
        if (borrowBookRepository.decreaseAvailableQuantity(request.getBookId()) == 0) {
            throw new BorrowConditionNotMetException("Book is out of stock");
        }

        request.approve();
        borrowRequestRepository.save(request);

        LibraryPolicy policy = context.getPolicy();
        BorrowRecord record = BorrowRecordFactory.createFromApprovedRequest(
                request, librarianId, policy, now);
        BorrowRecord saved = borrowRecordRepository.save(record);

        eventPublisher.publishEvent(new BorrowBookSuccessEvent(
                saved.getId(), saved.getStudentId(), saved.getBookId(), saved.getDueAt(), now));
        eventPublisher.publishEvent(new BorrowRequestApprovedEvent(
                request.getId(), saved.getId(), saved.getStudentId(), saved.getBookId(),
                librarianId, now));
        return saved;
    }

    @Override
    @Transactional
    public BorrowRecord returnBook(Long recordId) {
        BorrowRecord record = borrowRecordRepository.findById(recordId)
                .orElseThrow(() -> new BorrowRecordNotFoundException(recordId));

        BorrowRecordState state = BorrowRecordStateFactory.forStatus(record.getStatus());
        state.markReturned(record, Instant.now());

        BorrowRecord saved = borrowRecordRepository.save(record);
        borrowBookRepository.increaseAvailableQuantity(record.getBookId());

        eventPublisher.publishEvent(new BookReturnedEvent(
                saved.getId(), saved.getStudentId(), saved.getBookId(),
                saved.getReturnedAt(), Instant.now()));
        return saved;
    }

    @Override
    @Transactional
    public BorrowRecord renewBook(Long recordId) {
        BorrowRecord record = borrowRecordRepository.findById(recordId)
                .orElseThrow(() -> new BorrowRecordNotFoundException(recordId));

        LibraryPolicy policy = loadActivePolicy();
        if (record.getRenewCount() >= policy.getMaxRenew()) {
            throw new RenewLimitExceededException(policy.getMaxRenew());
        }

        BorrowRecordState state = BorrowRecordStateFactory.forStatus(record.getStatus());
        state.renew(record, Duration.ofDays(policy.getBorrowDurationDays()));

        BorrowRecord saved = borrowRecordRepository.save(record);
        eventPublisher.publishEvent(new BorrowRenewedEvent(
                saved.getId(), saved.getStudentId(), saved.getBookId(),
                saved.getDueAt(), saved.getRenewCount(), Instant.now()));
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public BorrowRecord findRecordById(Long recordId) {
        return borrowRecordRepository.findById(recordId)
                .orElseThrow(() -> new BorrowRecordNotFoundException(recordId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BorrowRecord> listByStatus(BorrowRecordStatus status, Pageable pageable) {
        return borrowRecordRepository.findByStatus(status, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BorrowRecord> listByStudentAndStatus(Long studentId, BorrowRecordStatus status,
                                                     Pageable pageable) {
        return borrowRecordRepository.findByStudentIdAndStatus(studentId, status, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BorrowRequest> listRequests(BorrowRequestStatus status, Pageable pageable) {
        return (status == null)
                ? borrowRequestRepository.findAll(pageable)
                : borrowRequestRepository.findByStatus(status, pageable);
    }

    @Override
    @Transactional
    public int markOverdueRecords() {
        Instant now = Instant.now();
        List<BorrowRecord> dueRecords = borrowRecordRepository.findActiveDueBefore(now);
        for (BorrowRecord record : dueRecords) {
            BorrowRecordState state = BorrowRecordStateFactory.forStatus(record.getStatus());
            state.markOverdue(record);
            borrowRecordRepository.save(record);
            eventPublisher.publishEvent(new BookOverdueEvent(
                    record.getId(), record.getStudentId(), record.getBookId(),
                    record.getDueAt(), now));
        }
        return dueRecords.size();
    }

    private BorrowContext buildBorrowContext(Long studentId, Long bookId, Instant now) {
        BorrowingStudent student = borrowStudentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", studentId));
        BorrowableBook book = borrowBookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book", "id", bookId));
        LibraryPolicy policy = loadActivePolicy();
        long activeBorrowCount = borrowRecordRepository.countActiveByStudentId(studentId);
        boolean hasOverdueBook = borrowRecordRepository.existsOverdueByStudentId(studentId, now);
        return new BorrowContext(student, book, policy, activeBorrowCount, hasOverdueBook, now);
    }

    private LibraryPolicy loadActivePolicy() {
        return libraryPolicyRepository.findActivePolicy()
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No active library policy is configured"));
    }
}
