package iuh.fit.edu.library.student.presentation.dto.response;

import java.time.LocalDateTime;

/**
 * Representation of a single borrow history entry returned to clients,
 * including a convenience {@code overdue} flag for violation tracking.
 */
public record BorrowHistoryResponse(
        Long recordId,
        Long bookId,
        String bookTitle,
        LocalDateTime borrowedAt,
        LocalDateTime dueAt,
        LocalDateTime returnedAt,
        String status,
        int renewCount,
        boolean overdue
) {
}
