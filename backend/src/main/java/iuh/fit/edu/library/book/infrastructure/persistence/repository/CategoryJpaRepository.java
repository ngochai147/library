package iuh.fit.edu.library.book.infrastructure.persistence.repository;

import iuh.fit.edu.library.book.infrastructure.persistence.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link CategoryEntity}. Infrastructure detail
 * wrapped by {@code CategoryRepositoryImpl}.
 */
public interface CategoryJpaRepository extends JpaRepository<CategoryEntity, Long> {
}
