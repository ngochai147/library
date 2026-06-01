package iuh.fit.edu.library.student.application.usecase;

import iuh.fit.edu.library.student.application.mapper.StudentMapper;
import iuh.fit.edu.library.student.application.service.StudentService;
import iuh.fit.edu.library.student.domain.model.Student;
import iuh.fit.edu.library.student.presentation.dto.response.StudentResponse;
import org.springframework.stereotype.Component;

/**
 * Use case: fetch a single student by id.
 */
@Component
public class GetStudentUseCase {

    private final StudentService studentService;
    private final StudentMapper studentMapper;

    public GetStudentUseCase(StudentService studentService, StudentMapper studentMapper) {
        this.studentService = studentService;
        this.studentMapper = studentMapper;
    }

    public StudentResponse execute(Long id) {
        Student student = studentService.getStudentById(id);
        return studentMapper.toResponse(student);
    }
}
