package iuh.fit.edu.library.book.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

/**
 * Domain model representing a book title in the catalogue.
 * Framework-agnostic (no Spring/JPA dependency) and holds the core
 * business rules around availability.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    private Long id;
    private String title;
    private String isbn;
    private String coverImageUrl;
    private Author author;
    private Publisher publisher;
    private Category category;
    private String description;
    private int totalQuantity;
    private int availableQuantity;
    private BookStatus status;
    private Long locationId;
    private Instant createdAt;

    /**
     * @return {@code true} when at least one copy can currently be borrowed.
     */
    public boolean isBorrowable() {
        return status == BookStatus.AVAILABLE && availableQuantity > 0;
    }
}
