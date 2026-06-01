package iuh.fit.edu.library.borrow.application.mapper;

import iuh.fit.edu.library.borrow.domain.model.BorrowRecord;
import iuh.fit.edu.library.borrow.domain.model.BorrowRequest;
import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.BorrowRecordEntity;
import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.BorrowRequestEntity;
import org.springframework.stereotype.Component;

/**
 * Maps between borrow JPA entities and their domain models, keeping persistence
 * concerns out of the domain and use cases.
 */
@Component
public class BorrowPersistenceMapper {

    public BorrowRequest toDomain(BorrowRequestEntity entity) {
        if (entity == null) {
            return null;
        }
        return new BorrowRequest(
                entity.getId(),
                entity.getStudentId(),
                entity.getBookId(),
                entity.getStatus(),
                entity.getRequestedAt()
        );
    }

    public BorrowRequestEntity toEntity(BorrowRequest model) {
        BorrowRequestEntity entity = new BorrowRequestEntity();
        entity.setId(model.getId());
        entity.setStudentId(model.getStudentId());
        entity.setBookId(model.getBookId());
        entity.setStatus(model.getStatus());
        entity.setRequestedAt(model.getRequestedAt());
        return entity;
    }

    public BorrowRecord toDomain(BorrowRecordEntity entity) {
        if (entity == null) {
            return null;
        }
        return new BorrowRecord(
                entity.getId(),
                entity.getRequestId(),
                entity.getStudentId(),
                entity.getBookId(),
                entity.getLibrarianId(),
                entity.getBorrowedAt(),
                entity.getDueAt(),
                entity.getReturnedAt(),
                entity.getStatus(),
                entity.getRenewCount()
        );
    }

    public BorrowRecordEntity toEntity(BorrowRecord model) {
        BorrowRecordEntity entity = new BorrowRecordEntity();
        entity.setId(model.getId());
        entity.setRequestId(model.getRequestId());
        entity.setStudentId(model.getStudentId());
        entity.setBookId(model.getBookId());
        entity.setLibrarianId(model.getLibrarianId());
        entity.setBorrowedAt(model.getBorrowedAt());
        entity.setDueAt(model.getDueAt());
        entity.setReturnedAt(model.getReturnedAt());
        entity.setStatus(model.getStatus());
        entity.setRenewCount(model.getRenewCount());
        return entity;
    }
}
