package iuh.fit.edu.library.location.application.service;

import iuh.fit.edu.library.location.domain.model.BookLocation;

import java.util.List;

/**
 * Application service exposing book-location operations to use cases.
 */
public interface BookLocationService {

    BookLocation create(BookLocation bookLocation);

    BookLocation update(Long id, BookLocation changes);

    BookLocation getById(Long id);

    List<BookLocation> getAll();

    void delete(Long id);

    /**
     * Assigns an existing location to a book.
     *
     * @param bookId     identifier of the book
     * @param locationId identifier of the location to assign
     * @return the location that was assigned
     */
    BookLocation assignToBook(Long bookId, Long locationId);
}
