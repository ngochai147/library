package iuh.fit.edu.library.book.application.mapper;

import iuh.fit.edu.library.book.domain.model.Author;
import iuh.fit.edu.library.book.presentation.dto.response.AuthorResponse;
import org.springframework.stereotype.Component;

/**
 * Maps {@link Author} domain models to presentation DTOs.
 */
@Component
public class AuthorMapper {

    public AuthorResponse toResponse(Author author) {
        if (author == null) {
            return null;
        }
        return new AuthorResponse(author.getId(), author.getName());
    }
}
