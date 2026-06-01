import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';
import { Card } from '@/components/Card';
import type { BorrowTrendPoint } from '../types/dashboard.types';

interface BorrowTrendChartProps {
  points: BorrowTrendPoint[];
}

// Chiều cao tối đa của cột (px).
const MAX_BAR_HEIGHT = 160;

// Chart cột đơn giản thể hiện thống kê mượn sách theo thời gian.
// Dùng thuần CSS (không thêm thư viện), màu lấy từ theme.
export function BorrowTrendChart({ points }: BorrowTrendChartProps) {
  const maxValue = points.reduce((max, point) => Math.max(max, point.borrowCount), 0);

  const chartStyle: CSSProperties = {
    display: 'flex',
    alignItems: 'flex-end',
    gap: 12,
    height: MAX_BAR_HEIGHT,
    paddingTop: 8,
  };
  const columnStyle: CSSProperties = {
    display: 'flex',
    flexDirection: 'column',
    alignItems: 'center',
    justifyContent: 'flex-end',
    flex: 1,
    minWidth: 0,
  };
  const labelStyle: CSSProperties = {
    marginTop: 6,
    fontSize: 11,
    color: colors.textSecondary,
    textAlign: 'center',
    whiteSpace: 'nowrap',
    overflow: 'hidden',
    textOverflow: 'ellipsis',
    maxWidth: '100%',
  };
  const emptyStyle: CSSProperties = { color: colors.textSecondary, fontSize: 14, margin: 0 };

  return (
    <Card title="Thống kê mượn sách theo thời gian">
      {points.length === 0 ? (
        <p style={emptyStyle}>Chưa có dữ liệu thống kê.</p>
      ) : (
        <div style={chartStyle}>
          {points.map((point) => {
            const ratio = maxValue > 0 ? point.borrowCount / maxValue : 0;
            const barStyle: CSSProperties = {
              width: '100%',
              maxWidth: 48,
              height: Math.max(4, Math.round(ratio * MAX_BAR_HEIGHT)),
              backgroundColor: colors.primary,
              borderRadius: '6px 6px 0 0',
            };
            const countStyle: CSSProperties = {
              fontSize: 12,
              color: colors.textPrimary,
              marginBottom: 4,
            };
            return (
              <div key={point.period} style={columnStyle}>
                <span style={countStyle}>{point.borrowCount}</span>
                <div style={barStyle} title={`${point.period}: ${point.borrowCount}`} />
                <span style={labelStyle}>{point.period}</span>
              </div>
            );
          })}
        </div>
      )}
    </Card>
  );
}

export default BorrowTrendChart;
