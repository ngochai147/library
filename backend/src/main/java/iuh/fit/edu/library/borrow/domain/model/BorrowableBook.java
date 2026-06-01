package iuh.fit.edu.library.borrow.domain.model;

/**
 * Read-model of the book data the borrow module needs to evaluate borrow rules
 * and adjust availability. Pure business object: no Spring/JPA dependency.
 */
public class BorrowableBook {

    private Long id;
    private int availableQuantity;
    private boolean available;

    public BorrowableBook() {
    }

    public BorrowableBook(Long id, int availableQuantity, boolean available) {
        this.id = id;
        this.availableQuantity = availableQuantity;
        this.available = available;
    }

    public boolean hasAvailableCopy() {
        return available && availableQuantity > 0;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
