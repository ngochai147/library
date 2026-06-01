package iuh.fit.edu.library.location.application.service;

import iuh.fit.edu.library.location.domain.event.BookLocationAssignedEvent;
import iuh.fit.edu.library.location.domain.event.BookLocationChangedEvent;
import iuh.fit.edu.library.location.domain.exception.BookLocationNotFoundException;
import iuh.fit.edu.library.location.domain.model.BookLocation;
import iuh.fit.edu.library.location.domain.repository.BookLocationAssignmentRepository;
import iuh.fit.edu.library.location.domain.repository.BookLocationRepository;
import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;
import iuh.fit.edu.library.shared.realtime.RealtimeAction;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * Default implementation of {@link BookLocationService}. Coordinates the
 * book-location repositories and enforces existence rules.
 */
@Service
public class BookLocationServiceImpl implements BookLocationService {

    private final BookLocationRepository bookLocationRepository;
    private final BookLocationAssignmentRepository bookLocationAssignmentRepository;
    private final ApplicationEventPublisher eventPublisher;

    public BookLocationServiceImpl(BookLocationRepository bookLocationRepository,
                                   BookLocationAssignmentRepository bookLocationAssignmentRepository,
                                   ApplicationEventPublisher eventPublisher) {
        this.bookLocationRepository = bookLocationRepository;
        this.bookLocationAssignmentRepository = bookLocationAssignmentRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public BookLocation create(BookLocation bookLocation) {
        BookLocation saved = bookLocationRepository.save(bookLocation);
        eventPublisher.publishEvent(new BookLocationChangedEvent(
                saved.getId(), RealtimeAction.CREATED, Instant.now()));
        return saved;
    }

    @Override
    @Transactional
    public BookLocation update(Long id, BookLocation changes) {
        BookLocation existing = getById(id);
        existing.setArea(changes.getArea());
        existing.setShelf(changes.getShelf());
        existing.setLevel(changes.getLevel());
        existing.setCell(changes.getCell());
        BookLocation saved = bookLocationRepository.save(existing);
        eventPublisher.publishEvent(new BookLocationChangedEvent(
                saved.getId(), RealtimeAction.UPDATED, Instant.now()));
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public BookLocation getById(Long id) {
        return bookLocationRepository.findById(id)
                .orElseThrow(() -> new BookLocationNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookLocation> getAll() {
        return bookLocationRepository.findAll();
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!bookLocationRepository.existsById(id)) {
            throw new BookLocationNotFoundException(id);
        }
        bookLocationRepository.deleteById(id);
        eventPublisher.publishEvent(new BookLocationChangedEvent(
                id, RealtimeAction.DELETED, Instant.now()));
    }

    @Override
    @Transactional
    public BookLocation assignToBook(Long bookId, Long locationId) {
        BookLocation location = getById(locationId);
        if (!bookLocationAssignmentRepository.bookExists(bookId)) {
            throw new ResourceNotFoundException("Book", "id", bookId);
        }
        bookLocationAssignmentRepository.assignLocationToBook(bookId, locationId);
        eventPublisher.publishEvent(new BookLocationAssignedEvent(bookId, locationId, Instant.now()));
        return location;
    }
}
