import { useMutation } from '@tanstack/react-query';
import { forgotPassword } from '@/features/auth/api/auth.api';
import type {
  ForgotPasswordRequest,
  ForgotPasswordResponse,
} from '@/features/auth/types/auth.types';

// Hook quên mật khẩu: gọi API gửi liên kết/mã đặt lại mật khẩu.
export function useForgotPassword() {
  return useMutation<ForgotPasswordResponse, Error, ForgotPasswordRequest>({
    mutationFn: forgotPassword,
  });
}

export default useForgotPassword;
