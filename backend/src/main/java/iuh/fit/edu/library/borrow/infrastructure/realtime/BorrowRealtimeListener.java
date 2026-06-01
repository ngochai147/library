package iuh.fit.edu.library.borrow.infrastructure.realtime;

import iuh.fit.edu.library.borrow.domain.event.BookOverdueEvent;
import iuh.fit.edu.library.borrow.domain.event.BookReturnedEvent;
import iuh.fit.edu.library.borrow.domain.event.BorrowRenewedEvent;
import iuh.fit.edu.library.borrow.domain.event.BorrowRequestApprovedEvent;
import iuh.fit.edu.library.borrow.domain.event.BorrowRequestCreatedEvent;
import iuh.fit.edu.library.borrow.domain.repository.BorrowStudentRepository;
import iuh.fit.edu.library.shared.realtime.RealtimeAction;
import iuh.fit.edu.library.shared.realtime.RealtimeMessage;
import iuh.fit.edu.library.shared.realtime.RealtimePublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.Map;

/**
 * Realtime observer (Spring event listener) that translates borrow domain
 * events into STOMP messages via {@link RealtimePublisher}. Listeners run
 * after the borrow transaction commits so clients only refetch persisted state.
 *
 * <p>Follows realtime rule R-W2: never injects {@code SimpMessagingTemplate}
 * directly, only the shared {@link RealtimePublisher}.</p>
 */
@Component
public class BorrowRealtimeListener {

    private static final Logger log = LoggerFactory.getLogger(BorrowRealtimeListener.class);

    private static final String TOPIC_BORROW_REQUESTS = "/topic/borrow-requests";
    private static final String TOPIC_BORROW_RECORDS = "/topic/borrow-records";
    private static final String TOPIC_BOOKS = "/topic/books";
    private static final String TOPIC_DASHBOARD = "/topic/dashboard";

    private static final String ENTITY_BORROW_REQUEST = "BorrowRequest";
    private static final String ENTITY_BORROW_RECORD = "BorrowRecord";
    private static final String ENTITY_NOTIFICATION = "Notification";

    private final RealtimePublisher realtimePublisher;
    private final BorrowStudentRepository borrowStudentRepository;

    public BorrowRealtimeListener(RealtimePublisher realtimePublisher,
                                  BorrowStudentRepository borrowStudentRepository) {
        this.realtimePublisher = realtimePublisher;
        this.borrowStudentRepository = borrowStudentRepository;
    }

    /** A student created a borrow request -> refresh the librarian's request list. */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onBorrowRequestCreated(BorrowRequestCreatedEvent event) {
        realtimePublisher.broadcast(TOPIC_BORROW_REQUESTS, RealtimeMessage.of(
                ENTITY_BORROW_REQUEST, RealtimeAction.CREATED,
                Map.of("id", event.getBorrowRequestId(),
                        "studentId", event.getStudentId(),
                        "bookId", event.getBookId())));
    }

    /** A request was approved -> refresh requests + records and notify the student. */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onBorrowRequestApproved(BorrowRequestApprovedEvent event) {
        realtimePublisher.broadcast(TOPIC_BORROW_REQUESTS, RealtimeMessage.of(
                ENTITY_BORROW_REQUEST, RealtimeAction.STATUS_CHANGED,
                Map.of("id", event.getBorrowRequestId(),
                        "recordId", event.getBorrowRecordId())));
        realtimePublisher.broadcast(TOPIC_BORROW_RECORDS, RealtimeMessage.of(
                ENTITY_BORROW_RECORD, RealtimeAction.CREATED,
                Map.of("id", event.getBorrowRecordId(),
                        "studentId", event.getStudentId(),
                        "bookId", event.getBookId())));

        // Approving consumes a copy (available_quantity--), so book availability
        // and dashboard aggregates must refresh too. Mirrors broadcastRecordChange.
        realtimePublisher.broadcast(TOPIC_BOOKS, RealtimeMessage.of(
                "Book", RealtimeAction.UPDATED, Map.of("id", event.getBookId())));
        realtimePublisher.broadcast(TOPIC_DASHBOARD, RealtimeMessage.of(
                ENTITY_BORROW_RECORD, RealtimeAction.UPDATED,
                Map.of("id", event.getBorrowRecordId())));

        notifyStudent(event.getStudentId(), RealtimeMessage.of(
                ENTITY_NOTIFICATION, ENTITY_NOTIFICATION, RealtimeAction.CREATED,
                Map.of("recordId", event.getBorrowRecordId(),
                        "message", "Yêu cầu mượn đã được duyệt")));
    }

    /** A book was returned -> refresh records, book availability and dashboard. */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onBookReturned(BookReturnedEvent event) {
        broadcastRecordChange(event.getBorrowRecordId(), event.getStudentId(), event.getBookId());
    }

    /** A borrow was renewed -> refresh records, book availability and dashboard. */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onBorrowRenewed(BorrowRenewedEvent event) {
        broadcastRecordChange(event.getBorrowRecordId(), event.getStudentId(), event.getBookId());
    }

    /** A record became overdue -> refresh records + dashboard and remind the student. */
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onBookOverdue(BookOverdueEvent event) {
        realtimePublisher.broadcast(TOPIC_BORROW_RECORDS, RealtimeMessage.of(
                ENTITY_BORROW_RECORD, RealtimeAction.STATUS_CHANGED,
                Map.of("id", event.getBorrowRecordId(),
                        "studentId", event.getStudentId(),
                        "bookId", event.getBookId())));
        realtimePublisher.broadcast(TOPIC_DASHBOARD, RealtimeMessage.of(
                ENTITY_BORROW_RECORD, RealtimeAction.STATUS_CHANGED,
                Map.of("id", event.getBorrowRecordId())));

        notifyStudent(event.getStudentId(), RealtimeMessage.of(
                ENTITY_NOTIFICATION, ENTITY_NOTIFICATION, RealtimeAction.CREATED,
                Map.of("recordId", event.getBorrowRecordId(),
                        "message", "Sách của bạn đã quá hạn, vui lòng trả sớm")));
    }

    private void broadcastRecordChange(Long recordId, Long studentId, Long bookId) {
        RealtimeMessage<Map<String, Object>> recordMessage = RealtimeMessage.of(
                ENTITY_BORROW_RECORD, RealtimeAction.UPDATED,
                Map.of("id", recordId, "studentId", studentId, "bookId", bookId));
        realtimePublisher.broadcast(TOPIC_BORROW_RECORDS, recordMessage);
        realtimePublisher.broadcast(TOPIC_BOOKS, RealtimeMessage.of(
                "Book", RealtimeAction.UPDATED, Map.of("id", bookId)));
        realtimePublisher.broadcast(TOPIC_DASHBOARD, RealtimeMessage.of(
                ENTITY_BORROW_RECORD, RealtimeAction.UPDATED, Map.of("id", recordId)));
    }

    /**
     * Resolves the student's login username (STOMP principal) from their id and
     * sends a private notification. If the username cannot be resolved the
     * notification is skipped; the broadcast refreshes above still apply.
     */
    private void notifyStudent(Long studentId, RealtimeMessage<?> message) {
        borrowStudentRepository.findUsernameById(studentId).ifPresentOrElse(
                username -> realtimePublisher.sendToUser(username, message),
                () -> log.warn("Cannot resolve username for studentId={}, skipping notification",
                        studentId));
    }
}
