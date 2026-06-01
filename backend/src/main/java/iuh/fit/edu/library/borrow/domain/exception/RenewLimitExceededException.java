package iuh.fit.edu.library.borrow.domain.exception;

import iuh.fit.edu.library.shared.exception.BusinessRuleException;

/**
 * Thrown when a borrow record cannot be renewed because the maximum number of
 * renewals allowed by the active policy has been reached.
 */
public class RenewLimitExceededException extends BusinessRuleException {

    public RenewLimitExceededException(int maxRenew) {
        super("Renew limit reached: a record can be renewed at most %d time(s)".formatted(maxRenew));
    }
}
