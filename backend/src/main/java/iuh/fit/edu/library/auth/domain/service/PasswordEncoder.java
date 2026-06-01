package iuh.fit.edu.library.auth.domain.service;

/**
 * Domain port for hashing and verifying user passwords.
 *
 * <p>Declared in the domain so the application layer never depends on a
 * concrete encoding library. The infrastructure layer provides the adapter.</p>
 */
public interface PasswordEncoder {

    /**
     * Encodes a raw password into its hashed representation.
     *
     * @param rawPassword the plain-text password
     * @return the encoded password
     */
    String encode(String rawPassword);

    /**
     * Verifies that a raw password matches a previously encoded password.
     *
     * @param rawPassword     the plain-text password to check
     * @param encodedPassword the stored encoded password
     * @return {@code true} when the passwords match
     */
    boolean matches(String rawPassword, String encodedPassword);
}
