package iuh.fit.edu.library.book.presentation.dto.request;

import iuh.fit.edu.library.book.domain.model.BookStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Payload for updating an existing book.
 */
public record UpdateBookRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 255, message = "Title must not exceed 255 characters")
        String title,

        @Size(max = 20, message = "ISBN must not exceed 20 characters")
        String isbn,

        @Size(max = 500, message = "Cover image URL must not exceed 500 characters")
        String coverImageUrl,

        Long authorId,

        Long publisherId,

        Long categoryId,

        String description,

        @NotNull(message = "Total quantity is required")
        @Min(value = 0, message = "Total quantity must be zero or greater")
        Integer totalQuantity,

        @NotNull(message = "Available quantity is required")
        @Min(value = 0, message = "Available quantity must be zero or greater")
        Integer availableQuantity,

        @NotNull(message = "Status is required")
        BookStatus status,

        Long locationId
) {
}
