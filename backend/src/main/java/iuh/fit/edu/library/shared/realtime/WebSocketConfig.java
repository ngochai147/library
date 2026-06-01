package iuh.fit.edu.library.shared.realtime;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/**
 * Enables STOMP-over-WebSocket realtime messaging for the whole application.
 *
 * <ul>
 *   <li>In-memory simple broker on {@code /topic} (broadcast) and
 *       {@code /queue} (per-user).</li>
 *   <li>Client-bound messages are prefixed with {@code /app}.</li>
 *   <li>Per-user destinations resolve under {@code /user}.</li>
 *   <li>Endpoint {@code /ws} is registered twice: a native WebSocket endpoint
 *       for mobile clients and a SockJS-enabled endpoint for the web.</li>
 *   <li>{@link StompAuthChannelInterceptor} authenticates the JWT on CONNECT.</li>
 * </ul>
 */
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    private static final String ENDPOINT = "/ws";

    private final StompAuthChannelInterceptor stompAuthChannelInterceptor;

    public WebSocketConfig(StompAuthChannelInterceptor stompAuthChannelInterceptor) {
        this.stompAuthChannelInterceptor = stompAuthChannelInterceptor;
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic", "/queue");
        registry.setApplicationDestinationPrefixes("/app");
        registry.setUserDestinationPrefix("/user");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Native WebSocket endpoint (mobile / @stomp/stompjs without SockJS).
        registry.addEndpoint(ENDPOINT)
                .setAllowedOriginPatterns("*");
        // SockJS fallback endpoint (web).
        registry.addEndpoint(ENDPOINT)
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }

    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(stompAuthChannelInterceptor);
    }
}
