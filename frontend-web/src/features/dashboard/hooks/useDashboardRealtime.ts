import { useEffect } from 'react';
import { useQueryClient } from '@tanstack/react-query';
import { useRealtime } from '@/app/RealtimeProvider';
import { DASHBOARD_QUERY_KEY } from './useDashboard';

// Lắng nghe realtime '/topic/dashboard' và làm mới số liệu dashboard.
export function useDashboardRealtime() {
  const { subscribe } = useRealtime();
  const qc = useQueryClient();

  useEffect(() => {
    const off = subscribe('/topic/dashboard', () =>
      qc.invalidateQueries({ queryKey: [DASHBOARD_QUERY_KEY] }),
    );
    return off;
  }, [subscribe, qc]);
}

export default useDashboardRealtime;
