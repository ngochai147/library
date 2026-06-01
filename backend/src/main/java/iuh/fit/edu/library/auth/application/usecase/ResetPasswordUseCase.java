package iuh.fit.edu.library.auth.application.usecase;

import iuh.fit.edu.library.auth.application.service.AuthService;
import iuh.fit.edu.library.auth.presentation.dto.request.ResetPasswordRequest;
import org.springframework.stereotype.Component;

/**
 * Handles the reset-password flow: validates the supplied reset token and
 * stores the new password for the corresponding account.
 */
@Component
public class ResetPasswordUseCase {

    private final AuthService authService;

    public ResetPasswordUseCase(AuthService authService) {
        this.authService = authService;
    }

    public void execute(ResetPasswordRequest request) {
        authService.resetPassword(request.token(), request.newPassword());
    }
}
