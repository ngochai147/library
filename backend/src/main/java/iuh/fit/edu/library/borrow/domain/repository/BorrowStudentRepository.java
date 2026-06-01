package iuh.fit.edu.library.borrow.domain.repository;

import iuh.fit.edu.library.borrow.domain.model.BorrowingStudent;

import java.util.Optional;

/**
 * Read abstraction exposing only the student data the borrow module needs
 * to evaluate borrow eligibility.
 */
public interface BorrowStudentRepository {

    Optional<BorrowingStudent> findById(Long studentId);

    /**
     * Resolves the login username (STOMP principal / JWT subject) of a student
     * so per-user realtime notifications can be addressed.
     *
     * @param studentId the student's user id
     * @return the username, or empty if the student no longer exists
     */
    Optional<String> findUsernameById(Long studentId);

    /**
     * Resolves a student's user id from their login username (the authenticated
     * principal). Used to scope borrow-record listings to the caller and prevent
     * one student from reading another student's records.
     *
     * @param username the login username
     * @return the student's user id, or empty if no such user exists
     */
    Optional<Long> findIdByUsername(String username);
}
