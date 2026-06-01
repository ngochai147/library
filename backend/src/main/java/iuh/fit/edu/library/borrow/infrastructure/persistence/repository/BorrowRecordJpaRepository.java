package iuh.fit.edu.library.borrow.infrastructure.persistence.repository;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus;
import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.BorrowRecordEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;

/**
 * Spring Data JPA repository for {@link BorrowRecordEntity}.
 */
public interface BorrowRecordJpaRepository extends JpaRepository<BorrowRecordEntity, Long> {

    Page<BorrowRecordEntity> findByStatus(BorrowRecordStatus status, Pageable pageable);

    Page<BorrowRecordEntity> findByStudentIdAndStatus(Long studentId, BorrowRecordStatus status, Pageable pageable);

    long countByStudentIdAndStatusIn(Long studentId, List<BorrowRecordStatus> statuses);

    @Query("""
            select count(r) > 0 from BorrowRecordEntity r
            where r.studentId = :studentId
              and (r.status = iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus.OVERDUE
                   or (r.status = iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus.BORROWED
                       and r.dueAt < :now))
            """)
    boolean existsOverdueByStudentId(@Param("studentId") Long studentId, @Param("now") Instant now);

    @Query("""
            select r from BorrowRecordEntity r
            where r.status = iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus.BORROWED
              and r.dueAt < :moment
            """)
    List<BorrowRecordEntity> findActiveDueBefore(@Param("moment") Instant moment);
}
