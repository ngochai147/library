import { useAuthStore } from '@/app/store';

// Hook dùng chung để đọc trạng thái xác thực hiện tại.
export function useAuth() {
  const user = useAuthStore((state) => state.user);
  const token = useAuthStore((state) => state.token);
  const isAuthenticated = useAuthStore((state) => state.isAuthenticated);
  const setAuth = useAuthStore((state) => state.setAuth);
  const clearAuth = useAuthStore((state) => state.clearAuth);

  return { user, token, isAuthenticated, setAuth, clearAuth };
}

export default useAuth;
