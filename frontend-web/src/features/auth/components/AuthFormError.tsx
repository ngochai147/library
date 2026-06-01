import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';

interface AuthFormErrorProps {
  message?: string | null;
}

// Hiển thị thông báo lỗi cấp form trong các trang xác thực.
export function AuthFormError({ message }: AuthFormErrorProps) {
  if (!message) {
    return null;
  }

  const wrapperStyle: CSSProperties = {
    backgroundColor: colors.primarySurface,
    border: `1px solid ${colors.danger}`,
    color: colors.danger,
    borderRadius: 8,
    padding: '8px 12px',
    fontSize: 13,
  };

  return (
    <div role="alert" style={wrapperStyle}>
      {message}
    </div>
  );
}

export default AuthFormError;
