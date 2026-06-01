package iuh.fit.edu.library.borrow.infrastructure.persistence.repository;

import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.BorrowStudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Spring Data JPA repository over the {@code users} table for borrow eligibility lookups.
 */
public interface BorrowStudentJpaRepository extends JpaRepository<BorrowStudentEntity, Long> {

    Optional<BorrowStudentEntity> findByUsername(String username);
}
