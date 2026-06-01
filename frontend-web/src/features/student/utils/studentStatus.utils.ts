import { colors } from '@/theme/colors';
import type { StudentStatus } from '../types/student.types';

// Map trạng thái tài khoản sinh viên -> token màu:
// ACTIVE -> success (hoạt động), LOCKED -> danger (bị khóa).
export function getStudentStatusColor(status: StudentStatus): string {
  switch (status) {
    case 'ACTIVE':
      return colors.success;
    case 'LOCKED':
    default:
      return colors.danger;
  }
}

// Nhãn tiếng Việt cho từng trạng thái tài khoản sinh viên.
export function getStudentStatusLabel(status: StudentStatus): string {
  switch (status) {
    case 'ACTIVE':
      return 'Đang hoạt động';
    case 'LOCKED':
    default:
      return 'Đã khóa';
  }
}
