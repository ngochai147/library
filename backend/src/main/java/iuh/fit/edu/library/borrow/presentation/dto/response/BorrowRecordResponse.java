package iuh.fit.edu.library.borrow.presentation.dto.response;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus;

import java.time.Instant;

/**
 * Response view of a borrow record.
 */
public record BorrowRecordResponse(
        Long id,
        Long requestId,
        Long studentId,
        Long bookId,
        Long librarianId,
        Instant borrowedAt,
        Instant dueAt,
        Instant returnedAt,
        BorrowRecordStatus status,
        int renewCount
) {
}
