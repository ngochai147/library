package iuh.fit.edu.library.book.domain.repository;

import iuh.fit.edu.library.book.domain.model.Category;

import java.util.List;
import java.util.Optional;

/**
 * Domain port for category persistence. Implemented in the infrastructure layer.
 */
public interface CategoryRepository {

    Category save(Category category);

    Optional<Category> findById(Long id);

    boolean existsById(Long id);

    List<Category> findAll();

    void deleteById(Long id);
}
