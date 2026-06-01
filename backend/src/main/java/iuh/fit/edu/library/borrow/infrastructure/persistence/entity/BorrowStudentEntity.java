package iuh.fit.edu.library.borrow.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

/**
 * JPA entity mapped to the {@code users} table, exposing only the columns the
 * borrow module reads to evaluate student eligibility (status). The user module
 * owns the full table; this module never writes through it.
 */
@Entity
@Immutable
@Table(name = "users")
public class BorrowStudentEntity {

    @Id
    private Long id;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "username", length = 100)
    private String username;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
