package iuh.fit.edu.library.borrow.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * JPA entity mapped to the {@code library_policies} table, read by the borrow
 * module to obtain the active borrowing limits.
 */
@Entity
@Table(name = "library_policies")
public class LibraryPolicyEntity {

    @Id
    private Long id;

    @Column(name = "max_borrow_limit", nullable = false)
    private int maxBorrowLimit;

    @Column(name = "borrow_duration_days", nullable = false)
    private int borrowDurationDays;

    @Column(name = "max_renew", nullable = false)
    private int maxRenew;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getMaxBorrowLimit() {
        return maxBorrowLimit;
    }

    public void setMaxBorrowLimit(int maxBorrowLimit) {
        this.maxBorrowLimit = maxBorrowLimit;
    }

    public int getBorrowDurationDays() {
        return borrowDurationDays;
    }

    public void setBorrowDurationDays(int borrowDurationDays) {
        this.borrowDurationDays = borrowDurationDays;
    }

    public int getMaxRenew() {
        return maxRenew;
    }

    public void setMaxRenew(int maxRenew) {
        this.maxRenew = maxRenew;
    }
}
