// Tiện ích định dạng dùng chung.

// Định dạng ngày theo locale Việt Nam (dd/MM/yyyy).
export function formatDate(value: string | number | Date): string {
  const date = value instanceof Date ? value : new Date(value);
  return new Intl.DateTimeFormat('vi-VN').format(date);
}

// Định dạng ngày giờ đầy đủ.
export function formatDateTime(value: string | number | Date): string {
  const date = value instanceof Date ? value : new Date(value);
  return new Intl.DateTimeFormat('vi-VN', {
    dateStyle: 'short',
    timeStyle: 'short',
  }).format(date);
}
