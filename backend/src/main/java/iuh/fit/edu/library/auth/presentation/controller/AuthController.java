package iuh.fit.edu.library.auth.presentation.controller;

import iuh.fit.edu.library.auth.application.usecase.ForgotPasswordUseCase;
import iuh.fit.edu.library.auth.application.usecase.LoginUseCase;
import iuh.fit.edu.library.auth.application.usecase.RegisterUseCase;
import iuh.fit.edu.library.auth.application.usecase.ResetPasswordUseCase;
import iuh.fit.edu.library.auth.presentation.dto.request.ForgotPasswordRequest;
import iuh.fit.edu.library.auth.presentation.dto.request.LoginRequest;
import iuh.fit.edu.library.auth.presentation.dto.request.RegisterRequest;
import iuh.fit.edu.library.auth.presentation.dto.request.ResetPasswordRequest;
import iuh.fit.edu.library.auth.presentation.dto.response.ForgotPasswordResponse;
import iuh.fit.edu.library.auth.presentation.dto.response.LoginResponse;
import iuh.fit.edu.library.auth.presentation.dto.response.UserResponse;
import iuh.fit.edu.library.shared.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints for authentication: registration, login, and the
 * forgot/reset password flows. Every response is wrapped in {@link ApiResponse}.
 *
 * <p>Flow: Controller -&gt; UseCase -&gt; Service -&gt; Repository(interface).</p>
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RegisterUseCase registerUseCase;
    private final LoginUseCase loginUseCase;
    private final ForgotPasswordUseCase forgotPasswordUseCase;
    private final ResetPasswordUseCase resetPasswordUseCase;

    public AuthController(RegisterUseCase registerUseCase,
                         LoginUseCase loginUseCase,
                         ForgotPasswordUseCase forgotPasswordUseCase,
                         ResetPasswordUseCase resetPasswordUseCase) {
        this.registerUseCase = registerUseCase;
        this.loginUseCase = loginUseCase;
        this.forgotPasswordUseCase = forgotPasswordUseCase;
        this.resetPasswordUseCase = resetPasswordUseCase;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        UserResponse user = registerUseCase.execute(request);
        return ApiResponse.ok(user, "Registration successful");
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = loginUseCase.execute(request);
        return ApiResponse.ok(response, "Login successful");
    }

    @PostMapping("/forgot-password")
    public ApiResponse<ForgotPasswordResponse> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequest request) {
        ForgotPasswordResponse response = forgotPasswordUseCase.execute(request);
        return ApiResponse.ok(response, "Password reset token issued");
    }

    @PostMapping("/reset-password")
    public ApiResponse<Void> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        resetPasswordUseCase.execute(request);
        return ApiResponse.ok(null, "Password reset successful");
    }
}
