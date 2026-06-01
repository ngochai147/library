package iuh.fit.edu.library.borrow.application.usecase;

import iuh.fit.edu.library.borrow.application.mapper.BorrowMapper;
import iuh.fit.edu.library.borrow.application.service.BorrowService;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRecordResponse;
import org.springframework.stereotype.Service;

/**
 * Use case: return a borrowed book and restore stock.
 */
@Service
public class ReturnBookUseCase {

    private final BorrowService borrowService;
    private final BorrowMapper borrowMapper;

    public ReturnBookUseCase(BorrowService borrowService, BorrowMapper borrowMapper) {
        this.borrowService = borrowService;
        this.borrowMapper = borrowMapper;
    }

    public BorrowRecordResponse execute(Long recordId) {
        BorrowRecord record = borrowService.returnBook(recordId);
        return borrowMapper.toResponse(record);
    }
}
