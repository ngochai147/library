package iuh.fit.edu.library.auth.application.service;

import iuh.fit.edu.library.auth.domain.model.User;
import iuh.fit.edu.library.auth.domain.repository.UserRepository;
import iuh.fit.edu.library.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Default {@link UserProfileService} implementation backed by the domain
 * {@link UserRepository}. Only the full name is updatable, matching the
 * editable columns of the {@code users} table.
 */
@Service
public class UserProfileServiceImpl implements UserProfileService {

    private final UserRepository userRepository;

    public UserProfileServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public User getByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
    }

    @Override
    @Transactional
    public User updateProfile(String username, String fullName) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        user.setFullName(fullName.trim());
        return userRepository.save(user);
    }
}
