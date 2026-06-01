import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';
import type { BorrowStatus } from '../types/borrow.types';
import { getBorrowStatusColor, getBorrowStatusLabel } from '../utils/borrowStatus.utils';

interface BorrowStatusBadgeProps {
  status: BorrowStatus;
}

// Badge hiển thị trạng thái phiếu mượn với màu lấy từ theme token.
export function BorrowStatusBadge({ status }: BorrowStatusBadgeProps) {
  const accent = getBorrowStatusColor(status);
  const badgeStyle: CSSProperties = {
    display: 'inline-block',
    padding: '2px 10px',
    borderRadius: 999,
    fontSize: 12,
    fontWeight: 600,
    color: colors.surface,
    backgroundColor: accent,
  };

  return <span style={badgeStyle}>{getBorrowStatusLabel(status)}</span>;
}

export default BorrowStatusBadge;
