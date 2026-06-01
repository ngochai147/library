package iuh.fit.edu.library.dashboard.presentation.dto.response;

import lombok.Builder;
import lombok.Getter;

/**
 * A single point in a borrow time-series: a period label and its borrow count.
 */
@Getter
@Builder
public class TimeSeriesPointResponse {

    /** Period label, e.g. {@code 2026-05-30} for a day or {@code 2026-05} for a month. */
    private final String period;

    private final long borrowCount;
}
