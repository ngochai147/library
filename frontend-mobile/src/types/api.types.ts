// Kiểu dữ liệu chung cho response API (khớp shared/response của backend).
export interface ApiResponse<T> {
  success: boolean;
  message: string;
  data: T;
}

export interface PageResponse<T> {
  content: T[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
}

// Hành động realtime (khớp enum backend).
export type RealtimeAction = 'CREATED' | 'UPDATED' | 'DELETED' | 'STATUS_CHANGED';

// Envelope chuẩn cho mọi message realtime (khớp shared/realtime/RealtimeMessage của backend).
export interface RealtimeMessage<T = unknown> {
  type: string;
  entity: string;
  action: RealtimeAction;
  payload: T;
  timestamp: number | string;
}
