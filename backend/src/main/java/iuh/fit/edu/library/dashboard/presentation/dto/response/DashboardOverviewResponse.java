package iuh.fit.edu.library.dashboard.presentation.dto.response;

import lombok.Builder;
import lombok.Getter;

/**
 * Headline counters shown on the dashboard overview screen.
 */
@Getter
@Builder
public class DashboardOverviewResponse {

    /** Total number of distinct titles in the catalogue. */
    private final long totalTitles;

    /** Total number of physical copies across every title. */
    private final long totalBooks;

    /** Total number of available physical copies right now. */
    private final long availableBooks;

    /** Total number of registered students. */
    private final long totalStudents;

    /** Number of borrow records currently in the borrowed state. */
    private final long currentlyBorrowed;

    /** Number of borrow records that are overdue. */
    private final long overdue;
}
