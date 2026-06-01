import { useAuthStore } from '@/app/store';
import type { UserRole } from '@/features/auth/types/auth.types';

// Tái sử dụng store xác thực toàn cục (token, user, role) làm nguồn chân lý duy nhất.
// Feature auth KHÔNG tạo store song song để tránh lệch trạng thái.
export { useAuthStore };

// Đường dẫn trang chủ mặc định theo từng vai trò sau khi đăng nhập.
// Mọi vai trò đều vào '/dashboard' (route tồn tại); tránh trỏ tới route không có.
export const ROLE_HOME_PATH: Record<UserRole, string> = {
  STUDENT: '/dashboard',
  LIBRARIAN: '/dashboard',
  ADMIN: '/dashboard',
};

// Lấy đường dẫn điều hướng tương ứng với vai trò người dùng.
export function resolveHomePathByRole(role: UserRole): string {
  return ROLE_HOME_PATH[role] ?? '/dashboard';
}
