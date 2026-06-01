package iuh.fit.edu.library.book.application.service;

import iuh.fit.edu.library.book.application.event.BookChangedEvent;
import iuh.fit.edu.library.book.application.mapper.BookMapper;
import iuh.fit.edu.library.book.domain.exception.AuthorNotFoundException;
import iuh.fit.edu.library.book.domain.exception.BookNotFoundException;
import iuh.fit.edu.library.book.domain.exception.CategoryNotFoundException;
import iuh.fit.edu.library.book.domain.exception.DuplicateIsbnException;
import iuh.fit.edu.library.book.domain.exception.PublisherNotFoundException;
import iuh.fit.edu.library.book.domain.model.Author;
import iuh.fit.edu.library.book.domain.model.Book;
import iuh.fit.edu.library.book.domain.model.Category;
import iuh.fit.edu.library.book.domain.model.Publisher;
import iuh.fit.edu.library.book.domain.model.SearchType;
import iuh.fit.edu.library.book.domain.repository.AuthorRepository;
import iuh.fit.edu.library.book.domain.repository.BookRepository;
import iuh.fit.edu.library.book.domain.repository.CategoryRepository;
import iuh.fit.edu.library.book.domain.repository.PublisherRepository;
import iuh.fit.edu.library.book.presentation.dto.request.CreateBookRequest;
import iuh.fit.edu.library.book.presentation.dto.request.UpdateBookRequest;
import iuh.fit.edu.library.shared.exception.BusinessRuleException;
import iuh.fit.edu.library.shared.realtime.RealtimeAction;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

/**
 * Default {@link BookService} implementation. Resolves catalogue references,
 * enforces ISBN uniqueness and quantity rules, then delegates persistence to
 * the domain {@link BookRepository}.
 */
@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final PublisherRepository publisherRepository;
    private final CategoryRepository categoryRepository;
    private final BookMapper bookMapper;
    private final ApplicationEventPublisher eventPublisher;

    public BookServiceImpl(BookRepository bookRepository,
                           AuthorRepository authorRepository,
                           PublisherRepository publisherRepository,
                           CategoryRepository categoryRepository,
                           BookMapper bookMapper,
                           ApplicationEventPublisher eventPublisher) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.publisherRepository = publisherRepository;
        this.categoryRepository = categoryRepository;
        this.bookMapper = bookMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Book create(CreateBookRequest request) {
        validateQuantities(request.totalQuantity(), request.availableQuantity());
        if (StringUtils.hasText(request.isbn()) && bookRepository.existsByIsbn(request.isbn())) {
            throw new DuplicateIsbnException(request.isbn());
        }
        Author author = resolveAuthor(request.authorId());
        Publisher publisher = resolvePublisher(request.publisherId());
        Category category = resolveCategory(request.categoryId());

        Book book = bookMapper.toDomain(request, author, publisher, category);
        Book saved = bookRepository.save(book);
        eventPublisher.publishEvent(new BookChangedEvent(saved.getId(), RealtimeAction.CREATED));
        return saved;
    }

    @Override
    public Book update(Long id, UpdateBookRequest request) {
        validateQuantities(request.totalQuantity(), request.availableQuantity());
        Book book = getById(id);
        if (StringUtils.hasText(request.isbn())
                && bookRepository.existsByIsbnAndIdNot(request.isbn(), id)) {
            throw new DuplicateIsbnException(request.isbn());
        }
        Author author = resolveAuthor(request.authorId());
        Publisher publisher = resolvePublisher(request.publisherId());
        Category category = resolveCategory(request.categoryId());

        bookMapper.applyUpdate(book, request, author, publisher, category);
        Book saved = bookRepository.save(book);
        eventPublisher.publishEvent(new BookChangedEvent(saved.getId(), RealtimeAction.UPDATED));
        return saved;
    }

    @Override
    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        bookRepository.deleteById(id);
        eventPublisher.publishEvent(new BookChangedEvent(id, RealtimeAction.DELETED));
    }

    @Override
    @Transactional(readOnly = true)
    public Book getById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Book> search(SearchType searchType, String keyword, Pageable pageable) {
        return bookRepository.search(searchType, keyword, pageable);
    }

    private void validateQuantities(int totalQuantity, int availableQuantity) {
        if (availableQuantity > totalQuantity) {
            throw new BusinessRuleException(
                    "Available quantity cannot exceed total quantity");
        }
    }

    private Author resolveAuthor(Long authorId) {
        if (authorId == null) {
            return null;
        }
        return authorRepository.findById(authorId)
                .orElseThrow(() -> new AuthorNotFoundException(authorId));
    }

    private Publisher resolvePublisher(Long publisherId) {
        if (publisherId == null) {
            return null;
        }
        return publisherRepository.findById(publisherId)
                .orElseThrow(() -> new PublisherNotFoundException(publisherId));
    }

    private Category resolveCategory(Long categoryId) {
        if (categoryId == null) {
            return null;
        }
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException(categoryId));
    }
}
