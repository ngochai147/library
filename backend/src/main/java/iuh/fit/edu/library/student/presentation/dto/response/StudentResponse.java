package iuh.fit.edu.library.student.presentation.dto.response;

import java.time.LocalDateTime;

/**
 * Representation of a student account returned to clients.
 */
public record StudentResponse(
        Long id,
        String fullName,
        String email,
        String username,
        String studentCode,
        String status,
        LocalDateTime createdAt
) {
}
