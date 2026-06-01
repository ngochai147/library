package iuh.fit.edu.library.auth.application.usecase;

import iuh.fit.edu.library.auth.application.mapper.UserMapper;
import iuh.fit.edu.library.auth.application.service.AuthService;
import iuh.fit.edu.library.auth.domain.model.User;
import iuh.fit.edu.library.auth.domain.service.PasswordEncoder;
import iuh.fit.edu.library.auth.presentation.dto.request.RegisterRequest;
import iuh.fit.edu.library.auth.presentation.dto.response.UserResponse;
import org.springframework.stereotype.Component;

/**
 * Handles new account registration: encodes the password, builds the domain
 * user and delegates persistence to {@link AuthService}.
 */
@Component
public class RegisterUseCase {

    private final AuthService authService;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public RegisterUseCase(AuthService authService,
                           PasswordEncoder passwordEncoder,
                           UserMapper userMapper) {
        this.authService = authService;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    public UserResponse execute(RegisterRequest request) {
        String encodedPassword = passwordEncoder.encode(request.password());
        User newUser = userMapper.toDomain(request, encodedPassword);
        User saved = authService.register(newUser);
        return userMapper.toResponse(saved);
    }
}
