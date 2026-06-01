package iuh.fit.edu.library.borrow.domain.exception;

import iuh.fit.edu.library.shared.exception.BusinessRuleException;

/**
 * Thrown when one or more borrow conditions (specifications) are not satisfied.
 * Maps to HTTP 409 via the shared {@code GlobalExceptionHandler}.
 */
public class BorrowConditionNotMetException extends BusinessRuleException {

    public BorrowConditionNotMetException(String message) {
        super(message);
    }
}
