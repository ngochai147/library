package iuh.fit.edu.library.auth.infrastructure.external;

import iuh.fit.edu.library.auth.domain.service.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Infrastructure adapter that implements the domain {@link PasswordEncoder}
 * port by delegating to Spring Security's {@code PasswordEncoder} bean
 * (BCrypt) configured in {@code shared.config.SecurityConfig}.
 */
@Component
public class BCryptPasswordEncoderAdapter implements PasswordEncoder {

    private final org.springframework.security.crypto.password.PasswordEncoder springPasswordEncoder;

    public BCryptPasswordEncoderAdapter(
            org.springframework.security.crypto.password.PasswordEncoder springPasswordEncoder) {
        this.springPasswordEncoder = springPasswordEncoder;
    }

    @Override
    public String encode(String rawPassword) {
        return springPasswordEncoder.encode(rawPassword);
    }

    @Override
    public boolean matches(String rawPassword, String encodedPassword) {
        return springPasswordEncoder.matches(rawPassword, encodedPassword);
    }
}
