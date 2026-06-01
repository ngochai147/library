package iuh.fit.edu.library.book.presentation.controller;

import iuh.fit.edu.library.book.application.usecase.CreateBookUseCase;
import iuh.fit.edu.library.book.application.usecase.DeleteBookUseCase;
import iuh.fit.edu.library.book.application.usecase.GetBookDetailUseCase;
import iuh.fit.edu.library.book.application.usecase.SearchBookUseCase;
import iuh.fit.edu.library.book.application.usecase.UpdateBookUseCase;
import iuh.fit.edu.library.book.domain.model.SearchType;
import iuh.fit.edu.library.book.presentation.dto.request.CreateBookRequest;
import iuh.fit.edu.library.book.presentation.dto.request.UpdateBookRequest;
import iuh.fit.edu.library.book.presentation.dto.response.BookDetailResponse;
import iuh.fit.edu.library.book.presentation.dto.response.BookSummaryResponse;
import iuh.fit.edu.library.shared.response.ApiResponse;
import iuh.fit.edu.library.shared.response.PageResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints for managing and searching the book catalogue.
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final CreateBookUseCase createBookUseCase;
    private final UpdateBookUseCase updateBookUseCase;
    private final DeleteBookUseCase deleteBookUseCase;
    private final SearchBookUseCase searchBookUseCase;
    private final GetBookDetailUseCase getBookDetailUseCase;

    public BookController(CreateBookUseCase createBookUseCase,
                         UpdateBookUseCase updateBookUseCase,
                         DeleteBookUseCase deleteBookUseCase,
                         SearchBookUseCase searchBookUseCase,
                         GetBookDetailUseCase getBookDetailUseCase) {
        this.createBookUseCase = createBookUseCase;
        this.updateBookUseCase = updateBookUseCase;
        this.deleteBookUseCase = deleteBookUseCase;
        this.searchBookUseCase = searchBookUseCase;
        this.getBookDetailUseCase = getBookDetailUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BookDetailResponse>> create(
            @Valid @RequestBody CreateBookRequest request) {
        BookDetailResponse created = createBookUseCase.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(created, "Book created successfully"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BookDetailResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBookRequest request) {
        BookDetailResponse updated = updateBookUseCase.execute(id, request);
        return ResponseEntity.ok(ApiResponse.ok(updated, "Book updated successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        deleteBookUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.ok(null, "Book deleted successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookDetailResponse>> getDetail(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(getBookDetailUseCase.execute(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<BookSummaryResponse>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) SearchType type,
            Pageable pageable) {
        PageResponse<BookSummaryResponse> result =
                searchBookUseCase.execute(type, keyword, pageable);
        return ResponseEntity.ok(ApiResponse.ok(result));
    }
}
