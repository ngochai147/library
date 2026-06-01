package iuh.fit.edu.library.borrow.domain.model;

/**
 * Lifecycle status of a borrow request (the student's request before a record is issued).
 */
public enum BorrowRequestStatus {
    PENDING,
    APPROVED,
    REJECTED,
    CANCELLED
}
