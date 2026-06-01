package iuh.fit.edu.library.borrow.domain.specification;

/**
 * A single borrow business rule. Implementations evaluate one condition over a
 * {@link BorrowContext} and report a human-readable reason when not satisfied.
 */
public interface BorrowSpecification {

    boolean isSatisfiedBy(BorrowContext context);

    /**
     * @return message describing why the rule failed (used when not satisfied)
     */
    String notSatisfiedReason();
}
