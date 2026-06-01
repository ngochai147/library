package iuh.fit.edu.library.borrow.domain.model;

import java.time.Instant;

/**
 * Domain model representing an issued borrow record (a borrowed book).
 * Pure business object: no Spring/JPA dependency.
 */
public class BorrowRecord {

    private Long id;
    private Long requestId;
    private Long studentId;
    private Long bookId;
    private Long librarianId;
    private Instant borrowedAt;
    private Instant dueAt;
    private Instant returnedAt;
    private BorrowRecordStatus status;
    private int renewCount;

    public BorrowRecord() {
    }

    public BorrowRecord(Long id, Long requestId, Long studentId, Long bookId, Long librarianId,
                        Instant borrowedAt, Instant dueAt, Instant returnedAt,
                        BorrowRecordStatus status, int renewCount) {
        this.id = id;
        this.requestId = requestId;
        this.studentId = studentId;
        this.bookId = bookId;
        this.librarianId = librarianId;
        this.borrowedAt = borrowedAt;
        this.dueAt = dueAt;
        this.returnedAt = returnedAt;
        this.status = status;
        this.renewCount = renewCount;
    }

    /**
     * Marks this record as returned at the given moment.
     * Only a BORROWED or OVERDUE record can be returned.
     */
    public void markReturned(Instant returnedAt) {
        if (status == BorrowRecordStatus.RETURNED) {
            throw new IllegalStateException("Borrow record is already returned");
        }
        this.status = BorrowRecordStatus.RETURNED;
        this.returnedAt = returnedAt;
    }

    /**
     * Renews the borrow by extending the due date.
     * Only a BORROWED record that is not overdue may be renewed.
     *
     * @param additionalDuration period added to the current due date
     */
    public void renew(java.time.Duration additionalDuration) {
        if (status != BorrowRecordStatus.BORROWED) {
            throw new IllegalStateException(
                    "Cannot renew a borrow record in status %s".formatted(status));
        }
        this.dueAt = this.dueAt.plus(additionalDuration);
        this.renewCount++;
    }

    /**
     * Marks this active record as overdue when the due date has passed.
     */
    public void markOverdue() {
        if (status == BorrowRecordStatus.BORROWED) {
            this.status = BorrowRecordStatus.OVERDUE;
        }
    }

    public boolean isOverdueAt(Instant moment) {
        return status != BorrowRecordStatus.RETURNED && dueAt != null && moment.isAfter(dueAt);
    }

    public boolean isActive() {
        return status == BorrowRecordStatus.BORROWED || status == BorrowRecordStatus.OVERDUE;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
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

    public Long getLibrarianId() {
        return librarianId;
    }

    public void setLibrarianId(Long librarianId) {
        this.librarianId = librarianId;
    }

    public Instant getBorrowedAt() {
        return borrowedAt;
    }

    public void setBorrowedAt(Instant borrowedAt) {
        this.borrowedAt = borrowedAt;
    }

    public Instant getDueAt() {
        return dueAt;
    }

    public void setDueAt(Instant dueAt) {
        this.dueAt = dueAt;
    }

    public Instant getReturnedAt() {
        return returnedAt;
    }

    public void setReturnedAt(Instant returnedAt) {
        this.returnedAt = returnedAt;
    }

    public BorrowRecordStatus getStatus() {
        return status;
    }

    public void setStatus(BorrowRecordStatus status) {
        this.status = status;
    }

    public int getRenewCount() {
        return renewCount;
    }

    public void setRenewCount(int renewCount) {
        this.renewCount = renewCount;
    }
}
