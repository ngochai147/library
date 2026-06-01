package iuh.fit.edu.library.dashboard.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

/**
 * Read-only view of the {@code categories} table used by dashboard aggregations.
 * Mapped against the existing schema; never written by this module.
 */
@Entity
@Immutable
@Table(name = "categories")
@Getter
public class DashboardCategoryEntity {

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;
}
