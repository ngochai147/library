// Kiểu dữ liệu cho feature auth (đồng bộ DTO backend: *Request / *Response).

// Vai trò người dùng trong hệ thống thư viện.
export type UserRole = 'STUDENT' | 'LIBRARIAN' | 'ADMIN';

// Thông tin người dùng đã xác thực (map từ backend UserResponse).
export interface AuthUser {
  id: number;
  email: string;
  fullName: string;
  username: string;
  studentCode?: string | null;
  status?: string;
  role: UserRole;
  createdAt?: string;
}

// Body gửi lên khi đăng nhập (LoginRequest: username + password — backend KHÔNG dùng email).
export interface LoginRequest {
  username: string;
  password: string;
}

// Body gửi lên khi đăng ký tài khoản (RegisterRequest).
export interface RegisterRequest {
  fullName: string;
  email: string;
  username: string;
  password: string;
  studentCode?: string;
}

// Body gửi lên khi yêu cầu đặt lại mật khẩu (ForgotPasswordRequest).
export interface ForgotPasswordRequest {
  email: string;
}

// Dữ liệu trả về sau khi đăng nhập thành công (LoginResponse).
// Backend KHÔNG trả refreshToken -> để optional. Role nằm trong user.role.
export interface AuthResponse {
  accessToken: string;
  tokenType: string;
  refreshToken?: string;
  user: AuthUser;
}

// Dữ liệu trả về sau khi đăng ký thành công (UserResponse — KHÔNG có token).
export type RegisterResponse = AuthUser;

// Thông báo trả về khi yêu cầu quên mật khẩu thành công (ForgotPasswordResponse).
export interface ForgotPasswordResponse {
  message: string;
}
