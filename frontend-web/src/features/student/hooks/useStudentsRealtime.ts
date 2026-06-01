import { useEffect } from 'react';
import { useQueryClient } from '@tanstack/react-query';
import { useRealtime } from '@/app/RealtimeProvider';
import { STUDENTS_QUERY_KEY } from './useStudents';

// Subscribe '/topic/students' và invalidate cache (list + detail + borrow-history) khi backend báo thay đổi.
// Mọi query bắt đầu bằng [STUDENTS_QUERY_KEY] đều được làm mới để refetch.
export function useStudentsRealtime() {
  const { subscribe } = useRealtime();
  const queryClient = useQueryClient();

  useEffect(() => {
    const off = subscribe('/topic/students', () => {
      queryClient.invalidateQueries({ queryKey: [STUDENTS_QUERY_KEY] });
    });
    return off;
  }, [subscribe, queryClient]);
}

export default useStudentsRealtime;
