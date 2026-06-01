package iuh.fit.edu.library.upload.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;

/**
 * Request payload for issuing a presigned upload URL.
 *
 * @param fileName    original file name supplied by the client
 * @param contentType MIME type the client will send with the PUT request
 */
public record PresignUploadRequest(

        @NotBlank(message = "fileName is required")
        String fileName,

        @NotBlank(message = "contentType is required")
        String contentType) {
}
