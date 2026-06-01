import { QueryClient } from '@tanstack/react-query';

// QueryClient dùng chung cho toàn app (React Query).
export const queryClient = new QueryClient({
  defaultOptions: {
    queries: {
      retry: 1,
      staleTime: 60 * 1000,
      refetchOnWindowFocus: false,
    },
    mutations: {
      retry: 0,
    },
  },
});
