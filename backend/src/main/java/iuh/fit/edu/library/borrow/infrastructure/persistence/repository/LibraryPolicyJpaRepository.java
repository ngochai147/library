package iuh.fit.edu.library.borrow.infrastructure.persistence.repository;

import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.LibraryPolicyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Spring Data JPA repository over the {@code library_policies} table.
 */
public interface LibraryPolicyJpaRepository extends JpaRepository<LibraryPolicyEntity, Long> {

    Optional<LibraryPolicyEntity> findFirstByOrderByIdAsc();
}
