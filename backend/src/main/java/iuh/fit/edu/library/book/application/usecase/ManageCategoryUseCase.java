package iuh.fit.edu.library.book.application.usecase;

import iuh.fit.edu.library.book.application.mapper.CategoryMapper;
import iuh.fit.edu.library.book.application.service.CategoryService;
import iuh.fit.edu.library.book.presentation.dto.response.CategoryResponse;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Use case: create and list categories.
 */
@Component
public class ManageCategoryUseCase {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    public ManageCategoryUseCase(CategoryService categoryService, CategoryMapper categoryMapper) {
        this.categoryService = categoryService;
        this.categoryMapper = categoryMapper;
    }

    public CategoryResponse create(String name) {
        return categoryMapper.toResponse(categoryService.create(name));
    }

    public List<CategoryResponse> getAll() {
        return categoryService.getAll().stream()
                .map(categoryMapper::toResponse)
                .toList();
    }
}
