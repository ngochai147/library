package iuh.fit.edu.library.upload.application.service;

import iuh.fit.edu.library.upload.domain.model.PresignedUpload;
import iuh.fit.edu.library.upload.domain.service.FileStoragePort;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * Default {@link UploadService} implementation. Generates a unique, collision-free
 * object key under the {@code covers/} prefix and delegates the actual signing of
 * the PUT URL to the {@link FileStoragePort}.
 */
@Service
public class UploadServiceImpl implements UploadService {

    private static final String KEY_PREFIX = "covers/";
    private static final String DEFAULT_FILE_NAME = "file";

    private final FileStoragePort fileStoragePort;

    public UploadServiceImpl(FileStoragePort fileStoragePort) {
        this.fileStoragePort = fileStoragePort;
    }

    @Override
    public PresignedUpload createPresignedUpload(String fileName, String contentType) {
        String fileKey = KEY_PREFIX + UUID.randomUUID() + "-" + sanitize(fileName);
        return fileStoragePort.presignUpload(fileKey, contentType);
    }

    /**
     * Replaces every character that is not a letter, digit, dot, dash or
     * underscore with a dash so the resulting key is URL- and S3-safe.
     */
    private String sanitize(String fileName) {
        if (fileName == null || fileName.isBlank()) {
            return DEFAULT_FILE_NAME;
        }
        String cleaned = fileName.trim().replaceAll("[^A-Za-z0-9._-]", "-");
        return cleaned.isBlank() ? DEFAULT_FILE_NAME : cleaned;
    }
}
