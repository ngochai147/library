package iuh.fit.edu.library.location.presentation.dto.response;

/**
 * Response payload returned after a location is assigned to a book.
 *
 * @param bookId   identifier of the book
 * @param location the location now assigned to the book
 */
public record BookLocationAssignmentResponse(
        Long bookId,
        BookLocationResponse location) {
}
