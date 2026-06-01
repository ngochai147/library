package iuh.fit.edu.library.book.application.usecase;

import iuh.fit.edu.library.book.application.service.BookService;
import org.springframework.stereotype.Component;

/**
 * Use case: delete a book from the catalogue.
 */
@Component
public class DeleteBookUseCase {

    private final BookService bookService;

    public DeleteBookUseCase(BookService bookService) {
        this.bookService = bookService;
    }

    public void execute(Long id) {
        bookService.delete(id);
    }
}
