import { useEffect } from 'react';
import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';
import { useNotificationStore } from '@/app/notificationStore';
import type { ToastNotification } from '@/app/notificationStore';

// Thời gian hiển thị mỗi toast trước khi tự ẩn (ms).
const TOAST_DURATION = 4000;

const containerStyle: CSSProperties = {
  position: 'fixed',
  top: 16,
  right: 16,
  zIndex: 1000,
  display: 'flex',
  flexDirection: 'column',
  gap: 8,
  maxWidth: 320,
};

const toastStyle: CSSProperties = {
  display: 'flex',
  alignItems: 'flex-start',
  gap: 8,
  padding: '12px 14px',
  borderRadius: 8,
  backgroundColor: colors.surface,
  border: `1px solid ${colors.border}`,
  borderLeft: `4px solid ${colors.primary}`,
  boxShadow: '0 4px 12px rgba(15, 23, 42, 0.12)',
  fontSize: 13,
  color: colors.textPrimary,
};

const closeButtonStyle: CSSProperties = {
  marginLeft: 'auto',
  border: 'none',
  background: 'transparent',
  color: colors.textSecondary,
  cursor: 'pointer',
  fontSize: 16,
  lineHeight: 1,
  padding: 0,
};

interface ToastItemProps {
  toast: ToastNotification;
}

// Một dòng toast: tự ẩn sau TOAST_DURATION, hoặc đóng thủ công.
function ToastItem({ toast }: ToastItemProps) {
  const dismissToast = useNotificationStore((state) => state.dismissToast);

  useEffect(() => {
    const timer = window.setTimeout(() => dismissToast(toast.id), TOAST_DURATION);
    return () => window.clearTimeout(timer);
  }, [toast.id, dismissToast]);

  return (
    <div style={toastStyle} role="status">
      <span>{toast.message}</span>
      <button
        type="button"
        style={closeButtonStyle}
        aria-label="Đóng thông báo"
        onClick={() => dismissToast(toast.id)}
      >
        ×
      </button>
    </div>
  );
}

// Container toast toàn cục — render trong RealtimeProvider, hiển thị thông báo /user/queue.
export function ToastContainer() {
  const toasts = useNotificationStore((state) => state.toasts);
  if (toasts.length === 0) return null;
  return (
    <div style={containerStyle}>
      {toasts.map((toast) => (
        <ToastItem key={toast.id} toast={toast} />
      ))}
    </div>
  );
}

export default ToastContainer;
