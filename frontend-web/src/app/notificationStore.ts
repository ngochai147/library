import { create } from 'zustand';

// Một thông báo toast nhẹ hiển thị tạm thời (vd duyệt mượn, nhắc quá hạn từ /user/queue).
export interface ToastNotification {
  id: number;
  message: string;
}

interface NotificationState {
  toasts: ToastNotification[];
  // Thêm một toast (tự sinh id) và trả về id để có thể chủ động gỡ sớm.
  pushToast: (message: string) => number;
  // Gỡ một toast theo id (gọi khi hết thời gian hiển thị hoặc người dùng đóng).
  dismissToast: (id: number) => void;
}

let nextToastId = 1;

export const useNotificationStore = create<NotificationState>((set) => ({
  toasts: [],
  pushToast: (message) => {
    const id = nextToastId++;
    set((state) => ({ toasts: [...state.toasts, { id, message }] }));
    return id;
  },
  dismissToast: (id) =>
    set((state) => ({ toasts: state.toasts.filter((toast) => toast.id !== id) })),
}));
