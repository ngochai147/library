import { Client, type IMessage, type StompSubscription } from '@stomp/stompjs';
import SockJS from 'sockjs-client';
import {
  AUTH_TOKEN_KEY,
  AUTHORIZATION_HEADER,
  BEARER_PREFIX,
  WS_URL,
} from '@/constants/api.constants';
import type { RealtimeHandler, RealtimeMessage } from '@/types/realtime.types';

// Hạ tầng realtime dùng chung: tạo STOMP client (over SockJS), tự kết nối lại,
// gắn JWT vào header CONNECT. RealtimeProvider quản lý vòng đời (activate/deactivate).
// CẤM tạo kết nối WebSocket trực tiếp trong component/feature — luôn đi qua đây.

// Thời gian chờ trước khi thử kết nối lại (ms).
const RECONNECT_DELAY = 5_000;
// Chu kỳ heartbeat (ms) để phát hiện kết nối chết.
const HEARTBEAT_INTERVAL = 10_000;

let client: Client | null = null;

// Lấy header CONNECT kèm JWT hiện tại từ localStorage. Đọc tại thời điểm connect
// để mỗi lần (re)connect luôn dùng token mới nhất.
function buildConnectHeaders(): Record<string, string> {
  const token = localStorage.getItem(AUTH_TOKEN_KEY);
  if (!token) {
    return {};
  }
  return { [AUTHORIZATION_HEADER]: `${BEARER_PREFIX} ${token}` };
}

// Trả về STOMP client dùng chung (tạo lazy, singleton cho toàn app).
export function getRealtimeClient(): Client {
  if (client) {
    return client;
  }

  client = new Client({
    // Dùng SockJS làm transport (fallback khi không có WebSocket thuần).
    webSocketFactory: () => new SockJS(WS_URL),
    // Đọc header (kèm JWT) ngay trước mỗi lần connect.
    beforeConnect: () => {
      client!.connectHeaders = buildConnectHeaders();
    },
    reconnectDelay: RECONNECT_DELAY,
    heartbeatIncoming: HEARTBEAT_INTERVAL,
    heartbeatOutgoing: HEARTBEAT_INTERVAL,
  });

  return client;
}

// Đăng ký nhận message của một topic; tự parse JSON sang RealtimeMessage và gọi handler.
// Trả về hàm hủy đăng ký. Lưu ý: gọi sau khi client đã active.
export function subscribe<TPayload = unknown>(
  stompClient: Client,
  topic: string,
  handler: RealtimeHandler<TPayload>,
): StompSubscription {
  return stompClient.subscribe(topic, (frame: IMessage) => {
    try {
      const message = JSON.parse(frame.body) as RealtimeMessage<TPayload>;
      handler(message);
    } catch {
      // Bỏ qua message không phải JSON hợp lệ để 1 message lỗi không làm chết subscription.
    }
  });
}
