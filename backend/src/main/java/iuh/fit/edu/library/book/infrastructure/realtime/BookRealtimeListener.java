package iuh.fit.edu.library.book.infrastructure.realtime;

import iuh.fit.edu.library.book.application.event.BookChangedEvent;
import iuh.fit.edu.library.shared.realtime.RealtimeAction;
import iuh.fit.edu.library.shared.realtime.RealtimeMessage;
import iuh.fit.edu.library.shared.realtime.RealtimePublisher;
import java.util.Map;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * Listens for internal {@link BookChangedEvent}s and fans them out over the
 * realtime channels. Broadcasts a minimal {@code Book} envelope on
 * {@code /topic/books} (clients react by invalidating their query cache) and a
 * {@code Dashboard} envelope on {@code /topic/dashboard} so aggregate views can
 * refresh too.
 *
 * <p>Uses {@link RealtimePublisher} only (never {@code SimpMessagingTemplate}
 * directly, per realtime rule R-W2).</p>
 */
@Component
public class BookRealtimeListener {

    private static final String BOOKS_TOPIC = "/topic/books";
    private static final String DASHBOARD_TOPIC = "/topic/dashboard";

    private final RealtimePublisher realtimePublisher;

    public BookRealtimeListener(RealtimePublisher realtimePublisher) {
        this.realtimePublisher = realtimePublisher;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onBookChanged(BookChangedEvent event) {
        realtimePublisher.broadcast(
                BOOKS_TOPIC,
                RealtimeMessage.of("Book", event.action(), Map.of("id", event.bookId())));

        realtimePublisher.broadcast(
                DASHBOARD_TOPIC,
                RealtimeMessage.of("Dashboard", RealtimeAction.UPDATED,
                        Map.of("entity", "Book", "id", event.bookId())));
    }
}
