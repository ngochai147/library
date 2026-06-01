package iuh.fit.edu.library.auth.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Payload submitted by the authenticated user to update their own profile.
 *
 * <p>The {@code users} table only exposes an editable {@code full_name}
 * column, so this request intentionally carries just the full name.</p>
 */
public record UpdateUserProfileRequest(

        @NotBlank(message = "Full name is required")
        @Size(max = 150, message = "Full name must not exceed 150 characters")
        String fullName
) {
}
