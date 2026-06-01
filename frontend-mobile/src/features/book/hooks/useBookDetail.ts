// Hook lấy chi tiết một cuốn sách theo id. Dùng cho BookDetailScreen.
import { useQuery } from '@tanstack/react-query';

import { fetchBookDetail } from '../api/book.api';
import { BOOK_QUERY_KEYS } from './bookQueryKeys';

export const useBookDetail = (bookId: number) => {
  return useQuery({
    queryKey: BOOK_QUERY_KEYS.detail(bookId),
    queryFn: () => fetchBookDetail(bookId),
    enabled: Number.isFinite(bookId),
  });
};
