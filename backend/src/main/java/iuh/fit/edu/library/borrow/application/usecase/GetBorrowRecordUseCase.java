package iuh.fit.edu.library.borrow.application.usecase;

import iuh.fit.edu.library.borrow.application.mapper.BorrowMapper;
import iuh.fit.edu.library.borrow.application.service.BorrowService;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRecordResponse;
import org.springframework.stereotype.Service;

/**
 * Use case: fetch a single borrow record by its identifier.
 */
@Service
public class GetBorrowRecordUseCase {

    private final BorrowService borrowService;
    private final BorrowMapper borrowMapper;

    public GetBorrowRecordUseCase(BorrowService borrowService, BorrowMapper borrowMapper) {
        this.borrowService = borrowService;
        this.borrowMapper = borrowMapper;
    }

    public BorrowRecordResponse execute(Long recordId) {
        BorrowRecord record = borrowService.findRecordById(recordId);
        return borrowMapper.toResponse(record);
    }
}
