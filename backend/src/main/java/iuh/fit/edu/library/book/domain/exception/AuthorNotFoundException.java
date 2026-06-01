package iuh.fit.edu.library.book.domain.exception;

import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;

/**
 * Thrown when an author cannot be located by its identifier.
 */
public class AuthorNotFoundException extends ResourceNotFoundException {

    public AuthorNotFoundException(Long id) {
        super("Author", "id", id);
    }
}
