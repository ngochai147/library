import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';
import { Spinner } from '@/components/Spinner';
import { DashboardStatCards } from '../components/DashboardStatCards';
import { BorrowTrendChart } from '../components/BorrowTrendChart';
import { TopRankingList } from '../components/TopRankingList';
import type { RankingItem } from '../components/TopRankingList';
import { useDashboard } from '../hooks/useDashboard';
import { useDashboardRealtime } from '../hooks/useDashboardRealtime';

// Trang dashboard tổng quan: card thống kê + chart mượn theo thời gian + top xếp hạng.
export function DashboardPage() {
  const dashboardQuery = useDashboard();
  useDashboardRealtime();

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 20 };
  const titleStyle: CSSProperties = { margin: 0, fontSize: 22, color: colors.textPrimary };
  const rankingsGridStyle: CSSProperties = {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fit, minmax(280px, 1fr))',
    gap: 16,
  };
  const centerStyle: CSSProperties = { display: 'flex', justifyContent: 'center', padding: 32 };

  if (dashboardQuery.isLoading) {
    return (
      <div style={pageStyle}>
        <h2 style={titleStyle}>Dashboard tổng quan</h2>
        <div style={centerStyle}>
          <Spinner size={32} />
        </div>
      </div>
    );
  }

  if (dashboardQuery.isError || !dashboardQuery.data) {
    return (
      <div style={pageStyle}>
        <h2 style={titleStyle}>Dashboard tổng quan</h2>
        <p style={{ color: colors.danger }}>Không tải được dữ liệu dashboard. Vui lòng thử lại.</p>
      </div>
    );
  }

  const { summary, topBorrowedBooks, topCategories, topStudents, borrowTrend } =
    dashboardQuery.data;

  const topBookItems: RankingItem[] = topBorrowedBooks.map((book) => ({
    id: book.bookId,
    label: book.title,
    count: book.borrowCount,
  }));

  const topCategoryItems: RankingItem[] = topCategories.map((category) => ({
    id: category.categoryId,
    label: category.name,
    count: category.borrowCount,
  }));

  const topStudentItems: RankingItem[] = topStudents.map((student) => ({
    id: student.studentId,
    label: student.fullName,
    subLabel: student.studentCode,
    count: student.borrowCount,
  }));

  return (
    <div style={pageStyle}>
      <h2 style={titleStyle}>Dashboard tổng quan</h2>

      <DashboardStatCards summary={summary} />

      <BorrowTrendChart points={borrowTrend} />

      <div style={rankingsGridStyle}>
        <TopRankingList title="Top sách được mượn nhiều" items={topBookItems} />
        <TopRankingList title="Top thể loại được đọc nhiều" items={topCategoryItems} />
        <TopRankingList title="Sinh viên mượn nhiều nhất" items={topStudentItems} />
      </div>
    </div>
  );
}

export default DashboardPage;
