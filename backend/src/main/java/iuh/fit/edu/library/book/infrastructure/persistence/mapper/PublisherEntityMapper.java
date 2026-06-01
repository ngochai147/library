package iuh.fit.edu.library.book.infrastructure.persistence.mapper;

import iuh.fit.edu.library.book.domain.model.Publisher;
import iuh.fit.edu.library.book.infrastructure.persistence.entity.PublisherEntity;
import org.springframework.stereotype.Component;

/**
 * Converts between {@link PublisherEntity} (persistence) and {@link Publisher} (domain).
 */
@Component
public class PublisherEntityMapper {

    public Publisher toDomain(PublisherEntity entity) {
        if (entity == null) {
            return null;
        }
        return Publisher.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }

    public PublisherEntity toEntity(Publisher publisher) {
        if (publisher == null) {
            return null;
        }
        return PublisherEntity.builder()
                .id(publisher.getId())
                .name(publisher.getName())
                .build();
    }
}
