package iuh.fit.edu.library.upload.application.usecase;

import iuh.fit.edu.library.upload.application.mapper.UploadMapper;
import iuh.fit.edu.library.upload.application.service.UploadService;
import iuh.fit.edu.library.upload.domain.model.PresignedUpload;
import iuh.fit.edu.library.upload.presentation.dto.request.PresignUploadRequest;
import iuh.fit.edu.library.upload.presentation.dto.response.PresignUploadResponse;
import org.springframework.stereotype.Service;

/**
 * Use case for issuing a presigned upload URL so the client can upload an image
 * (e.g. a book cover) directly to object storage.
 */
@Service
public class CreatePresignedUploadUseCase {

    private final UploadService uploadService;
    private final UploadMapper uploadMapper;

    public CreatePresignedUploadUseCase(UploadService uploadService, UploadMapper uploadMapper) {
        this.uploadService = uploadService;
        this.uploadMapper = uploadMapper;
    }

    public PresignUploadResponse presign(PresignUploadRequest request) {
        PresignedUpload presignedUpload =
                uploadService.createPresignedUpload(request.fileName(), request.contentType());
        return uploadMapper.toResponse(presignedUpload);
    }
}
