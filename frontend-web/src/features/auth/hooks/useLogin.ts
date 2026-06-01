import { useMutation } from '@tanstack/react-query';
import { useNavigate } from 'react-router-dom';
import { login } from '@/features/auth/api/auth.api';
import { resolveHomePathByRole, useAuthStore } from '@/features/auth/store/auth.store';
import type { AuthResponse, LoginRequest } from '@/features/auth/types/auth.types';

// Hook đăng nhập: gọi API, lưu token/user vào store, điều hướng theo vai trò.
export function useLogin() {
  const navigate = useNavigate();
  const setAuth = useAuthStore((state) => state.setAuth);

  return useMutation<AuthResponse, Error, LoginRequest>({
    mutationFn: login,
    onSuccess: (response) => {
      // Backend trả accessToken (không có refreshToken); role nằm trong user.role.
      setAuth(response.accessToken, response.user);
      navigate(resolveHomePathByRole(response.user.role), { replace: true });
    },
  });
}

export default useLogin;
