package iuh.fit.edu.library.book.application.usecase;

import iuh.fit.edu.library.book.application.mapper.BookMapper;
import iuh.fit.edu.library.book.application.service.BookService;
import iuh.fit.edu.library.book.domain.model.Book;
import iuh.fit.edu.library.book.presentation.dto.response.BookDetailResponse;
import org.springframework.stereotype.Component;

/**
 * Use case: fetch the full detail of a single book.
 */
@Component
public class GetBookDetailUseCase {

    private final BookService bookService;
    private final BookMapper bookMapper;

    public GetBookDetailUseCase(BookService bookService, BookMapper bookMapper) {
        this.bookService = bookService;
        this.bookMapper = bookMapper;
    }

    public BookDetailResponse execute(Long id) {
        Book book = bookService.getById(id);
        return bookMapper.toDetailResponse(book);
    }
}
