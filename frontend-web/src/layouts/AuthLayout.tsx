import type { CSSProperties } from 'react';
import { Outlet } from 'react-router-dom';
import { colors } from '@/theme/colors';

// Layout cho các trang xác thực (đăng nhập, đăng ký, quên mật khẩu).
export function AuthLayout() {
  const wrapperStyle: CSSProperties = {
    minHeight: '100vh',
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: colors.background,
    padding: 16,
  };
  const cardStyle: CSSProperties = {
    width: '100%',
    maxWidth: 420,
    backgroundColor: colors.surface,
    border: `1px solid ${colors.border}`,
    borderRadius: 16,
    padding: 32,
    boxShadow: '0 4px 12px rgba(15, 23, 42, 0.08)',
  };

  return (
    <div style={wrapperStyle}>
      <div style={cardStyle}>
        <h1 style={{ color: colors.primary, fontSize: 22, textAlign: 'center', marginTop: 0 }}>
          Smart Library Navigator
        </h1>
        <Outlet />
      </div>
    </div>
  );
}

export default AuthLayout;
