package iuh.fit.edu.library.dashboard.infrastructure.persistence.repository;

import iuh.fit.edu.library.dashboard.infrastructure.persistence.entity.DashboardBookEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Read-model repository over the {@code books} table for dashboard statistics.
 */
@Repository
public interface DashboardBookReadRepository extends JpaRepository<DashboardBookEntity, Long> {

    /**
     * Total number of distinct titles (book entries).
     */
    @Query("SELECT COUNT(b) FROM DashboardBookEntity b")
    long countTitles();

    /**
     * Total number of physical copies across every title.
     */
    @Query("SELECT COALESCE(SUM(b.totalQuantity), 0) FROM DashboardBookEntity b")
    long sumTotalQuantity();

    /**
     * Total number of currently available physical copies.
     */
    @Query("SELECT COALESCE(SUM(b.availableQuantity), 0) FROM DashboardBookEntity b")
    long sumAvailableQuantity();

    /**
     * Top books ranked by the number of borrow records referencing them.
     */
    @Query("""
            SELECT b.id AS bookId, b.title AS title, COUNT(r.id) AS borrowCount
            FROM DashboardBookEntity b
            JOIN DashboardBorrowRecordEntity r ON r.bookId = b.id
            GROUP BY b.id, b.title
            ORDER BY COUNT(r.id) DESC
            """)
    List<BookCountProjection> findTopBorrowedBooks(Pageable pageable);
}
