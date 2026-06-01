package iuh.fit.edu.library.location.domain.repository;

import iuh.fit.edu.library.location.domain.model.BookLocation;

import java.util.List;
import java.util.Optional;

/**
 * Domain repository abstraction for {@link BookLocation} persistence.
 * The application layer depends on this interface only (DIP); the concrete
 * implementation lives in the infrastructure layer.
 */
public interface BookLocationRepository {

    BookLocation save(BookLocation bookLocation);

    Optional<BookLocation> findById(Long id);

    List<BookLocation> findAll();

    boolean existsById(Long id);

    void deleteById(Long id);
}
