// Hook lấy chi tiết một phiếu mượn để theo dõi trạng thái.
import { useQuery } from '@tanstack/react-query';

import { fetchBorrowDetail } from '../api/borrow.api';
import type { BorrowDetail } from '../types/borrow.types';
import { borrowKeys } from './borrowKeys';

export const useBorrowDetail = (borrowId: number) => {
  return useQuery<BorrowDetail>({
    queryKey: borrowKeys.detail(borrowId),
    queryFn: () => fetchBorrowDetail(borrowId),
    enabled: borrowId > 0,
  });
};
