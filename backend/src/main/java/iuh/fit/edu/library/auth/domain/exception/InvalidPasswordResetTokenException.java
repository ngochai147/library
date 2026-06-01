package iuh.fit.edu.library.auth.domain.exception;

import iuh.fit.edu.library.shared.exception.BusinessRuleException;

/**
 * Thrown when a password-reset token is missing, malformed, expired or has
 * been tampered with.
 */
public class InvalidPasswordResetTokenException extends BusinessRuleException {

    public InvalidPasswordResetTokenException() {
        super("Password reset token is invalid or has expired");
    }
}
