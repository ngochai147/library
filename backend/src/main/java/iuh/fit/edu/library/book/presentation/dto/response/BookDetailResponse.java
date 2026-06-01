package iuh.fit.edu.library.book.presentation.dto.response;

import iuh.fit.edu.library.book.domain.model.BookStatus;

import java.time.Instant;

/**
 * Full book view returned by the detail endpoint.
 */
public record BookDetailResponse(
        Long id,
        String title,
        String isbn,
        String coverImageUrl,
        String coverImageKey,
        AuthorResponse author,
        PublisherResponse publisher,
        CategoryResponse category,
        String description,
        int totalQuantity,
        int availableQuantity,
        BookStatus status,
        Long locationId,
        Instant createdAt
) {
}
