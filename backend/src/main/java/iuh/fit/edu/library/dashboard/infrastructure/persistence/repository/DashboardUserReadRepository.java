package iuh.fit.edu.library.dashboard.infrastructure.persistence.repository;

import iuh.fit.edu.library.dashboard.infrastructure.persistence.entity.DashboardUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * Read-model repository over the {@code users} table for dashboard statistics.
 */
@Repository
public interface DashboardUserReadRepository extends JpaRepository<DashboardUserEntity, Long> {

    /**
     * Total number of users holding the given role (e.g. {@code STUDENT}).
     */
    @Query("SELECT COUNT(u) FROM DashboardUserEntity u WHERE u.role = :role")
    long countByRole(String role);
}
