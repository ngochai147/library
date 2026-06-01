package iuh.fit.edu.library.borrow.domain.event;

import java.time.Instant;

/**
 * Domain event published when a borrowed book is returned.
 * Observers (realtime, statistics, activity log) react to this event.
 */
public class BookReturnedEvent {

    private final Long borrowRecordId;
    private final Long studentId;
    private final Long bookId;
    private final Instant returnedAt;
    private final Instant occurredAt;

    public BookReturnedEvent(Long borrowRecordId, Long studentId, Long bookId,
                             Instant returnedAt, Instant occurredAt) {
        this.borrowRecordId = borrowRecordId;
        this.studentId = studentId;
        this.bookId = bookId;
        this.returnedAt = returnedAt;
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

    public Instant getReturnedAt() {
        return returnedAt;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }
}
