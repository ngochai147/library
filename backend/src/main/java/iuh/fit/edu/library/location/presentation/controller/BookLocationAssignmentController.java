package iuh.fit.edu.library.location.presentation.controller;

import iuh.fit.edu.library.location.application.usecase.AssignBookLocationUseCase;
import iuh.fit.edu.library.location.presentation.dto.request.AssignBookLocationRequest;
import iuh.fit.edu.library.location.presentation.dto.response.BookLocationAssignmentResponse;
import iuh.fit.edu.library.shared.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing the book-to-location assignment endpoint
 * {@code POST /api/books/{id}/location}. Delegates to {@link AssignBookLocationUseCase}.
 */
@RestController
@RequestMapping("/api/books")
public class BookLocationAssignmentController {

    private final AssignBookLocationUseCase assignBookLocationUseCase;

    public BookLocationAssignmentController(AssignBookLocationUseCase assignBookLocationUseCase) {
        this.assignBookLocationUseCase = assignBookLocationUseCase;
    }

    @PostMapping("/{id}/location")
    public ResponseEntity<ApiResponse<BookLocationAssignmentResponse>> assignLocation(
            @PathVariable("id") Long bookId,
            @Valid @RequestBody AssignBookLocationRequest request) {
        BookLocationAssignmentResponse response =
                assignBookLocationUseCase.assign(bookId, request);
        return ResponseEntity.ok(ApiResponse.ok(response, "Location assigned to book"));
    }
}
