package iuh.fit.edu.library.book.application.mapper;

import iuh.fit.edu.library.book.domain.model.Publisher;
import iuh.fit.edu.library.book.presentation.dto.response.PublisherResponse;
import org.springframework.stereotype.Component;

/**
 * Maps {@link Publisher} domain models to presentation DTOs.
 */
@Component
public class PublisherMapper {

    public PublisherResponse toResponse(Publisher publisher) {
        if (publisher == null) {
            return null;
        }
        return new PublisherResponse(publisher.getId(), publisher.getName());
    }
}
