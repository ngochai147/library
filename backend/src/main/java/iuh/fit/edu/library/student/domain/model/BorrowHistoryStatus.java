package iuh.fit.edu.library.student.domain.model;

/**
 * Status of a borrow record as seen from a student's borrow history.
 * Mirrors the {@code borrow_records.status} column constraint.
 */
public enum BorrowHistoryStatus {
    BORROWED,
    RETURNED,
    OVERDUE
}
