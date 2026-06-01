// Hook gửi yêu cầu mượn sách. Sau khi thành công sẽ làm mới danh sách "đang mượn".
import { useMutation, useQueryClient } from '@tanstack/react-query';

import { createBorrowRequest } from '../api/borrow.api';
import type { BorrowRequest, CreateBorrowRequest } from '../types/borrow.types';
import { borrowKeys } from './borrowKeys';

export const useCreateBorrowRequest = () => {
  const queryClient = useQueryClient();

  return useMutation<BorrowRequest, Error, CreateBorrowRequest>({
    mutationFn: (payload) => createBorrowRequest(payload),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: borrowKeys.all });
    },
  });
};
