// Hook gửi yêu cầu đăng ký mượn sách (mutation). Dùng cho nút "Đăng ký mượn" ở BookDetailScreen.
import { useMutation, useQueryClient } from '@tanstack/react-query';

import { useAuthStore } from '@/features/auth/store/auth.store';

import { createBorrowRequest } from '../api/book.api';
import { BOOK_QUERY_KEYS } from './bookQueryKeys';

export const useBorrowRequest = (bookId: number) => {
  const queryClient = useQueryClient();
  // Backend yêu cầu studentId trong body. Lấy id của người dùng đã đăng nhập.
  const studentId = useAuthStore((state) => state.user?.id);

  return useMutation({
    mutationFn: () => {
      if (studentId == null) {
        return Promise.reject(new Error('Bạn cần đăng nhập để mượn sách.'));
      }
      return createBorrowRequest(studentId, bookId);
    },
    onSuccess: () => {
      // Làm mới chi tiết + danh sách để cập nhật số lượng/tình trạng sau khi mượn.
      queryClient.invalidateQueries({ queryKey: BOOK_QUERY_KEYS.detail(bookId) });
      queryClient.invalidateQueries({ queryKey: BOOK_QUERY_KEYS.all });
    },
  });
};
