package iuh.fit.edu.library.location.presentation.controller;

import iuh.fit.edu.library.location.application.usecase.CreateLocationUseCase;
import iuh.fit.edu.library.location.application.usecase.LookupLocationUseCase;
import iuh.fit.edu.library.location.presentation.dto.request.CreateBookLocationRequest;
import iuh.fit.edu.library.location.presentation.dto.request.UpdateBookLocationRequest;
import iuh.fit.edu.library.location.presentation.dto.response.BookLocationResponse;
import iuh.fit.edu.library.shared.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller exposing CRUD endpoints for book locations under
 * {@code /api/book-locations}. Delegates to use cases only.
 */
@RestController
@RequestMapping("/api/book-locations")
public class BookLocationController {

    private final CreateLocationUseCase createLocationUseCase;
    private final LookupLocationUseCase lookupLocationUseCase;

    public BookLocationController(CreateLocationUseCase createLocationUseCase,
                                  LookupLocationUseCase lookupLocationUseCase) {
        this.createLocationUseCase = createLocationUseCase;
        this.lookupLocationUseCase = lookupLocationUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BookLocationResponse>> create(
            @Valid @RequestBody CreateBookLocationRequest request) {
        BookLocationResponse response = createLocationUseCase.create(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok(response, "Book location created"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BookLocationResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok(lookupLocationUseCase.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookLocationResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(lookupLocationUseCase.getById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BookLocationResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBookLocationRequest request) {
        BookLocationResponse response = createLocationUseCase.update(id, request);
        return ResponseEntity.ok(ApiResponse.ok(response, "Book location updated"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        lookupLocationUseCase.delete(id);
        return ResponseEntity.ok(ApiResponse.ok(null, "Book location deleted"));
    }
}
