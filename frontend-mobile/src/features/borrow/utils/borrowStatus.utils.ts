// Ánh xạ trạng thái phiếu mượn -> token màu + nhãn tiếng Việt, và bộ lọc UI -> status backend.
// Map màu theo quy ước: Pending->warning, Approved/Borrowed->primary,
// Returned->success, Overdue->danger, Rejected/Cancelled->textSecondary (Claude (1).md muc 27).
import type { ColorToken } from '@/theme';

import type {
  BorrowFilter,
  BorrowRecordStatus,
  BorrowStatus,
} from '../types/borrow.types';

// Map tab lọc UI (BORROWING/RETURNED/OVERDUE) -> BorrowRecordStatus của backend.
// BORROWING là nhãn UI, backend dùng BORROWED.
export const toBorrowRecordStatus = (filter: BorrowFilter): BorrowRecordStatus => {
  switch (filter) {
    case 'RETURNED':
      return 'RETURNED';
    case 'OVERDUE':
      return 'OVERDUE';
    case 'BORROWING':
    default:
      return 'BORROWED';
  }
};

export const borrowStatusColor: Record<BorrowStatus, ColorToken> = {
  PENDING: 'warning',
  APPROVED: 'primary',
  BORROWED: 'primary',
  RETURNED: 'success',
  OVERDUE: 'danger',
  REJECTED: 'textSecondary',
  CANCELLED: 'textSecondary',
};

export const borrowStatusLabel: Record<BorrowStatus, string> = {
  PENDING: 'Cho duyet',
  APPROVED: 'Da duyet',
  BORROWED: 'Dang muon',
  RETURNED: 'Da tra',
  OVERDUE: 'Qua han',
  REJECTED: 'Da tu choi',
  CANCELLED: 'Da huy',
};
