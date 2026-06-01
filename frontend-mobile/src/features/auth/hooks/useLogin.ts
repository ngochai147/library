// Hook đăng nhập: gọi authApi.login qua React Query mutation, lưu phiên vào store.
import { useMutation } from '@tanstack/react-query';

import { authApi } from '../api/auth.api';
import { useAuthStore } from '../store/auth.store';
import type { LoginRequest } from '../types/auth.types';

export function useLogin() {
  const setSession = useAuthStore((state) => state.setSession);

  return useMutation({
    mutationFn: (payload: LoginRequest) => authApi.login(payload),
    onSuccess: async (auth) => {
      await setSession(auth);
    },
  });
}
