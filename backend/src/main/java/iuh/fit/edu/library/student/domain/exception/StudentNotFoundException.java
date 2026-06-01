package iuh.fit.edu.library.student.domain.exception;

import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;

/**
 * Thrown when a student account cannot be located. Maps to HTTP 404 via the
 * shared {@code GlobalExceptionHandler}.
 */
public class StudentNotFoundException extends ResourceNotFoundException {

    public StudentNotFoundException(Long id) {
        super("Student", "id", id);
    }
}
