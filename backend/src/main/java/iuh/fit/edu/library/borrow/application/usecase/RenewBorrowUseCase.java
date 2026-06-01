package iuh.fit.edu.library.borrow.application.usecase;

import iuh.fit.edu.library.borrow.application.mapper.BorrowMapper;
import iuh.fit.edu.library.borrow.application.service.BorrowService;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRecordResponse;
import org.springframework.stereotype.Service;

/**
 * Use case: renew an active borrow, extending its due date within the policy limit.
 */
@Service
public class RenewBorrowUseCase {

    private final BorrowService borrowService;
    private final BorrowMapper borrowMapper;

    public RenewBorrowUseCase(BorrowService borrowService, BorrowMapper borrowMapper) {
        this.borrowService = borrowService;
        this.borrowMapper = borrowMapper;
    }

    public BorrowRecordResponse execute(Long recordId) {
        BorrowRecord record = borrowService.renewBook(recordId);
        return borrowMapper.toResponse(record);
    }
}
