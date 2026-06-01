package iuh.fit.edu.library.book.infrastructure.persistence.mapper;

import iuh.fit.edu.library.book.domain.model.Author;
import iuh.fit.edu.library.book.infrastructure.persistence.entity.AuthorEntity;
import org.springframework.stereotype.Component;

/**
 * Converts between {@link AuthorEntity} (persistence) and {@link Author} (domain).
 */
@Component
public class AuthorEntityMapper {

    public Author toDomain(AuthorEntity entity) {
        if (entity == null) {
            return null;
        }
        return Author.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }

    public AuthorEntity toEntity(Author author) {
        if (author == null) {
            return null;
        }
        return AuthorEntity.builder()
                .id(author.getId())
                .name(author.getName())
                .build();
    }
}
