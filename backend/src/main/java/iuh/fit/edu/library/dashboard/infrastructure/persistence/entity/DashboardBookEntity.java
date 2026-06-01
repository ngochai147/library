package iuh.fit.edu.library.dashboard.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

/**
 * Read-only view of the {@code books} table used by dashboard aggregations.
 * Mapped against the existing schema; never written by this module.
 */
@Entity
@Immutable
@Table(name = "books")
@Getter
public class DashboardBookEntity {

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "title")
    private String title;

    @Column(name = "total_quantity")
    private Integer totalQuantity;

    @Column(name = "available_quantity")
    private Integer availableQuantity;

    @Column(name = "category_id")
    private Long categoryId;
}
