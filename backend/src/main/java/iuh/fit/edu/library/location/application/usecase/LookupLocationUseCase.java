package iuh.fit.edu.library.location.application.usecase;

import iuh.fit.edu.library.location.application.mapper.BookLocationMapper;
import iuh.fit.edu.library.location.application.service.BookLocationService;
import iuh.fit.edu.library.location.presentation.dto.response.BookLocationResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Use case for looking up book locations (the read side of CRUD) and for
 * deleting a location.
 */
@Service
public class LookupLocationUseCase {

    private final BookLocationService bookLocationService;
    private final BookLocationMapper bookLocationMapper;

    public LookupLocationUseCase(BookLocationService bookLocationService,
                                 BookLocationMapper bookLocationMapper) {
        this.bookLocationService = bookLocationService;
        this.bookLocationMapper = bookLocationMapper;
    }

    public BookLocationResponse getById(Long id) {
        return bookLocationMapper.toResponse(bookLocationService.getById(id));
    }

    public List<BookLocationResponse> getAll() {
        return bookLocationService.getAll().stream()
                .map(bookLocationMapper::toResponse)
                .toList();
    }

    public void delete(Long id) {
        bookLocationService.delete(id);
    }
}
