package iuh.fit.edu.library.book.application.mapper;

import iuh.fit.edu.library.book.domain.model.Author;
import iuh.fit.edu.library.book.domain.model.Book;
import iuh.fit.edu.library.book.domain.model.BookStatus;
import iuh.fit.edu.library.book.domain.model.Category;
import iuh.fit.edu.library.book.domain.model.Publisher;
import iuh.fit.edu.library.book.presentation.dto.request.CreateBookRequest;
import iuh.fit.edu.library.book.presentation.dto.request.UpdateBookRequest;
import iuh.fit.edu.library.book.presentation.dto.response.BookDetailResponse;
import iuh.fit.edu.library.book.presentation.dto.response.BookSummaryResponse;
import iuh.fit.edu.library.upload.application.ImageUrlResolver;
import org.springframework.stereotype.Component;

/**
 * Maps between {@link Book} domain models and book DTOs.
 * Author/publisher/category references are resolved to domain models by the
 * service before mapping; this mapper only assembles the references it is given.
 */
@Component
public class BookMapper {

    private final AuthorMapper authorMapper;
    private final PublisherMapper publisherMapper;
    private final CategoryMapper categoryMapper;
    private final ImageUrlResolver imageUrlResolver;

    public BookMapper(AuthorMapper authorMapper,
                      PublisherMapper publisherMapper,
                      CategoryMapper categoryMapper,
                      ImageUrlResolver imageUrlResolver) {
        this.authorMapper = authorMapper;
        this.publisherMapper = publisherMapper;
        this.categoryMapper = categoryMapper;
        this.imageUrlResolver = imageUrlResolver;
    }

    /**
     * Build a new {@link Book} from a create request and the resolved references.
     * Initial status is derived from the available quantity.
     */
    public Book toDomain(CreateBookRequest request, Author author,
                         Publisher publisher, Category category) {
        return Book.builder()
                .title(request.title())
                .isbn(request.isbn())
                .coverImageUrl(request.coverImageUrl())
                .author(author)
                .publisher(publisher)
                .category(category)
                .description(request.description())
                .totalQuantity(request.totalQuantity())
                .availableQuantity(request.availableQuantity())
                .status(request.availableQuantity() > 0 ? BookStatus.AVAILABLE : BookStatus.UNAVAILABLE)
                .locationId(request.locationId())
                .build();
    }

    /**
     * Apply an update request onto an existing {@link Book}, using the resolved references.
     */
    public void applyUpdate(Book book, UpdateBookRequest request, Author author,
                            Publisher publisher, Category category) {
        book.setTitle(request.title());
        book.setIsbn(request.isbn());
        book.setCoverImageUrl(request.coverImageUrl());
        book.setAuthor(author);
        book.setPublisher(publisher);
        book.setCategory(category);
        book.setDescription(request.description());
        book.setTotalQuantity(request.totalQuantity());
        book.setAvailableQuantity(request.availableQuantity());
        book.setStatus(request.status());
        book.setLocationId(request.locationId());
    }

    public BookDetailResponse toDetailResponse(Book book) {
        return new BookDetailResponse(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                imageUrlResolver.toViewUrl(book.getCoverImageUrl()),
                book.getCoverImageUrl(),
                authorMapper.toResponse(book.getAuthor()),
                publisherMapper.toResponse(book.getPublisher()),
                categoryMapper.toResponse(book.getCategory()),
                book.getDescription(),
                book.getTotalQuantity(),
                book.getAvailableQuantity(),
                book.getStatus(),
                book.getLocationId(),
                book.getCreatedAt()
        );
    }

    public BookSummaryResponse toSummaryResponse(Book book) {
        return new BookSummaryResponse(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                imageUrlResolver.toViewUrl(book.getCoverImageUrl()),
                book.getAuthor() != null ? book.getAuthor().getName() : null,
                book.getCategory() != null ? book.getCategory().getName() : null,
                book.getAvailableQuantity(),
                book.getStatus()
        );
    }
}
