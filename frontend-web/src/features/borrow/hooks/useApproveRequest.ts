import { useMutation, useQueryClient } from '@tanstack/react-query';
import { approveBorrowRequest } from '../api/borrow.api';
import { borrowQueryKeys } from './borrow.queryKeys';
import type { ApproveRequest } from '../types/borrow.types';

// Hook cho thủ thư duyệt/từ chối yêu cầu mượn. Sau khi thành công làm mới
// danh sách yêu cầu và các phiếu mượn liên quan.
export function useApproveRequest() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (payload: ApproveRequest) => approveBorrowRequest(payload),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: borrowQueryKeys.all });
    },
  });
}

export default useApproveRequest;
