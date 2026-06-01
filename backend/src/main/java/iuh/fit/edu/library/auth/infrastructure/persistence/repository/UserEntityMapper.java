package iuh.fit.edu.library.auth.infrastructure.persistence.repository;

import iuh.fit.edu.library.auth.domain.model.User;
import iuh.fit.edu.library.auth.infrastructure.persistence.entity.UserEntity;
import org.springframework.stereotype.Component;

/**
 * Translates between the {@link User} domain model and the {@link UserEntity}
 * persistence model. Kept in the infrastructure layer because it depends on
 * the JPA entity.
 */
@Component
public class UserEntityMapper {

    public User toDomain(UserEntity entity) {
        return new User(
                entity.getId(),
                entity.getFullName(),
                entity.getEmail(),
                entity.getUsername(),
                entity.getPassword(),
                entity.getRole(),
                entity.getStatus(),
                entity.getStudentCode(),
                entity.getCreatedAt()
        );
    }

    public UserEntity toEntity(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setFullName(user.getFullName());
        entity.setEmail(user.getEmail());
        entity.setUsername(user.getUsername());
        entity.setPassword(user.getPassword());
        entity.setRole(user.getRole());
        entity.setStatus(user.getStatus());
        entity.setStudentCode(user.getStudentCode());
        entity.setCreatedAt(user.getCreatedAt());
        return entity;
    }
}
