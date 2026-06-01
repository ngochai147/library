import { useQuery } from '@tanstack/react-query';
import { fetchBookDetail } from '../api/book.api';
import { BOOKS_QUERY_KEY } from './useBooks';

// Hook lấy chi tiết một cuốn sách theo id.
export function useBookDetail(bookId: number | undefined) {
  return useQuery({
    queryKey: [BOOKS_QUERY_KEY, 'detail', bookId],
    queryFn: () => fetchBookDetail(bookId as number),
    enabled: typeof bookId === 'number' && !Number.isNaN(bookId),
  });
}

export default useBookDetail;
