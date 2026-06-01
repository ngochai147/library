package iuh.fit.edu.library.borrow.domain.specification;

import iuh.fit.edu.library.borrow.domain.model.BorrowableBook;
import iuh.fit.edu.library.borrow.domain.model.BorrowingStudent;
import iuh.fit.edu.library.borrow.domain.model.LibraryPolicy;

import java.time.Instant;

/**
 * Immutable carrier of all data required to evaluate borrow specifications.
 */
public class BorrowContext {

    private final BorrowingStudent student;
    private final BorrowableBook book;
    private final LibraryPolicy policy;
    private final long currentActiveBorrowCount;
    private final boolean hasOverdueBook;
    private final Instant evaluatedAt;

    public BorrowContext(BorrowingStudent student, BorrowableBook book, LibraryPolicy policy,
                         long currentActiveBorrowCount, boolean hasOverdueBook, Instant evaluatedAt) {
        this.student = student;
        this.book = book;
        this.policy = policy;
        this.currentActiveBorrowCount = currentActiveBorrowCount;
        this.hasOverdueBook = hasOverdueBook;
        this.evaluatedAt = evaluatedAt;
    }

    public BorrowingStudent getStudent() {
        return student;
    }

    public BorrowableBook getBook() {
        return book;
    }

    public LibraryPolicy getPolicy() {
        return policy;
    }

    public long getCurrentActiveBorrowCount() {
        return currentActiveBorrowCount;
    }

    public boolean hasOverdueBook() {
        return hasOverdueBook;
    }

    public Instant getEvaluatedAt() {
        return evaluatedAt;
    }
}
