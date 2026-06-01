package iuh.fit.edu.library.shared.realtime;

/**
 * Canonical action carried by every {@link RealtimeMessage}. Matches the
 * {@code action} enum shared with the web and mobile clients.
 */
public enum RealtimeAction {
    CREATED,
    UPDATED,
    DELETED,
    STATUS_CHANGED
}
