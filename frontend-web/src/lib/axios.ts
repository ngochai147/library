import axios from 'axios';
import {
  API_BASE_URL,
  AUTH_TOKEN_KEY,
  AUTHORIZATION_HEADER,
  BEARER_PREFIX,
  REQUEST_TIMEOUT,
} from '@/constants/api.constants';
import { useAuthStore } from '@/app/store';

// Axios instance dùng chung. Mọi *.api.ts của feature phải import instance này.
// CẤM gọi axios/fetch trực tiếp trong component.
export const axiosClient = axios.create({
  baseURL: API_BASE_URL,
  timeout: REQUEST_TIMEOUT,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Interceptor gắn JWT vào mỗi request nếu có token trong localStorage.
axiosClient.interceptors.request.use((config) => {
  const token = localStorage.getItem(AUTH_TOKEN_KEY);
  if (token) {
    config.headers.set(AUTHORIZATION_HEADER, `${BEARER_PREFIX} ${token}`);
  }
  return config;
});

// Interceptor xử lý lỗi 401: clear auth (xóa token + đặt isAuthenticated=false để
// RealtimeProvider đóng kết nối STOMP) rồi điều hướng về trang đăng nhập.
axiosClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      useAuthStore.getState().clearAuth();
      if (window.location.pathname !== '/login') {
        window.location.assign('/login');
      }
    }
    return Promise.reject(error);
  },
);

export default axiosClient;
