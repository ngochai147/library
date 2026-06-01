package iuh.fit.edu.library.auth.domain.service;

import iuh.fit.edu.library.auth.domain.model.User;

/**
 * Domain port for delivering a password-reset token to the account owner
 * (for example by email).
 */
public interface PasswordResetNotifier {

    /**
     * Sends the reset token to the given user.
     *
     * @param user       the account requesting the reset
     * @param resetToken the freshly issued reset token
     */
    void sendResetToken(User user, String resetToken);
}
