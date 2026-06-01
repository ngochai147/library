package iuh.fit.edu.library.borrow.presentation.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Payload for a student to request borrowing a book.
 */
public record CreateBorrowRequestRequest(

        @NotNull(message = "studentId is required")
        @Positive(message = "studentId must be positive")
        Long studentId,

        @NotNull(message = "bookId is required")
        @Positive(message = "bookId must be positive")
        Long bookId
) {
}
