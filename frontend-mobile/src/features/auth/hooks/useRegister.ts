// Hook đăng ký: gọi authApi.register qua React Query mutation.
// Backend register trả UserResponse (KHÔNG có token) -> không tự đăng nhập;
// màn hình tự điều hướng sang Login sau khi đăng ký thành công.
import { useMutation } from '@tanstack/react-query';

import { authApi } from '../api/auth.api';
import type { RegisterRequest } from '../types/auth.types';

export function useRegister() {
  return useMutation({
    mutationFn: (payload: RegisterRequest) => authApi.register(payload),
  });
}
