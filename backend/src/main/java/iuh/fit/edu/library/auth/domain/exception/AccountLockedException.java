package iuh.fit.edu.library.auth.domain.exception;

import iuh.fit.edu.library.shared.exception.BusinessRuleException;

/**
 * Thrown when a locked account attempts to authenticate.
 */
public class AccountLockedException extends BusinessRuleException {

    public AccountLockedException() {
        super("Account is locked");
    }
}
