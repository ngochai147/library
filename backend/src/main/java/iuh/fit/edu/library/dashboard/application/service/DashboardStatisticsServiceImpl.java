package iuh.fit.edu.library.dashboard.application.service;

import iuh.fit.edu.library.dashboard.application.mapper.DashboardMapper;
import iuh.fit.edu.library.dashboard.infrastructure.persistence.repository.DashboardBookReadRepository;
import iuh.fit.edu.library.dashboard.infrastructure.persistence.repository.DashboardBorrowRecordReadRepository;
import iuh.fit.edu.library.dashboard.infrastructure.persistence.repository.DashboardUserReadRepository;
import iuh.fit.edu.library.dashboard.infrastructure.persistence.repository.TimeBucketCountProjection;
import iuh.fit.edu.library.dashboard.presentation.dto.response.DashboardOverviewResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TimeSeriesPointResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TopBookResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TopCategoryResponse;
import iuh.fit.edu.library.dashboard.presentation.dto.response.TopStudentResponse;
import iuh.fit.edu.library.shared.exception.BusinessRuleException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Default read-only implementation of {@link DashboardStatisticsService}.
 * Delegates aggregation to the read-model repositories and maps the raw
 * projections to response DTOs via {@link DashboardMapper}.
 */
@Service
@Transactional(readOnly = true)
public class DashboardStatisticsServiceImpl implements DashboardStatisticsService {

    private static final String ROLE_STUDENT = "STUDENT";
    private static final String STATUS_BORROWED = "BORROWED";

    private final DashboardBookReadRepository bookReadRepository;
    private final DashboardUserReadRepository userReadRepository;
    private final DashboardBorrowRecordReadRepository borrowRecordReadRepository;
    private final DashboardMapper dashboardMapper;

    public DashboardStatisticsServiceImpl(DashboardBookReadRepository bookReadRepository,
                                          DashboardUserReadRepository userReadRepository,
                                          DashboardBorrowRecordReadRepository borrowRecordReadRepository,
                                          DashboardMapper dashboardMapper) {
        this.bookReadRepository = bookReadRepository;
        this.userReadRepository = userReadRepository;
        this.borrowRecordReadRepository = borrowRecordReadRepository;
        this.dashboardMapper = dashboardMapper;
    }

    @Override
    public DashboardOverviewResponse getOverview() {
        return DashboardOverviewResponse.builder()
                .totalTitles(bookReadRepository.countTitles())
                .totalBooks(bookReadRepository.sumTotalQuantity())
                .availableBooks(bookReadRepository.sumAvailableQuantity())
                .totalStudents(userReadRepository.countByRole(ROLE_STUDENT))
                .currentlyBorrowed(borrowRecordReadRepository.countByStatus(STATUS_BORROWED))
                .overdue(borrowRecordReadRepository.countOverdue(LocalDateTime.now()))
                .build();
    }

    @Override
    public List<TopBookResponse> getTopBorrowedBooks(int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return dashboardMapper.toTopBookResponses(
                bookReadRepository.findTopBorrowedBooks(pageable));
    }

    @Override
    public List<TopCategoryResponse> getTopCategories(int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return dashboardMapper.toTopCategoryResponses(
                borrowRecordReadRepository.findTopCategories(pageable));
    }

    @Override
    public List<TopStudentResponse> getTopBorrowingStudents(int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return dashboardMapper.toTopStudentResponses(
                borrowRecordReadRepository.findTopBorrowingStudents(pageable));
    }

    @Override
    public List<TimeSeriesPointResponse> getBorrowTimeSeries(LocalDate fromDate,
                                                             LocalDate toDate,
                                                             TimeGranularity granularity) {
        if (fromDate.isAfter(toDate)) {
            throw new BusinessRuleException("fromDate must not be after toDate");
        }
        LocalDateTime from = fromDate.atStartOfDay();
        // Exclusive upper bound at the start of the day after toDate, so the
        // whole of toDate is included.
        LocalDateTime to = toDate.plusDays(1).atStartOfDay();

        List<TimeBucketCountProjection> buckets = granularity == TimeGranularity.MONTH
                ? borrowRecordReadRepository.countBorrowsByMonth(from, to)
                : borrowRecordReadRepository.countBorrowsByDay(from, to);
        return dashboardMapper.toTimeSeriesPointResponses(buckets);
    }
}
