import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';
import { Card } from '@/components/Card';

export interface RankingItem {
  // Khóa duy nhất của dòng.
  id: string | number;
  // Nhãn chính (tên sách / tên thể loại).
  label: string;
  // Nhãn phụ tùy chọn (ví dụ tác giả).
  subLabel?: string;
  // Giá trị số (số lượt mượn).
  count: number;
}

interface TopRankingListProps {
  title: string;
  items: RankingItem[];
  // Đơn vị hiển thị bên cạnh giá trị (mặc định "lượt mượn").
  countUnit?: string;
}

// Danh sách xếp hạng dùng chung cho "Top sách được mượn" và "Top thể loại".
export function TopRankingList({ title, items, countUnit = 'lượt mượn' }: TopRankingListProps) {
  const listStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 10 };
  const rowStyle: CSSProperties = {
    display: 'flex',
    alignItems: 'center',
    gap: 12,
  };
  const rankStyle: CSSProperties = {
    flex: '0 0 auto',
    width: 24,
    height: 24,
    borderRadius: '50%',
    backgroundColor: colors.primarySurface,
    color: colors.primaryDark,
    fontSize: 12,
    fontWeight: 700,
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
  };
  const infoStyle: CSSProperties = { flex: 1, minWidth: 0 };
  const labelStyle: CSSProperties = {
    margin: 0,
    fontSize: 14,
    color: colors.textPrimary,
    whiteSpace: 'nowrap',
    overflow: 'hidden',
    textOverflow: 'ellipsis',
  };
  const subLabelStyle: CSSProperties = { margin: 0, fontSize: 12, color: colors.textSecondary };
  const countStyle: CSSProperties = {
    flex: '0 0 auto',
    fontSize: 13,
    fontWeight: 600,
    color: colors.primary,
  };
  const emptyStyle: CSSProperties = { color: colors.textSecondary, fontSize: 14, margin: 0 };

  return (
    <Card title={title}>
      {items.length === 0 ? (
        <p style={emptyStyle}>Chưa có dữ liệu.</p>
      ) : (
        <div style={listStyle}>
          {items.map((item, index) => (
            <div key={item.id} style={rowStyle}>
              <span style={rankStyle}>{index + 1}</span>
              <div style={infoStyle}>
                <p style={labelStyle}>{item.label}</p>
                {item.subLabel && <p style={subLabelStyle}>{item.subLabel}</p>}
              </div>
              <span style={countStyle}>
                {item.count.toLocaleString('vi-VN')} {countUnit}
              </span>
            </div>
          ))}
        </div>
      )}
    </Card>
  );
}

export default TopRankingList;
