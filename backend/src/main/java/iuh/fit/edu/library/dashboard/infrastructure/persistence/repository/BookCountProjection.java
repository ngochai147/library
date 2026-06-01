package iuh.fit.edu.library.dashboard.infrastructure.persistence.repository;

/**
 * Projection carrying the rank of a single book by borrow count.
 */
public interface BookCountProjection {

    Long getBookId();

    String getTitle();

    long getBorrowCount();
}
