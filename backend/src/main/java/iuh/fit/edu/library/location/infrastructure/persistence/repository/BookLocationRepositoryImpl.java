package iuh.fit.edu.library.location.infrastructure.persistence.repository;

import iuh.fit.edu.library.location.domain.model.BookLocation;
import iuh.fit.edu.library.location.domain.repository.BookLocationRepository;
import iuh.fit.edu.library.location.infrastructure.persistence.entity.BookLocationEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * JPA-backed implementation of {@link BookLocationRepository}. Translates
 * between the domain model and the JPA entity via {@link BookLocationEntityMapper}.
 */
@Repository
public class BookLocationRepositoryImpl implements BookLocationRepository {

    private final BookLocationJpaRepository jpaRepository;
    private final BookLocationEntityMapper entityMapper;

    public BookLocationRepositoryImpl(BookLocationJpaRepository jpaRepository,
                                      BookLocationEntityMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public BookLocation save(BookLocation bookLocation) {
        BookLocationEntity saved = jpaRepository.save(entityMapper.toEntity(bookLocation));
        return entityMapper.toDomain(saved);
    }

    @Override
    public Optional<BookLocation> findById(Long id) {
        return jpaRepository.findById(id).map(entityMapper::toDomain);
    }

    @Override
    public List<BookLocation> findAll() {
        return jpaRepository.findAll().stream()
                .map(entityMapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
