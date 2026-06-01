package iuh.fit.edu.library.book.application.mapper;

import iuh.fit.edu.library.book.domain.model.Category;
import iuh.fit.edu.library.book.presentation.dto.response.CategoryResponse;
import org.springframework.stereotype.Component;

/**
 * Maps {@link Category} domain models to presentation DTOs.
 */
@Component
public class CategoryMapper {

    public CategoryResponse toResponse(Category category) {
        if (category == null) {
            return null;
        }
        return new CategoryResponse(category.getId(), category.getName());
    }
}
