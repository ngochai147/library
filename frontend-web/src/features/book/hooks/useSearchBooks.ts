import { keepPreviousData, useQuery } from '@tanstack/react-query';
import { searchBooks } from '../api/book.api';
import { BOOKS_QUERY_KEY } from './useBooks';
import type { BookSearchParams } from '../types/book.types';

// Hook tìm kiếm sách theo từ khóa + bộ lọc.
// Chỉ kích hoạt khi có từ khóa hoặc bộ lọc, tránh gọi search rỗng.
export function useSearchBooks(params: BookSearchParams) {
  const hasCriteria = Boolean(params.keyword?.trim());

  return useQuery({
    queryKey: [BOOKS_QUERY_KEY, 'search', params],
    queryFn: () => searchBooks(params),
    enabled: hasCriteria,
    placeholderData: keepPreviousData,
  });
}

export default useSearchBooks;
