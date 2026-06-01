package iuh.fit.edu.library.student.application.service;

import iuh.fit.edu.library.student.domain.model.BorrowHistoryItem;
import iuh.fit.edu.library.student.domain.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Application service encapsulating student-management business operations:
 * creation, profile update, account locking/unlocking and borrow-history
 * lookup. Use cases delegate to this service, which in turn talks to the
 * domain repositories.
 */
public interface StudentService {

    Student createStudent(String fullName, String email, String username,
                          String rawPassword, String studentCode);

    Student updateStudent(Long id, String fullName, String email);

    Student getStudentById(Long id);

    Page<Student> searchStudents(String keyword, Pageable pageable);

    Student lockStudent(Long id);

    Student unlockStudent(Long id);

    Page<BorrowHistoryItem> getBorrowHistory(Long studentId, Pageable pageable);
}
