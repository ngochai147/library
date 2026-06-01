package iuh.fit.edu.library.borrow.infrastructure.persistence.repository;

import iuh.fit.edu.library.borrow.application.mapper.BorrowPersistenceMapper;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus;
import iuh.fit.edu.library.borrow.domain.repository.BorrowRecordRepository;
import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.BorrowRecordEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * JPA-backed implementation of {@link BorrowRecordRepository}.
 */
@Repository
public class BorrowRecordRepositoryImpl implements BorrowRecordRepository {

    private final BorrowRecordJpaRepository jpaRepository;
    private final BorrowPersistenceMapper mapper;

    public BorrowRecordRepositoryImpl(BorrowRecordJpaRepository jpaRepository,
                                      BorrowPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public BorrowRecord save(BorrowRecord borrowRecord) {
        BorrowRecordEntity saved = jpaRepository.save(mapper.toEntity(borrowRecord));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<BorrowRecord> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Page<BorrowRecord> findByStatus(BorrowRecordStatus status, Pageable pageable) {
        return jpaRepository.findByStatus(status, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<BorrowRecord> findByStudentIdAndStatus(Long studentId, BorrowRecordStatus status,
                                                       Pageable pageable) {
        return jpaRepository.findByStudentIdAndStatus(studentId, status, pageable).map(mapper::toDomain);
    }

    @Override
    public long countActiveByStudentId(Long studentId) {
        return jpaRepository.countByStudentIdAndStatusIn(
                studentId, List.of(BorrowRecordStatus.BORROWED, BorrowRecordStatus.OVERDUE));
    }

    @Override
    public boolean existsOverdueByStudentId(Long studentId, Instant now) {
        return jpaRepository.existsOverdueByStudentId(studentId, now);
    }

    @Override
    public List<BorrowRecord> findActiveDueBefore(Instant moment) {
        return jpaRepository.findActiveDueBefore(moment).stream().map(mapper::toDomain).toList();
    }
}
