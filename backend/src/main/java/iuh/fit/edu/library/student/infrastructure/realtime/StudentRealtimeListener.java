package iuh.fit.edu.library.student.infrastructure.realtime;

import iuh.fit.edu.library.shared.realtime.RealtimeMessage;
import iuh.fit.edu.library.shared.realtime.RealtimePublisher;
import iuh.fit.edu.library.student.domain.event.StudentRealtimeEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.Map;

/**
 * Translates {@link StudentRealtimeEvent}s into STOMP broadcasts. Listens after
 * the publishing transaction commits so clients only refetch persisted state.
 * Uses {@link RealtimePublisher} (never {@code SimpMessagingTemplate} directly,
 * per realtime rule R-W2).
 */
@Component
public class StudentRealtimeListener {

    private static final String STUDENTS_TOPIC = "/topic/students";
    private static final String DASHBOARD_TOPIC = "/topic/dashboard";
    private static final String ENTITY = "Student";

    private final RealtimePublisher realtimePublisher;

    public StudentRealtimeListener(RealtimePublisher realtimePublisher) {
        this.realtimePublisher = realtimePublisher;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onStudentChanged(StudentRealtimeEvent event) {
        Map<String, Object> payload = Map.of("id", event.studentId());

        realtimePublisher.broadcast(STUDENTS_TOPIC,
                RealtimeMessage.of(ENTITY, event.action(), payload));

        if (event.created()) {
            realtimePublisher.broadcast(DASHBOARD_TOPIC,
                    RealtimeMessage.of(ENTITY, event.action(), payload));
        }
    }
}
