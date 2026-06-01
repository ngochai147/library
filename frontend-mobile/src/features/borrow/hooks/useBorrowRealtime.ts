// Lắng nghe realtime '/topic/borrow-records' và '/topic/borrow-requests': khi phiếu mượn
// thay đổi (duyệt/trả/gia hạn/quá hạn) hoặc yêu cầu mượn được duyệt/từ chối thì làm mới
// cache borrow. Gọi trong MyBorrowsScreen và BorrowHistoryScreen.
import { useEffect } from 'react';
import { useQueryClient } from '@tanstack/react-query';

import { useRealtime } from '@/providers/RealtimeProvider';
import { borrowKeys } from './borrowKeys';

export function useBorrowRealtime() {
  const { subscribe } = useRealtime();
  const qc = useQueryClient();

  useEffect(() => {
    const invalidate = () => qc.invalidateQueries({ queryKey: borrowKeys.all });
    const offRecords = subscribe('/topic/borrow-records', invalidate);
    const offRequests = subscribe('/topic/borrow-requests', invalidate);
    return () => {
      offRecords();
      offRequests();
    };
  }, [subscribe, qc]);
}

export default useBorrowRealtime;
