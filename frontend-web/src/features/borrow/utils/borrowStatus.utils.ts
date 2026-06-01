import { colors } from '@/theme/colors';
import type {
  BorrowRecordStatus,
  BorrowStatus,
  MyBorrowsFilter,
} from '../types/borrow.types';

// Map bộ lọc UI (BORROWING/RETURNED/OVERDUE) -> BorrowRecordStatus của backend.
// BORROWING là nhãn UI, backend dùng BORROWED.
export function toBorrowRecordStatus(filter: MyBorrowsFilter): BorrowRecordStatus {
  switch (filter) {
    case 'RETURNED':
      return 'RETURNED';
    case 'OVERDUE':
      return 'OVERDUE';
    case 'BORROWING':
    default:
      return 'BORROWED';
  }
}

// Map trạng thái phiếu mượn -> token màu theo quy ước:
// Pending->warning, Approved/Borrowed->primary, Returned->success,
// Overdue->danger, Cancelled->textSecondary.
export function getBorrowStatusColor(status: BorrowStatus): string {
  switch (status) {
    case 'PENDING':
      return colors.warning;
    case 'APPROVED':
    case 'BORROWED':
      return colors.primary;
    case 'RETURNED':
      return colors.success;
    case 'OVERDUE':
      return colors.danger;
    case 'CANCELLED':
    default:
      return colors.textSecondary;
  }
}

// Nhãn tiếng Việt cho từng trạng thái phiếu mượn.
export function getBorrowStatusLabel(status: BorrowStatus): string {
  switch (status) {
    case 'PENDING':
      return 'Chờ duyệt';
    case 'APPROVED':
      return 'Đã duyệt';
    case 'BORROWED':
      return 'Đang mượn';
    case 'RETURNED':
      return 'Đã trả';
    case 'OVERDUE':
      return 'Quá hạn';
    case 'CANCELLED':
    default:
      return 'Đã hủy';
  }
}
