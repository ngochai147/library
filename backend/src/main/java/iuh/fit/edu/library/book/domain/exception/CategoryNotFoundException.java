package iuh.fit.edu.library.book.domain.exception;

import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;

/**
 * Thrown when a category cannot be located by its identifier.
 */
public class CategoryNotFoundException extends ResourceNotFoundException {

    public CategoryNotFoundException(Long id) {
        super("Category", "id", id);
    }
}
