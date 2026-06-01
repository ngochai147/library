package iuh.fit.edu.library.auth.domain.exception;

import iuh.fit.edu.library.shared.exception.BusinessRuleException;

/**
 * Thrown when login fails because the username or password is incorrect.
 */
public class InvalidCredentialsException extends BusinessRuleException {

    public InvalidCredentialsException() {
        super("Invalid username or password");
    }
}
