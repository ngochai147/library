package iuh.fit.edu.library.borrow.domain.repository;

import iuh.fit.edu.library.borrow.domain.model.BorrowableBook;

import java.util.Optional;

/**
 * Read/update abstraction exposing only the book data the borrow module needs:
 * availability lookups and stock adjustments when borrowing/returning.
 */
public interface BorrowBookRepository {

    Optional<BorrowableBook> findById(Long bookId);

    /**
     * Atomically decreases the available quantity of a book by one.
     *
     * @return the number of rows affected (0 if no copy was available)
     */
    int decreaseAvailableQuantity(Long bookId);

    /**
     * Atomically increases the available quantity of a book by one.
     */
    void increaseAvailableQuantity(Long bookId);
}
