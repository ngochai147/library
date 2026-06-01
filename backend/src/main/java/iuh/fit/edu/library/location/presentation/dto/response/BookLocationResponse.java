package iuh.fit.edu.library.location.presentation.dto.response;

/**
 * Response payload describing a book location.
 *
 * @param id    location identifier
 * @param area  storage area
 * @param shelf shelf identifier
 * @param level shelf level
 * @param cell  cell identifier
 * @param path  human readable location path (e.g. {@code "A / 2 / 3 / 5"})
 */
public record BookLocationResponse(
        Long id,
        String area,
        String shelf,
        String level,
        String cell,
        String path) {
}
