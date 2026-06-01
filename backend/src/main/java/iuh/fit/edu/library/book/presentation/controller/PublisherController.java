package iuh.fit.edu.library.book.presentation.controller;

import iuh.fit.edu.library.book.application.usecase.ManagePublisherUseCase;
import iuh.fit.edu.library.book.presentation.dto.request.PublisherRequest;
import iuh.fit.edu.library.book.presentation.dto.response.PublisherResponse;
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
 * REST endpoints for managing publishers.
 */
@RestController
@RequestMapping("/api/publishers")
public class PublisherController {

    private final ManagePublisherUseCase managePublisherUseCase;

    public PublisherController(ManagePublisherUseCase managePublisherUseCase) {
        this.managePublisherUseCase = managePublisherUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PublisherResponse>> create(
            @Valid @RequestBody PublisherRequest request) {
        PublisherResponse created = managePublisherUseCase.create(request.name());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(created, "Publisher created successfully"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PublisherResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok(managePublisherUseCase.getAll()));
    }
}
