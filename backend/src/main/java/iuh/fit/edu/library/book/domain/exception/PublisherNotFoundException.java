package iuh.fit.edu.library.book.domain.exception;

import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;

/**
 * Thrown when a publisher cannot be located by its identifier.
 */
public class PublisherNotFoundException extends ResourceNotFoundException {

    public PublisherNotFoundException(Long id) {
        super("Publisher", "id", id);
    }
}
