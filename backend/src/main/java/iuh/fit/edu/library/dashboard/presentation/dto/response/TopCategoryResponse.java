package iuh.fit.edu.library.dashboard.presentation.dto.response;

import lombok.Builder;
import lombok.Getter;

/**
 * A single entry in the "most read categories" ranking.
 */
@Getter
@Builder
public class TopCategoryResponse {

    private final Long categoryId;
    private final String name;
    private final long borrowCount;
}
