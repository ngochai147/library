package iuh.fit.edu.library.borrow.domain.specification;

/**
 * Borrow rule: the student must not currently hold any overdue book.
 */
public class HasNoOverdueBookSpecification implements BorrowSpecification {

    @Override
    public boolean isSatisfiedBy(BorrowContext context) {
        return !context.hasOverdueBook();
    }

    @Override
    public String notSatisfiedReason() {
        return "Student has an overdue book that must be returned first";
    }
}
