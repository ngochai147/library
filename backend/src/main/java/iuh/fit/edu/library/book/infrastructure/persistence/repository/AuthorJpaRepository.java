package iuh.fit.edu.library.book.infrastructure.persistence.repository;

import iuh.fit.edu.library.book.infrastructure.persistence.entity.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link AuthorEntity}. Infrastructure detail
 * wrapped by {@code AuthorRepositoryImpl}.
 */
public interface AuthorJpaRepository extends JpaRepository<AuthorEntity, Long> {
}
