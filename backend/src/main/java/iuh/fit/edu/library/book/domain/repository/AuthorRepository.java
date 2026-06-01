package iuh.fit.edu.library.book.domain.repository;

import iuh.fit.edu.library.book.domain.model.Author;

import java.util.List;
import java.util.Optional;

/**
 * Domain port for author persistence. Implemented in the infrastructure layer.
 */
public interface AuthorRepository {

    Author save(Author author);

    Optional<Author> findById(Long id);

    boolean existsById(Long id);

    List<Author> findAll();

    void deleteById(Long id);
}
