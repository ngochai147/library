package iuh.fit.edu.library.dashboard.application.usecase;

import iuh.fit.edu.library.dashboard.application.service.DashboardStatisticsService;
import iuh.fit.edu.library.dashboard.presentation.dto.response.DashboardOverviewResponse;
import org.springframework.stereotype.Component;

/**
 * Use case backing {@code GET /api/dashboard/overview}: returns the headline
 * counters for the dashboard landing area.
 */
@Component
public class GetDashboardOverviewUseCase {

    private final DashboardStatisticsService dashboardStatisticsService;

    public GetDashboardOverviewUseCase(DashboardStatisticsService dashboardStatisticsService) {
        this.dashboardStatisticsService = dashboardStatisticsService;
    }

    public DashboardOverviewResponse execute() {
        return dashboardStatisticsService.getOverview();
    }
}
