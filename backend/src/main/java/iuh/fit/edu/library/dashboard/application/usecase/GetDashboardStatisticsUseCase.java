package iuh.fit.edu.library.dashboard.application.usecase;

import iuh.fit.edu.library.dashboard.application.service.DashboardStatisticsService;
import iuh.fit.edu.library.dashboard.application.service.TimeGranularity;
import iuh.fit.edu.library.dashboard.presentation.dto.request.DashboardStatisticsRequest;
import iuh.fit.edu.library.dashboard.presentation.dto.response.DashboardStatisticsResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Use case backing {@code GET /api/dashboard/statistics}: assembles the full
 * statistics payload (overview, rankings and borrow time-series), applying
 * default values for any query parameter the caller omitted.
 */
@Component
public class GetDashboardStatisticsUseCase {

    private static final int DEFAULT_TOP_LIMIT = 5;
    private static final int DEFAULT_TIME_SERIES_DAYS = 30;
    private static final TimeGranularity DEFAULT_GRANULARITY = TimeGranularity.DAY;

    private final DashboardStatisticsService dashboardStatisticsService;

    public GetDashboardStatisticsUseCase(DashboardStatisticsService dashboardStatisticsService) {
        this.dashboardStatisticsService = dashboardStatisticsService;
    }

    public DashboardStatisticsResponse execute(DashboardStatisticsRequest request) {
        int topLimit = request.getTopLimit() != null ? request.getTopLimit() : DEFAULT_TOP_LIMIT;
        TimeGranularity granularity = request.getGranularity() != null
                ? request.getGranularity()
                : DEFAULT_GRANULARITY;

        LocalDate toDate = request.getToDate() != null ? request.getToDate() : LocalDate.now();
        LocalDate fromDate = request.getFromDate() != null
                ? request.getFromDate()
                : toDate.minusDays(DEFAULT_TIME_SERIES_DAYS);

        return DashboardStatisticsResponse.builder()
                .overview(dashboardStatisticsService.getOverview())
                .topBooks(dashboardStatisticsService.getTopBorrowedBooks(topLimit))
                .topCategories(dashboardStatisticsService.getTopCategories(topLimit))
                .topStudents(dashboardStatisticsService.getTopBorrowingStudents(topLimit))
                .borrowTimeSeries(
                        dashboardStatisticsService.getBorrowTimeSeries(fromDate, toDate, granularity))
                .build();
    }
}
