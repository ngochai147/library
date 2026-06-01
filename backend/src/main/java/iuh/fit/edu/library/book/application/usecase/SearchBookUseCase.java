package iuh.fit.edu.library.book.application.usecase;

import iuh.fit.edu.library.book.application.mapper.BookMapper;
import iuh.fit.edu.library.book.application.service.BookService;
import iuh.fit.edu.library.book.domain.model.Book;
import iuh.fit.edu.library.book.domain.model.SearchType;
import iuh.fit.edu.library.book.presentation.dto.response.BookSummaryResponse;
import iuh.fit.edu.library.shared.response.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

/**
 * Use case: search the catalogue by a keyword and search dimension,
 * returning a paged collection of compact book views.
 */
@Component
public class SearchBookUseCase {

    private final BookService bookService;
    private final BookMapper bookMapper;

    public SearchBookUseCase(BookService bookService, BookMapper bookMapper) {
        this.bookService = bookService;
        this.bookMapper = bookMapper;
    }

    public PageResponse<BookSummaryResponse> execute(SearchType searchType,
                                                     String keyword,
                                                     Pageable pageable) {
        Page<Book> books = bookService.search(searchType, keyword, pageable);
        return PageResponse.of(books.map(bookMapper::toSummaryResponse));
    }
}
