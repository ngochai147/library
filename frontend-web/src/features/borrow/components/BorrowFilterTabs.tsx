import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';
import type { MyBorrowsFilter } from '../types/borrow.types';

interface BorrowFilterTabsProps {
  value: MyBorrowsFilter;
  onChange: (filter: MyBorrowsFilter) => void;
}

const FILTER_OPTIONS: { value: MyBorrowsFilter; label: string }[] = [
  { value: 'BORROWING', label: 'Đang mượn' },
  { value: 'RETURNED', label: 'Đã trả' },
  { value: 'OVERDUE', label: 'Quá hạn' },
];

// Tab lọc danh sách phiếu mượn của sinh viên (đang mượn / đã trả / quá hạn).
export function BorrowFilterTabs({ value, onChange }: BorrowFilterTabsProps) {
  const containerStyle: CSSProperties = {
    display: 'flex',
    gap: 8,
    marginBottom: 16,
  };

  const tabStyle = (isActive: boolean): CSSProperties => ({
    padding: '8px 16px',
    borderRadius: 8,
    border: `1px solid ${isActive ? colors.primary : colors.border}`,
    backgroundColor: isActive ? colors.primary : colors.surface,
    color: isActive ? colors.surface : colors.textSecondary,
    fontWeight: 600,
    fontSize: 14,
    cursor: 'pointer',
  });

  return (
    <div style={containerStyle}>
      {FILTER_OPTIONS.map((option) => (
        <button
          key={option.value}
          type="button"
          style={tabStyle(option.value === value)}
          onClick={() => onChange(option.value)}
        >
          {option.label}
        </button>
      ))}
    </div>
  );
}

export default BorrowFilterTabs;
