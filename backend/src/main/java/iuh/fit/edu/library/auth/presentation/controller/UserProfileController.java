package iuh.fit.edu.library.auth.presentation.controller;

import iuh.fit.edu.library.auth.application.usecase.GetCurrentUserUseCase;
import iuh.fit.edu.library.auth.application.usecase.UpdateUserProfileUseCase;
import iuh.fit.edu.library.auth.presentation.dto.request.UpdateUserProfileRequest;
import iuh.fit.edu.library.auth.presentation.dto.response.UserResponse;
import iuh.fit.edu.library.shared.response.ApiResponse;
import iuh.fit.edu.library.shared.util.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints for the currently authenticated user's own profile. The user
 * is resolved from the JWT principal in the {@code SecurityContext}.
 *
 * <p>Flow: Controller -&gt; UseCase -&gt; Service -&gt; Repository(interface).</p>
 */
@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    private final GetCurrentUserUseCase getCurrentUserUseCase;
    private final UpdateUserProfileUseCase updateUserProfileUseCase;

    public UserProfileController(GetCurrentUserUseCase getCurrentUserUseCase,
                                 UpdateUserProfileUseCase updateUserProfileUseCase) {
        this.getCurrentUserUseCase = getCurrentUserUseCase;
        this.updateUserProfileUseCase = updateUserProfileUseCase;
    }

    @GetMapping("/me")
    public ApiResponse<UserResponse> getCurrentUser() {
        String username = currentUsername();
        UserResponse user = getCurrentUserUseCase.execute(username);
        return ApiResponse.ok(user, "Current user fetched");
    }

    @PutMapping("/me")
    public ApiResponse<UserResponse> updateCurrentUser(
            @Valid @RequestBody UpdateUserProfileRequest request) {
        String username = currentUsername();
        UserResponse user = updateUserProfileUseCase.execute(username, request);
        return ApiResponse.ok(user, "Profile updated");
    }

    private String currentUsername() {
        return SecurityUtils.getCurrentUsername()
                .orElseThrow(() -> new AccessDeniedException("Authentication required"));
    }
}
