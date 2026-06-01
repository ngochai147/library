package iuh.fit.edu.library.book.infrastructure.persistence.repository;

import iuh.fit.edu.library.book.infrastructure.persistence.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

/**
 * Spring Data JPA repository for {@link BookEntity}. Infrastructure detail
 * wrapped by {@code BookRepositoryImpl}.
 */
public interface BookJpaRepository
        extends JpaRepository<BookEntity, Long>, JpaSpecificationExecutor<BookEntity> {

    boolean existsByIsbn(String isbn);

    boolean existsByIsbnAndIdNot(String isbn, Long id);
}
