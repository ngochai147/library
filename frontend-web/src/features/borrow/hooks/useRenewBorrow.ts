import { useMutation, useQueryClient } from '@tanstack/react-query';
import { renewBorrow } from '../api/borrow.api';
import { borrowQueryKeys } from './borrow.queryKeys';
import type { RenewBorrowRequest } from '../types/borrow.types';

// Hook cho sinh viên gia hạn phiếu mượn. Sau khi thành công làm mới danh sách
// và chi tiết phiếu mượn liên quan.
export function useRenewBorrow() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (payload: RenewBorrowRequest) => renewBorrow(payload),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: borrowQueryKeys.all });
    },
  });
}

export default useRenewBorrow;
