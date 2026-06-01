package iuh.fit.edu.library.borrow.infrastructure.persistence.repository;

import iuh.fit.edu.library.borrow.application.mapper.BorrowPersistenceMapper;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequest;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequestStatus;
import iuh.fit.edu.library.borrow.domain.repository.BorrowRequestRepository;
import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.BorrowRequestEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA-backed implementation of {@link BorrowRequestRepository}.
 */
@Repository
public class BorrowRequestRepositoryImpl implements BorrowRequestRepository {

    private final BorrowRequestJpaRepository jpaRepository;
    private final BorrowPersistenceMapper mapper;

    public BorrowRequestRepositoryImpl(BorrowRequestJpaRepository jpaRepository,
                                       BorrowPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public BorrowRequest save(BorrowRequest borrowRequest) {
        BorrowRequestEntity saved = jpaRepository.save(mapper.toEntity(borrowRequest));
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<BorrowRequest> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public boolean existsPendingByStudentAndBook(Long studentId, Long bookId) {
        return jpaRepository.existsByStudentIdAndBookIdAndStatus(
                studentId, bookId, BorrowRequestStatus.PENDING);
    }

    @Override
    public Page<BorrowRequest> findByStatus(BorrowRequestStatus status, Pageable pageable) {
        return jpaRepository.findByStatus(status, pageable).map(mapper::toDomain);
    }

    @Override
    public Page<BorrowRequest> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable).map(mapper::toDomain);
    }
}
