package iuh.fit.edu.library.book.infrastructure.search;

import iuh.fit.edu.library.book.domain.model.SearchType;
import iuh.fit.edu.library.book.infrastructure.persistence.entity.BookEntity;
import org.springframework.data.jpa.domain.Specification;

/**
 * Strategy contract for building a book search predicate from a keyword.
 * Each implementation searches a single dimension (title, author, ...).
 */
public interface BookSearchStrategy {

    /**
     * @return the search dimension this strategy handles.
     */
    SearchType getSearchType();

    /**
     * Build a JPA {@link Specification} matching {@code keyword} for this dimension.
     */
    Specification<BookEntity> buildSpecification(String keyword);
}
