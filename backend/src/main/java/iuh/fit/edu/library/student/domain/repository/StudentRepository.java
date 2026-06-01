package iuh.fit.edu.library.student.domain.repository;

import iuh.fit.edu.library.student.domain.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Domain-level abstraction for persisting and querying {@link Student}
 * accounts (rows in {@code users} with role {@code STUDENT}). The application
 * layer depends only on this interface; the concrete JPA-backed
 * implementation lives in the infrastructure layer.
 */
public interface StudentRepository {

    Student save(Student student);

    Optional<Student> findById(Long id);

    /**
     * @param keyword optional case-insensitive filter applied to full name,
     *                email, username and student code; {@code null}/blank
     *                returns all students.
     * @return a page of students (role {@code STUDENT}) matching the keyword.
     */
    Page<Student> search(String keyword, Pageable pageable);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByStudentCode(String studentCode);

    /**
     * @return {@code true} when the given id refers to an existing student
     * account (role {@code STUDENT}).
     */
    boolean existsStudentById(Long id);
}
