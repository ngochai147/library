package iuh.fit.edu.library.student.application.usecase;

import iuh.fit.edu.library.shared.response.PageResponse;
import iuh.fit.edu.library.student.application.mapper.StudentMapper;
import iuh.fit.edu.library.student.application.service.StudentService;
import iuh.fit.edu.library.student.presentation.dto.response.StudentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

/**
 * Use case: list/search students with pagination.
 */
@Component
public class SearchStudentsUseCase {

    private final StudentService studentService;
    private final StudentMapper studentMapper;

    public SearchStudentsUseCase(StudentService studentService, StudentMapper studentMapper) {
        this.studentService = studentService;
        this.studentMapper = studentMapper;
    }

    public PageResponse<StudentResponse> execute(String keyword, Pageable pageable) {
        Page<StudentResponse> page = studentService
                .searchStudents(keyword, pageable)
                .map(studentMapper::toResponse);
        return PageResponse.of(page);
    }
}
