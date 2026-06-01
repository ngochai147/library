// Subscribe '/topic/books' và invalidate các query của feature book khi backend báo thay đổi.
// Mọi query dưới BOOK_QUERY_KEYS.all (list / search / detail) được làm mới để refetch.
import { useEffect } from 'react';
import { useQueryClient } from '@tanstack/react-query';

import { useRealtime } from '@/providers/RealtimeProvider';
import { BOOK_QUERY_KEYS } from './bookQueryKeys';

export function useBooksRealtime() {
  const { subscribe } = useRealtime();
  const queryClient = useQueryClient();

  useEffect(() => {
    const off = subscribe('/topic/books', () => {
      queryClient.invalidateQueries({ queryKey: BOOK_QUERY_KEYS.all });
    });
    return off;
  }, [subscribe, queryClient]);
}

export default useBooksRealtime;
