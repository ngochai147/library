package iuh.fit.edu.library.borrow.domain.state;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;

import java.time.Duration;
import java.time.Instant;

/**
 * Terminal state: a returned borrow record rejects every further transition.
 */
public class ReturnedState implements BorrowRecordState {

    @Override
    public void renew(BorrowRecord record, Duration additionalDuration) {
        throw new IllegalStateException("Cannot renew a returned borrow record");
    }

    @Override
    public void markReturned(BorrowRecord record, Instant returnedAt) {
        throw new IllegalStateException("Borrow record is already returned");
    }

    @Override
    public void markOverdue(BorrowRecord record) {
        throw new IllegalStateException("Cannot mark a returned borrow record as overdue");
    }
}
