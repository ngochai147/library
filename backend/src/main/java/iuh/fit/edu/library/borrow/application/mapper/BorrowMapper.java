package iuh.fit.edu.library.borrow.application.mapper;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequest;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRecordResponse;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRequestResponse;
import org.springframework.stereotype.Component;

/**
 * Maps borrow domain models to presentation response DTOs.
 */
@Component
public class BorrowMapper {

    public BorrowRequestResponse toResponse(BorrowRequest model) {
        return new BorrowRequestResponse(
                model.getId(),
                model.getStudentId(),
                model.getBookId(),
                model.getStatus(),
                model.getRequestedAt()
        );
    }

    public BorrowRecordResponse toResponse(BorrowRecord model) {
        return new BorrowRecordResponse(
                model.getId(),
                model.getRequestId(),
                model.getStudentId(),
                model.getBookId(),
                model.getLibrarianId(),
                model.getBorrowedAt(),
                model.getDueAt(),
                model.getReturnedAt(),
                model.getStatus(),
                model.getRenewCount()
        );
    }
}
