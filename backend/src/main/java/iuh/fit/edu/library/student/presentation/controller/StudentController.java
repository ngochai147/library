package iuh.fit.edu.library.student.presentation.controller;

import iuh.fit.edu.library.shared.response.ApiResponse;
import iuh.fit.edu.library.shared.response.PageResponse;
import iuh.fit.edu.library.student.application.usecase.CreateStudentUseCase;
import iuh.fit.edu.library.student.application.usecase.GetStudentBorrowHistoryUseCase;
import iuh.fit.edu.library.student.application.usecase.GetStudentUseCase;
import iuh.fit.edu.library.student.application.usecase.LockStudentUseCase;
import iuh.fit.edu.library.student.application.usecase.SearchStudentsUseCase;
import iuh.fit.edu.library.student.application.usecase.UnlockStudentUseCase;
import iuh.fit.edu.library.student.application.usecase.UpdateStudentUseCase;
import iuh.fit.edu.library.student.presentation.dto.request.CreateStudentRequest;
import iuh.fit.edu.library.student.presentation.dto.request.UpdateStudentRequest;
import iuh.fit.edu.library.student.presentation.dto.response.BorrowHistoryResponse;
import iuh.fit.edu.library.student.presentation.dto.response.StudentResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints for student management (a librarian/admin responsibility):
 * create/update accounts, lock/unlock, list/search and review a student's
 * borrow history. Every response is wrapped in the shared {@link ApiResponse}.
 */
@RestController
@RequestMapping("/api/students")
@PreAuthorize("hasAnyRole('LIBRARIAN', 'ADMIN')")
public class StudentController {

    private final CreateStudentUseCase createStudentUseCase;
    private final UpdateStudentUseCase updateStudentUseCase;
    private final GetStudentUseCase getStudentUseCase;
    private final SearchStudentsUseCase searchStudentsUseCase;
    private final LockStudentUseCase lockStudentUseCase;
    private final UnlockStudentUseCase unlockStudentUseCase;
    private final GetStudentBorrowHistoryUseCase getStudentBorrowHistoryUseCase;

    public StudentController(CreateStudentUseCase createStudentUseCase,
                            UpdateStudentUseCase updateStudentUseCase,
                            GetStudentUseCase getStudentUseCase,
                            SearchStudentsUseCase searchStudentsUseCase,
                            LockStudentUseCase lockStudentUseCase,
                            UnlockStudentUseCase unlockStudentUseCase,
                            GetStudentBorrowHistoryUseCase getStudentBorrowHistoryUseCase) {
        this.createStudentUseCase = createStudentUseCase;
        this.updateStudentUseCase = updateStudentUseCase;
        this.getStudentUseCase = getStudentUseCase;
        this.searchStudentsUseCase = searchStudentsUseCase;
        this.lockStudentUseCase = lockStudentUseCase;
        this.unlockStudentUseCase = unlockStudentUseCase;
        this.getStudentBorrowHistoryUseCase = getStudentBorrowHistoryUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudentResponse>> createStudent(
            @Valid @RequestBody CreateStudentRequest request) {
        StudentResponse response = createStudentUseCase.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(response, "Student created successfully"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<StudentResponse>>> searchStudents(
            @RequestParam(value = "keyword", required = false) String keyword,
            @PageableDefault(size = 20) Pageable pageable) {
        PageResponse<StudentResponse> response = searchStudentsUseCase.execute(keyword, pageable);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudent(@PathVariable Long id) {
        StudentResponse response = getStudentUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentResponse>> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody UpdateStudentRequest request) {
        StudentResponse response = updateStudentUseCase.execute(id, request);
        return ResponseEntity.ok(ApiResponse.ok(response, "Student updated successfully"));
    }

    @PostMapping("/{id}/lock")
    public ResponseEntity<ApiResponse<StudentResponse>> lockStudent(@PathVariable Long id) {
        StudentResponse response = lockStudentUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.ok(response, "Student locked successfully"));
    }

    @PostMapping("/{id}/unlock")
    public ResponseEntity<ApiResponse<StudentResponse>> unlockStudent(@PathVariable Long id) {
        StudentResponse response = unlockStudentUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.ok(response, "Student unlocked successfully"));
    }

    @GetMapping("/{id}/borrow-history")
    public ResponseEntity<ApiResponse<PageResponse<BorrowHistoryResponse>>> getBorrowHistory(
            @PathVariable Long id,
            @PageableDefault(size = 20) Pageable pageable) {
        PageResponse<BorrowHistoryResponse> response =
                getStudentBorrowHistoryUseCase.execute(id, pageable);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
