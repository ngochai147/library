package iuh.fit.edu.library.borrow.domain.repository;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Persistence abstraction for {@link BorrowRecord} aggregates.
 * The domain depends on this interface, never on the JPA implementation.
 */
public interface BorrowRecordRepository {

    BorrowRecord save(BorrowRecord borrowRecord);

    Optional<BorrowRecord> findById(Long id);

    Page<BorrowRecord> findByStatus(BorrowRecordStatus status, Pageable pageable);

    Page<BorrowRecord> findByStudentIdAndStatus(Long studentId, BorrowRecordStatus status, Pageable pageable);

    long countActiveByStudentId(Long studentId);

    boolean existsOverdueByStudentId(Long studentId, Instant now);

    List<BorrowRecord> findActiveDueBefore(Instant moment);
}
