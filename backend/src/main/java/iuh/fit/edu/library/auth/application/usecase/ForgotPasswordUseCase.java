package iuh.fit.edu.library.auth.application.usecase;

import iuh.fit.edu.library.auth.application.service.AuthService;
import iuh.fit.edu.library.auth.presentation.dto.request.ForgotPasswordRequest;
import iuh.fit.edu.library.auth.presentation.dto.response.ForgotPasswordResponse;
import org.springframework.stereotype.Component;

/**
 * Handles the forgot-password flow: verifies the account exists, issues a
 * short-lived reset token and triggers its delivery to the owner.
 */
@Component
public class ForgotPasswordUseCase {

    private final AuthService authService;

    public ForgotPasswordUseCase(AuthService authService) {
        this.authService = authService;
    }

    private static final String RESET_MESSAGE =
            "Nếu email tồn tại, hướng dẫn đặt lại mật khẩu đã được gửi.";

    public ForgotPasswordResponse execute(ForgotPasswordRequest request) {
        String email = request.email().trim().toLowerCase();
        String resetToken = authService.initiatePasswordReset(email);
        return new ForgotPasswordResponse(email, resetToken, RESET_MESSAGE);
    }
}
