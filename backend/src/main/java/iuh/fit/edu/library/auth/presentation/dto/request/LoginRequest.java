package iuh.fit.edu.library.auth.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * Credentials submitted to authenticate and obtain a JWT.
 */
public record LoginRequest(

        @NotBlank(message = "Username is required")
        String username,

        @NotBlank(message = "Password is required")
        String password
) {
}
