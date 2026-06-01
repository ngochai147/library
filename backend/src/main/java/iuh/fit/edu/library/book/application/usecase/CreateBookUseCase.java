package iuh.fit.edu.library.book.application.usecase;

import iuh.fit.edu.library.book.application.mapper.BookMapper;
import iuh.fit.edu.library.book.application.service.BookService;
import iuh.fit.edu.library.book.domain.model.Book;
import iuh.fit.edu.library.book.presentation.dto.request.CreateBookRequest;
import iuh.fit.edu.library.book.presentation.dto.response.BookDetailResponse;
import org.springframework.stereotype.Component;

/**
 * Use case: create a new book in the catalogue.
 */
@Component
public class CreateBookUseCase {

    private final BookService bookService;
    private final BookMapper bookMapper;

    public CreateBookUseCase(BookService bookService, BookMapper bookMapper) {
        this.bookService = bookService;
        this.bookMapper = bookMapper;
    }

    public BookDetailResponse execute(CreateBookRequest request) {
        Book created = bookService.create(request);
        return bookMapper.toDetailResponse(created);
    }
}
