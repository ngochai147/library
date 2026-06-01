package iuh.fit.edu.library.borrow.infrastructure.external;

import iuh.fit.edu.library.borrow.domain.event.BookOverdueEvent;
import iuh.fit.edu.library.borrow.domain.event.BorrowBookSuccessEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Observer (Spring event listener) reacting to borrow domain events.
 * Keeps side effects such as notifications decoupled from the core use cases.
 */
@Component
public class BorrowEventNotificationObserver {

    private static final Logger log = LoggerFactory.getLogger(BorrowEventNotificationObserver.class);

    @EventListener
    public void onBorrowBookSuccess(BorrowBookSuccessEvent event) {
        log.info("Borrow success: record={}, student={}, book={}, dueAt={}",
                event.getBorrowRecordId(), event.getStudentId(), event.getBookId(), event.getDueAt());
        // Future observers: send confirmation notification, update statistics, write activity log.
    }

    @EventListener
    public void onBookOverdue(BookOverdueEvent event) {
        log.warn("Book overdue: record={}, student={}, book={}, dueAt={}",
                event.getBorrowRecordId(), event.getStudentId(), event.getBookId(), event.getDueAt());
        // Future observers: send overdue reminder, raise librarian warning.
    }
}
