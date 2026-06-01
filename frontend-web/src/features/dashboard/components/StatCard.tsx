import type { CSSProperties, ReactNode } from 'react';
import { colors } from '@/theme/colors';
import type { ColorToken } from '@/theme/colors';
import { Card } from '@/components/Card';

interface StatCardProps {
  label: string;
  value: ReactNode;
  // Token màu nhấn cho giá trị (mặc định primary).
  accentToken?: ColorToken;
}

// Card hiển thị một chỉ số thống kê đơn lẻ (label + giá trị).
export function StatCard({ label, value, accentToken = 'primary' }: StatCardProps) {
  const labelStyle: CSSProperties = {
    margin: 0,
    fontSize: 13,
    color: colors.textSecondary,
  };
  const valueStyle: CSSProperties = {
    margin: '8px 0 0',
    fontSize: 28,
    fontWeight: 700,
    color: colors[accentToken],
  };

  return (
    <Card>
      <p style={labelStyle}>{label}</p>
      <p style={valueStyle}>{value}</p>
    </Card>
  );
}

export default StatCard;
