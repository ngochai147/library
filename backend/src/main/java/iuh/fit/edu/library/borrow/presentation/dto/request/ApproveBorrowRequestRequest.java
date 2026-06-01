package iuh.fit.edu.library.borrow.presentation.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Payload for a librarian to approve a borrow request and issue a borrow record.
 */
public record ApproveBorrowRequestRequest(

        @NotNull(message = "librarianId is required")
        @Positive(message = "librarianId must be positive")
        Long librarianId
) {
}
