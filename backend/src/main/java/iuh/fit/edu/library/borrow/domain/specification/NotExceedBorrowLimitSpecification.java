package iuh.fit.edu.library.borrow.domain.specification;

/**
 * Borrow rule: the student's active borrow count must stay below the policy's
 * maximum borrow limit.
 */
public class NotExceedBorrowLimitSpecification implements BorrowSpecification {

    @Override
    public boolean isSatisfiedBy(BorrowContext context) {
        return context.getCurrentActiveBorrowCount() < context.getPolicy().getMaxBorrowLimit();
    }

    @Override
    public String notSatisfiedReason() {
        return "Student has reached the maximum number of borrowed books";
    }
}
