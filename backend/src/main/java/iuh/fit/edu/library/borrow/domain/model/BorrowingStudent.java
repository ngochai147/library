package iuh.fit.edu.library.borrow.domain.model;

/**
 * Read-model of the student data the borrow module needs to evaluate borrow rules.
 * Pure business object: no Spring/JPA dependency.
 */
public class BorrowingStudent {

    private Long id;
    private boolean active;

    public BorrowingStudent() {
    }

    public BorrowingStudent(Long id, boolean active) {
        this.id = id;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
