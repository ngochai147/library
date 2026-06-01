package iuh.fit.edu.library.dashboard.presentation.controller;

import iuh.fit.edu.library.dashboard.application.usecase.GetDashboardOverviewUseCase;
import iuh.fit.edu.library.dashboard.application.usecase.GetDashboardStatisticsUseCase;
import iuh.fit.edu.library.dashboard.presentation.dto.request.DashboardStatisticsRequest;
import iuh.fit.edu.library.dashboard.presentation.dto.response.DashboardOverviewResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.DashboardStatisticsResponse;
import iuh.fit.edu.library.shared.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints for library dashboard statistics. Read-only; every response
 * is wrapped in the shared {@link ApiResponse} envelope.
 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final GetDashboardOverviewUseCase getDashboardOverviewUseCase;
    private final GetDashboardStatisticsUseCase getDashboardStatisticsUseCase;

    public DashboardController(GetDashboardOverviewUseCase getDashboardOverviewUseCase,
                              GetDashboardStatisticsUseCase getDashboardStatisticsUseCase) {
        this.getDashboardOverviewUseCase = getDashboardOverviewUseCase;
        this.getDashboardStatisticsUseCase = getDashboardStatisticsUseCase;
    }

    /**
     * Headline counters: total titles, total/available copies, total students,
     * currently borrowed and overdue counts.
     */
    @GetMapping("/overview")
    public ApiResponse<DashboardOverviewResponse> getOverview() {
        return ApiResponse.ok(getDashboardOverviewUseCase.execute());
    }

    /**
     * Full statistics: overview plus most-borrowed books, most-read categories,
     * top borrowing students and the borrow time-series for the period.
     */
    @GetMapping("/statistics")
    public ApiResponse<DashboardStatisticsResponse> getStatistics(
            @Valid @ModelAttribute DashboardStatisticsRequest request) {
        return ApiResponse.ok(getDashboardStatisticsUseCase.execute(request));
    }
}
