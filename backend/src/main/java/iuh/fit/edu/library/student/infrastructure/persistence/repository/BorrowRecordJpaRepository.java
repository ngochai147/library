package iuh.fit.edu.library.student.infrastructure.persistence.repository;

import iuh.fit.edu.library.student.infrastructure.persistence.entity.BorrowRecordEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

/**
 * Spring Data JPA repository over {@code borrow_records}, used to read a
 * student's borrow history and count overdue violations.
 */
public interface BorrowRecordJpaRepository extends JpaRepository<BorrowRecordEntity, Long> {

    @Query("""
            SELECT r.id AS recordId,
                   r.bookId AS bookId,
                   b.title AS bookTitle,
                   r.borrowedAt AS borrowedAt,
                   r.dueAt AS dueAt,
                   r.returnedAt AS returnedAt,
                   r.status AS status,
                   r.renewCount AS renewCount
            FROM BorrowRecordEntity r
            LEFT JOIN BookEntity b ON b.id = r.bookId
            WHERE r.studentId = :studentId
            ORDER BY r.borrowedAt DESC
            """)
    Page<BorrowHistoryProjection> findHistoryByStudentId(@Param("studentId") Long studentId,
                                                         Pageable pageable);

    @Query("""
            SELECT COUNT(r) FROM BorrowRecordEntity r
            WHERE r.studentId = :studentId
              AND r.returnedAt IS NULL
              AND (r.status = 'OVERDUE' OR r.dueAt < :now)
            """)
    long countOverdueByStudentId(@Param("studentId") Long studentId,
                                 @Param("now") LocalDateTime now);
}
