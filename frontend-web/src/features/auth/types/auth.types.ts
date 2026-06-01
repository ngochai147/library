import type { AuthUser, UserRole } from '@/types/common.types';

// Tái sử dụng kiểu người dùng/ vai trò dùng chung của ứng dụng.
export type { AuthUser, UserRole };

// DTO request đăng nhập — đồng bộ với backend (LoginRequest: username + password).
export interface LoginRequest {
  username: string;
  password: string;
}

// DTO request đăng ký — đồng bộ với backend (RegisterRequest).
export interface RegisterRequest {
  fullName: string;
  email: string;
  username: string;
  password: string;
  studentCode?: string;
}

// DTO request quên mật khẩu — đồng bộ với backend (ForgotPasswordRequest).
export interface ForgotPasswordRequest {
  email: string;
}

// DTO response sau khi đăng nhập thành công — đồng bộ backend (LoginResponse).
// Backend trả: { accessToken, tokenType, user{ id, fullName, email, username, role, status, studentCode, createdAt } }.
// Role lấy từ user.role (LoginResponse KHÔNG có trường role ở cấp ngoài).
export interface AuthResponse {
  accessToken: string;
  tokenType: string;
  user: AuthUser;
}

// DTO response sau khi đăng ký thành công — đồng bộ backend (UserResponse).
export interface RegisterResponse {
  id: number;
  fullName: string;
  email: string;
  username: string;
  role: UserRole;
  status: string;
  studentCode: string | null;
  createdAt: string;
}

// DTO response cho luồng quên mật khẩu.
export interface ForgotPasswordResponse {
  message: string;
}
