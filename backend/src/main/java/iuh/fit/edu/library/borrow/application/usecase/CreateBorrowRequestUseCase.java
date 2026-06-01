package iuh.fit.edu.library.borrow.application.usecase;

import iuh.fit.edu.library.borrow.application.mapper.BorrowMapper;
import iuh.fit.edu.library.borrow.application.service.BorrowService;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequest;
import iuh.fit.edu.library.borrow.presentation.dto.request.CreateBorrowRequestRequest;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRequestResponse;
import org.springframework.stereotype.Service;

/**
 * Use case: a student submits a request to borrow a book.
 */
@Service
public class CreateBorrowRequestUseCase {

    private final BorrowService borrowService;
    private final BorrowMapper borrowMapper;

    public CreateBorrowRequestUseCase(BorrowService borrowService, BorrowMapper borrowMapper) {
        this.borrowService = borrowService;
        this.borrowMapper = borrowMapper;
    }

    public BorrowRequestResponse execute(CreateBorrowRequestRequest request) {
        BorrowRequest created = borrowService.createRequest(request.studentId(), request.bookId());
        return borrowMapper.toResponse(created);
    }
}
