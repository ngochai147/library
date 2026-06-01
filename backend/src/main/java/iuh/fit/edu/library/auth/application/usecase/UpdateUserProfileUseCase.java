package iuh.fit.edu.library.auth.application.usecase;

import iuh.fit.edu.library.auth.application.mapper.UserMapper;
import iuh.fit.edu.library.auth.application.service.UserProfileService;
import iuh.fit.edu.library.auth.domain.model.User;
import iuh.fit.edu.library.auth.presentation.dto.request.UpdateUserProfileRequest;
import iuh.fit.edu.library.auth.presentation.dto.response.UserResponse;
import org.springframework.stereotype.Component;

/**
 * Updates the editable profile fields of the currently authenticated user.
 */
@Component
public class UpdateUserProfileUseCase {

    private final UserProfileService userProfileService;
    private final UserMapper userMapper;

    public UpdateUserProfileUseCase(UserProfileService userProfileService, UserMapper userMapper) {
        this.userProfileService = userProfileService;
        this.userMapper = userMapper;
    }

    public UserResponse execute(String username, UpdateUserProfileRequest request) {
        User user = userProfileService.updateProfile(username, request.fullName());
        return userMapper.toResponse(user);
    }
}
