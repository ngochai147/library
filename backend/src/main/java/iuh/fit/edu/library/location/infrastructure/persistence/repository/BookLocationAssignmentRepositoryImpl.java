package iuh.fit.edu.library.location.infrastructure.persistence.repository;

import iuh.fit.edu.library.location.domain.repository.BookLocationAssignmentRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of {@link BookLocationAssignmentRepository}. Updates the
 * {@code location_id} column of the {@code books} table directly via native SQL,
 * so the {@code location} module never depends on the {@code book} module's
 * JPA entity (preserving module boundaries).
 */
@Repository
public class BookLocationAssignmentRepositoryImpl implements BookLocationAssignmentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public boolean bookExists(Long bookId) {
        Number count = (Number) entityManager
                .createNativeQuery("SELECT COUNT(*) FROM books WHERE id = :bookId")
                .setParameter("bookId", bookId)
                .getSingleResult();
        return count.longValue() > 0;
    }

    @Override
    @Transactional
    public void assignLocationToBook(Long bookId, Long locationId) {
        entityManager
                .createNativeQuery("UPDATE books SET location_id = :locationId WHERE id = :bookId")
                .setParameter("locationId", locationId)
                .setParameter("bookId", bookId)
                .executeUpdate();
    }
}
