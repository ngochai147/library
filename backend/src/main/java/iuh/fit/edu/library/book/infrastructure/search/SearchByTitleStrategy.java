package iuh.fit.edu.library.book.infrastructure.search;

import iuh.fit.edu.library.book.domain.model.SearchType;
import iuh.fit.edu.library.book.infrastructure.persistence.entity.BookEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Searches books whose title contains the keyword (case-insensitive).
 */
@Component
public class SearchByTitleStrategy implements BookSearchStrategy {

    @Override
    public SearchType getSearchType() {
        return SearchType.TITLE;
    }

    @Override
    public Specification<BookEntity> buildSpecification(String keyword) {
        String pattern = "%" + keyword.toLowerCase() + "%";
        return (root, query, builder) ->
                builder.like(builder.lower(root.get("title")), pattern);
    }
}
