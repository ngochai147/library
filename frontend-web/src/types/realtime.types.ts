// Kiểu dữ liệu realtime dùng chung, đồng bộ với backend shared/realtime.RealtimeMessage<T>.

// Hành động chuẩn của một message realtime.
export type RealtimeAction = 'CREATED' | 'UPDATED' | 'DELETED' | 'STATUS_CHANGED';

// Envelope chuẩn cho mọi message realtime. Payload tối thiểu (thường là { id, action }),
// client tự refetch chi tiết qua React Query.
export interface RealtimeMessage<TPayload = unknown> {
  type: string;
  entity: string;
  action: RealtimeAction;
  payload: TPayload;
  timestamp: number | string;
}

// Handler nhận message đã parse từ một topic.
export type RealtimeHandler<TPayload = unknown> = (message: RealtimeMessage<TPayload>) => void;

// API mà RealtimeProvider cung cấp cho các feature qua hook useRealtime().
export interface RealtimeContextValue {
  // Đăng ký nhận message của một topic; trả về hàm hủy đăng ký (gọi trong cleanup effect).
  subscribe: <TPayload = unknown>(topic: string, handler: RealtimeHandler<TPayload>) => () => void;
}
