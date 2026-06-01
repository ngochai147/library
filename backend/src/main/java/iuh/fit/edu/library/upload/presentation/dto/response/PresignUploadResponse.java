package iuh.fit.edu.library.upload.presentation.dto.response;

/**
 * Response payload returned after issuing a presigned upload URL.
 *
 * @param uploadUrl short-lived presigned PUT URL the client uploads the file to
 * @param fileKey   unique object key inside the storage bucket
 * @param publicUrl publicly reachable URL of the object once uploaded
 * @param expiresIn lifetime of {@code uploadUrl} in seconds
 */
public record PresignUploadResponse(
        String uploadUrl,
        String fileKey,
        String publicUrl,
        long expiresIn) {
}
