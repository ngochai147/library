package iuh.fit.edu.library.borrow.presentation.controller;

import iuh.fit.edu.library.borrow.application.usecase.ApproveBorrowRequestUseCase;
import iuh.fit.edu.library.borrow.application.usecase.CreateBorrowRequestUseCase;
import iuh.fit.edu.library.borrow.application.usecase.ListBorrowRequestsUseCase;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequestStatus;
import iuh.fit.edu.library.borrow.presentation.dto.request.ApproveBorrowRequestRequest;
import iuh.fit.edu.library.borrow.presentation.dto.request.CreateBorrowRequestRequest;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRecordResponse;
import iuh.fit.edu.library.borrow.presentation.dto.response.BorrowRequestResponse;
import iuh.fit.edu.library.shared.response.ApiResponse;
import iuh.fit.edu.library.shared.response.PageResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints for borrow requests.
 */
@RestController
@RequestMapping("/api/borrow-requests")
public class BorrowRequestController {

    private final CreateBorrowRequestUseCase createBorrowRequestUseCase;
    private final ApproveBorrowRequestUseCase approveBorrowRequestUseCase;
    private final ListBorrowRequestsUseCase listBorrowRequestsUseCase;

    public BorrowRequestController(CreateBorrowRequestUseCase createBorrowRequestUseCase,
                                   ApproveBorrowRequestUseCase approveBorrowRequestUseCase,
                                   ListBorrowRequestsUseCase listBorrowRequestsUseCase) {
        this.createBorrowRequestUseCase = createBorrowRequestUseCase;
        this.approveBorrowRequestUseCase = approveBorrowRequestUseCase;
        this.listBorrowRequestsUseCase = listBorrowRequestsUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BorrowRequestResponse>> create(
            @Valid @RequestBody CreateBorrowRequestRequest request) {
        BorrowRequestResponse response = createBorrowRequestUseCase.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(response, "Borrow request created"));
    }

    /**
     * Lists borrow requests for the librarian approval queue. When {@code status}
     * is omitted the queue defaults to PENDING (requests awaiting approval).
     */
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<BorrowRequestResponse>>> list(
            @RequestParam(required = false) BorrowRequestStatus status,
            @PageableDefault(size = 20) Pageable pageable) {
        BorrowRequestStatus effectiveStatus = (status == null) ? BorrowRequestStatus.PENDING : status;
        PageResponse<BorrowRequestResponse> response =
                listBorrowRequestsUseCase.execute(effectiveStatus, pageable);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<ApiResponse<BorrowRecordResponse>> approve(
            @PathVariable Long id,
            @Valid @RequestBody ApproveBorrowRequestRequest request) {
        BorrowRecordResponse response = approveBorrowRequestUseCase.execute(id, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(response, "Borrow request approved"));
    }
}
