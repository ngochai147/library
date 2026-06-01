package iuh.fit.edu.library.location.domain.event;

import java.time.Instant;

/**
 * Domain event published when a physical location is assigned to a book.
 * The realtime listener broadcasts over both {@code /topic/book-locations}
 * and {@code /topic/books} (the book's location changed).
 *
 * <p>Pure domain event: no Spring/JPA dependency.</p>
 */
public class BookLocationAssignedEvent {

    private final Long bookId;
    private final Long locationId;
    private final Instant occurredAt;

    public BookLocationAssignedEvent(Long bookId, Long locationId, Instant occurredAt) {
        this.bookId = bookId;
        this.locationId = locationId;
        this.occurredAt = occurredAt;
    }

    public Long getBookId() {
        return bookId;
    }

    public Long getLocationId() {
        return locationId;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }
}
