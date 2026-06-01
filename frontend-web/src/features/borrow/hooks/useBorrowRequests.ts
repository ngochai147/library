import { useQuery } from '@tanstack/react-query';
import { fetchBorrowRequests } from '../api/borrow.api';
import { borrowQueryKeys } from './borrow.queryKeys';
import type { BorrowRequestsQuery } from '../types/borrow.types';

// Hook lấy danh sách yêu cầu mượn đang chờ thủ thư duyệt. Dùng cho BorrowRequestsPage.
export function useBorrowRequests(query: BorrowRequestsQuery = {}) {
  return useQuery({
    queryKey: borrowQueryKeys.requests(query),
    queryFn: () => fetchBorrowRequests(query),
  });
}

export default useBorrowRequests;
