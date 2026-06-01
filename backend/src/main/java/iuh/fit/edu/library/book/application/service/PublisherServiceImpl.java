package iuh.fit.edu.library.book.application.service;

import iuh.fit.edu.library.book.domain.model.Publisher;
import iuh.fit.edu.library.book.domain.repository.PublisherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Default {@link PublisherService} implementation.
 */
@Service
@Transactional
public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository publisherRepository;

    public PublisherServiceImpl(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    @Override
    public Publisher create(String name) {
        return publisherRepository.save(Publisher.builder().name(name).build());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Publisher> getAll() {
        return publisherRepository.findAll();
    }
}
