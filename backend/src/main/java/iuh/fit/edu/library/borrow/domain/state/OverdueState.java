package iuh.fit.edu.library.borrow.domain.state;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;

import java.time.Duration;
import java.time.Instant;

/**
 * Overdue borrow: it may only be returned. Renewing an overdue record is forbidden.
 */
public class OverdueState implements BorrowRecordState {

    @Override
    public void renew(BorrowRecord record, Duration additionalDuration) {
        throw new IllegalStateException("Cannot renew an overdue borrow record");
    }

    @Override
    public void markReturned(BorrowRecord record, Instant returnedAt) {
        record.markReturned(returnedAt);
    }

    @Override
    public void markOverdue(BorrowRecord record) {
        // already overdue: no-op
    }
}
