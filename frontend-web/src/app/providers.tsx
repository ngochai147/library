import type { ReactNode } from 'react';
import { QueryClientProvider } from '@tanstack/react-query';
import { queryClient } from '@/lib/queryClient';
import { RealtimeProvider } from '@/app/RealtimeProvider';

interface ProvidersProps {
  children: ReactNode;
}

// Bọc toàn bộ app với các provider toàn cục (TanStack Query, Realtime, ...).
// RealtimeProvider nằm BÊN TRONG QueryClientProvider để hook realtime của feature
// gọi được queryClient.invalidateQueries.
export function Providers({ children }: ProvidersProps) {
  return (
    <QueryClientProvider client={queryClient}>
      <RealtimeProvider>{children}</RealtimeProvider>
    </QueryClientProvider>
  );
}

export default Providers;
