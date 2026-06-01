package iuh.fit.edu.library.auth.application.mapper;

import iuh.fit.edu.library.auth.domain.model.Role;
import iuh.fit.edu.library.auth.domain.model.User;
import iuh.fit.edu.library.auth.domain.model.UserStatus;
import iuh.fit.edu.library.auth.presentation.dto.request.RegisterRequest;
import iuh.fit.edu.library.auth.presentation.dto.response.UserResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/**
 * Converts between the {@link User} domain model and the presentation DTOs.
 */
@Component
public class UserMapper {

    /**
     * Builds a new (unsaved) domain {@link User} from a registration request.
     * The supplied password must already be encoded by the caller.
     */
    public User toDomain(RegisterRequest request, String encodedPassword) {
        String studentCode = StringUtils.hasText(request.studentCode())
                ? request.studentCode().trim()
                : null;
        return new User(
                null,
                request.fullName().trim(),
                request.email().trim().toLowerCase(),
                request.username().trim(),
                encodedPassword,
                Role.STUDENT,
                UserStatus.ACTIVE,
                studentCode,
                null
        );
    }

    /**
     * Maps a domain {@link User} to its public response representation.
     */
    public UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getUsername(),
                user.getRole() != null ? user.getRole().name() : null,
                user.getStatus() != null ? user.getStatus().name() : null,
                user.getStudentCode(),
                user.getCreatedAt()
        );
    }
}
