// Hook tìm kiếm sách theo từ khóa. Chỉ gọi API khi từ khóa (đã trim) không rỗng.
import { useQuery } from '@tanstack/react-query';

import { fetchBooks } from '../api/book.api';
import { BOOK_QUERY_KEYS } from './bookQueryKeys';

export const useSearchBooks = (keyword: string) => {
  const trimmedKeyword = keyword.trim();
  const isEnabled = trimmedKeyword.length > 0;

  return useQuery({
    queryKey: BOOK_QUERY_KEYS.search(trimmedKeyword),
    queryFn: () => fetchBooks({ keyword: trimmedKeyword }),
    enabled: isEnabled,
  });
};
