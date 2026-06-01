import { axiosClient } from '@/lib/axios';
import type { ApiResponse } from '@/types/common.types';
import type {
  AuthResponse,
  ForgotPasswordRequest,
  ForgotPasswordResponse,
  LoginRequest,
  RegisterRequest,
  RegisterResponse,
} from '@/features/auth/types/auth.types';

// Tiền tố endpoint xác thực (REST: danh từ số nhiều, kebab-case).
const AUTH_ENDPOINT = '/auth';

// Gọi API đăng nhập: POST /api/auth/login.
export async function login(payload: LoginRequest): Promise<AuthResponse> {
  const { data } = await axiosClient.post<ApiResponse<AuthResponse>>(
    `${AUTH_ENDPOINT}/login`,
    payload,
  );
  return data.data;
}

// Gọi API đăng ký: POST /api/auth/register.
export async function register(payload: RegisterRequest): Promise<RegisterResponse> {
  const { data } = await axiosClient.post<ApiResponse<RegisterResponse>>(
    `${AUTH_ENDPOINT}/register`,
    payload,
  );
  return data.data;
}

// Gọi API quên mật khẩu: POST /api/auth/forgot-password.
export async function forgotPassword(
  payload: ForgotPasswordRequest,
): Promise<ForgotPasswordResponse> {
  const { data } = await axiosClient.post<ApiResponse<ForgotPasswordResponse>>(
    `${AUTH_ENDPOINT}/forgot-password`,
    payload,
  );
  return data.data;
}

export const authApi = { login, register, forgotPassword };

export default authApi;
