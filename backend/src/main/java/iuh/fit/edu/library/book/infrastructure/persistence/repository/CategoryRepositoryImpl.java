package iuh.fit.edu.library.book.infrastructure.persistence.repository;

import iuh.fit.edu.library.book.domain.model.Category;
import iuh.fit.edu.library.book.domain.repository.CategoryRepository;
import iuh.fit.edu.library.book.infrastructure.persistence.mapper.CategoryEntityMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Adapter implementing the domain {@link CategoryRepository} on top of Spring Data JPA.
 */
@Repository
public class CategoryRepositoryImpl implements CategoryRepository {

    private final CategoryJpaRepository categoryJpaRepository;
    private final CategoryEntityMapper categoryEntityMapper;

    public CategoryRepositoryImpl(CategoryJpaRepository categoryJpaRepository,
                                  CategoryEntityMapper categoryEntityMapper) {
        this.categoryJpaRepository = categoryJpaRepository;
        this.categoryEntityMapper = categoryEntityMapper;
    }

    @Override
    public Category save(Category category) {
        return categoryEntityMapper.toDomain(
                categoryJpaRepository.save(categoryEntityMapper.toEntity(category)));
    }

    @Override
    public Optional<Category> findById(Long id) {
        return categoryJpaRepository.findById(id).map(categoryEntityMapper::toDomain);
    }

    @Override
    public boolean existsById(Long id) {
        return categoryJpaRepository.existsById(id);
    }

    @Override
    public List<Category> findAll() {
        return categoryJpaRepository.findAll().stream()
                .map(categoryEntityMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        categoryJpaRepository.deleteById(id);
    }
}
