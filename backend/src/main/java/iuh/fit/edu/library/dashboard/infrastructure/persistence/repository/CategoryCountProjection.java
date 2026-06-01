package iuh.fit.edu.library.dashboard.infrastructure.persistence.repository;

/**
 * Projection carrying the rank of a single category by borrow count.
 */
public interface CategoryCountProjection {

    Long getCategoryId();

    String getName();

    long getBorrowCount();
}
