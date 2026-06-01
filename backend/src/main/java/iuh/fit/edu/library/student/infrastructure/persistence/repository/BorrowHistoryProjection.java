package iuh.fit.edu.library.student.infrastructure.persistence.repository;

import java.time.LocalDateTime;

/**
 * Spring Data projection used to assemble a borrow history item together with
 * its book title in a single query against {@code borrow_records} joined with
 * {@code books}.
 */
public interface BorrowHistoryProjection {

    Long getRecordId();

    Long getBookId();

    String getBookTitle();

    LocalDateTime getBorrowedAt();

    LocalDateTime getDueAt();

    LocalDateTime getReturnedAt();

    String getStatus();

    Integer getRenewCount();
}
