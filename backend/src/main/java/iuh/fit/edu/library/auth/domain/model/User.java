package iuh.fit.edu.library.auth.domain.model;

import java.time.Instant;

/**
 * Core domain model representing a user of the library system.
 *
 * <p>This model is framework-agnostic: it must not depend on Spring or JPA.
 * Persistence concerns are handled by {@code UserEntity} in the infrastructure
 * layer and translated through a mapper.</p>
 */
public class User {

    private Long id;
    private String fullName;
    private String email;
    private String username;
    private String password;
    private Role role;
    private UserStatus status;
    private String studentCode;
    private Instant createdAt;

    public User() {
    }

    public User(Long id, String fullName, String email, String username, String password,
                Role role, UserStatus status, String studentCode, Instant createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
        this.status = status;
        this.studentCode = studentCode;
        this.createdAt = createdAt;
    }

    /**
     * @return {@code true} when the account is active and allowed to log in.
     */
    public boolean isActive() {
        return status == UserStatus.ACTIVE;
    }

    /**
     * @return {@code true} when the account is locked and must not log in.
     */
    public boolean isLocked() {
        return status == UserStatus.LOCKED;
    }

    /**
     * Replaces the stored (already-encoded) password with a new one.
     *
     * @param encodedPassword the new encoded password
     */
    public void changePassword(String encodedPassword) {
        this.password = encodedPassword;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
