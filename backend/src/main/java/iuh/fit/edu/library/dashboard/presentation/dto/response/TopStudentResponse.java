package iuh.fit.edu.library.dashboard.presentation.dto.response;

import lombok.Builder;
import lombok.Getter;

/**
 * A single entry in the "students who borrow the most" ranking.
 */
@Getter
@Builder
public class TopStudentResponse {

    private final Long studentId;
    private final String fullName;
    private final String studentCode;
    private final long borrowCount;
}
