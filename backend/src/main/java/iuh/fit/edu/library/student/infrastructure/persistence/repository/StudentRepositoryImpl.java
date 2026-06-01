package iuh.fit.edu.library.student.infrastructure.persistence.repository;

import iuh.fit.edu.library.student.domain.model.Student;
import iuh.fit.edu.library.student.domain.model.StudentStatus;
import iuh.fit.edu.library.student.domain.repository.StudentRepository;
import iuh.fit.edu.library.student.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * JPA-backed implementation of {@link StudentRepository}. Translates between
 * the {@link Student} domain model and {@link UserEntity}, keeping all
 * persistence concerns out of the application/domain layers.
 */
@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private static final String ROLE_STUDENT = "STUDENT";

    private final StudentJpaRepository studentJpaRepository;

    public StudentRepositoryImpl(StudentJpaRepository studentJpaRepository) {
        this.studentJpaRepository = studentJpaRepository;
    }

    @Override
    public Student save(Student student) {
        UserEntity entity = student.getId() == null
                ? new UserEntity()
                : studentJpaRepository.findByIdAndRole(student.getId(), ROLE_STUDENT)
                .orElseGet(UserEntity::new);

        entity.setFullName(student.getFullName());
        entity.setEmail(student.getEmail());
        entity.setUsername(student.getUsername());
        entity.setStudentCode(student.getStudentCode());
        entity.setRole(ROLE_STUDENT);
        entity.setStatus(student.getStatus() != null
                ? student.getStatus().name()
                : StudentStatus.ACTIVE.name());

        if (StringUtils.hasText(student.getEncodedPassword())) {
            entity.setPassword(student.getEncodedPassword());
        }
        if (entity.getCreatedAt() == null) {
            entity.setCreatedAt(student.getCreatedAt() != null
                    ? student.getCreatedAt()
                    : LocalDateTime.now());
        }

        return toDomain(studentJpaRepository.save(entity));
    }

    @Override
    public Optional<Student> findById(Long id) {
        return studentJpaRepository.findByIdAndRole(id, ROLE_STUDENT).map(this::toDomain);
    }

    @Override
    public Page<Student> search(String keyword, Pageable pageable) {
        String normalized = StringUtils.hasText(keyword) ? keyword.trim() : null;
        return studentJpaRepository.searchByRole(ROLE_STUDENT, normalized, pageable)
                .map(this::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return studentJpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return studentJpaRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByStudentCode(String studentCode) {
        return studentJpaRepository.existsByStudentCode(studentCode);
    }

    @Override
    public boolean existsStudentById(Long id) {
        return studentJpaRepository.existsByIdAndRole(id, ROLE_STUDENT);
    }

    private Student toDomain(UserEntity entity) {
        return new Student(
                entity.getId(),
                entity.getFullName(),
                entity.getEmail(),
                entity.getUsername(),
                entity.getStudentCode(),
                StudentStatus.valueOf(entity.getStatus()),
                entity.getCreatedAt());
    }
}
