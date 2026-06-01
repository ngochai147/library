import { useQuery } from '@tanstack/react-query';
import { fetchDashboard } from '../api/dashboard.api';
import type { DashboardStatisticsParams } from '../types/dashboard.types';

// Khóa query gốc cho dữ liệu dashboard.
export const DASHBOARD_QUERY_KEY = 'dashboard';

// Hook lấy số liệu dashboard (overview + tops + time-series) qua /dashboard/statistics.
export function useDashboard(params: DashboardStatisticsParams = {}) {
  return useQuery({
    queryKey: [DASHBOARD_QUERY_KEY, 'statistics', params],
    queryFn: () => fetchDashboard(params),
  });
}

export default useDashboard;
