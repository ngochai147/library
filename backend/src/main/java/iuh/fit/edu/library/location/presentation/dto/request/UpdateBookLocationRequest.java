package iuh.fit.edu.library.location.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request payload for updating an existing book location.
 */
public record UpdateBookLocationRequest(

        @NotBlank(message = "area is required")
        @Size(max = 50, message = "area must not exceed 50 characters")
        String area,

        @NotBlank(message = "shelf is required")
        @Size(max = 50, message = "shelf must not exceed 50 characters")
        String shelf,

        @NotBlank(message = "level is required")
        @Size(max = 50, message = "level must not exceed 50 characters")
        String level,

        @NotBlank(message = "cell is required")
        @Size(max = 50, message = "cell must not exceed 50 characters")
        String cell) {
}
