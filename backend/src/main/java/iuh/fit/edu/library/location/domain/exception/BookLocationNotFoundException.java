package iuh.fit.edu.library.location.domain.exception;

import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;

/**
 * Thrown when a {@code book_location} cannot be found by its identifier.
 */
public class BookLocationNotFoundException extends ResourceNotFoundException {

    public BookLocationNotFoundException(Long id) {
        super("BookLocation", "id", id);
    }
}
