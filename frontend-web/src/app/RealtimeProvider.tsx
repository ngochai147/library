import { createContext, useCallback, useContext, useEffect, useMemo, useRef } from 'react';
import type { ReactNode } from 'react';
import { useQueryClient } from '@tanstack/react-query';
import type { StompSubscription } from '@stomp/stompjs';
import { getRealtimeClient, subscribe as subscribeTopic } from '@/lib/realtime';
import { useAuthStore } from '@/app/store';
import { useNotificationStore } from '@/app/notificationStore';
import { ToastContainer } from '@/components/Toast';
import { borrowQueryKeys } from '@/features/borrow/hooks/borrow.queryKeys';
import type {
  RealtimeContextValue,
  RealtimeHandler,
  RealtimeMessage,
} from '@/types/realtime.types';

// Topic thông báo riêng cho user hiện tại (duyệt mượn, nhắc quá hạn...).
const USER_NOTIFICATIONS_TOPIC = '/user/queue/notifications';

const RealtimeContext = createContext<RealtimeContextValue | null>(null);

// Một đăng ký đang chờ: giữ topic + handler để (re)attach mỗi khi client connect.
interface PendingSubscription {
  topic: string;
  handler: RealtimeHandler;
  stompSubscription: StompSubscription | null;
}

interface RealtimeProviderProps {
  children: ReactNode;
}

// Provider mở DUY NHẤT một kết nối STOMP cho toàn app khi đã đăng nhập, đóng khi đăng xuất.
// Cung cấp subscribe() qua context để mỗi feature tự subscribe topic + invalidate React Query.
// Phải bọc BÊN TRONG QueryClientProvider để hook feature dùng được queryClient.
export function RealtimeProvider({ children }: RealtimeProviderProps) {
  const isAuthenticated = useAuthStore((state) => state.isAuthenticated);
  const queryClient = useQueryClient();
  const pushToast = useNotificationStore((state) => state.pushToast);

  // Danh sách đăng ký còn sống; dùng ref để giữ ổn định qua các lần render.
  const subscriptionsRef = useRef<Set<PendingSubscription>>(new Set());
  // Cờ cho biết STOMP đang connected (để attach ngay hay chờ onConnect).
  const isConnectedRef = useRef(false);

  // Gắn (attach) một đăng ký vào STOMP client nếu đang connected.
  const attach = useCallback((entry: PendingSubscription) => {
    if (!isConnectedRef.current || entry.stompSubscription) {
      return;
    }
    const client = getRealtimeClient();
    entry.stompSubscription = subscribeTopic(client, entry.topic, entry.handler);
  }, []);

  // subscribe được cung cấp cho feature: trả về hàm hủy đăng ký.
  const subscribe = useCallback(
    <TPayload = unknown,>(topic: string, handler: RealtimeHandler<TPayload>) => {
      const entry: PendingSubscription = {
        topic,
        handler: handler as RealtimeHandler,
        stompSubscription: null,
      };
      subscriptionsRef.current.add(entry);
      attach(entry);

      return () => {
        entry.stompSubscription?.unsubscribe();
        entry.stompSubscription = null;
        subscriptionsRef.current.delete(entry);
      };
    },
    [attach],
  );

  // Xử lý thông báo riêng cho user: hiển thị toast nhẹ với payload.message và (lưới an toàn)
  // invalidate cache borrow để các trang phụ thuộc tự refetch.
  const handleUserNotification = useCallback(
    (message: RealtimeMessage<{ message?: string } | undefined>) => {
      const text =
        message.payload?.message ?? 'Bạn có một thông báo mới.';
      pushToast(text);
      queryClient.invalidateQueries({ queryKey: borrowQueryKeys.all });
    },
    [pushToast, queryClient],
  );

  useEffect(() => {
    // Chưa đăng nhập: không mở kết nối nào.
    if (!isAuthenticated) {
      return;
    }

    const client = getRealtimeClient();

    client.onConnect = () => {
      isConnectedRef.current = true;
      // (Re)attach mọi đăng ký feature đang chờ sau khi (re)connect.
      subscriptionsRef.current.forEach((entry) => {
        entry.stompSubscription = null;
        attach(entry);
      });
    };

    client.onDisconnect = () => {
      isConnectedRef.current = false;
      subscriptionsRef.current.forEach((entry) => {
        entry.stompSubscription = null;
      });
    };

    // Tự subscribe kênh thông báo riêng cho user ở một nơi dùng chung.
    const unsubscribeNotifications = subscribe(
      USER_NOTIFICATIONS_TOPIC,
      handleUserNotification,
    );

    if (!client.active) {
      client.activate();
    }

    return () => {
      unsubscribeNotifications();
      isConnectedRef.current = false;
      // Đăng xuất / unmount: đóng kết nối. (deactivate trả Promise; bỏ qua kết quả.)
      void client.deactivate();
    };
  }, [isAuthenticated, attach, subscribe, handleUserNotification]);

  const value = useMemo<RealtimeContextValue>(() => ({ subscribe }), [subscribe]);

  return (
    <RealtimeContext.Provider value={value}>
      {children}
      <ToastContainer />
    </RealtimeContext.Provider>
  );
}

// Hook cho feature dùng để subscribe topic và invalidate React Query.
export function useRealtime(): RealtimeContextValue {
  const context = useContext(RealtimeContext);
  if (!context) {
    throw new Error('useRealtime phải được dùng bên trong <RealtimeProvider>.');
  }
  return context;
}

export default RealtimeProvider;
