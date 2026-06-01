package iuh.fit.edu.library.dashboard.application.mapper;

import iuh.fit.edu.library.dashboard.infrastructure.persistence.repository.BookCountProjection;
import iuh.fit.edu.library.dashboard.infrastructure.persistence.repository.CategoryCountProjection;
import iuh.fit.edu.library.dashboard.infrastructure.persistence.repository.StudentCountProjection;
import iuh.fit.edu.library.dashboard.infrastructure.persistence.repository.TimeBucketCountProjection;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TimeSeriesPointResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TopBookResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TopCategoryResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TopStudentResponse;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Maps read-model query projections to the dashboard response DTOs.
 */
@Component
public class DashboardMapper {

    public List<TopBookResponse> toTopBookResponses(List<BookCountProjection> projections) {
        return projections.stream()
                .map(projection -> TopBookResponse.builder()
                        .bookId(projection.getBookId())
                        .title(projection.getTitle())
                        .borrowCount(projection.getBorrowCount())
                        .build())
                .toList();
    }

    public List<TopCategoryResponse> toTopCategoryResponses(List<CategoryCountProjection> projections) {
        return projections.stream()
                .map(projection -> TopCategoryResponse.builder()
                        .categoryId(projection.getCategoryId())
                        .name(projection.getName())
                        .borrowCount(projection.getBorrowCount())
                        .build())
                .toList();
    }

    public List<TopStudentResponse> toTopStudentResponses(List<StudentCountProjection> projections) {
        return projections.stream()
                .map(projection -> TopStudentResponse.builder()
                        .studentId(projection.getStudentId())
                        .fullName(projection.getFullName())
                        .studentCode(projection.getStudentCode())
                        .borrowCount(projection.getBorrowCount())
                        .build())
                .toList();
    }

    public List<TimeSeriesPointResponse> toTimeSeriesPointResponses(
            List<TimeBucketCountProjection> projections) {
        return projections.stream()
                .map(projection -> TimeSeriesPointResponse.builder()
                        .period(projection.getBucket())
                        .borrowCount(projection.getBorrowCount())
                        .build())
                .toList();
    }
}
