package iuh.fit.edu.library.auth.domain.repository;

import iuh.fit.edu.library.auth.domain.model.User;

import java.util.Optional;

/**
 * Domain port for persisting and querying {@link User} aggregates.
 *
 * <p>The application layer depends only on this interface; the concrete
 * implementation lives in the infrastructure layer (Dependency Inversion).</p>
 */
public interface UserRepository {

    User save(User user);

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    Optional<User> findByStudentCode(String studentCode);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByStudentCode(String studentCode);
}
