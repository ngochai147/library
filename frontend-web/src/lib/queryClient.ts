import { QueryClient } from '@tanstack/react-query';

// TanStack Query client dùng chung toàn ứng dụng.
export const queryClient = new QueryClient({
  defaultOptions: {
    queries: {
      retry: 1,
      refetchOnWindowFocus: false,
      staleTime: 60_000,
    },
  },
});

export default queryClient;
