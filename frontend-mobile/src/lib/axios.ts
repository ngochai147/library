import axios, { AxiosError, type InternalAxiosRequestConfig } from 'axios';

import { storage } from './storage';

// Đọc base URL từ biến môi trường Expo (EXPO_PUBLIC_*). KHÔNG hard-code URL.
const baseURL = process.env.EXPO_PUBLIC_API_URL ?? 'http://localhost:8080/api';

export const httpClient = axios.create({
  baseURL,
  timeout: 15000,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Gắn JWT lấy từ secure storage vào mỗi request.
httpClient.interceptors.request.use(
  async (config: InternalAxiosRequestConfig) => {
    const token = await storage.getAccessToken();
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error: AxiosError) => Promise.reject(error),
);

// Khi token hết hạn (401) thì xóa token để buộc đăng nhập lại.
httpClient.interceptors.response.use(
  (response) => response,
  async (error: AxiosError) => {
    if (error.response?.status === 401) {
      await storage.clearAuthTokens();
    }
    return Promise.reject(error);
  },
);
