import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';
import type { StudentStatus } from '../types/student.types';
import { getStudentStatusColor, getStudentStatusLabel } from '../utils/studentStatus.utils';

interface StudentStatusBadgeProps {
  status: StudentStatus;
}

// Badge hiển thị trạng thái tài khoản sinh viên với màu lấy từ theme token.
export function StudentStatusBadge({ status }: StudentStatusBadgeProps) {
  const accent = getStudentStatusColor(status);
  const badgeStyle: CSSProperties = {
    display: 'inline-block',
    padding: '2px 10px',
    borderRadius: 999,
    fontSize: 12,
    fontWeight: 600,
    color: colors.surface,
    backgroundColor: accent,
  };

  return <span style={badgeStyle}>{getStudentStatusLabel(status)}</span>;
}

export default StudentStatusBadge;
