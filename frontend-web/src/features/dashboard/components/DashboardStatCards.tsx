import type { CSSProperties } from 'react';
import type { ColorToken } from '@/theme/colors';
import { StatCard } from './StatCard';
import type { DashboardSummary } from '../types/dashboard.types';

interface DashboardStatCardsProps {
  summary: DashboardSummary;
}

interface StatItem {
  key: keyof DashboardSummary;
  label: string;
  accentToken: ColorToken;
}

// Cấu hình các card thống kê tổng quan (mục 13 tài liệu thiết kế).
const STAT_ITEMS: StatItem[] = [
  { key: 'totalTitles', label: 'Tổng số đầu sách', accentToken: 'primary' },
  { key: 'totalBooks', label: 'Tổng số sách', accentToken: 'primary' },
  { key: 'availableBooks', label: 'Sách còn sẵn', accentToken: 'success' },
  { key: 'totalStudents', label: 'Tổng số sinh viên', accentToken: 'accent' },
  { key: 'currentlyBorrowed', label: 'Sách đang được mượn', accentToken: 'warning' },
  { key: 'overdue', label: 'Sách quá hạn', accentToken: 'danger' },
];

// Lưới các card thống kê tổng quan của dashboard.
export function DashboardStatCards({ summary }: DashboardStatCardsProps) {
  const gridStyle: CSSProperties = {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fit, minmax(180px, 1fr))',
    gap: 16,
  };

  return (
    <div style={gridStyle}>
      {STAT_ITEMS.map((item) => (
        <StatCard
          key={item.key}
          label={item.label}
          value={summary[item.key].toLocaleString('vi-VN')}
          accentToken={item.accentToken}
        />
      ))}
    </div>
  );
}

export default DashboardStatCards;
