package iuh.fit.edu.library.borrow.application.usecase;

import iuh.fit.edu.library.borrow.application.mapper.BorrowMapper;
import iuh.fit.edu.library.borrow.application.service.BorrowService;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRecordResponse;
import iuh.fit.edu.library.shared.response.PageResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * Use case: list borrow records by status (currently borrowed, returned, overdue),
 * optionally scoped to a single student.
 */
@Service
public class ListBorrowRecordsUseCase {

    private final BorrowService borrowService;
    private final BorrowMapper borrowMapper;

    public ListBorrowRecordsUseCase(BorrowService borrowService, BorrowMapper borrowMapper) {
        this.borrowService = borrowService;
        this.borrowMapper = borrowMapper;
    }

    public PageResponse<BorrowRecordResponse> execute(BorrowRecordStatus status, Long studentId,
                                                      Pageable pageable) {
        var page = (studentId == null)
                ? borrowService.listByStatus(status, pageable)
                : borrowService.listByStudentAndStatus(studentId, status, pageable);
        return PageResponse.of(page.map(borrowMapper::toResponse));
    }
}
