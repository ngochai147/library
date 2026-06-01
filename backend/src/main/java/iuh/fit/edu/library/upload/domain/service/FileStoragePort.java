package iuh.fit.edu.library.upload.domain.service;

import iuh.fit.edu.library.upload.domain.model.PresignedUpload;

/**
 * Domain port (DIP) abstracting the object-storage provider. The application
 * layer depends on this interface, never on a concrete AWS implementation.
 */
public interface FileStoragePort {

    /**
     * Issues a presigned PUT URL the client can use to upload a file directly
     * to the storage backend without routing bytes through this service. The
     * caller supplies the already-computed unique object key.
     *
     * @param fileKey     unique object key the file will be stored under
     * @param contentType MIME type the client will send with the PUT request
     * @return the presigned upload descriptor including the resulting public URL
     */
    PresignedUpload presignUpload(String fileKey, String contentType);

    /**
     * Issues a short-lived presigned GET URL so clients (web & mobile) can read
     * an object even when the bucket is private. The argument is the value stored
     * in the owning entity (normally an object key).
     *
     * <p>Compatibility passthrough: if {@code fileKey} is already an absolute URL
     * (starts with {@code http://} or {@code https://}) it is returned unchanged,
     * preserving external/legacy image links. If {@code fileKey} is {@code null}
     * or blank, {@code null} is returned.
     *
     * @param fileKey the stored object key, an absolute URL, or {@code null}/blank
     * @return a temporary readable URL, the passthrough URL, or {@code null}
     */
    String presignDownloadUrl(String fileKey);
}
