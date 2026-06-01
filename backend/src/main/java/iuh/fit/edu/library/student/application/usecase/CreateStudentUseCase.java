package iuh.fit.edu.library.student.application.usecase;

import iuh.fit.edu.library.student.application.mapper.StudentMapper;
import iuh.fit.edu.library.student.application.service.StudentService;
import iuh.fit.edu.library.student.domain.model.Student;
import iuh.fit.edu.library.student.presentation.dto.request.CreateStudentRequest;
import iuh.fit.edu.library.student.presentation.dto.response.StudentResponse;
import org.springframework.stereotype.Component;

/**
 * Use case: register a new student account.
 */
@Component
public class CreateStudentUseCase {

    private final StudentService studentService;
    private final StudentMapper studentMapper;

    public CreateStudentUseCase(StudentService studentService, StudentMapper studentMapper) {
        this.studentService = studentService;
        this.studentMapper = studentMapper;
    }

    public StudentResponse execute(CreateStudentRequest request) {
        Student student = studentService.createStudent(
                request.fullName(),
                request.email(),
                request.username(),
                request.password(),
                request.studentCode());
        return studentMapper.toResponse(student);
    }
}
