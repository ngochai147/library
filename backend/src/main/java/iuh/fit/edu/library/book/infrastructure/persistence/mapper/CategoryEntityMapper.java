package iuh.fit.edu.library.book.infrastructure.persistence.mapper;

import iuh.fit.edu.library.book.domain.model.Category;
import iuh.fit.edu.library.book.infrastructure.persistence.entity.CategoryEntity;
import org.springframework.stereotype.Component;

/**
 * Converts between {@link CategoryEntity} (persistence) and {@link Category} (domain).
 */
@Component
public class CategoryEntityMapper {

    public Category toDomain(CategoryEntity entity) {
        if (entity == null) {
            return null;
        }
        return Category.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }

    public CategoryEntity toEntity(Category category) {
        if (category == null) {
            return null;
        }
        return CategoryEntity.builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }
}
