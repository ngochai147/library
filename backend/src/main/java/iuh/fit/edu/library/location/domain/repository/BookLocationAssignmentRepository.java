package iuh.fit.edu.library.location.domain.repository;

/**
 * Domain repository abstraction used to assign a stored location to a book.
 *
 * <p>The book aggregate is owned by the {@code book} module; this module must not
 * depend on its JPA entity. Therefore assignment is expressed as a narrow
 * cross-aggregate operation behind this interface, whose implementation updates
 * the {@code location_id} column of the {@code books} table.</p>
 */
public interface BookLocationAssignmentRepository {

    /**
     * @param bookId identifier of the book to update
     * @return {@code true} if the book exists, {@code false} otherwise
     */
    boolean bookExists(Long bookId);

    /**
     * Assigns the given location to the given book.
     *
     * @param bookId     identifier of the book
     * @param locationId identifier of the location to assign
     */
    void assignLocationToBook(Long bookId, Long locationId);
}
