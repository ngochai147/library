package iuh.fit.edu.library.borrow.domain.exception;

import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;

/**
 * Thrown when a borrow record cannot be found.
 */
public class BorrowRecordNotFoundException extends ResourceNotFoundException {

    public BorrowRecordNotFoundException(Long id) {
        super("BorrowRecord", "id", id);
    }
}
