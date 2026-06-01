package iuh.fit.edu.library.auth.infrastructure.external;

import iuh.fit.edu.library.auth.domain.model.User;
import iuh.fit.edu.library.auth.domain.service.PasswordResetNotifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

/**
 * Delivers password-reset tokens by email.
 *
 * <p>{@link JavaMailSender} is injected lazily through an {@link ObjectProvider}
 * so the auth module still starts and functions in environments where SMTP is
 * not configured; in that case the token is logged instead of mailed.</p>
 */
@Component
public class EmailPasswordResetNotifier implements PasswordResetNotifier {

    private static final Logger log = LoggerFactory.getLogger(EmailPasswordResetNotifier.class);

    private final ObjectProvider<JavaMailSender> mailSenderProvider;
    private final String fromAddress;
    private final String resetUrlTemplate;

    public EmailPasswordResetNotifier(
            ObjectProvider<JavaMailSender> mailSenderProvider,
            @Value("${app.auth.password-reset.from:no-reply@library.local}") String fromAddress,
            @Value("${app.auth.password-reset.url-template:http://localhost:8080/reset-password?token=%s}")
            String resetUrlTemplate) {
        this.mailSenderProvider = mailSenderProvider;
        this.fromAddress = fromAddress;
        this.resetUrlTemplate = resetUrlTemplate;
    }

    @Override
    public void sendResetToken(User user, String resetToken) {
        String resetLink = resetUrlTemplate.formatted(resetToken);
        JavaMailSender mailSender = mailSenderProvider.getIfAvailable();
        if (mailSender == null) {
            log.warn("Mail sender unavailable; password reset link for {} not emailed: {}",
                    user.getEmail(), resetLink);
            return;
        }
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromAddress);
            message.setTo(user.getEmail());
            message.setSubject("Smart Library Navigator - Password Reset");
            message.setText("""
                    Hello %s,

                    We received a request to reset your password.
                    Use the link below to choose a new password:

                    %s

                    If you did not request this, you can safely ignore this email.
                    """.formatted(user.getFullName(), resetLink));
            mailSender.send(message);
            log.info("Password reset email sent to {}", user.getEmail());
        } catch (Exception ex) {
            log.warn("Failed to send password reset email to {}: {}", user.getEmail(), ex.getMessage());
        }
    }
}
