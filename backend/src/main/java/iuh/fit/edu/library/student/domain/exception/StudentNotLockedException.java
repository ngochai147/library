package iuh.fit.edu.library.student.domain.exception;

import iuh.fit.edu.library.shared.exception.BusinessRuleException;

/**
 * Thrown when attempting to unlock a student account that is not currently
 * locked. Maps to HTTP 409.
 */
public class StudentNotLockedException extends BusinessRuleException {

    public StudentNotLockedException(Long id) {
        super("Student with id = '%s' is not locked".formatted(id));
    }
}
