package iuh.fit.edu.library.book.application.usecase;

import iuh.fit.edu.library.book.application.mapper.AuthorMapper;
import iuh.fit.edu.library.book.application.service.AuthorService;
import iuh.fit.edu.library.book.presentation.dto.response.AuthorResponse;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Use case: create and list authors.
 */
@Component
public class ManageAuthorUseCase {

    private final AuthorService authorService;
    private final AuthorMapper authorMapper;

    public ManageAuthorUseCase(AuthorService authorService, AuthorMapper authorMapper) {
        this.authorService = authorService;
        this.authorMapper = authorMapper;
    }

    public AuthorResponse create(String name) {
        return authorMapper.toResponse(authorService.create(name));
    }

    public List<AuthorResponse> getAll() {
        return authorService.getAll().stream()
                .map(authorMapper::toResponse)
                .toList();
    }
}
