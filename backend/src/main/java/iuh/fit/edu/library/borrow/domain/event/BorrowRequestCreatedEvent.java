package iuh.fit.edu.library.borrow.domain.event;

import java.time.Instant;

/**
 * Domain event published when a student creates a borrow request.
 * Observers (realtime, statistics, activity log) react to this event.
 */
public class BorrowRequestCreatedEvent {

    private final Long borrowRequestId;
    private final Long studentId;
    private final Long bookId;
    private final Instant occurredAt;

    public BorrowRequestCreatedEvent(Long borrowRequestId, Long studentId, Long bookId,
                                     Instant occurredAt) {
        this.borrowRequestId = borrowRequestId;
        this.studentId = studentId;
        this.bookId = bookId;
        this.occurredAt = occurredAt;
    }

    public Long getBorrowRequestId() {
        return borrowRequestId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public Long getBookId() {
        return bookId;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }
}
