package iuh.fit.edu.library.auth.infrastructure.persistence.repository;

import iuh.fit.edu.library.auth.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Spring Data JPA repository for {@link UserEntity}. Internal to the
 * infrastructure layer; the domain talks to {@code UserRepository} instead.
 */
public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsername(String username);

    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByStudentCode(String studentCode);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByStudentCode(String studentCode);
}
