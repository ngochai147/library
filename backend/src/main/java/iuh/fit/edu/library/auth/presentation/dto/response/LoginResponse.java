package iuh.fit.edu.library.auth.presentation.dto.response;

/**
 * Result of a successful login: the issued JWT plus the authenticated user.
 */
public record LoginResponse(
        String accessToken,
        String tokenType,
        UserResponse user
) {

    private static final String BEARER = "Bearer";

    public static LoginResponse of(String accessToken, UserResponse user) {
        return new LoginResponse(accessToken, BEARER, user);
    }
}
