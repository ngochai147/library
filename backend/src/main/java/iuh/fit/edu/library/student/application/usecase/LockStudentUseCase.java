package iuh.fit.edu.library.student.application.usecase;

import iuh.fit.edu.library.student.application.mapper.StudentMapper;
import iuh.fit.edu.library.student.application.service.StudentService;
import iuh.fit.edu.library.student.domain.model.Student;
import iuh.fit.edu.library.student.presentation.dto.response.StudentResponse;
import org.springframework.stereotype.Component;

/**
 * Use case: lock a student account so it can no longer borrow books.
 */
@Component
public class LockStudentUseCase {

    private final StudentService studentService;
    private final StudentMapper studentMapper;

    public LockStudentUseCase(StudentService studentService, StudentMapper studentMapper) {
        this.studentService = studentService;
        this.studentMapper = studentMapper;
    }

    public StudentResponse execute(Long id) {
        Student student = studentService.lockStudent(id);
        return studentMapper.toResponse(student);
    }
}
