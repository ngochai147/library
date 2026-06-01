package iuh.fit.edu.library.borrow.infrastructure.persistence.repository;

import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.BorrowBookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Spring Data JPA repository over the {@code books} table for borrow-time
 * availability handling.
 */
public interface BorrowBookJpaRepository extends JpaRepository<BorrowBookEntity, Long> {

    @Modifying
    @Query("""
            update BorrowBookEntity b
            set b.availableQuantity = b.availableQuantity - 1
            where b.id = :bookId and b.availableQuantity > 0
            """)
    int decreaseAvailableQuantity(@Param("bookId") Long bookId);

    @Modifying
    @Query("""
            update BorrowBookEntity b
            set b.availableQuantity = b.availableQuantity + 1
            where b.id = :bookId
            """)
    int increaseAvailableQuantity(@Param("bookId") Long bookId);
}
