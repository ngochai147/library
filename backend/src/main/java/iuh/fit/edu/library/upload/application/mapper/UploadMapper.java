package iuh.fit.edu.library.upload.application.mapper;

import iuh.fit.edu.library.upload.domain.model.PresignedUpload;
import iuh.fit.edu.library.upload.presentation.dto.response.PresignUploadResponse;
import org.springframework.stereotype.Component;

/**
 * Maps upload domain models to presentation DTOs.
 */
@Component
public class UploadMapper {

    public PresignUploadResponse toResponse(PresignedUpload presignedUpload) {
        return new PresignUploadResponse(
                presignedUpload.uploadUrl(),
                presignedUpload.fileKey(),
                presignedUpload.publicUrl(),
                presignedUpload.expiresIn());
    }
}
