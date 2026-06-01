package iuh.fit.edu.library.borrow.domain.specification;

/**
 * Borrow rule: the book must be AVAILABLE and have at least one free copy.
 */
public class BookIsAvailableSpecification implements BorrowSpecification {

    @Override
    public boolean isSatisfiedBy(BorrowContext context) {
        return context.getBook() != null && context.getBook().hasAvailableCopy();
    }

    @Override
    public String notSatisfiedReason() {
        return "Book is not available or out of stock";
    }
}
