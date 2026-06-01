package iuh.fit.edu.library.book.application.usecase;

import iuh.fit.edu.library.book.application.mapper.PublisherMapper;
import iuh.fit.edu.library.book.application.service.PublisherService;
import iuh.fit.edu.library.book.presentation.dto.response.PublisherResponse;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Use case: create and list publishers.
 */
@Component
public class ManagePublisherUseCase {

    private final PublisherService publisherService;
    private final PublisherMapper publisherMapper;

    public ManagePublisherUseCase(PublisherService publisherService, PublisherMapper publisherMapper) {
        this.publisherService = publisherService;
        this.publisherMapper = publisherMapper;
    }

    public PublisherResponse create(String name) {
        return publisherMapper.toResponse(publisherService.create(name));
    }

    public List<PublisherResponse> getAll() {
        return publisherService.getAll().stream()
                .map(publisherMapper::toResponse)
                .toList();
    }
}
