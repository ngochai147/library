// Hook lấy danh sách sách (trang đầu, không từ khóa). Dùng cho BookListScreen khi chưa tìm kiếm.
import { useQuery } from '@tanstack/react-query';

import { fetchBooks } from '../api/book.api';
import { BOOK_QUERY_KEYS } from './bookQueryKeys';

export const useBooks = () => {
  return useQuery({
    queryKey: BOOK_QUERY_KEYS.list(),
    queryFn: () => fetchBooks(),
  });
};
