package iuh.fit.edu.library.borrow.infrastructure.persistence.repository;

import iuh.fit.edu.library.borrow.domain.model.BorrowRequestStatus;
import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.BorrowRequestEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link BorrowRequestEntity}.
 */
public interface BorrowRequestJpaRepository extends JpaRepository<BorrowRequestEntity, Long> {

    boolean existsByStudentIdAndBookIdAndStatus(Long studentId, Long bookId, BorrowRequestStatus status);

    Page<BorrowRequestEntity> findByStatus(BorrowRequestStatus status, Pageable pageable);
}
