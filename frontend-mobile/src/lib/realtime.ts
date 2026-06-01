// Hạ tầng realtime dùng chung cho mobile: STOMP over native WebSocket (KHÔNG dùng SockJS trên RN).
// Tự kết nối lại, gắn JWT vào header CONNECT, cung cấp subscribe helper.
//
// Lưu ý RN: @stomp/stompjs cần TextEncoder/TextDecoder. React Native 0.74 (Hermes) đã có sẵn
// TextEncoder/TextDecoder toàn cục nên thường không cần polyfill. Nếu môi trường thiếu, cài
// `text-encoding` và thêm ở đầu file entry (index.ts):
//   import 'text-encoding';
import { Client, type IMessage, type StompSubscription } from '@stomp/stompjs';

import { WS_URL } from '@/constants/api.constants';

import { storage } from './storage';

// Chuyển http(s)://host/ws -> ws(s)://host/ws cho brokerURL của STOMP native WebSocket.
function toBrokerUrl(url: string): string {
  if (url.startsWith('https://')) return `wss://${url.slice('https://'.length)}`;
  if (url.startsWith('http://')) return `ws://${url.slice('http://'.length)}`;
  return url; // đã là ws:// hoặc wss://
}

const BROKER_URL = toBrokerUrl(WS_URL);
const RECONNECT_DELAY_MS = 5000;

let client: Client | null = null;

// Registry tập trung: mỗi entry giữ topic + handler + sub (StompSubscription khi đã attach).
// Một MỘT onConnect ổn định sẽ re-attach toàn bộ entry sau mỗi lần (re)connect nên không
// còn cảnh clobber onConnect hay mất subscription sau reconnect.
interface Subscription {
  topic: string;
  // handler đã bọc JSON-parse, nhận thẳng IMessage từ STOMP.
  onMessage: (message: IMessage) => void;
  sub: StompSubscription | null;
}

const subscriptions = new Set<Subscription>();
let isConnected = false;

// Đếm số lần (re)connect và registry các listener muốn được gọi sau khi REconnect
// (connectCount > 1). Mục đích: backfill dữ liệu bị bỏ lỡ trong lúc mất mạng.
let connectCount = 0;
const reconnectListeners = new Set<() => void>();

// Đăng ký 1 hàm sẽ chạy sau mỗi lần REconnect (không chạy ở lần connect đầu tiên).
// Trả về hàm unsubscribe để gỡ listener.
export function onRealtimeReconnect(fn: () => void): () => void {
  reconnectListeners.add(fn);
  return () => {
    reconnectListeners.delete(fn);
  };
}

// Attach một entry vào client nếu đang connected và chưa attach.
function attach(entry: Subscription): void {
  if (!isConnected || entry.sub || !client) return;
  entry.sub = client.subscribe(entry.topic, entry.onMessage);
}

// Khởi tạo (lazy) và trả về STOMP client dùng chung cho toàn app.
export function getRealtimeClient(): Client {
  if (client) return client;

  client = new Client({
    brokerURL: BROKER_URL,
    // Gắn JWT (lấy từ secure storage) vào header CONNECT trước mỗi lần kết nối/kết nối lại.
    beforeConnect: async () => {
      const token = await storage.getAccessToken();
      client!.connectHeaders = token ? { Authorization: `Bearer ${token}` } : {};
    },
    reconnectDelay: RECONNECT_DELAY_MS,
    heartbeatIncoming: 10000,
    heartbeatOutgoing: 10000,
  });

  // MỘT onConnect ổn định: đánh dấu connected + (re)attach mọi entry trong registry.
  client.onConnect = () => {
    isConnected = true;
    connectCount += 1;
    subscriptions.forEach((entry) => {
      entry.sub = null;
      attach(entry);
    });
    // Chỉ kích hoạt khi đây là lần REconnect (>1): các listener sẽ backfill dữ liệu
    // có thể đã bỏ lỡ trong lúc mất kết nối.
    if (connectCount > 1) {
      reconnectListeners.forEach((fn) => fn());
    }
  };

  // Mất kết nối: hạ cờ + bỏ tham chiếu sub cũ (sẽ attach lại ở onConnect kế tiếp).
  const markDisconnected = () => {
    isConnected = false;
    subscriptions.forEach((entry) => {
      entry.sub = null;
    });
  };
  client.onWebSocketClose = markDisconnected;
  client.onDisconnect = markDisconnected;

  return client;
}

// Mở kết nối nếu chưa active (idempotent).
export function activateRealtime(): void {
  const c = getRealtimeClient();
  if (!c.active) c.activate();
}

// Đóng kết nối (vd khi đăng xuất).
export async function deactivateRealtime(): Promise<void> {
  if (client?.active) {
    await client.deactivate();
  }
}

// Đăng ký nhận message trên một topic. Trả về hàm unsubscribe.
// handler nhận payload đã parse JSON (RealtimeMessage) khi body hợp lệ, ngược lại nhận chuỗi thô.
// Thêm entry vào registry rồi attach ngay nếu đang connected; nếu chưa, onConnect sẽ attach
// sau khi (re)connect. Cleanup chỉ unsubscribe entry này + xóa khỏi registry (KHÔNG đụng onConnect).
export function subscribe<T = unknown>(
  topic: string,
  handler: (payload: T, message: IMessage) => void,
): () => void {
  getRealtimeClient();

  const entry: Subscription = {
    topic,
    onMessage: (message: IMessage) => {
      let payload: T;
      try {
        payload = JSON.parse(message.body) as T;
      } catch {
        payload = message.body as unknown as T;
      }
      handler(payload, message);
    },
    sub: null,
  };

  subscriptions.add(entry);
  attach(entry);

  return () => {
    entry.sub?.unsubscribe();
    entry.sub = null;
    subscriptions.delete(entry);
  };
}
