package iuh.fit.edu.library.student.infrastructure.persistence.repository;

import iuh.fit.edu.library.student.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

/**
 * Spring Data JPA repository over {@code users}, scoped to rows whose
 * {@code role} is {@code STUDENT}.
 */
public interface StudentJpaRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByIdAndRole(Long id, String role);

    boolean existsByIdAndRole(Long id, String role);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByStudentCode(String studentCode);

    @Query("""
            SELECT u FROM UserEntity u
            WHERE u.role = :role
              AND (:keyword IS NULL
                   OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%'))
                   OR LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
                   OR LOWER(u.username) LIKE LOWER(CONCAT('%', :keyword, '%'))
                   OR LOWER(u.studentCode) LIKE LOWER(CONCAT('%', :keyword, '%')))
            """)
    Page<UserEntity> searchByRole(@Param("role") String role,
                                  @Param("keyword") String keyword,
                                  Pageable pageable);
}
