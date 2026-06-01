package iuh.fit.edu.library.student.application.mapper;

import iuh.fit.edu.library.student.domain.model.Student;
import iuh.fit.edu.library.student.domain.model.StudentStatus;
import iuh.fit.edu.library.student.presentation.dto.request.CreateStudentRequest;
import iuh.fit.edu.library.student.presentation.dto.response.StudentResponse;
import org.springframework.stereotype.Component;

/**
 * Maps between {@link Student} domain objects and the student DTOs exposed
 * by the presentation layer.
 */
@Component
public class StudentMapper {

    /**
     * Builds a brand-new {@link Student} domain object from a create request.
     * The account starts in {@link StudentStatus#ACTIVE}. The encoded password
     * is supplied by the service layer.
     *
     * @param request         validated create payload.
     * @param encodedPassword already-encoded password to persist.
     * @return a new student ready to be saved.
     */
    public Student toDomain(CreateStudentRequest request, String encodedPassword) {
        Student student = new Student();
        student.setFullName(request.fullName());
        student.setEmail(request.email());
        student.setUsername(request.username());
        student.setStudentCode(request.studentCode());
        student.setStatus(StudentStatus.ACTIVE);
        student.setEncodedPassword(encodedPassword);
        return student;
    }

    public StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFullName(),
                student.getEmail(),
                student.getUsername(),
                student.getStudentCode(),
                student.getStatus() != null ? student.getStatus().name() : null,
                student.getCreatedAt());
    }
}
