package iuh.fit.edu.library.book.application.service;

import iuh.fit.edu.library.book.domain.model.Author;
import iuh.fit.edu.library.book.domain.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Default {@link AuthorService} implementation.
 */
@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public Author create(String name) {
        return authorRepository.save(Author.builder().name(name).build());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> getAll() {
        return authorRepository.findAll();
    }
}
