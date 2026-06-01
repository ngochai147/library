package iuh.fit.edu.library.borrow.domain.factory;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequest;
import iuh.fit.edu.library.borrow.domain.model.LibraryPolicy;

import java.time.Duration;
import java.time.Instant;

/**
 * Factory that builds a fully-initialised {@link BorrowRecord} from an approved
 * request, applying the policy's borrow duration to derive the due date.
 */
public final class BorrowRecordFactory {

    private BorrowRecordFactory() {
    }

    /**
     * Creates a new BORROWED record for an approved request.
     *
     * @param request     the approved borrow request
     * @param librarianId the librarian approving and issuing the record
     * @param policy      the active library policy supplying the borrow duration
     * @param borrowedAt  the moment the book is handed out
     */
    public static BorrowRecord createFromApprovedRequest(BorrowRequest request, Long librarianId,
                                                         LibraryPolicy policy, Instant borrowedAt) {
        Instant dueAt = borrowedAt.plus(Duration.ofDays(policy.getBorrowDurationDays()));
        return new BorrowRecord(
                null,
                request.getId(),
                request.getStudentId(),
                request.getBookId(),
                librarianId,
                borrowedAt,
                dueAt,
                null,
                BorrowRecordStatus.BORROWED,
                0
        );
    }
}
