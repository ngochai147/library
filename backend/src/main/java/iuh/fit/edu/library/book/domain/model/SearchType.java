package iuh.fit.edu.library.book.domain.model;

/**
 * Supported search dimensions for the book catalogue.
 * Used to select the matching search {@code Strategy}.
 */
public enum SearchType {
    TITLE,
    AUTHOR,
    CATEGORY,
    PUBLISHER
}
