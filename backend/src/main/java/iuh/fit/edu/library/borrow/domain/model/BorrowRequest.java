package iuh.fit.edu.library.borrow.domain.model;

import java.time.Instant;

/**
 * Domain model representing a student's request to borrow a book.
 * Pure business object: no Spring/JPA dependency.
 */
public class BorrowRequest {

    private Long id;
    private Long studentId;
    private Long bookId;
    private BorrowRequestStatus status;
    private Instant requestedAt;

    public BorrowRequest() {
    }

    public BorrowRequest(Long id, Long studentId, Long bookId,
                         BorrowRequestStatus status, Instant requestedAt) {
        this.id = id;
        this.studentId = studentId;
        this.bookId = bookId;
        this.status = status;
        this.requestedAt = requestedAt;
    }

    /**
     * Approves a pending request. Only a PENDING request may be approved.
     */
    public void approve() {
        ensureStatus(BorrowRequestStatus.PENDING, "approve");
        this.status = BorrowRequestStatus.APPROVED;
    }

    /**
     * Rejects a pending request. Only a PENDING request may be rejected.
     */
    public void reject() {
        ensureStatus(BorrowRequestStatus.PENDING, "reject");
        this.status = BorrowRequestStatus.REJECTED;
    }

    /**
     * Cancels a pending request. Only a PENDING request may be cancelled.
     */
    public void cancel() {
        ensureStatus(BorrowRequestStatus.PENDING, "cancel");
        this.status = BorrowRequestStatus.CANCELLED;
    }

    public boolean isPending() {
        return status == BorrowRequestStatus.PENDING;
    }

    private void ensureStatus(BorrowRequestStatus expected, String action) {
        if (status != expected) {
            throw new IllegalStateException(
                    "Cannot %s a borrow request in status %s".formatted(action, status));
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public BorrowRequestStatus getStatus() {
        return status;
    }

    public void setStatus(BorrowRequestStatus status) {
        this.status = status;
    }

    public Instant getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(Instant requestedAt) {
        this.requestedAt = requestedAt;
    }
}
