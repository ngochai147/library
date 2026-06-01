package iuh.fit.edu.library.upload.domain.model;

/**
 * Domain model describing the result of issuing a presigned upload.
 *
 * <p>This is a pure domain object: it must not depend on Spring or any AWS SDK type.</p>
 *
 * @param uploadUrl short-lived presigned PUT URL the client uploads the file to
 * @param fileKey   unique object key inside the storage bucket
 * @param publicUrl publicly reachable URL of the object once uploaded
 * @param expiresIn lifetime of {@code uploadUrl} in seconds
 */
public record PresignedUpload(
        String uploadUrl,
        String fileKey,
        String publicUrl,
        long expiresIn) {
}
