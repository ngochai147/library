package iuh.fit.edu.library.borrow.domain.model;

/**
 * Read-model of the active library borrowing policy.
 * Pure business object: no Spring/JPA dependency.
 */
public class LibraryPolicy {

    private Long id;
    private int maxBorrowLimit;
    private int borrowDurationDays;
    private int maxRenew;

    public LibraryPolicy() {
    }

    public LibraryPolicy(Long id, int maxBorrowLimit, int borrowDurationDays, int maxRenew) {
        this.id = id;
        this.maxBorrowLimit = maxBorrowLimit;
        this.borrowDurationDays = borrowDurationDays;
        this.maxRenew = maxRenew;
    }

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
