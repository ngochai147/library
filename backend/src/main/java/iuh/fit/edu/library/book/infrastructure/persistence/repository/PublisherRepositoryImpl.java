package iuh.fit.edu.library.book.infrastructure.persistence.repository;

import iuh.fit.edu.library.book.domain.model.Publisher;
import iuh.fit.edu.library.book.domain.repository.PublisherRepository;
import iuh.fit.edu.library.book.infrastructure.persistence.mapper.PublisherEntityMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Adapter implementing the domain {@link PublisherRepository} on top of Spring Data JPA.
 */
@Repository
public class PublisherRepositoryImpl implements PublisherRepository {

    private final PublisherJpaRepository publisherJpaRepository;
    private final PublisherEntityMapper publisherEntityMapper;

    public PublisherRepositoryImpl(PublisherJpaRepository publisherJpaRepository,
                                   PublisherEntityMapper publisherEntityMapper) {
        this.publisherJpaRepository = publisherJpaRepository;
        this.publisherEntityMapper = publisherEntityMapper;
    }

    @Override
    public Publisher save(Publisher publisher) {
        return publisherEntityMapper.toDomain(
                publisherJpaRepository.save(publisherEntityMapper.toEntity(publisher)));
    }

    @Override
    public Optional<Publisher> findById(Long id) {
        return publisherJpaRepository.findById(id).map(publisherEntityMapper::toDomain);
    }

    @Override
    public boolean existsById(Long id) {
        return publisherJpaRepository.existsById(id);
    }

    @Override
    public List<Publisher> findAll() {
        return publisherJpaRepository.findAll().stream()
                .map(publisherEntityMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        publisherJpaRepository.deleteById(id);
    }
}
