package iuh.fit.edu.library.borrow.infrastructure.persistence.repository;

import iuh.fit.edu.library.borrow.domain.model.BorrowableBook;
import iuh.fit.edu.library.borrow.domain.repository.BorrowBookRepository;
import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.BorrowBookEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA-backed implementation of {@link BorrowBookRepository} working over the
 * {@code books} table for borrow-time availability handling.
 */
@Repository
public class BorrowBookRepositoryImpl implements BorrowBookRepository {

    private static final String STATUS_AVAILABLE = "AVAILABLE";

    private final BorrowBookJpaRepository jpaRepository;

    public BorrowBookRepositoryImpl(BorrowBookJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<BorrowableBook> findById(Long bookId) {
        return jpaRepository.findById(bookId).map(this::toDomain);
    }

    @Override
    public int decreaseAvailableQuantity(Long bookId) {
        return jpaRepository.decreaseAvailableQuantity(bookId);
    }

    @Override
    public void increaseAvailableQuantity(Long bookId) {
        jpaRepository.increaseAvailableQuantity(bookId);
    }

    private BorrowableBook toDomain(BorrowBookEntity entity) {
        boolean available = STATUS_AVAILABLE.equalsIgnoreCase(entity.getStatus());
        return new BorrowableBook(entity.getId(), entity.getAvailableQuantity(), available);
    }
}
