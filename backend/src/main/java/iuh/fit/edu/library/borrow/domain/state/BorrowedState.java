package iuh.fit.edu.library.borrow.domain.state;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;

import java.time.Duration;
import java.time.Instant;

/**
 * Active borrow: renew, return and overdue transitions are all allowed.
 */
public class BorrowedState implements BorrowRecordState {

    @Override
    public void renew(BorrowRecord record, Duration additionalDuration) {
        record.renew(additionalDuration);
    }

    @Override
    public void markReturned(BorrowRecord record, Instant returnedAt) {
        record.markReturned(returnedAt);
    }

    @Override
    public void markOverdue(BorrowRecord record) {
        record.markOverdue();
    }
}
