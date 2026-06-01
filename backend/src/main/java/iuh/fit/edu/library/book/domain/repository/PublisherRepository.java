package iuh.fit.edu.library.book.domain.repository;

import iuh.fit.edu.library.book.domain.model.Publisher;

import java.util.List;
import java.util.Optional;

/**
 * Domain port for publisher persistence. Implemented in the infrastructure layer.
 */
public interface PublisherRepository {

    Publisher save(Publisher publisher);

    Optional<Publisher> findById(Long id);

    boolean existsById(Long id);

    List<Publisher> findAll();

    void deleteById(Long id);
}
