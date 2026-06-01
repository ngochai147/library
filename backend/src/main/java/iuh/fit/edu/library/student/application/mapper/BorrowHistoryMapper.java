package iuh.fit.edu.library.student.application.mapper;

import iuh.fit.edu.library.student.domain.model.BorrowHistoryItem;
import iuh.fit.edu.library.student.presentation.dto.response.BorrowHistoryResponse;
import org.springframework.stereotype.Component;

/**
 * Maps {@link BorrowHistoryItem} domain objects to {@link BorrowHistoryResponse}
 * DTOs, exposing the computed overdue flag for violation tracking.
 */
@Component
public class BorrowHistoryMapper {

    public BorrowHistoryResponse toResponse(BorrowHistoryItem item) {
        return new BorrowHistoryResponse(
                item.getRecordId(),
                item.getBookId(),
                item.getBookTitle(),
                item.getBorrowedAt(),
                item.getDueAt(),
                item.getReturnedAt(),
                item.getStatus() != null ? item.getStatus().name() : null,
                item.getRenewCount(),
                item.isOverdue());
    }
}
