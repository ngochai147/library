package iuh.fit.edu.library.borrow.infrastructure.persistence.repository;

import iuh.fit.edu.library.borrow.domain.model.BorrowingStudent;
import iuh.fit.edu.library.borrow.domain.repository.BorrowStudentRepository;
import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.BorrowStudentEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA-backed implementation of {@link BorrowStudentRepository} working over the
 * {@code users} table for borrow eligibility lookups.
 */
@Repository
public class BorrowStudentRepositoryImpl implements BorrowStudentRepository {

    private static final String STATUS_ACTIVE = "ACTIVE";

    private final BorrowStudentJpaRepository jpaRepository;

    public BorrowStudentRepositoryImpl(BorrowStudentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<BorrowingStudent> findById(Long studentId) {
        return jpaRepository.findById(studentId).map(this::toDomain);
    }

    @Override
    public Optional<String> findUsernameById(Long studentId) {
        return jpaRepository.findById(studentId).map(BorrowStudentEntity::getUsername);
    }

    @Override
    public Optional<Long> findIdByUsername(String username) {
        return jpaRepository.findByUsername(username).map(BorrowStudentEntity::getId);
    }

    private BorrowingStudent toDomain(BorrowStudentEntity entity) {
        boolean active = STATUS_ACTIVE.equalsIgnoreCase(entity.getStatus());
        return new BorrowingStudent(entity.getId(), active);
    }
}
