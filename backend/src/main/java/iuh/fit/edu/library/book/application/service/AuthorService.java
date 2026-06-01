package iuh.fit.edu.library.book.application.service;

import iuh.fit.edu.library.book.domain.model.Author;

import java.util.List;

/**
 * Domain service for managing authors.
 */
public interface AuthorService {

    Author create(String name);

    List<Author> getAll();
}
