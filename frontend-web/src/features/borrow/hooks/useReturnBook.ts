import { useMutation, useQueryClient } from '@tanstack/react-query';
import { returnBook } from '../api/borrow.api';
import { borrowQueryKeys } from './borrow.queryKeys';
import type { ReturnBookRequest } from '../types/borrow.types';

// Hook cho thủ thư xác nhận trả sách. Sau khi thành công làm mới các danh sách
// và chi tiết phiếu mượn liên quan.
export function useReturnBook() {
  const queryClient = useQueryClient();

  return useMutation({
    mutationFn: (payload: ReturnBookRequest) => returnBook(payload),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: borrowQueryKeys.all });
    },
  });
}

export default useReturnBook;
