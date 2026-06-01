package iuh.fit.edu.library.borrow.domain.repository;

import iuh.fit.edu.library.borrow.domain.model.BorrowRequest;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequestStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Persistence abstraction for {@link BorrowRequest} aggregates.
 * The domain depends on this interface, never on the JPA implementation.
 */
public interface BorrowRequestRepository {

    BorrowRequest save(BorrowRequest borrowRequest);

    Optional<BorrowRequest> findById(Long id);

    boolean existsPendingByStudentAndBook(Long studentId, Long bookId);

    /**
     * Lists borrow requests filtered by status (paged); ordering follows the
     * supplied {@link Pageable} sort.
     */
    Page<BorrowRequest> findByStatus(BorrowRequestStatus status, Pageable pageable);

    /**
     * Lists all borrow requests (paged); ordering follows the supplied
     * {@link Pageable} sort.
     */
    Page<BorrowRequest> findAll(Pageable pageable);
}
