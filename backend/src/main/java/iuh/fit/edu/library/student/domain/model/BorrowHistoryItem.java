package iuh.fit.edu.library.student.domain.model;

import java.time.LocalDateTime;

/**
 * A single entry in a student's borrow history, derived from a
 * {@code borrow_records} row. Framework- and persistence-agnostic.
 */
public class BorrowHistoryItem {

    private Long recordId;
    private Long bookId;
    private String bookTitle;
    private LocalDateTime borrowedAt;
    private LocalDateTime dueAt;
    private LocalDateTime returnedAt;
    private BorrowHistoryStatus status;
    private int renewCount;

    public BorrowHistoryItem() {
    }

    public BorrowHistoryItem(Long recordId, Long bookId, String bookTitle,
                             LocalDateTime borrowedAt, LocalDateTime dueAt,
                             LocalDateTime returnedAt, BorrowHistoryStatus status,
                             int renewCount) {
        this.recordId = recordId;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.borrowedAt = borrowedAt;
        this.dueAt = dueAt;
        this.returnedAt = returnedAt;
        this.status = status;
        this.renewCount = renewCount;
    }

    /**
     * @return {@code true} when this record is currently overdue (past due
     * date and not yet returned).
     */
    public boolean isOverdue() {
        if (status == BorrowHistoryStatus.OVERDUE) {
            return true;
        }
        return returnedAt == null
                && dueAt != null
                && dueAt.isBefore(LocalDateTime.now());
    }

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public LocalDateTime getBorrowedAt() {
        return borrowedAt;
    }

    public void setBorrowedAt(LocalDateTime borrowedAt) {
        this.borrowedAt = borrowedAt;
    }

    public LocalDateTime getDueAt() {
        return dueAt;
    }

    public void setDueAt(LocalDateTime dueAt) {
        this.dueAt = dueAt;
    }

    public LocalDateTime getReturnedAt() {
        return returnedAt;
    }

    public void setReturnedAt(LocalDateTime returnedAt) {
        this.returnedAt = returnedAt;
    }

    public BorrowHistoryStatus getStatus() {
        return status;
    }

    public void setStatus(BorrowHistoryStatus status) {
        this.status = status;
    }

    public int getRenewCount() {
        return renewCount;
    }

    public void setRenewCount(int renewCount) {
        this.renewCount = renewCount;
    }
}
