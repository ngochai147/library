// Store trạng thái xác thực (Zustand). Lưu JWT vào secure storage qua lib/storage.
import { create } from 'zustand';

import { storage } from '@/lib/storage';

import type { AuthResponse, AuthUser } from '../types/auth.types';

interface AuthState {
  user: AuthUser | null;
  isAuthenticated: boolean;
  // true khi đang khôi phục phiên đăng nhập từ secure storage lúc mở app.
  isHydrating: boolean;
  // Lưu token vào secure storage và cập nhật trạng thái sau khi đăng nhập/đăng ký.
  setSession: (auth: AuthResponse) => Promise<void>;
  // Xóa token khỏi secure storage và đưa app về trạng thái chưa đăng nhập.
  signOut: () => Promise<void>;
  // Khôi phục phiên đăng nhập (kiểm tra token đã lưu) khi khởi động app.
  hydrate: () => Promise<void>;
}

export const useAuthStore = create<AuthState>((set) => ({
  user: null,
  isAuthenticated: false,
  isHydrating: true,

  async setSession(auth) {
    await storage.setAccessToken(auth.accessToken);
    if (auth.refreshToken) {
      await storage.setRefreshToken(auth.refreshToken);
    }
    // Lưu user (JSON) để realtime user-queue & scoping phiếu mượn còn dùng được sau khi mở lại app.
    await storage.setUser(auth.user);
    set({ user: auth.user, isAuthenticated: true, isHydrating: false });
  },

  async signOut() {
    // clearAuthTokens đã xóa cả user đã lưu.
    await storage.clearAuthTokens();
    set({ user: null, isAuthenticated: false, isHydrating: false });
  },

  async hydrate() {
    const token = await storage.getAccessToken();
    if (token) {
      // Khôi phục cả user (cần user.id cho realtime user-queue & scoping MyBorrows).
      const user = await storage.getUser<AuthUser>();
      set({ user, isAuthenticated: true, isHydrating: false });
      return;
    }
    set({ user: null, isAuthenticated: false, isHydrating: false });
  },
}));
