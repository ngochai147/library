package iuh.fit.edu.library.upload.infrastructure.external;

import iuh.fit.edu.library.upload.domain.model.PresignedUpload;
import iuh.fit.edu.library.upload.domain.service.FileStoragePort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedGetObjectRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedPutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap;

/**
 * AWS S3 implementation of {@link FileStoragePort} using the SDK v2
 * {@link S3Presigner} to issue short-lived presigned PUT URLs. The byte payload
 * is uploaded by the client straight to S3 — never through this service.
 */
@Component
public class S3FileStorageAdapter implements FileStoragePort {

    private final S3Presigner s3Presigner;
    private final String bucket;
    private final String region;
    private final long presignExpiration;
    private final String publicBaseUrl;

    /**
     * Caches presigned GET URLs per object key so repeated reads return a stable
     * URL instead of churning a fresh signature each request. Entries are reused
     * within a TTL window of {@code presignExpiration / 2} seconds, leaving the
     * remaining half of the signature lifetime as a safety margin.
     */
    private final ConcurrentHashMap<String, CachedUrl> downloadUrlCache = new ConcurrentHashMap<>();

    private record CachedUrl(String url, long expiresAtMillis) {
    }

    public S3FileStorageAdapter(S3Presigner s3Presigner,
                                @Value("${app.s3.bucket}") String bucket,
                                @Value("${app.s3.region}") String region,
                                @Value("${app.s3.presign-expiration:600}") long presignExpiration,
                                @Value("${app.s3.public-base-url:}") String publicBaseUrl) {
        this.s3Presigner = s3Presigner;
        this.bucket = bucket;
        this.region = region;
        this.presignExpiration = presignExpiration;
        this.publicBaseUrl = publicBaseUrl;
    }

    @Override
    public PresignedUpload presignUpload(String fileKey, String contentType) {
        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucket)
                .key(fileKey)
                .contentType(contentType)
                .build();

        PutObjectPresignRequest presignRequest = PutObjectPresignRequest.builder()
                .signatureDuration(Duration.ofSeconds(presignExpiration))
                .putObjectRequest(putObjectRequest)
                .build();

        PresignedPutObjectRequest presigned = s3Presigner.presignPutObject(presignRequest);

        return new PresignedUpload(
                presigned.url().toString(),
                fileKey,
                buildPublicUrl(fileKey),
                presignExpiration);
    }

    @Override
    public String presignDownloadUrl(String fileKey) {
        if (fileKey == null || fileKey.isBlank()) {
            return null;
        }
        // Passthrough: already an absolute URL (external/legacy image) — return as-is.
        if (fileKey.startsWith("http://") || fileKey.startsWith("https://")) {
            return fileKey;
        }

        long now = System.currentTimeMillis();
        CachedUrl cached = downloadUrlCache.get(fileKey);
        if (cached != null && cached.expiresAtMillis() > now) {
            return cached.url();
        }

        GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                .bucket(bucket)
                .key(fileKey)
                .build();

        GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
                .signatureDuration(Duration.ofSeconds(presignExpiration))
                .getObjectRequest(getObjectRequest)
                .build();

        PresignedGetObjectRequest presigned = s3Presigner.presignGetObject(presignRequest);
        String url = presigned.url().toString();

        // Reuse this URL for half the signature lifetime, then refresh.
        long ttlMillis = (presignExpiration / 2) * 1000L;
        downloadUrlCache.put(fileKey, new CachedUrl(url, now + ttlMillis));
        return url;
    }

    /**
     * Builds the public URL from {@code app.s3.public-base-url} when configured,
     * otherwise falls back to the virtual-hosted S3 URL.
     */
    private String buildPublicUrl(String fileKey) {
        if (publicBaseUrl != null && !publicBaseUrl.isBlank()) {
            String base = publicBaseUrl.endsWith("/")
                    ? publicBaseUrl.substring(0, publicBaseUrl.length() - 1)
                    : publicBaseUrl;
            return base + "/" + fileKey;
        }
        return "https://%s.s3.%s.amazonaws.com/%s".formatted(bucket, region, fileKey);
    }
}
