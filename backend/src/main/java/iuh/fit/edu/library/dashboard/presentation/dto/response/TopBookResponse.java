package iuh.fit.edu.library.dashboard.presentation.dto.response;

import lombok.Builder;
import lombok.Getter;

/**
 * A single entry in the "most borrowed books" ranking.
 */
@Getter
@Builder
public class TopBookResponse {

    private final Long bookId;
    private final String title;
    private final long borrowCount;
}
