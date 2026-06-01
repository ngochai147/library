package iuh.fit.edu.library.student.domain.exception;

import iuh.fit.edu.library.shared.exception.BusinessRuleException;

/**
 * Thrown when creating or updating a student would collide with an existing
 * unique value (email, username or student code). Maps to HTTP 409.
 */
public class StudentAlreadyExistsException extends BusinessRuleException {

    public StudentAlreadyExistsException(String field, String value) {
        super("Student already exists with %s = '%s'".formatted(field, value));
    }
}
