package iuh.fit.edu.library.location.infrastructure.persistence.repository;

import iuh.fit.edu.library.location.infrastructure.persistence.entity.BookLocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link BookLocationEntity}.
 * Used internally by {@code BookLocationRepositoryImpl}; not referenced by
 * the application or presentation layers.
 */
public interface BookLocationJpaRepository extends JpaRepository<BookLocationEntity, Long> {
}
