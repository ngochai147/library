package iuh.fit.edu.library.location.application.usecase;

import iuh.fit.edu.library.location.application.mapper.BookLocationMapper;
import iuh.fit.edu.library.location.application.service.BookLocationService;
import iuh.fit.edu.library.location.domain.model.BookLocation;
import iuh.fit.edu.library.location.presentation.dto.request.CreateBookLocationRequest;
import iuh.fit.edu.library.location.presentation.dto.request.UpdateBookLocationRequest;
import iuh.fit.edu.library.location.presentation.dto.response.BookLocationResponse;
import org.springframework.stereotype.Service;

/**
 * Use case for creating and updating book locations (the write side of CRUD).
 */
@Service
public class CreateLocationUseCase {

    private final BookLocationService bookLocationService;
    private final BookLocationMapper bookLocationMapper;

    public CreateLocationUseCase(BookLocationService bookLocationService,
                                 BookLocationMapper bookLocationMapper) {
        this.bookLocationService = bookLocationService;
        this.bookLocationMapper = bookLocationMapper;
    }

    public BookLocationResponse create(CreateBookLocationRequest request) {
        BookLocation created = bookLocationService.create(bookLocationMapper.toModel(request));
        return bookLocationMapper.toResponse(created);
    }

    public BookLocationResponse update(Long id, UpdateBookLocationRequest request) {
        BookLocation changes = new BookLocation(
                null, request.area(), request.shelf(), request.level(), request.cell());
        BookLocation updated = bookLocationService.update(id, changes);
        return bookLocationMapper.toResponse(updated);
    }
}
