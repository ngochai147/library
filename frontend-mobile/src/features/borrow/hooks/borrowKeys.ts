// Khóa cache React Query cho feature borrow (gom một chỗ để tránh lệch key giữa các hook).
import type { BorrowFilter } from '../types/borrow.types';

export const borrowKeys = {
  all: ['borrows'] as const,
  list: (filter: BorrowFilter, studentId?: number) =>
    [...borrowKeys.all, 'list', filter, studentId] as const,
  detail: (borrowId: number) => [...borrowKeys.all, 'detail', borrowId] as const,
};
