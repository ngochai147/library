package iuh.fit.edu.library.borrow.application.usecase;

import iuh.fit.edu.library.borrow.application.mapper.BorrowMapper;
import iuh.fit.edu.library.borrow.application.service.BorrowService;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.presentation.dto.request.ApproveBorrowRequestRequest;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRecordResponse;
import org.springframework.stereotype.Service;

/**
 * Use case: a librarian approves a pending request and issues a borrow record.
 */
@Service
public class ApproveBorrowRequestUseCase {

    private final BorrowService borrowService;
    private final BorrowMapper borrowMapper;

    public ApproveBorrowRequestUseCase(BorrowService borrowService, BorrowMapper borrowMapper) {
        this.borrowService = borrowService;
        this.borrowMapper = borrowMapper;
    }

    public BorrowRecordResponse execute(Long requestId, ApproveBorrowRequestRequest request) {
        BorrowRecord record = borrowService.approveRequest(requestId, request.librarianId());
        return borrowMapper.toResponse(record);
    }
}
