package iuh.fit.edu.library.student.infrastructure.persistence.repository;

import iuh.fit.edu.library.student.domain.model.BorrowHistoryItem;
import iuh.fit.edu.library.student.domain.model.BorrowHistoryStatus;
import iuh.fit.edu.library.student.domain.repository.BorrowHistoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

/**
 * JPA-backed implementation of {@link BorrowHistoryRepository}. Reads
 * {@code borrow_records} (joined with {@code books}) and maps the result to
 * the {@link BorrowHistoryItem} domain model.
 */
@Repository
public class BorrowHistoryRepositoryImpl implements BorrowHistoryRepository {

    private final BorrowRecordJpaRepository borrowRecordJpaRepository;

    public BorrowHistoryRepositoryImpl(BorrowRecordJpaRepository borrowRecordJpaRepository) {
        this.borrowRecordJpaRepository = borrowRecordJpaRepository;
    }

    @Override
    public Page<BorrowHistoryItem> findByStudentId(Long studentId, Pageable pageable) {
        return borrowRecordJpaRepository.findHistoryByStudentId(studentId, pageable)
                .map(this::toDomain);
    }

    @Override
    public long countOverdueByStudentId(Long studentId) {
        return borrowRecordJpaRepository.countOverdueByStudentId(studentId, LocalDateTime.now());
    }

    private BorrowHistoryItem toDomain(BorrowHistoryProjection projection) {
        return new BorrowHistoryItem(
                projection.getRecordId(),
                projection.getBookId(),
                projection.getBookTitle(),
                projection.getBorrowedAt(),
                projection.getDueAt(),
                projection.getReturnedAt(),
                BorrowHistoryStatus.valueOf(projection.getStatus()),
                projection.getRenewCount() != null ? projection.getRenewCount() : 0);
    }
}
