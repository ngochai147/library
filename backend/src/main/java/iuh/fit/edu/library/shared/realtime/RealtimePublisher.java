package iuh.fit.edu.library.shared.realtime;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

/**
 * Single entry point for emitting realtime messages. Wraps
 * {@link SimpMessagingTemplate} so that modules never inject the template
 * directly (see realtime rule R-W2).
 */
@Component
public class RealtimePublisher {

    /** Destination suffix appended under {@code /user/{username}} for per-user notifications. */
    private static final String USER_NOTIFICATIONS_QUEUE = "/queue/notifications";

    private final SimpMessagingTemplate messagingTemplate;

    public RealtimePublisher(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    /**
     * Broadcasts a message to every subscriber of the given {@code /topic/...}
     * destination.
     *
     * @param topic   STOMP destination, e.g. {@code "/topic/books"}
     * @param message the realtime envelope
     */
    public void broadcast(String topic, RealtimeMessage<?> message) {
        messagingTemplate.convertAndSend(topic, message);
    }

    /**
     * Sends a private message to a single authenticated user. The framework
     * resolves the final destination to {@code /user/{username}/queue/notifications}.
     *
     * @param username the recipient's principal name (the JWT subject)
     * @param message  the realtime envelope
     */
    public void sendToUser(String username, RealtimeMessage<?> message) {
        messagingTemplate.convertAndSendToUser(username, USER_NOTIFICATIONS_QUEUE, message);
    }
}
