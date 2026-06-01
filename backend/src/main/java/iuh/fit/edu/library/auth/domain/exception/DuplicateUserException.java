package iuh.fit.edu.library.auth.domain.exception;

import iuh.fit.edu.library.shared.exception.BusinessRuleException;

/**
 * Thrown during registration when the username, email or student code is
 * already taken.
 */
public class DuplicateUserException extends BusinessRuleException {

    public DuplicateUserException(String message) {
        super(message);
    }
}
