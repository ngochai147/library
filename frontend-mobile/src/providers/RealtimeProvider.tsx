// Provider mở 1 kết nối realtime (STOMP/WebSocket) duy nhất cho toàn app khi đã đăng nhập,
// đóng khi đăng xuất. Cung cấp hàm subscribe qua context để các feature hook dùng chung.
// Kênh /user/queue/notifications được xử lý tại đây (hiện log/Alert nhẹ).
import { createContext, useContext, useEffect, useMemo, type ReactNode } from 'react';
import { Alert } from 'react-native';
import { useQueryClient } from '@tanstack/react-query';

import {
  activateRealtime,
  deactivateRealtime,
  onRealtimeReconnect,
  subscribe as subscribeRaw,
} from '@/lib/realtime';
import type { RealtimeMessage } from '@/types/api.types';
import { useAuthStore } from '@/features/auth/store/auth.store';

const USER_NOTIFICATIONS_TOPIC = '/user/queue/notifications';

interface RealtimeContextValue {
  // Đăng ký nhận message trên 1 topic; trả về hàm unsubscribe.
  subscribe: <T = unknown>(
    topic: string,
    handler: (payload: T) => void,
  ) => () => void;
}

const RealtimeContext = createContext<RealtimeContextValue | null>(null);

export function RealtimeProvider({ children }: { children: ReactNode }) {
  const isAuthenticated = useAuthStore((state) => state.isAuthenticated);
  const queryClient = useQueryClient();

  // Kết nối khi đăng nhập, đóng khi đăng xuất.
  useEffect(() => {
    if (!isAuthenticated) return;

    activateRealtime();

    // Sau mỗi lần REconnect: invalidate toàn bộ query để backfill dữ liệu đã bỏ lỡ
    // trong lúc mất mạng (các sự kiện realtime không được gửi lại).
    const offReconnect = onRealtimeReconnect(() => {
      void queryClient.invalidateQueries();
    });

    // Kênh thông báo riêng cho user: hiện tại chỉ log/Alert nhẹ.
    // Text lấy từ payload.message (khớp key "message" do BorrowRealtimeListener gửi).
    const unsubscribe = subscribeRaw<RealtimeMessage<{ message?: string }>>(
      USER_NOTIFICATIONS_TOPIC,
      (payload) => {
        // eslint-disable-next-line no-console
        console.log('[realtime] notification', payload);
        Alert.alert('Thông báo', payload?.payload?.message ?? 'Bạn có thông báo mới');
      },
    );

    return () => {
      offReconnect();
      unsubscribe();
      void deactivateRealtime();
    };
  }, [isAuthenticated, queryClient]);

  const value = useMemo<RealtimeContextValue>(
    () => ({
      subscribe: <T,>(topic: string, handler: (payload: T) => void) =>
        subscribeRaw<T>(topic, (payload) => handler(payload)),
    }),
    [],
  );

  return <RealtimeContext.Provider value={value}>{children}</RealtimeContext.Provider>;
}

// Hook truy cập realtime context. Dùng trong feature hook để subscribe + invalidate React Query.
export function useRealtime(): RealtimeContextValue {
  const context = useContext(RealtimeContext);
  if (!context) {
    throw new Error('useRealtime phải được dùng bên trong <RealtimeProvider>');
  }
  return context;
}
