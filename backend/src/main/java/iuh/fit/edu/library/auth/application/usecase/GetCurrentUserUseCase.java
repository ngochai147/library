package iuh.fit.edu.library.auth.application.usecase;

import iuh.fit.edu.library.auth.application.mapper.UserMapper;
import iuh.fit.edu.library.auth.application.service.UserProfileService;
import iuh.fit.edu.library.auth.domain.model.User;
import iuh.fit.edu.library.auth.presentation.dto.response.UserResponse;
import org.springframework.stereotype.Component;

/**
 * Returns the profile of the currently authenticated user, resolved from the
 * username carried in the JWT.
 */
@Component
public class GetCurrentUserUseCase {

    private final UserProfileService userProfileService;
    private final UserMapper userMapper;

    public GetCurrentUserUseCase(UserProfileService userProfileService, UserMapper userMapper) {
        this.userProfileService = userProfileService;
        this.userMapper = userMapper;
    }

    public UserResponse execute(String username) {
        User user = userProfileService.getByUsername(username);
        return userMapper.toResponse(user);
    }
}
