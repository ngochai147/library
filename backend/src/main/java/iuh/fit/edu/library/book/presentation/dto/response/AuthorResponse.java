package iuh.fit.edu.library.book.presentation.dto.response;

/**
 * Lightweight view of an author.
 */
public record AuthorResponse(
        Long id,
        String name
) {
}
