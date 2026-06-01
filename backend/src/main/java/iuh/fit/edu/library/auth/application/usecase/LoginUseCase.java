package iuh.fit.edu.library.auth.application.usecase;

import iuh.fit.edu.library.auth.application.mapper.UserMapper;
import iuh.fit.edu.library.auth.application.service.AuthService;
import iuh.fit.edu.library.auth.domain.model.User;
import iuh.fit.edu.library.auth.presentation.dto.request.LoginRequest;
import iuh.fit.edu.library.auth.presentation.dto.response.LoginResponse;
import org.springframework.stereotype.Component;

/**
 * Handles authentication: verifies credentials, determines the role and issues
 * a JWT access token alongside the user profile.
 */
@Component
public class LoginUseCase {

    private final AuthService authService;
    private final UserMapper userMapper;

    public LoginUseCase(AuthService authService, UserMapper userMapper) {
        this.authService = authService;
        this.userMapper = userMapper;
    }

    public LoginResponse execute(LoginRequest request) {
        User user = authService.authenticate(request.username(), request.password());
        String accessToken = authService.issueAccessToken(user);
        return LoginResponse.of(accessToken, userMapper.toResponse(user));
    }
}
