import type { CSSProperties } from 'react';
import { Link } from 'react-router-dom';
import { colors } from '@/theme/colors';

interface AuthLinkProps {
  to: string;
  label: string;
}

// Liên kết điều hướng giữa các trang xác thực (đăng nhập / đăng ký / quên mật khẩu).
export function AuthLink({ to, label }: AuthLinkProps) {
  const linkStyle: CSSProperties = {
    color: colors.primary,
    fontSize: 13,
    fontWeight: 600,
    textDecoration: 'none',
  };

  return (
    <Link to={to} style={linkStyle}>
      {label}
    </Link>
  );
}

export default AuthLink;
