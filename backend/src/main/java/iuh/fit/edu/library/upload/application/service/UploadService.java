package iuh.fit.edu.library.upload.application.service;

import iuh.fit.edu.library.upload.domain.model.PresignedUpload;

/**
 * Application service exposing upload operations to use cases.
 */
public interface UploadService {

    /**
     * Creates a presigned upload for the given file metadata.
     *
     * @param fileName    original file name supplied by the client
     * @param contentType MIME type the client will send with the PUT request
     * @return the presigned upload descriptor
     */
    PresignedUpload createPresignedUpload(String fileName, String contentType);
}
