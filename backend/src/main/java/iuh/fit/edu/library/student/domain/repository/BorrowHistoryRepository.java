package iuh.fit.edu.library.student.domain.repository;

import iuh.fit.edu.library.student.domain.model.BorrowHistoryItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Domain-level abstraction for reading a student's borrow history from the
 * {@code borrow_records} table. Read-only from the student module's
 * perspective; the concrete implementation lives in the infrastructure layer.
 */
public interface BorrowHistoryRepository {

    /**
     * @param studentId id of the student whose history is requested.
     * @return a page of borrow history items ordered by borrow date desc.
     */
    Page<BorrowHistoryItem> findByStudentId(Long studentId, Pageable pageable);

    /**
     * @param studentId id of the student.
     * @return the number of currently overdue borrow records for the student.
     */
    long countOverdueByStudentId(Long studentId);
}
