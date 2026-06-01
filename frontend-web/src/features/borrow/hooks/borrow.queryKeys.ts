import type { BorrowRequestsQuery, MyBorrowsQuery } from '../types/borrow.types';

// Query key dùng chung cho react-query trong feature borrow.
// Tập trung tại một nơi để invalidate nhất quán giữa các hook.
export const borrowQueryKeys = {
  all: ['borrow'] as const,
  myBorrows: (query: MyBorrowsQuery) => [...borrowQueryKeys.all, 'me', query] as const,
  detail: (borrowId: number) => [...borrowQueryKeys.all, 'detail', borrowId] as const,
  requests: (query: BorrowRequestsQuery) =>
    [...borrowQueryKeys.all, 'requests', query] as const,
};
