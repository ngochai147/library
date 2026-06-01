package iuh.fit.edu.library.location.presentation.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Request payload for assigning an existing location to a book
 * ({@code POST /api/books/{id}/location}).
 */
public record AssignBookLocationRequest(

        @NotNull(message = "locationId is required")
        @Positive(message = "locationId must be positive")
        Long locationId) {
}
