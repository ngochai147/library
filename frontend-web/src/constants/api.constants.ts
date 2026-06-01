// Đọc base URL từ biến môi trường Vite (tiền tố VITE_). KHÔNG hard-code URL.
export const API_BASE_URL: string = import.meta.env.VITE_API_URL ?? 'http://localhost:8080/api';

// URL endpoint WebSocket (SockJS) cho realtime STOMP. Đọc từ env, KHÔNG hard-code.
export const WS_URL: string = import.meta.env.VITE_WS_URL ?? 'http://localhost:8080/ws';

// Key lưu JWT trong localStorage.
export const AUTH_TOKEN_KEY = 'library_auth_token';

// Header dùng cho xác thực.
export const AUTHORIZATION_HEADER = 'Authorization';
export const BEARER_PREFIX = 'Bearer';

// Timeout mặc định cho request (ms).
export const REQUEST_TIMEOUT = 15000;
