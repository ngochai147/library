package iuh.fit.edu.library.borrow.infrastructure.schedule;

import iuh.fit.edu.library.borrow.application.service.BorrowService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Periodically flags borrow records past their due date as OVERDUE so the
 * overdue domain events (and the realtime reminders they drive) are published.
 *
 * <p>Delegates to {@link BorrowService#markOverdueRecords()}, which runs inside
 * its own transaction; the AFTER_COMMIT event listeners fire once it commits.</p>
 */
@Component
public class OverdueScheduler {

    private static final Logger log = LoggerFactory.getLogger(OverdueScheduler.class);

    private final BorrowService borrowService;

    public OverdueScheduler(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    /**
     * Runs every day at 01:00 (server time) to sweep overdue borrow records.
     */
    @Scheduled(cron = "0 0 1 * * *")
    public void markOverdueRecords() {
        int marked = borrowService.markOverdueRecords();
        if (marked > 0) {
            log.info("Overdue sweep marked {} borrow record(s) as OVERDUE", marked);
        }
    }
}
