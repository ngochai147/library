package iuh.fit.edu.library.borrow.domain.event;

import java.time.Instant;

/**
 * Domain event published when a borrow record is renewed (its due date extended).
 * Observers (realtime, statistics, activity log) react to this event.
 */
public class BorrowRenewedEvent {

    private final Long borrowRecordId;
    private final Long studentId;
    private final Long bookId;
    private final Instant dueAt;
    private final int renewCount;
    private final Instant occurredAt;

    public BorrowRenewedEvent(Long borrowRecordId, Long studentId, Long bookId,
                              Instant dueAt, int renewCount, Instant occurredAt) {
        this.borrowRecordId = borrowRecordId;
        this.studentId = studentId;
        this.bookId = bookId;
        this.dueAt = dueAt;
        this.renewCount = renewCount;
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

    public int getRenewCount() {
        return renewCount;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }
}
