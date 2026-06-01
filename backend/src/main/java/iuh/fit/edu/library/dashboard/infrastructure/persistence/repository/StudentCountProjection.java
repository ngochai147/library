package iuh.fit.edu.library.dashboard.infrastructure.persistence.repository;

/**
 * Projection carrying the rank of a single student by borrow count.
 */
public interface StudentCountProjection {

    Long getStudentId();

    String getFullName();

    String getStudentCode();

    long getBorrowCount();
}
