package iuh.fit.edu.library.auth.infrastructure.external;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import iuh.fit.edu.library.auth.domain.exception.InvalidPasswordResetTokenException;
import iuh.fit.edu.library.auth.domain.service.PasswordResetTokenProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Stateless {@link PasswordResetTokenProvider} backed by a signed JWT.
 *
 * <p>The token carries the username and a short expiry, so no extra database
 * column is required. A dedicated {@code purpose} claim prevents reset tokens
 * from being accepted as login access tokens and vice-versa.</p>
 */
@Component
public class JwtPasswordResetTokenProvider implements PasswordResetTokenProvider {

    private static final String PURPOSE_CLAIM = "purpose";
    private static final String RESET_PURPOSE = "password-reset";

    private final SecretKey secretKey;
    private final long expirationMillis;

    public JwtPasswordResetTokenProvider(
            @Value("${app.jwt.secret}") String secret,
            @Value("${app.auth.password-reset.expiration:900000}") long expirationMillis) {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMillis = expirationMillis;
    }

    @Override
    public String generateResetToken(String username) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expirationMillis);
        return Jwts.builder()
                .subject(username)
                .claim(PURPOSE_CLAIM, RESET_PURPOSE)
                .issuedAt(now)
                .expiration(expiry)
                .signWith(secretKey)
                .compact();
    }

    @Override
    public String extractUsername(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            if (!RESET_PURPOSE.equals(claims.get(PURPOSE_CLAIM, String.class))) {
                throw new InvalidPasswordResetTokenException();
            }
            return claims.getSubject();
        } catch (InvalidPasswordResetTokenException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new InvalidPasswordResetTokenException();
        }
    }
}
