import { create } from 'zustand';
import { AUTH_TOKEN_KEY } from '@/constants/api.constants';
import type { AuthUser } from '@/types/common.types';

// Store xác thực toàn cục. Feature auth có thể tái sử dụng store này.
interface AuthState {
  token: string | null;
  user: AuthUser | null;
  isAuthenticated: boolean;
  setAuth: (token: string, user: AuthUser) => void;
  clearAuth: () => void;
}

export const useAuthStore = create<AuthState>((set) => ({
  token: localStorage.getItem(AUTH_TOKEN_KEY),
  user: null,
  isAuthenticated: Boolean(localStorage.getItem(AUTH_TOKEN_KEY)),
  setAuth: (token, user) => {
    localStorage.setItem(AUTH_TOKEN_KEY, token);
    set({ token, user, isAuthenticated: true });
  },
  clearAuth: () => {
    localStorage.removeItem(AUTH_TOKEN_KEY);
    set({ token: null, user: null, isAuthenticated: false });
  },
}));
