package iuh.fit.edu.library.borrow.application.usecase;

import iuh.fit.edu.library.borrow.application.mapper.BorrowMapper;
import iuh.fit.edu.library.borrow.application.service.BorrowService;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequestStatus;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRequestResponse;
import iuh.fit.edu.library.shared.response.PageResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * Use case: list borrow requests for the librarian approval queue, optionally
 * filtered by status. A {@code null} status returns every request.
 */
@Service
public class ListBorrowRequestsUseCase {

    private final BorrowService borrowService;
    private final BorrowMapper borrowMapper;

    public ListBorrowRequestsUseCase(BorrowService borrowService, BorrowMapper borrowMapper) {
        this.borrowService = borrowService;
        this.borrowMapper = borrowMapper;
    }

    public PageResponse<BorrowRequestResponse> execute(BorrowRequestStatus status, Pageable pageable) {
        var page = borrowService.listRequests(status, pageable);
        return PageResponse.of(page.map(borrowMapper::toResponse));
    }
}
