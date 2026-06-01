package iuh.fit.edu.library.upload.application;

import iuh.fit.edu.library.upload.domain.service.FileStoragePort;
import org.springframework.stereotype.Component;

/**
 * Shared resolver that turns a stored image reference (normally an S3 object key)
 * into a temporary, readable URL via a presigned GET request.
 *
 * <p>This is the single API other modules (e.g. {@code book}) call so they never
 * build storage URLs themselves. Layering: the resolver and the
 * {@link FileStoragePort} it delegates to live in the {@code upload} module;
 * consumers depend only on this resolver.
 */
@Component
public class ImageUrlResolver {

    private final FileStoragePort fileStoragePort;

    public ImageUrlResolver(FileStoragePort fileStoragePort) {
        this.fileStoragePort = fileStoragePort;
    }

    /**
     * Resolve a stored image reference into a URL clients can read.
     *
     * <ul>
     *   <li>object key -> short-lived presigned GET URL</li>
     *   <li>absolute URL (http/https) -> returned unchanged (passthrough)</li>
     *   <li>{@code null}/blank -> {@code null}</li>
     * </ul>
     *
     * @param stored the value persisted on the owning entity
     * @return a viewable URL or {@code null}
     */
    public String toViewUrl(String stored) {
        return fileStoragePort.presignDownloadUrl(stored);
    }
}
