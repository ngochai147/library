package iuh.fit.edu.library.book.infrastructure.persistence.repository;

import iuh.fit.edu.library.book.domain.model.Author;
import iuh.fit.edu.library.book.domain.repository.AuthorRepository;
import iuh.fit.edu.library.book.infrastructure.persistence.mapper.AuthorEntityMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Adapter implementing the domain {@link AuthorRepository} on top of Spring Data JPA.
 */
@Repository
public class AuthorRepositoryImpl implements AuthorRepository {

    private final AuthorJpaRepository authorJpaRepository;
    private final AuthorEntityMapper authorEntityMapper;

    public AuthorRepositoryImpl(AuthorJpaRepository authorJpaRepository,
                                AuthorEntityMapper authorEntityMapper) {
        this.authorJpaRepository = authorJpaRepository;
        this.authorEntityMapper = authorEntityMapper;
    }

    @Override
    public Author save(Author author) {
        return authorEntityMapper.toDomain(
                authorJpaRepository.save(authorEntityMapper.toEntity(author)));
    }

    @Override
    public Optional<Author> findById(Long id) {
        return authorJpaRepository.findById(id).map(authorEntityMapper::toDomain);
    }

    @Override
    public boolean existsById(Long id) {
        return authorJpaRepository.existsById(id);
    }

    @Override
    public List<Author> findAll() {
        return authorJpaRepository.findAll().stream()
                .map(authorEntityMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        authorJpaRepository.deleteById(id);
    }
}
