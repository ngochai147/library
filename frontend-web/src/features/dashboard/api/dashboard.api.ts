import axiosClient from '@/lib/axios';
import type { ApiResponse } from '@/types/common.types';
import type {
  Dashboard,
  DashboardStatisticsParams,
} from '../types/dashboard.types';

// Endpoint thống kê dashboard (baseURL axios đã có '/api', path để tương đối).
const DASHBOARD_STATISTICS_ENDPOINT = '/dashboard/statistics';

// Shape thô trả về từ backend (DashboardStatisticsResponse) trước khi map.
interface DashboardStatisticsResponse {
  overview: {
    totalTitles: number;
    totalBooks: number;
    availableBooks: number;
    totalStudents: number;
    currentlyBorrowed: number;
    overdue: number;
  };
  topBooks: { bookId: number; title: string; borrowCount: number }[];
  topCategories: { categoryId: number; name: string; borrowCount: number }[];
  topStudents: {
    studentId: number;
    fullName: string;
    studentCode: string;
    borrowCount: number;
  }[];
  borrowTimeSeries: { period: string; borrowCount: number }[];
}

// Map response backend sang shape FE: overview -> summary,
// topBooks -> topBorrowedBooks, borrowTimeSeries -> borrowTrend.
function toDashboard(response: DashboardStatisticsResponse): Dashboard {
  return {
    summary: response.overview,
    topBorrowedBooks: response.topBooks ?? [],
    topCategories: response.topCategories ?? [],
    topStudents: response.topStudents ?? [],
    borrowTrend: response.borrowTimeSeries ?? [],
  };
}

// Lấy toàn bộ số liệu dashboard (overview + tops + time-series) trong 1 call.
export async function fetchDashboard(
  params: DashboardStatisticsParams = {},
): Promise<Dashboard> {
  const response = await axiosClient.get<ApiResponse<DashboardStatisticsResponse>>(
    DASHBOARD_STATISTICS_ENDPOINT,
    { params },
  );
  return toDashboard(response.data.data);
}
