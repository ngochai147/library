package iuh.fit.edu.library.book.application.service;

import iuh.fit.edu.library.book.domain.model.Book;
import iuh.fit.edu.library.book.domain.model.SearchType;
import iuh.fit.edu.library.book.presentation.dto.request.CreateBookRequest;
import iuh.fit.edu.library.book.presentation.dto.request.UpdateBookRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Domain service coordinating book persistence and business rules.
 */
public interface BookService {

    Book create(CreateBookRequest request);

    Book update(Long id, UpdateBookRequest request);

    void delete(Long id);

    Book getById(Long id);

    Page<Book> search(SearchType searchType, String keyword, Pageable pageable);
}
