package iuh.fit.edu.library.book.domain.exception;

import iuh.fit.edu.library.shared.exception.BusinessRuleException;

/**
 * Thrown when attempting to persist a book with an ISBN that already exists.
 */
public class DuplicateIsbnException extends BusinessRuleException {

    public DuplicateIsbnException(String isbn) {
        super("A book with ISBN '%s' already exists".formatted(isbn));
    }
}
