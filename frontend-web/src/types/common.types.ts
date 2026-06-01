// Bao response chuẩn của backend (shared/response/ApiResponse).
export interface ApiResponse<T> {
  success: boolean;
  message: string;
  data: T;
}

// Bao response phân trang (shared/response/PageResponse).
export interface PageResponse<T> {
  content: T[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
}

// Vai trò người dùng đồng bộ với backend.
export type UserRole = 'STUDENT' | 'LIBRARIAN' | 'ADMIN';

// Thông tin người dùng đã xác thực.
export interface AuthUser {
  id: number;
  fullName: string;
  email: string;
  role: UserRole;
}
