package iuh.fit.edu.library.book.infrastructure.search;

import iuh.fit.edu.library.book.domain.model.SearchType;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Resolves the {@link BookSearchStrategy} matching a {@link SearchType}.
 * All strategies are auto-discovered through Spring component scanning.
 */
@Component
public class BookSearchStrategyFactory {

    private final Map<SearchType, BookSearchStrategy> strategies = new EnumMap<>(SearchType.class);

    public BookSearchStrategyFactory(List<BookSearchStrategy> availableStrategies) {
        for (BookSearchStrategy strategy : availableStrategies) {
            strategies.put(strategy.getSearchType(), strategy);
        }
    }

    /**
     * @return the strategy for {@code searchType}, defaulting to title search
     * when {@code searchType} is {@code null}.
     */
    public BookSearchStrategy resolve(SearchType searchType) {
        SearchType effectiveType = searchType != null ? searchType : SearchType.TITLE;
        return strategies.get(effectiveType);
    }
}
