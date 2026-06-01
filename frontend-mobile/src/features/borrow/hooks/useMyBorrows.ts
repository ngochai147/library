// Hook lấy danh sách phiếu mượn của người dùng theo tab lọc (đang mượn/đã trả/quá hạn).
import { useQuery } from '@tanstack/react-query';

import { fetchMyBorrows } from '../api/borrow.api';
import type { BorrowFilter, BorrowSummary } from '../types/borrow.types';
import { borrowKeys } from './borrowKeys';

export const useMyBorrows = (filter: BorrowFilter, studentId: number | undefined) => {
  return useQuery<BorrowSummary[]>({
    queryKey: borrowKeys.list(filter, studentId),
    queryFn: async () => {
      const result = await fetchMyBorrows({ filter, studentId });
      return result.content;
    },
    // Chỉ fetch khi đã biết studentId để tránh lấy phiếu của MỌI sinh viên.
    enabled: studentId != null,
  });
};
