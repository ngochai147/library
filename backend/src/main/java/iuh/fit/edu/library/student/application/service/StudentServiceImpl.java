package iuh.fit.edu.library.student.application.service;

import iuh.fit.edu.library.student.application.mapper.StudentMapper;
import iuh.fit.edu.library.student.domain.exception.StudentAlreadyExistsException;
import iuh.fit.edu.library.student.domain.exception.StudentAlreadyLockedException;
import iuh.fit.edu.library.student.domain.exception.StudentNotFoundException;
import iuh.fit.edu.library.student.domain.exception.StudentNotLockedException;
import iuh.fit.edu.library.student.domain.event.StudentRealtimeEvent;
import iuh.fit.edu.library.student.domain.model.BorrowHistoryItem;
import iuh.fit.edu.library.student.domain.model.Student;
import iuh.fit.edu.library.student.domain.repository.BorrowHistoryRepository;
import iuh.fit.edu.library.student.domain.repository.StudentRepository;
import iuh.fit.edu.library.student.presentation.dto.request.CreateStudentRequest;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Default {@link StudentService} implementation. Enforces the student-module
 * business rules (unique identity, lock/unlock state transitions) and
 * coordinates the {@link StudentRepository} and {@link BorrowHistoryRepository}.
 */
@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final BorrowHistoryRepository borrowHistoryRepository;
    private final StudentMapper studentMapper;
    private final PasswordEncoder passwordEncoder;
    private final ApplicationEventPublisher eventPublisher;

    public StudentServiceImpl(StudentRepository studentRepository,
                              BorrowHistoryRepository borrowHistoryRepository,
                              StudentMapper studentMapper,
                              PasswordEncoder passwordEncoder,
                              ApplicationEventPublisher eventPublisher) {
        this.studentRepository = studentRepository;
        this.borrowHistoryRepository = borrowHistoryRepository;
        this.studentMapper = studentMapper;
        this.passwordEncoder = passwordEncoder;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional
    public Student createStudent(String fullName, String email, String username,
                                 String rawPassword, String studentCode) {
        if (studentRepository.existsByEmail(email)) {
            throw new StudentAlreadyExistsException("email", email);
        }
        if (studentRepository.existsByUsername(username)) {
            throw new StudentAlreadyExistsException("username", username);
        }
        if (studentRepository.existsByStudentCode(studentCode)) {
            throw new StudentAlreadyExistsException("studentCode", studentCode);
        }

        CreateStudentRequest payload =
                new CreateStudentRequest(fullName, email, username, rawPassword, studentCode);
        Student student = studentMapper.toDomain(payload, passwordEncoder.encode(rawPassword));
        Student saved = studentRepository.save(student);
        eventPublisher.publishEvent(StudentRealtimeEvent.created(saved.getId()));
        return saved;
    }

    @Override
    @Transactional
    public Student updateStudent(Long id, String fullName, String email) {
        Student student = getStudentById(id);

        if (!student.getEmail().equalsIgnoreCase(email)
                && studentRepository.existsByEmail(email)) {
            throw new StudentAlreadyExistsException("email", email);
        }

        student.setFullName(fullName);
        student.setEmail(email);
        Student saved = studentRepository.save(student);
        eventPublisher.publishEvent(StudentRealtimeEvent.updated(saved.getId()));
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Student> searchStudents(String keyword, Pageable pageable) {
        return studentRepository.search(keyword, pageable);
    }

    @Override
    @Transactional
    public Student lockStudent(Long id) {
        Student student = getStudentById(id);
        if (student.isLocked()) {
            throw new StudentAlreadyLockedException(id);
        }
        student.lock();
        Student saved = studentRepository.save(student);
        eventPublisher.publishEvent(StudentRealtimeEvent.statusChanged(saved.getId()));
        return saved;
    }

    @Override
    @Transactional
    public Student unlockStudent(Long id) {
        Student student = getStudentById(id);
        if (!student.isLocked()) {
            throw new StudentNotLockedException(id);
        }
        student.unlock();
        Student saved = studentRepository.save(student);
        eventPublisher.publishEvent(StudentRealtimeEvent.statusChanged(saved.getId()));
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BorrowHistoryItem> getBorrowHistory(Long studentId, Pageable pageable) {
        if (!studentRepository.existsStudentById(studentId)) {
            throw new StudentNotFoundException(studentId);
        }
        return borrowHistoryRepository.findByStudentId(studentId, pageable);
    }
}
