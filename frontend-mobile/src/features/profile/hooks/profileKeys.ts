// Khóa cache React Query cho feature profile (gom một chỗ để tránh lệch key giữa các hook).
export const profileKeys = {
  all: ['profile'] as const,
  me: () => [...profileKeys.all, 'me'] as const,
};
