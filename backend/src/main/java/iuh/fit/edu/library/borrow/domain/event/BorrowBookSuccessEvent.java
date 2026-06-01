package iuh.fit.edu.library.borrow.domain.event;

import java.time.Instant;

/**
 * Domain event published when a book is successfully borrowed (a record is issued).
 * Observers (notification, statistics, activity log) react to this event.
 */
public class BorrowBookSuccessEvent {

    private final Long borrowRecordId;
    private final Long studentId;
    private final Long bookId;
    private final Instant dueAt;
    private final Instant occurredAt;

    public BorrowBookSuccessEvent(Long borrowRecordId, Long studentId, Long bookId,
                                  Instant dueAt, Instant occurredAt) {
        this.borrowRecordId = borrowRecordId;
        this.studentId = studentId;
        this.bookId = bookId;
        this.dueAt = dueAt;
        this.occurredAt = occurredAt;
    }

    public Long getBorrowRecordId() {
        return borrowRecordId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public Long getBookId() {
        return bookId;
    }

    public Instant getDueAt() {
        return dueAt;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }
}
