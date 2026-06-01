import { useEffect } from 'react';
import { useQueryClient } from '@tanstack/react-query';
import { useRealtime } from '@/app/RealtimeProvider';
import { LOCATION_QUERY_KEY } from './useLocations';

// Lắng nghe realtime '/topic/book-locations' và làm mới danh sách/chi tiết vị trí.
export function useLocationsRealtime() {
  const { subscribe } = useRealtime();
  const qc = useQueryClient();

  useEffect(() => {
    const off = subscribe('/topic/book-locations', () =>
      qc.invalidateQueries({ queryKey: [LOCATION_QUERY_KEY] }),
    );
    return off;
  }, [subscribe, qc]);
}

export default useLocationsRealtime;
