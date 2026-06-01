// Các tiền tố/đường dẫn API dùng chung. Base URL đọc từ EXPO_PUBLIC_API_URL trong lib/axios.ts.
export const API_PATHS = {
  AUTH: '/auth',
  USERS: '/users',
  BOOKS: '/books',
  BORROW_REQUESTS: '/borrow-requests',
  LOCATIONS: '/locations',
  STUDENTS: '/students',
  DASHBOARD: '/dashboard',
} as const;

export const DEFAULT_PAGE_SIZE = 20;

// Endpoint WebSocket (STOMP). Đọc từ EXPO_PUBLIC_WS_URL, KHÔNG hard-code.
// Giá trị có thể là http(s)://...; lib/realtime.ts sẽ chuyển sang ws(s):// cho brokerURL.
export const WS_URL = process.env.EXPO_PUBLIC_WS_URL ?? 'http://localhost:8080/ws';
