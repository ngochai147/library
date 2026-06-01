package iuh.fit.edu.library.shared.realtime;

/**
 * Standard realtime envelope sent over STOMP to web and mobile clients.
 *
 * <p>Payload should be kept minimal (typically {@code id + action}); clients
 * react by invalidating their query cache and refetching the detail.</p>
 *
 * @param type      message type discriminator (free-form, e.g. {@code "book"})
 * @param entity    the affected domain entity name (e.g. {@code "Book"})
 * @param action    one of {@link RealtimeAction}
 * @param payload   minimal payload (id + relevant fields)
 * @param timestamp epoch millis when the message was created
 * @param <T>       payload type
 */
public record RealtimeMessage<T>(
        String type,
        String entity,
        RealtimeAction action,
        T payload,
        long timestamp) {

    /**
     * Builds a message using the given entity name as the {@code type} and
     * stamping the current time.
     */
    public static <T> RealtimeMessage<T> of(String entity, RealtimeAction action, T payload) {
        return new RealtimeMessage<>(entity, entity, action, payload, System.currentTimeMillis());
    }

    /**
     * Builds a message with an explicit {@code type} distinct from the entity.
     */
    public static <T> RealtimeMessage<T> of(String type,
                                            String entity,
                                            RealtimeAction action,
                                            T payload) {
        return new RealtimeMessage<>(type, entity, action, payload, System.currentTimeMillis());
    }
}
