package iuh.fit.edu.library.auth.application.service;

import iuh.fit.edu.library.auth.domain.exception.AccountLockedException;
import iuh.fit.edu.library.auth.domain.exception.DuplicateUserException;
import iuh.fit.edu.library.auth.domain.exception.InvalidCredentialsException;
import iuh.fit.edu.library.auth.domain.model.User;
import iuh.fit.edu.library.auth.domain.repository.UserRepository;
import iuh.fit.edu.library.auth.domain.service.PasswordEncoder;
import iuh.fit.edu.library.auth.domain.service.PasswordResetNotifier;
import iuh.fit.edu.library.auth.domain.service.PasswordResetTokenProvider;
import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;
import iuh.fit.edu.library.shared.security.JwtTokenProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Default {@link AuthService} implementation. Coordinates the user repository,
 * password encoder, JWT provider and reset-token provider to fulfil the
 * authentication use cases.
 */
@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordResetTokenProvider passwordResetTokenProvider;
    private final PasswordResetNotifier passwordResetNotifier;

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtTokenProvider jwtTokenProvider,
                           PasswordResetTokenProvider passwordResetTokenProvider,
                           PasswordResetNotifier passwordResetNotifier) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
        this.passwordResetTokenProvider = passwordResetTokenProvider;
        this.passwordResetNotifier = passwordResetNotifier;
    }

    @Override
    @Transactional
    public User register(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new DuplicateUserException("Username '%s' is already taken".formatted(user.getUsername()));
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateUserException("Email '%s' is already registered".formatted(user.getEmail()));
        }
        if (user.getStudentCode() != null && userRepository.existsByStudentCode(user.getStudentCode())) {
            throw new DuplicateUserException(
                    "Student code '%s' is already registered".formatted(user.getStudentCode()));
        }
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User authenticate(String username, String rawPassword) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(InvalidCredentialsException::new);
        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new InvalidCredentialsException();
        }
        if (user.isLocked()) {
            throw new AccountLockedException();
        }
        return user;
    }

    @Override
    public String issueAccessToken(User user) {
        return jwtTokenProvider.generateToken(user.getUsername(), user.getRole().name());
    }

    @Override
    @Transactional(readOnly = true)
    public String initiatePasswordReset(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
        String resetToken = passwordResetTokenProvider.generateResetToken(user.getUsername());
        passwordResetNotifier.sendResetToken(user, resetToken);
        return resetToken;
    }

    @Override
    @Transactional
    public void resetPassword(String token, String rawPassword) {
        String username = passwordResetTokenProvider.extractUsername(token);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        user.changePassword(passwordEncoder.encode(rawPassword));
        userRepository.save(user);
    }
}
