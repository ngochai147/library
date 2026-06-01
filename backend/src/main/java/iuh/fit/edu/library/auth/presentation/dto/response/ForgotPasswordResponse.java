package iuh.fit.edu.library.auth.presentation.dto.response;

/**
 * Acknowledgement returned after a forgot-password request is accepted.
 *
 * <p>The {@code message} field carries a user-facing acknowledgement the
 * frontend displays directly. The {@code resetToken} field is only populated
 * in non-production setups where no real mail delivery exists, so the flow
 * remains testable. In production the token is delivered out-of-band and this
 * field stays {@code null}.</p>
 */
public record ForgotPasswordResponse(
        String email,
        String resetToken,
        String message
) {
}
