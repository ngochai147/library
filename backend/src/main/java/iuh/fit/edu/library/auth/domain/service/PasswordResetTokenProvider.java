package iuh.fit.edu.library.auth.domain.service;

/**
 * Domain port for issuing and validating short-lived password-reset tokens.
 *
 * <p>The token is self-contained (no database column is required), keeping the
 * reset flow stateless. The infrastructure layer decides the concrete token
 * representation.</p>
 */
public interface PasswordResetTokenProvider {

    /**
     * Issues a signed, time-limited reset token bound to the given username.
     *
     * @param username the account the token grants a reset for
     * @return the encoded reset token
     */
    String generateResetToken(String username);

    /**
     * Validates a reset token and extracts the username it was issued for.
     *
     * @param token the reset token to validate
     * @return the username encoded in the token
     * @throws iuh.fit.edu.library.auth.domain.exception.InvalidPasswordResetTokenException
     *         when the token is missing, malformed, expired or tampered with
     */
    String extractUsername(String token);
}
