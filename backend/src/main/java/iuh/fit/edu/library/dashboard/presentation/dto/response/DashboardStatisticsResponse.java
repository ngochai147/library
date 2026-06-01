package iuh.fit.edu.library.dashboard.presentation.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

/**
 * Full statistics payload combining headline counters, ranking lists and the
 * borrow time-series for the requested period.
 */
@Getter
@Builder
public class DashboardStatisticsResponse {

    private final DashboardOverviewResponse overview;
    private final List<TopBookResponse> topBooks;
    private final List<TopCategoryResponse> topCategories;
    private final List<TopStudentResponse> topStudents;
    private final List<TimeSeriesPointResponse> borrowTimeSeries;
}
