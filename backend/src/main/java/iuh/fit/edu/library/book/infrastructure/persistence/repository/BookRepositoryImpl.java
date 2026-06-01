package iuh.fit.edu.library.book.infrastructure.persistence.repository;

import iuh.fit.edu.library.book.domain.model.Book;
import iuh.fit.edu.library.book.domain.model.SearchType;
import iuh.fit.edu.library.book.domain.repository.BookRepository;
import iuh.fit.edu.library.book.infrastructure.persistence.entity.BookEntity;
import iuh.fit.edu.library.book.infrastructure.persistence.mapper.BookEntityMapper;
import iuh.fit.edu.library.book.infrastructure.search.BookSearchStrategy;
import iuh.fit.edu.library.book.infrastructure.search.BookSearchStrategyFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.Optional;

/**
 * Adapter implementing the domain {@link BookRepository} on top of Spring Data JPA.
 * Search is delegated to the strategy resolved by {@link BookSearchStrategyFactory}.
 */
@Repository
public class BookRepositoryImpl implements BookRepository {

    private final BookJpaRepository bookJpaRepository;
    private final BookEntityMapper bookEntityMapper;
    private final BookSearchStrategyFactory searchStrategyFactory;

    public BookRepositoryImpl(BookJpaRepository bookJpaRepository,
                              BookEntityMapper bookEntityMapper,
                              BookSearchStrategyFactory searchStrategyFactory) {
        this.bookJpaRepository = bookJpaRepository;
        this.bookEntityMapper = bookEntityMapper;
        this.searchStrategyFactory = searchStrategyFactory;
    }

    @Override
    public Book save(Book book) {
        BookEntity entity = bookEntityMapper.toEntity(book);
        return bookEntityMapper.toDomain(bookJpaRepository.save(entity));
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookJpaRepository.findById(id).map(bookEntityMapper::toDomain);
    }

    @Override
    public boolean existsById(Long id) {
        return bookJpaRepository.existsById(id);
    }

    @Override
    public boolean existsByIsbn(String isbn) {
        return bookJpaRepository.existsByIsbn(isbn);
    }

    @Override
    public boolean existsByIsbnAndIdNot(String isbn, Long id) {
        return bookJpaRepository.existsByIsbnAndIdNot(isbn, id);
    }

    @Override
    public void deleteById(Long id) {
        bookJpaRepository.deleteById(id);
    }

    @Override
    public Page<Book> findAll(Pageable pageable) {
        return bookJpaRepository.findAll(pageable).map(bookEntityMapper::toDomain);
    }

    @Override
    public Page<Book> search(SearchType searchType, String keyword, Pageable pageable) {
        if (!StringUtils.hasText(keyword)) {
            return findAll(pageable);
        }
        BookSearchStrategy strategy = searchStrategyFactory.resolve(searchType);
        Specification<BookEntity> specification = strategy.buildSpecification(keyword.trim());
        return bookJpaRepository.findAll(specification, pageable).map(bookEntityMapper::toDomain);
    }
}
