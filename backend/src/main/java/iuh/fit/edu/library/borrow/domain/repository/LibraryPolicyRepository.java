package iuh.fit.edu.library.borrow.domain.repository;

import iuh.fit.edu.library.borrow.domain.model.LibraryPolicy;

import java.util.Optional;

/**
 * Read abstraction exposing the active library borrowing policy.
 */
public interface LibraryPolicyRepository {

    Optional<LibraryPolicy> findActivePolicy();
}
