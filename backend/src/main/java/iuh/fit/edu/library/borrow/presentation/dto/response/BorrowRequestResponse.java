package iuh.fit.edu.library.borrow.presentation.dto.response;

import iuh.fit.edu.library.borrow.domain.model.BorrowRequestStatus;

import java.time.Instant;

/**
 * Response view of a borrow request.
 */
public record BorrowRequestResponse(
        Long id,
        Long studentId,
        Long bookId,
        BorrowRequestStatus status,
        Instant requestedAt
) {
}
