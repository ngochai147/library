// Kiểu dữ liệu cho feature dashboard — đồng bộ với DTO backend (dashboard module).
// Tham chiếu các chỉ số ở mục 13 (Dashboard thống kê) của tài liệu thiết kế.
// Khớp với DashboardStatisticsResponse: { overview, topBooks[], topCategories[],
// topStudents[], borrowTimeSeries[] }.

// Đơn vị độ phân giải của time-series (khớp enum TimeGranularity backend).
export type TimeGranularity = 'DAY' | 'MONTH';

// Tham số truy vấn cho GET /dashboard/statistics (DashboardStatisticsRequest).
export interface DashboardStatisticsParams {
  fromDate?: string;
  toDate?: string;
  granularity?: TimeGranularity;
  topLimit?: number;
}

// Số liệu tổng quan hiển thị trên các card thống kê (DashboardOverviewResponse).
export interface DashboardSummary {
  totalTitles: number;
  totalBooks: number;
  availableBooks: number;
  totalStudents: number;
  currentlyBorrowed: number;
  overdue: number;
}

// Một mục trong bảng xếp hạng sách được mượn nhiều (TopBookResponse).
export interface TopBorrowedBook {
  bookId: number;
  title: string;
  borrowCount: number;
}

// Một mục trong bảng xếp hạng thể loại được đọc nhiều (TopCategoryResponse).
export interface TopCategory {
  categoryId: number;
  name: string;
  borrowCount: number;
}

// Một mục trong bảng xếp hạng sinh viên mượn nhiều nhất (TopStudentResponse).
export interface TopStudent {
  studentId: number;
  fullName: string;
  studentCode: string;
  borrowCount: number;
}

// Một điểm dữ liệu thống kê mượn sách theo thời gian (TimeSeriesPointResponse).
export interface BorrowTrendPoint {
  // Nhãn thời gian (ví dụ ngày 'YYYY-MM-DD' hoặc tháng 'YYYY-MM').
  period: string;
  borrowCount: number;
}

// Toàn bộ dữ liệu dashboard trả về từ backend (DashboardStatisticsResponse),
// đã map sang tên thân thiện cho FE.
export interface Dashboard {
  summary: DashboardSummary;
  topBorrowedBooks: TopBorrowedBook[];
  topCategories: TopCategory[];
  topStudents: TopStudent[];
  borrowTrend: BorrowTrendPoint[];
}
