package iuh.fit.edu.library.location.application.mapper;

import iuh.fit.edu.library.location.domain.model.BookLocation;
import iuh.fit.edu.library.location.presentation.dto.request.CreateBookLocationRequest;
import iuh.fit.edu.library.location.presentation.dto.request.UpdateBookLocationRequest;
import iuh.fit.edu.library.location.presentation.dto.response.BookLocationResponse;
import org.springframework.stereotype.Component;

/**
 * Maps between {@link BookLocation} domain models and their request/response DTOs.
 */
@Component
public class BookLocationMapper {

    public BookLocation toModel(CreateBookLocationRequest request) {
        return new BookLocation(
                null,
                request.area(),
                request.shelf(),
                request.level(),
                request.cell());
    }

    public void applyUpdate(BookLocation target, UpdateBookLocationRequest request) {
        target.setArea(request.area());
        target.setShelf(request.shelf());
        target.setLevel(request.level());
        target.setCell(request.cell());
    }

    public BookLocationResponse toResponse(BookLocation model) {
        return new BookLocationResponse(
                model.getId(),
                model.getArea(),
                model.getShelf(),
                model.getLevel(),
                model.getCell(),
                model.describePath());
    }
}
