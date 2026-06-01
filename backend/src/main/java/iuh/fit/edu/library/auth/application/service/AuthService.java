package iuh.fit.edu.library.auth.application.service;

import iuh.fit.edu.library.auth.domain.model.User;

/**
 * Application service that encapsulates the core authentication operations
 * shared by the auth use cases (registration, credential verification,
 * token issuing and password reset).
 */
public interface AuthService {

    /**
     * Registers a new account after enforcing uniqueness rules.
     *
     * @param user the account to create (password already encoded)
     * @return the persisted user with its generated identifier
     */
    User register(User user);

    /**
     * Authenticates a user by username and raw password.
     *
     * @param username    the account username
     * @param rawPassword the plain-text password
     * @return the authenticated, active user
     */
    User authenticate(String username, String rawPassword);

    /**
     * Issues a signed JWT access token for an authenticated user.
     *
     * @param user the authenticated user
     * @return the encoded JWT
     */
    String issueAccessToken(User user);

    /**
     * Starts the forgot-password flow for the account owning the email and
     * returns a freshly issued reset token.
     *
     * @param email the account email
     * @return the issued reset token
     */
    String initiatePasswordReset(String email);

    /**
     * Completes the reset-password flow by validating the token and storing
     * the new (raw) password.
     *
     * @param token       the reset token issued by {@link #initiatePasswordReset(String)}
     * @param rawPassword the new plain-text password
     */
    void resetPassword(String token, String rawPassword);
}
