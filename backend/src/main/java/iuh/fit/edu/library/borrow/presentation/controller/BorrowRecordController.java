package iuh.fit.edu.library.borrow.presentation.controller;

import iuh.fit.edu.library.borrow.application.usecase.GetBorrowRecordUseCase;
import iuh.fit.edu.library.borrow.application.usecase.ListBorrowRecordsUseCase;
import iuh.fit.edu.library.borrow.application.usecase.RenewBorrowUseCase;
import iuh.fit.edu.library.borrow.application.usecase.ReturnBookUseCase;
import iuh.fit.edu.library.borrow.domain.model.BorrowRecordStatus;
import iuh.fit.edu.library.borrow.domain.repository.BorrowStudentRepository;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRecordResponse;
import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;
import iuh.fit.edu.library.shared.response.ApiResponse;
import iuh.fit.edu.library.shared.response.PageResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints for issued borrow records (return, renew and listing).
 */
@RestController
@RequestMapping("/api/borrow-records")
public class BorrowRecordController {

    private static final String ROLE_STUDENT = "ROLE_STUDENT";
    private static final String ROLE_LIBRARIAN = "ROLE_LIBRARIAN";
    private static final String ROLE_ADMIN = "ROLE_ADMIN";

    private final ReturnBookUseCase returnBookUseCase;
    private final RenewBorrowUseCase renewBorrowUseCase;
    private final ListBorrowRecordsUseCase listBorrowRecordsUseCase;
    private final GetBorrowRecordUseCase getBorrowRecordUseCase;
    private final BorrowStudentRepository borrowStudentRepository;

    public BorrowRecordController(ReturnBookUseCase returnBookUseCase,
                                  RenewBorrowUseCase renewBorrowUseCase,
                                  ListBorrowRecordsUseCase listBorrowRecordsUseCase,
                                  GetBorrowRecordUseCase getBorrowRecordUseCase,
                                  BorrowStudentRepository borrowStudentRepository) {
        this.returnBookUseCase = returnBookUseCase;
        this.renewBorrowUseCase = renewBorrowUseCase;
        this.listBorrowRecordsUseCase = listBorrowRecordsUseCase;
        this.getBorrowRecordUseCase = getBorrowRecordUseCase;
        this.borrowStudentRepository = borrowStudentRepository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BorrowRecordResponse>> getById(@PathVariable Long id) {
        BorrowRecordResponse response = getBorrowRecordUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PostMapping("/{id}/return")
    public ResponseEntity<ApiResponse<BorrowRecordResponse>> returnBook(@PathVariable Long id) {
        BorrowRecordResponse response = returnBookUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.ok(response, "Book returned"));
    }

    @PostMapping("/{id}/renew")
    public ResponseEntity<ApiResponse<BorrowRecordResponse>> renew(@PathVariable Long id) {
        BorrowRecordResponse response = renewBorrowUseCase.execute(id);
        return ResponseEntity.ok(ApiResponse.ok(response, "Borrow renewed"));
    }

    /**
     * Lists borrow records by status. Use {@code status} = BORROWED (currently borrowed),
     * RETURNED (returned) or OVERDUE (overdue).
     *
     * <p>Librarians and admins may pass any {@code studentId} (or {@code null} for all
     * students). A plain student caller is always scoped to their own records: the
     * {@code studentId} query parameter is ignored and replaced by the id resolved from
     * the authenticated principal, preventing access to other students' records (IDOR).</p>
     */
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<BorrowRecordResponse>>> list(
            @RequestParam BorrowRecordStatus status,
            @RequestParam(required = false) Long studentId,
            @PageableDefault(size = 20) Pageable pageable,
            Authentication authentication) {
        Long effectiveStudentId = resolveStudentScope(studentId, authentication);
        PageResponse<BorrowRecordResponse> response =
                listBorrowRecordsUseCase.execute(status, effectiveStudentId, pageable);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    /**
     * Resolves which student's records the caller may see. Librarians/admins keep the
     * requested {@code studentId} (null = all). Plain students are forced onto their own id.
     */
    private Long resolveStudentScope(Long requestedStudentId, Authentication authentication) {
        if (authentication == null) {
            return requestedStudentId;
        }
        boolean isPrivileged = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(a -> ROLE_LIBRARIAN.equals(a) || ROLE_ADMIN.equals(a));
        boolean isStudent = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(ROLE_STUDENT::equals);

        if (isStudent && !isPrivileged) {
            String username = authentication.getName();
            return borrowStudentRepository.findIdByUsername(username)
                    .orElseThrow(() -> new ResourceNotFoundException("Student", "username", username));
        }
        return requestedStudentId;
    }
}
