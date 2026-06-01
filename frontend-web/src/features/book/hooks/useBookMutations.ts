import { useMutation, useQueryClient } from '@tanstack/react-query';
import { createBook, updateBook } from '../api/book.api';
import { BOOKS_QUERY_KEY } from './useBooks';
import type { BookFormValues, BookUpdateValues } from '../types/book.types';

// Hook tạo sách mới (thủ thư).
export function useCreateBook() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (values: BookFormValues) => createBook(values),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: [BOOKS_QUERY_KEY] });
    },
  });
}

// Hook cập nhật sách (thủ thư).
export function useUpdateBook(bookId: number) {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (values: BookUpdateValues) => updateBook(bookId, values),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: [BOOKS_QUERY_KEY] });
    },
  });
}
