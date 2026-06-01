package iuh.fit.edu.library.borrow.domain.state;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus;

/**
 * Resolves the {@link BorrowRecordState} that corresponds to a record's current status.
 */
public final class BorrowRecordStateFactory {

    private BorrowRecordStateFactory() {
    }

    public static BorrowRecordState forStatus(BorrowRecordStatus status) {
        return switch (status) {
            case BORROWED -> new BorrowedState();
            case OVERDUE -> new OverdueState();
            case RETURNED -> new ReturnedState();
        };
    }
}
