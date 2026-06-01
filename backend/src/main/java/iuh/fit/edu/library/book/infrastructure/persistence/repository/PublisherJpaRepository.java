package iuh.fit.edu.library.book.infrastructure.persistence.repository;

import iuh.fit.edu.library.book.infrastructure.persistence.entity.PublisherEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link PublisherEntity}. Infrastructure detail
 * wrapped by {@code PublisherRepositoryImpl}.
 */
public interface PublisherJpaRepository extends JpaRepository<PublisherEntity, Long> {
}
