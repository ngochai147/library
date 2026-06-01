import { keepPreviousData, useQuery } from '@tanstack/react-query';
import { fetchBooks } from '../api/book.api';
import type { BookSearchParams } from '../types/book.types';

// Khóa query gốc cho danh sách sách.
export const BOOKS_QUERY_KEY = 'books';

// Hook lấy danh sách sách có phân trang + lọc.
export function useBooks(params: BookSearchParams) {
  return useQuery({
    queryKey: [BOOKS_QUERY_KEY, 'list', params],
    queryFn: () => fetchBooks(params),
    placeholderData: keepPreviousData,
  });
}

export default useBooks;
