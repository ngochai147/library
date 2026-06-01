package iuh.fit.edu.library.book.application.service;

import iuh.fit.edu.library.book.domain.model.Publisher;

import java.util.List;

/**
 * Domain service for managing publishers.
 */
public interface PublisherService {

    Publisher create(String name);

    List<Publisher> getAll();
}
