package iuh.fit.edu.library.dashboard.infrastructure.persistence.repository;

/**
 * Projection carrying the number of borrow records that fall into a single
 * time bucket (e.g. a day or a month, formatted as a string key).
 */
public interface TimeBucketCountProjection {

    String getBucket();

    long getBorrowCount();
}
