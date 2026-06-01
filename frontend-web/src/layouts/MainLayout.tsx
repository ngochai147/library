import type { CSSProperties } from 'react';
import { Outlet, useNavigate } from 'react-router-dom';
import { colors } from '@/theme/colors';
import { useAuthStore } from '@/app/store';
import { Button } from '@/components/Button';

// Layout chính cho khu vực đã đăng nhập (header + content).
export function MainLayout() {
  const navigate = useNavigate();
  const clearAuth = useAuthStore((state) => state.clearAuth);
  const user = useAuthStore((state) => state.user);

  const handleLogout = () => {
    clearAuth();
    navigate('/login');
  };

  const headerStyle: CSSProperties = {
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'space-between',
    padding: '12px 24px',
    backgroundColor: colors.primary,
    color: colors.surface,
  };
  const contentStyle: CSSProperties = {
    padding: 24,
    backgroundColor: colors.background,
    minHeight: 'calc(100vh - 56px)',
  };

  return (
    <div>
      <header style={headerStyle}>
        <strong style={{ fontSize: 18 }}>Smart Library Navigator</strong>
        <div style={{ display: 'flex', alignItems: 'center', gap: 12 }}>
          {user && <span style={{ fontSize: 14 }}>{user.fullName}</span>}
          <Button variant="secondary" onClick={handleLogout}>
            Đăng xuất
          </Button>
        </div>
      </header>
      <main style={contentStyle}>
        <Outlet />
      </main>
    </div>
  );
}

export default MainLayout;
