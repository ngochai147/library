// Hook quên mật khẩu: gọi authApi.forgotPassword qua React Query mutation.
import { useMutation } from '@tanstack/react-query';

import { authApi } from '../api/auth.api';
import type { ForgotPasswordRequest } from '../types/auth.types';

export function useForgotPassword() {
  return useMutation({
    mutationFn: (payload: ForgotPasswordRequest) =>
      authApi.forgotPassword(payload),
  });
}
