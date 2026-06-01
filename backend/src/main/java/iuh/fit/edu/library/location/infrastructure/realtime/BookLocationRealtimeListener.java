package iuh.fit.edu.library.location.infrastructure.realtime;

import iuh.fit.edu.library.location.domain.event.BookLocationAssignedEvent;
import iuh.fit.edu.library.location.domain.event.BookLocationChangedEvent;
import iuh.fit.edu.library.shared.realtime.RealtimeAction;
import iuh.fit.edu.library.shared.realtime.RealtimeMessage;
import iuh.fit.edu.library.shared.realtime.RealtimePublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.Map;

/**
 * Realtime observer for the location module. Reacts to book-location domain
 * events and broadcasts minimal envelopes so web clients can invalidate and
 * refetch. Follows realtime rule R-W2: depends on {@link RealtimePublisher}
 * only, never on {@code SimpMessagingTemplate}.
 */
@Component
public class BookLocationRealtimeListener {

    private static final String BOOK_LOCATIONS_TOPIC = "/topic/book-locations";
    private static final String BOOKS_TOPIC = "/topic/books";
    private static final String LOCATION_ENTITY = "BookLocation";
    private static final String BOOK_ENTITY = "Book";

    private final RealtimePublisher realtimePublisher;

    public BookLocationRealtimeListener(RealtimePublisher realtimePublisher) {
        this.realtimePublisher = realtimePublisher;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onBookLocationChanged(BookLocationChangedEvent event) {
        realtimePublisher.broadcast(
                BOOK_LOCATIONS_TOPIC,
                RealtimeMessage.of(LOCATION_ENTITY, event.getAction(),
                        Map.of("id", event.getLocationId())));
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onBookLocationAssigned(BookLocationAssignedEvent event) {
        // The location's assignment list changed.
        realtimePublisher.broadcast(
                BOOK_LOCATIONS_TOPIC,
                RealtimeMessage.of(LOCATION_ENTITY, RealtimeAction.UPDATED,
                        Map.of("id", event.getLocationId(), "bookId", event.getBookId())));
        // The book's physical location changed.
        realtimePublisher.broadcast(
                BOOKS_TOPIC,
                RealtimeMessage.of(BOOK_ENTITY, RealtimeAction.UPDATED,
                        Map.of("id", event.getBookId(), "locationId", event.getLocationId())));
    }
}
