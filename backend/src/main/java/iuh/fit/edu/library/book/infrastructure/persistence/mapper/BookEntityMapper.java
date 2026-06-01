package iuh.fit.edu.library.book.infrastructure.persistence.mapper;

import iuh.fit.edu.library.book.domain.model.Book;
import iuh.fit.edu.library.book.infrastructure.persistence.entity.BookEntity;
import org.springframework.stereotype.Component;

/**
 * Converts between {@link BookEntity} (persistence) and {@link Book} (domain),
 * including nested author/publisher/category associations.
 */
@Component
public class BookEntityMapper {

    private final AuthorEntityMapper authorEntityMapper;
    private final PublisherEntityMapper publisherEntityMapper;
    private final CategoryEntityMapper categoryEntityMapper;

    public BookEntityMapper(AuthorEntityMapper authorEntityMapper,
                            PublisherEntityMapper publisherEntityMapper,
                            CategoryEntityMapper categoryEntityMapper) {
        this.authorEntityMapper = authorEntityMapper;
        this.publisherEntityMapper = publisherEntityMapper;
        this.categoryEntityMapper = categoryEntityMapper;
    }

    public Book toDomain(BookEntity entity) {
        if (entity == null) {
            return null;
        }
        return Book.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .isbn(entity.getIsbn())
                .coverImageUrl(entity.getCoverImageUrl())
                .author(authorEntityMapper.toDomain(entity.getAuthor()))
                .publisher(publisherEntityMapper.toDomain(entity.getPublisher()))
                .category(categoryEntityMapper.toDomain(entity.getCategory()))
                .description(entity.getDescription())
                .totalQuantity(entity.getTotalQuantity())
                .availableQuantity(entity.getAvailableQuantity())
                .status(entity.getStatus())
                .locationId(entity.getLocationId())
                .createdAt(entity.getCreatedAt())
                .build();
    }

    public BookEntity toEntity(Book book) {
        if (book == null) {
            return null;
        }
        return BookEntity.builder()
                .id(book.getId())
                .title(book.getTitle())
                .isbn(book.getIsbn())
                .coverImageUrl(book.getCoverImageUrl())
                .author(authorEntityMapper.toEntity(book.getAuthor()))
                .publisher(publisherEntityMapper.toEntity(book.getPublisher()))
                .category(categoryEntityMapper.toEntity(book.getCategory()))
                .description(book.getDescription())
                .totalQuantity(book.getTotalQuantity())
                .availableQuantity(book.getAvailableQuantity())
                .status(book.getStatus())
                .locationId(book.getLocationId())
                .createdAt(book.getCreatedAt())
                .build();
    }
}
