package iuh.fit.edu.library.auth.presentation.dto.response;

import java.time.Instant;

/**
 * Public view of a user account. Never exposes the password.
 */
public record UserResponse(
        Long id,
        String fullName,
        String email,
        String username,
        String role,
        String status,
        String studentCode,
        Instant createdAt
) {
}
