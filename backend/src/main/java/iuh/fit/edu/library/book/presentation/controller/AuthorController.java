package iuh.fit.edu.library.book.presentation.controller;

import iuh.fit.edu.library.book.application.usecase.ManageAuthorUseCase;
import iuh.fit.edu.library.book.presentation.dto.request.AuthorRequest;
import iuh.fit.edu.library.book.presentation.dto.response.AuthorResponse;
import iuh.fit.edu.library.shared.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST endpoints for managing authors.
 */
@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final ManageAuthorUseCase manageAuthorUseCase;

    public AuthorController(ManageAuthorUseCase manageAuthorUseCase) {
        this.manageAuthorUseCase = manageAuthorUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AuthorResponse>> create(
            @Valid @RequestBody AuthorRequest request) {
        AuthorResponse created = manageAuthorUseCase.create(request.name());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(created, "Author created successfully"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AuthorResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok(manageAuthorUseCase.getAll()));
    }
}
