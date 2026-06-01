// Lớp gọi API cho feature auth. Mọi request HTTP đi qua httpClient (lib/axios),
// CẤM gọi axios/fetch trực tiếp trong screen/component.
import { httpClient } from '@/lib/axios';
import { API_PATHS } from '@/constants/api.constants';
import type { ApiResponse } from '@/types/api.types';

import type {
  AuthResponse,
  ForgotPasswordRequest,
  ForgotPasswordResponse,
  LoginRequest,
  RegisterRequest,
  RegisterResponse,
} from '../types/auth.types';

const AUTH_BASE = API_PATHS.AUTH;

export const authApi = {
  // POST /auth/login — đăng nhập bằng username + mật khẩu (backend dùng username).
  async login(payload: LoginRequest): Promise<AuthResponse> {
    const { data } = await httpClient.post<ApiResponse<AuthResponse>>(
      `${AUTH_BASE}/login`,
      payload,
    );
    return data.data;
  },

  // POST /auth/register — đăng ký tài khoản sinh viên mới. Backend trả UserResponse (không có token).
  async register(payload: RegisterRequest): Promise<RegisterResponse> {
    const { data } = await httpClient.post<ApiResponse<RegisterResponse>>(
      `${AUTH_BASE}/register`,
      payload,
    );
    return data.data;
  },

  // POST /auth/forgot-password — gửi yêu cầu đặt lại mật khẩu.
  async forgotPassword(
    payload: ForgotPasswordRequest,
  ): Promise<ForgotPasswordResponse> {
    const { data } = await httpClient.post<ApiResponse<ForgotPasswordResponse>>(
      `${AUTH_BASE}/forgot-password`,
      payload,
    );
    return data.data;
  },
};
