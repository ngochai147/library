package iuh.fit.edu.library.student.application.usecase;

import iuh.fit.edu.library.student.application.mapper.StudentMapper;
import iuh.fit.edu.library.student.application.service.StudentService;
import iuh.fit.edu.library.student.domain.model.Student;
import iuh.fit.edu.library.student.presentation.dto.request.UpdateStudentRequest;
import iuh.fit.edu.library.student.presentation.dto.response.StudentResponse;
import org.springframework.stereotype.Component;

/**
 * Use case: update an existing student's editable profile fields.
 */
@Component
public class UpdateStudentUseCase {

    private final StudentService studentService;
    private final StudentMapper studentMapper;

    public UpdateStudentUseCase(StudentService studentService, StudentMapper studentMapper) {
        this.studentService = studentService;
        this.studentMapper = studentMapper;
    }

    public StudentResponse execute(Long id, UpdateStudentRequest request) {
        Student student = studentService.updateStudent(id, request.fullName(), request.email());
        return studentMapper.toResponse(student);
    }
}
