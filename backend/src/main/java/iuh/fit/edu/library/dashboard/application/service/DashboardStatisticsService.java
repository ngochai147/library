package iuh.fit.edu.library.dashboard.application.service;

import iuh.fit.edu.library.dashboard.presentation.dto.response.DashboardOverviewResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TimeSeriesPointResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TopBookResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TopCategoryResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TopStudentResponse;

import java.time.LocalDate;
import java.util.List;

/**
 * Application service exposing the read-model aggregations that back the
 * dashboard. Implementations are read-only and never mutate state.
 */
public interface DashboardStatisticsService {

    DashboardOverviewResponse getOverview();

    List<TopBookResponse> getTopBorrowedBooks(int limit);

    List<TopCategoryResponse> getTopCategories(int limit);

    List<TopStudentResponse> getTopBorrowingStudents(int limit);

    List<TimeSeriesPointResponse> getBorrowTimeSeries(LocalDate fromDate,
                                                      LocalDate toDate,
                                                      TimeGranularity granularity);
}
