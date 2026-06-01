package iuh.fit.edu.library.borrow.application.service;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequest;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequestStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Application service coordinating the borrow/return/renew workflow.
 * Use cases depend on this interface, never on repository implementations.
 */
public interface BorrowService {

    /**
     * Creates a PENDING borrow request after validating borrow conditions.
     */
    BorrowRequest createRequest(Long studentId, Long bookId);

    /**
     * Approves a pending request, issues a borrow record and decrements stock.
     */
    BorrowRecord approveRequest(Long requestId, Long librarianId);

    /**
     * Returns a borrowed/overdue book and restores stock.
     */
    BorrowRecord returnBook(Long recordId);

    /**
     * Renews an active borrow, extending the due date within the policy limit.
     */
    BorrowRecord renewBook(Long recordId);

    /**
     * Finds a single borrow record by its identifier.
     */
    BorrowRecord findRecordById(Long recordId);

    /**
     * Lists borrow records filtered by status (paged).
     */
    Page<BorrowRecord> listByStatus(BorrowRecordStatus status, Pageable pageable);

    /**
     * Lists a single student's borrow records filtered by status (paged).
     */
    Page<BorrowRecord> listByStudentAndStatus(Long studentId, BorrowRecordStatus status, Pageable pageable);

    /**
     * Lists borrow requests filtered by status (paged). A {@code null} status
     * returns every request regardless of status.
     */
    Page<BorrowRequest> listRequests(BorrowRequestStatus status, Pageable pageable);

    /**
     * Scans active records past their due date, flags them OVERDUE and publishes
     * the overdue event for each.
     *
     * @return number of records newly marked overdue
     */
    int markOverdueRecords();
}
