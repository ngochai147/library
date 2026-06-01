package iuh.fit.edu.library.student.domain.exception;

import iuh.fit.edu.library.shared.exception.BusinessRuleException;

/**
 * Thrown when attempting to lock a student account that is already locked.
 * Maps to HTTP 409.
 */
public class StudentAlreadyLockedException extends BusinessRuleException {

    public StudentAlreadyLockedException(Long id) {
        super("Student with id = '%s' is already locked".formatted(id));
    }
}
