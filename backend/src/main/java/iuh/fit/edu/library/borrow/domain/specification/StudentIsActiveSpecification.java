package iuh.fit.edu.library.borrow.domain.specification;

/**
 * Borrow rule: the requesting student account must be ACTIVE (not LOCKED).
 */
public class StudentIsActiveSpecification implements BorrowSpecification {

    @Override
    public boolean isSatisfiedBy(BorrowContext context) {
        return context.getStudent() != null && context.getStudent().isActive();
    }

    @Override
    public String notSatisfiedReason() {
        return "Student account is locked or inactive";
    }
}
