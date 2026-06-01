import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';
import type { BookStatus } from '../types/book.types';

interface BookStatusBadgeProps {
  status: BookStatus;
}

// Badge tình trạng sách: còn sách -> success, hết sách -> danger.
export function BookStatusBadge({ status }: BookStatusBadgeProps) {
  const isAvailable = status === 'AVAILABLE';
  const badgeStyle: CSSProperties = {
    display: 'inline-block',
    padding: '2px 10px',
    borderRadius: 999,
    fontSize: 12,
    fontWeight: 600,
    color: colors.surface,
    backgroundColor: isAvailable ? colors.success : colors.danger,
  };

  return <span style={badgeStyle}>{isAvailable ? 'Còn sách' : 'Hết sách'}</span>;
}

export default BookStatusBadge;
