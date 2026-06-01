package iuh.fit.edu.library.shared.exception;

/**
 * Thrown when a business rule is violated (e.g. borrow limit exceeded,
 * book unavailable). Maps to HTTP 409.
 */
public class BusinessRuleException extends RuntimeException {

    public BusinessRuleException(String message) {
        super(message);
    }
}
