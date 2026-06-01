// Bảng màu chủ đạo XANH DA TRỜI — token dùng chung toàn bộ web.
// CẤM hard-code hex trong component/screen, luôn lấy token từ đây.
export const colors = {
  primary: '#0EA5E9',
  primaryDark: '#0284C7',
  primaryLight: '#7DD3FC',
  primarySurface: '#E0F2FE',
  secondary: '#0F172A',
  accent: '#38BDF8',
  success: '#22C55E',
  warning: '#F59E0B',
  danger: '#EF4444',
  info: '#0EA5E9',
  textPrimary: '#0F172A',
  textSecondary: '#64748B',
  border: '#E2E8F0',
  background: '#F8FAFC',
  surface: '#FFFFFF',
} as const;

export type ColorToken = keyof typeof colors;
