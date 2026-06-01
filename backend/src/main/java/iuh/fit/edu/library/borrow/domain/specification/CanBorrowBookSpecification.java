package iuh.fit.edu.library.borrow.domain.specification;

import iuh.fit.edu.library.borrow.domain.exception.BorrowConditionNotMetException;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite specification that aggregates every individual borrow rule:
 * {@link StudentIsActiveSpecification}, {@link BookIsAvailableSpecification},
 * {@link NotExceedBorrowLimitSpecification} and {@link HasNoOverdueBookSpecification}.
 *
 * <p>Evaluating all rules together yields a single decision and a combined reason
 * listing every failed condition.</p>
 */
public class CanBorrowBookSpecification implements BorrowSpecification {

    private final List<BorrowSpecification> specifications;
    private String aggregatedReason;

    public CanBorrowBookSpecification() {
        this.specifications = List.of(
                new StudentIsActiveSpecification(),
                new BookIsAvailableSpecification(),
                new NotExceedBorrowLimitSpecification(),
                new HasNoOverdueBookSpecification()
        );
    }

    @Override
    public boolean isSatisfiedBy(BorrowContext context) {
        List<String> reasons = new ArrayList<>();
        for (BorrowSpecification specification : specifications) {
            if (!specification.isSatisfiedBy(context)) {
                reasons.add(specification.notSatisfiedReason());
            }
        }
        this.aggregatedReason = String.join("; ", reasons);
        return reasons.isEmpty();
    }

    @Override
    public String notSatisfiedReason() {
        return aggregatedReason;
    }

    /**
     * Convenience guard: evaluates all rules and throws when any rule fails.
     *
     * @throws BorrowConditionNotMetException if at least one condition is not met
     */
    public void check(BorrowContext context) {
        if (!isSatisfiedBy(context)) {
            throw new BorrowConditionNotMetException(notSatisfiedReason());
        }
    }
}
