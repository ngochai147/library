package iuh.fit.edu.library.student.domain.event;

import iuh.fit.edu.library.shared.realtime.RealtimeAction;

/**
 * Domain event published whenever a {@code Student} aggregate changes in a way
 * that web clients must observe in realtime (created / updated / locked /
 * unlocked). The {@code StudentRealtimeListener} translates this into a STOMP
 * broadcast on {@code /topic/students} (and {@code /topic/dashboard} on create).
 *
 * @param studentId the affected student id
 * @param action    the realtime action; lock/unlock use {@link RealtimeAction#STATUS_CHANGED}
 * @param created   {@code true} when the student was newly created (drives the dashboard broadcast)
 */
public record StudentRealtimeEvent(Long studentId, RealtimeAction action, boolean created) {

    public static StudentRealtimeEvent created(Long studentId) {
        return new StudentRealtimeEvent(studentId, RealtimeAction.CREATED, true);
    }

    public static StudentRealtimeEvent updated(Long studentId) {
        return new StudentRealtimeEvent(studentId, RealtimeAction.UPDATED, false);
    }

    public static StudentRealtimeEvent statusChanged(Long studentId) {
        return new StudentRealtimeEvent(studentId, RealtimeAction.STATUS_CHANGED, false);
    }
}
