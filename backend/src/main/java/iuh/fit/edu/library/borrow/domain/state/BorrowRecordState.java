package iuh.fit.edu.library.borrow.domain.state;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;

import java.time.Duration;
import java.time.Instant;

/**
 * State pattern abstraction governing the legal transitions of a borrow record.
 * Each concrete state allows only the operations valid in that state and rejects
 * the rest, keeping the record from reaching an inconsistent status.
 */
public interface BorrowRecordState {

    void renew(BorrowRecord record, Duration additionalDuration);

    void markReturned(BorrowRecord record, Instant returnedAt);

    void markOverdue(BorrowRecord record);
}
