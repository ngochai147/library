package iuh.fit.edu.library.location.application.usecase;

import iuh.fit.edu.library.location.application.mapper.BookLocationMapper;
import iuh.fit.edu.library.location.application.service.BookLocationService;
import iuh.fit.edu.library.location.domain.model.BookLocation;
import iuh.fit.edu.library.location.presentation.dto.request.AssignBookLocationRequest;
import iuh.fit.edu.library.location.presentation.dto.response.BookLocationAssignmentResponse;
import org.springframework.stereotype.Service;

/**
 * Use case for assigning an existing location to a book
 * ({@code POST /api/books/{id}/location}).
 */
@Service
public class AssignBookLocationUseCase {

    private final BookLocationService bookLocationService;
    private final BookLocationMapper bookLocationMapper;

    public AssignBookLocationUseCase(BookLocationService bookLocationService,
                                     BookLocationMapper bookLocationMapper) {
        this.bookLocationService = bookLocationService;
        this.bookLocationMapper = bookLocationMapper;
    }

    public BookLocationAssignmentResponse assign(Long bookId, AssignBookLocationRequest request) {
        BookLocation location = bookLocationService.assignToBook(bookId, request.locationId());
        return new BookLocationAssignmentResponse(bookId, bookLocationMapper.toResponse(location));
    }
}
