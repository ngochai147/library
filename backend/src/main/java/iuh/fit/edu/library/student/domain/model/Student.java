package iuh.fit.edu.library.student.domain.model;

import java.time.LocalDateTime;

/**
 * Core domain model representing a student (a {@code users} row with
 * role {@code STUDENT}). Framework- and persistence-agnostic: it carries
 * the student's identity together with the account-state rules used by the
 * student module.
 */
public class Student {

    private Long id;
    private String fullName;
    private String email;
    private String username;
    private String studentCode;
    private StudentStatus status;
    private LocalDateTime createdAt;

    /**
     * Encoded password, only populated when creating a brand-new student
     * account. It is never exposed outside the persistence flow.
     */
    private String encodedPassword;

    public Student() {
    }

    public Student(Long id, String fullName, String email, String username,
                   String studentCode, StudentStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.username = username;
        this.studentCode = studentCode;
        this.status = status;
        this.createdAt = createdAt;
    }

    /**
     * @return {@code true} when the account is currently locked.
     */
    public boolean isLocked() {
        return status == StudentStatus.LOCKED;
    }

    /**
     * @return {@code true} when the account is currently active.
     */
    public boolean isActive() {
        return status == StudentStatus.ACTIVE;
    }

    /**
     * Lock this student's account so it can no longer borrow.
     */
    public void lock() {
        this.status = StudentStatus.LOCKED;
    }

    /**
     * Unlock this student's account, restoring borrowing ability.
     */
    public void unlock() {
        this.status = StudentStatus.ACTIVE;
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

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getEncodedPassword() {
        return encodedPassword;
    }

    public void setEncodedPassword(String encodedPassword) {
        this.encodedPassword = encodedPassword;
    }
}
