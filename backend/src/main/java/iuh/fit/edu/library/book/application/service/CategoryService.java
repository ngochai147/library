package iuh.fit.edu.library.book.application.service;

import iuh.fit.edu.library.book.domain.model.Category;

import java.util.List;

/**
 * Domain service for managing categories.
 */
public interface CategoryService {

    Category create(String name);

    List<Category> getAll();
}
