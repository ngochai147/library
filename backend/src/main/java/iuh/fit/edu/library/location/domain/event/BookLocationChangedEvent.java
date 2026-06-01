package iuh.fit.edu.library.location.domain.event;

import iuh.fit.edu.library.shared.realtime.RealtimeAction;

import java.time.Instant;

/**
 * Domain event published whenever a {@link iuh.fit.edu.library.location.domain.model.BookLocation}
 * is created, updated or deleted. The realtime listener reacts by broadcasting
 * over the {@code /topic/book-locations} STOMP destination.
 *
 * <p>Pure domain event: no Spring/JPA dependency.</p>
 */
public class BookLocationChangedEvent {

    private final Long locationId;
    private final RealtimeAction action;
    private final Instant occurredAt;

    public BookLocationChangedEvent(Long locationId, RealtimeAction action, Instant occurredAt) {
        this.locationId = locationId;
        this.action = action;
        this.occurredAt = occurredAt;
    }

    public Long getLocationId() {
        return locationId;
    }

    public RealtimeAction getAction() {
        return action;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }
}
