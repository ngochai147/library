package iuh.fit.edu.library.borrow.domain.event;

import java.time.Instant;

/**
 * Domain event published when a librarian approves a borrow request and a
 * borrow record is issued. Distinct from {@link BorrowBookSuccessEvent} so the
 * realtime listener can refresh both request and record views and notify the
 * student that the request was approved.
 */
public class BorrowRequestApprovedEvent {

    private final Long borrowRequestId;
    private final Long borrowRecordId;
    private final Long studentId;
    private final Long bookId;
    private final Long librarianId;
    private final Instant occurredAt;

    public BorrowRequestApprovedEvent(Long borrowRequestId, Long borrowRecordId, Long studentId,
                                      Long bookId, Long librarianId, Instant occurredAt) {
        this.borrowRequestId = borrowRequestId;
        this.borrowRecordId = borrowRecordId;
        this.studentId = studentId;
        this.bookId = bookId;
        this.librarianId = librarianId;
        this.occurredAt = occurredAt;
    }

    public Long getBorrowRequestId() {
        return borrowRequestId;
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

    public Long getLibrarianId() {
        return librarianId;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }
}
