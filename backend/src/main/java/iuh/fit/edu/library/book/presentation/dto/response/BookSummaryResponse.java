package iuh.fit.edu.library.book.presentation.dto.response;

import iuh.fit.edu.library.book.domain.model.BookStatus;

/**
 * Compact book view used in list and search results.
 */
public record BookSummaryResponse(
        Long id,
        String title,
        String isbn,
        String coverImageUrl,
        String authorName,
        String categoryName,
        int availableQuantity,
        BookStatus status
) {
}
