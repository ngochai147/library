package iuh.fit.edu.library.borrow.infrastructure.persistence.repository;

import iuh.fit.edu.library.borrow.domain.model.LibraryPolicy;
import iuh.fit.edu.library.borrow.domain.repository.LibraryPolicyRepository;
import iuh.fit.edu.library.borrow.infrastructure.persistence.entity.LibraryPolicyEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA-backed implementation of {@link LibraryPolicyRepository}.
 */
@Repository
public class LibraryPolicyRepositoryImpl implements LibraryPolicyRepository {

    private final LibraryPolicyJpaRepository jpaRepository;

    public LibraryPolicyRepositoryImpl(LibraryPolicyJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<LibraryPolicy> findActivePolicy() {
        return jpaRepository.findFirstByOrderByIdAsc().map(this::toDomain);
    }

    private LibraryPolicy toDomain(LibraryPolicyEntity entity) {
        return new LibraryPolicy(
                entity.getId(),
                entity.getMaxBorrowLimit(),
                entity.getBorrowDurationDays(),
                entity.getMaxRenew()
        );
    }
}
