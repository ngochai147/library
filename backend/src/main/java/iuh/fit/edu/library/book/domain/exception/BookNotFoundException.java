package iuh.fit.edu.library.book.domain.exception;

import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;

/**
 * Thrown when a book cannot be located by its identifier.
 */
public class BookNotFoundException extends ResourceNotFoundException {

    public BookNotFoundException(Long id) {
        super("Book", "id", id);
    }
}
