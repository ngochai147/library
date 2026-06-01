import * as SecureStore from 'expo-secure-store';

// Lưu trữ an toàn (JWT, refresh token, user...) qua expo-secure-store.
const ACCESS_TOKEN_KEY = 'access_token';
const REFRESH_TOKEN_KEY = 'refresh_token';
const USER_KEY = 'auth_user';

export const storage = {
  async getItem(key: string): Promise<string | null> {
    return SecureStore.getItemAsync(key);
  },

  async setItem(key: string, value: string): Promise<void> {
    await SecureStore.setItemAsync(key, value);
  },

  async removeItem(key: string): Promise<void> {
    await SecureStore.deleteItemAsync(key);
  },

  getAccessToken(): Promise<string | null> {
    return this.getItem(ACCESS_TOKEN_KEY);
  },

  setAccessToken(token: string): Promise<void> {
    return this.setItem(ACCESS_TOKEN_KEY, token);
  },

  removeAccessToken(): Promise<void> {
    return this.removeItem(ACCESS_TOKEN_KEY);
  },

  getRefreshToken(): Promise<string | null> {
    return this.getItem(REFRESH_TOKEN_KEY);
  },

  setRefreshToken(token: string): Promise<void> {
    return this.setItem(REFRESH_TOKEN_KEY, token);
  },

  removeRefreshToken(): Promise<void> {
    return this.removeItem(REFRESH_TOKEN_KEY);
  },

  // Lưu thông tin user (JSON) để khôi phục phiên sau khi mở lại app (cần user.id cho realtime/scoping).
  async setUser<T>(user: T): Promise<void> {
    await this.setItem(USER_KEY, JSON.stringify(user));
  },

  // Đọc user đã lưu; trả null nếu chưa có hoặc JSON hỏng.
  async getUser<T>(): Promise<T | null> {
    const raw = await this.getItem(USER_KEY);
    if (!raw) return null;
    try {
      return JSON.parse(raw) as T;
    } catch {
      return null;
    }
  },

  clearUser(): Promise<void> {
    return this.removeItem(USER_KEY);
  },

  async clearAuthTokens(): Promise<void> {
    await Promise.all([
      this.removeAccessToken(),
      this.removeRefreshToken(),
      this.clearUser(),
    ]);
  },
};

export { ACCESS_TOKEN_KEY, REFRESH_TOKEN_KEY, USER_KEY };
