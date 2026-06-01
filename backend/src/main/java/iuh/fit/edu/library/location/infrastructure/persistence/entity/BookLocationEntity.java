package iuh.fit.edu.library.location.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA entity mapping the {@code book_locations} table.
 * Lives in the infrastructure layer only; never exposed to presentation/domain.
 */
@Entity
@Table(name = "book_locations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookLocationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "area", nullable = false)
    private String area;

    @Column(name = "shelf", nullable = false)
    private String shelf;

    @Column(name = "level", nullable = false)
    private String level;

    @Column(name = "cell", nullable = false)
    private String cell;
}
