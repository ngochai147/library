import { colors } from '@/theme';

// Hook dùng chung trả về bảng màu của app.
// Hiện app chỉ dùng theme sáng (light); mở rộng dark mode sau này tại đây.
export const useColorScheme = () => {
  return colors;
};
