package iuh.fit.edu.library.borrow.domain.exception;

import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;

/**
 * Thrown when a borrow request cannot be found.
 */
public class BorrowRequestNotFoundException extends ResourceNotFoundException {

    public BorrowRequestNotFoundException(Long id) {
        super("BorrowRequest", "id", id);
    }
}
