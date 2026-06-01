package iuh.fit.edu.library.book.application.usecase;

import iuh.fit.edu.library.book.application.mapper.BookMapper;
import iuh.fit.edu.library.book.application.service.BookService;
import iuh.fit.edu.library.book.domain.model.Book;
import iuh.fit.edu.library.book.presentation.dto.request.UpdateBookRequest;
import iuh.fit.edu.library.book.presentation.dto.response.BookDetailResponse;
import org.springframework.stereotype.Component;

/**
 * Use case: update an existing book.
 */
@Component
public class UpdateBookUseCase {

    private final BookService bookService;
    private final BookMapper bookMapper;

    public UpdateBookUseCase(BookService bookService, BookMapper bookMapper) {
        this.bookService = bookService;
        this.bookMapper = bookMapper;
    }

    public BookDetailResponse execute(Long id, UpdateBookRequest request) {
        Book updated = bookService.update(id, request);
        return bookMapper.toDetailResponse(updated);
    }
}
