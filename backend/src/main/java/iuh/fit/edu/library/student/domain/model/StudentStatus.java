package iuh.fit.edu.library.student.domain.model;

/**
 * Account status of a student. Mirrors the {@code users.status} column
 * constraint ({@code ACTIVE}, {@code LOCKED}).
 */
public enum StudentStatus {
    ACTIVE,
    LOCKED
}
