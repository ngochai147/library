package iuh.fit.edu.library.upload.presentation.controller;

import iuh.fit.edu.library.shared.response.ApiResponse;
import iuh.fit.edu.library.upload.application.usecase.CreatePresignedUploadUseCase;
import iuh.fit.edu.library.upload.presentation.dto.request.PresignUploadRequest;
import iuh.fit.edu.library.upload.presentation.dto.response.PresignUploadResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing presigned-upload endpoints under {@code /api/uploads}.
 * Requires an authenticated user (not listed in SecurityConfig PUBLIC_ENDPOINTS).
 * Delegates to the use case only.
 */
@RestController
@RequestMapping("/api/uploads")
public class UploadController {

    private final CreatePresignedUploadUseCase createPresignedUploadUseCase;

    public UploadController(CreatePresignedUploadUseCase createPresignedUploadUseCase) {
        this.createPresignedUploadUseCase = createPresignedUploadUseCase;
    }

    @PostMapping("/presign")
    public ResponseEntity<ApiResponse<PresignUploadResponse>> presign(
            @Valid @RequestBody PresignUploadRequest request) {
        PresignUploadResponse response = createPresignedUploadUseCase.presign(request);
        return ResponseEntity.ok(ApiResponse.ok(response, "Presigned upload URL created"));
    }
}
