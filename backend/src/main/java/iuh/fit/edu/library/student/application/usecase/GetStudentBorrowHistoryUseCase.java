package iuh.fit.edu.library.student.application.usecase;

import iuh.fit.edu.library.shared.response.PageResponse;
import iuh.fit.edu.library.student.application.mapper.BorrowHistoryMapper;
import iuh.fit.edu.library.student.application.service.StudentService;
import iuh.fit.edu.library.student.presentation.dto.response.BorrowHistoryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

/**
 * Use case: retrieve a student's borrow history (used to review past borrows
 * and track overdue violations).
 */
@Component
public class GetStudentBorrowHistoryUseCase {

    private final StudentService studentService;
    private final BorrowHistoryMapper borrowHistoryMapper;

    public GetStudentBorrowHistoryUseCase(StudentService studentService,
                                          BorrowHistoryMapper borrowHistoryMapper) {
        this.studentService = studentService;
        this.borrowHistoryMapper = borrowHistoryMapper;
    }

    public PageResponse<BorrowHistoryResponse> execute(Long studentId, Pageable pageable) {
        Page<BorrowHistoryResponse> page = studentService
                .getBorrowHistory(studentId, pageable)
                .map(borrowHistoryMapper::toResponse);
        return PageResponse.of(page);
    }
}
