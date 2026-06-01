package iuh.fit.edu.library.book.presentation.controller;

import iuh.fit.edu.library.book.application.usecase.ManageCategoryUseCase;
import iuh.fit.edu.library.book.presentation.dto.request.CategoryRequest;
import iuh.fit.edu.library.book.presentation.dto.response.CategoryResponse;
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
 * REST endpoints for managing categories.
 */
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final ManageCategoryUseCase manageCategoryUseCase;

    public CategoryController(ManageCategoryUseCase manageCategoryUseCase) {
        this.manageCategoryUseCase = manageCategoryUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>> create(
            @Valid @RequestBody CategoryRequest request) {
        CategoryResponse created = manageCategoryUseCase.create(request.name());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(created, "Category created successfully"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok(manageCategoryUseCase.getAll()));
    }
}
