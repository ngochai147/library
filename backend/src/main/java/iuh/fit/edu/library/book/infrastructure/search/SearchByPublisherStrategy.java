package iuh.fit.edu.library.book.infrastructure.search;

import iuh.fit.edu.library.book.domain.model.SearchType;
import iuh.fit.edu.library.book.infrastructure.persistence.entity.BookEntity;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

/**
 * Searches books whose publisher name contains the keyword (case-insensitive).
 */
@Component
public class SearchByPublisherStrategy implements BookSearchStrategy {

    @Override
    public SearchType getSearchType() {
        return SearchType.PUBLISHER;
    }

    @Override
    public Specification<BookEntity> buildSpecification(String keyword) {
        String pattern = "%" + keyword.toLowerCase() + "%";
        return (root, query, builder) ->
                builder.like(builder.lower(root.join("publisher", JoinType.LEFT).get("name")), pattern);
    }
}
