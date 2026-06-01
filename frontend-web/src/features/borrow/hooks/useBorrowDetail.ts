import { useQuery } from '@tanstack/react-query';
import { fetchBorrowDetail } from '../api/borrow.api';
import { borrowQueryKeys } from './borrow.queryKeys';

// Hook lấy chi tiết một phiếu mượn. Dùng cho BorrowDetailPage.
export function useBorrowDetail(borrowId: number | undefined) {
  return useQuery({
    queryKey: borrowQueryKeys.detail(borrowId ?? 0),
    queryFn: () => fetchBorrowDetail(borrowId as number),
    enabled: typeof borrowId === 'number' && borrowId > 0,
  });
}

export default useBorrowDetail;
