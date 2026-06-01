package iuh.fit.edu.library.location.infrastructure.persistence.repository;

import iuh.fit.edu.library.location.domain.model.BookLocation;
import iuh.fit.edu.library.location.infrastructure.persistence.entity.BookLocationEntity;
import org.springframework.stereotype.Component;

/**
 * Maps between the {@link BookLocation} domain model and the
 * {@link BookLocationEntity} JPA entity. Keeps persistence concerns out of the
 * domain layer.
 */
@Component
public class BookLocationEntityMapper {

    public BookLocation toDomain(BookLocationEntity entity) {
        if (entity == null) {
            return null;
        }
        return new BookLocation(
                entity.getId(),
                entity.getArea(),
                entity.getShelf(),
                entity.getLevel(),
                entity.getCell());
    }

    public BookLocationEntity toEntity(BookLocation model) {
        if (model == null) {
            return null;
        }
        return BookLocationEntity.builder()
                .id(model.getId())
                .area(model.getArea())
                .shelf(model.getShelf())
                .level(model.getLevel())
                .cell(model.getCell())
                .build();
    }
}
