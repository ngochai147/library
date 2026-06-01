package iuh.fit.edu.library.book.domain.repository;

import iuh.fit.edu.library.book.domain.model.Book;
import iuh.fit.edu.library.book.domain.model.SearchType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Domain port for book persistence. Implemented in the infrastructure layer.
 */
public interface BookRepository {

    Book save(Book book);

    Optional<Book> findById(Long id);

    boolean existsById(Long id);

    boolean existsByIsbn(String isbn);

    boolean existsByIsbnAndIdNot(String isbn, Long id);

    void deleteById(Long id);

    Page<Book> findAll(Pageable pageable);

    /**
     * Search books matching {@code keyword} using the given {@code searchType}.
     * When the keyword is blank the full catalogue is returned.
     */
    Page<Book> search(SearchType searchType, String keyword, Pageable pageable);
}
