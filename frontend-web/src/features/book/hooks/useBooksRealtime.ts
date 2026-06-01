import { useEffect } from 'react';
import { useQueryClient } from '@tanstack/react-query';
import { useRealtime } from '@/app/RealtimeProvider';
import { BOOKS_QUERY_KEY } from './useBooks';

// Subscribe '/topic/books' và invalidate cache danh sách + chi tiết sách khi backend báo thay đổi.
// Mọi query bắt đầu bằng [BOOKS_QUERY_KEY] (list + detail) đều được làm mới để refetch.
export function useBooksRealtime() {
  const { subscribe } = useRealtime();
  const queryClient = useQueryClient();

  useEffect(() => {
    const off = subscribe('/topic/books', () => {
      queryClient.invalidateQueries({ queryKey: [BOOKS_QUERY_KEY] });
    });
    return off;
  }, [subscribe, queryClient]);
}

export default useBooksRealtime;
