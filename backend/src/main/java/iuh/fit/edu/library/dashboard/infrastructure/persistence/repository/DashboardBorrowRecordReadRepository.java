package iuh.fit.edu.library.dashboard.infrastructure.persistence.repository;

import iuh.fit.edu.library.dashboard.infrastructure.persistence.entity.DashboardBorrowRecordEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Read-model repository over the {@code borrow_records} table for dashboard
 * statistics and time-series aggregations.
 */
@Repository
public interface DashboardBorrowRecordReadRepository
        extends JpaRepository<DashboardBorrowRecordEntity, Long> {

    /**
     * Number of borrow records in the given status (e.g. {@code BORROWED}).
     */
    @Query("SELECT COUNT(r) FROM DashboardBorrowRecordEntity r WHERE r.status = :status")
    long countByStatus(@Param("status") String status);

    /**
     * Number of records that are still out and past their due date — overdue.
     * Covers both records already flagged {@code OVERDUE} and {@code BORROWED}
     * records whose due date has elapsed without a return.
     */
    @Query("""
            SELECT COUNT(r) FROM DashboardBorrowRecordEntity r
            WHERE r.returnedAt IS NULL
              AND (r.status = 'OVERDUE'
                   OR (r.status = 'BORROWED' AND r.dueAt < :now))
            """)
    long countOverdue(@Param("now") LocalDateTime now);

    /**
     * Top students ranked by the number of borrow records they hold.
     */
    @Query("""
            SELECT u.id AS studentId, u.fullName AS fullName,
                   u.studentCode AS studentCode, COUNT(r.id) AS borrowCount
            FROM DashboardBorrowRecordEntity r
            JOIN DashboardUserEntity u ON u.id = r.studentId
            GROUP BY u.id, u.fullName, u.studentCode
            ORDER BY COUNT(r.id) DESC
            """)
    List<StudentCountProjection> findTopBorrowingStudents(Pageable pageable);

    /**
     * Top categories ranked by the number of borrow records on books that
     * belong to them.
     */
    @Query("""
            SELECT c.id AS categoryId, c.name AS name, COUNT(r.id) AS borrowCount
            FROM DashboardBorrowRecordEntity r
            JOIN DashboardBookEntity b ON b.id = r.bookId
            JOIN DashboardCategoryEntity c ON c.id = b.categoryId
            GROUP BY c.id, c.name
            ORDER BY COUNT(r.id) DESC
            """)
    List<CategoryCountProjection> findTopCategories(Pageable pageable);

    /**
     * Daily borrow counts within the inclusive date range, keyed by day.
     */
    @Query(value = """
            SELECT DATE_FORMAT(r.borrowed_at, '%Y-%m-%d') AS bucket,
                   COUNT(r.id) AS borrowCount
            FROM borrow_records r
            WHERE r.borrowed_at >= :from AND r.borrowed_at < :to
            GROUP BY DATE_FORMAT(r.borrowed_at, '%Y-%m-%d')
            ORDER BY bucket
            """, nativeQuery = true)
    List<TimeBucketCountProjection> countBorrowsByDay(@Param("from") LocalDateTime from,
                                                      @Param("to") LocalDateTime to);

    /**
     * Monthly borrow counts within the inclusive date range, keyed by month.
     */
    @Query(value = """
            SELECT DATE_FORMAT(r.borrowed_at, '%Y-%m') AS bucket,
                   COUNT(r.id) AS borrowCount
            FROM borrow_records r
            WHERE r.borrowed_at >= :from AND r.borrowed_at < :to
            GROUP BY DATE_FORMAT(r.borrowed_at, '%Y-%m')
            ORDER BY bucket
            """, nativeQuery = true)
    List<TimeBucketCountProjection> countBorrowsByMonth(@Param("from") LocalDateTime from,
                                                        @Param("to") LocalDateTime to);
}
