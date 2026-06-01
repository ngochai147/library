package iuh.fit.edu.library.dashboard.presentation.dto.request;

import iuh.fit.edu.library.dashboard.application.service.TimeGranularity;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * Query parameters for {@code GET /api/dashboard/statistics}. All fields are
 * optional; the service supplies sensible defaults when they are absent.
 */
@Getter
@Setter
public class DashboardStatisticsRequest {

    /** Inclusive start date of the time-series window. */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fromDate;

    /** Inclusive end date of the time-series window. */
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate toDate;

    /** Bucket size for the time-series; defaults to {@link TimeGranularity#DAY}. */
    private TimeGranularity granularity;

    /** Number of rows to return in each ranking list. */
    @Min(1)
    @Max(50)
    private Integer topLimit;
}
