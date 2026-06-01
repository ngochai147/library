import { useEffect } from 'react';
import { useQueryClient } from '@tanstack/react-query';
import { useRealtime } from '@/app/RealtimeProvider';
import { borrowQueryKeys } from './borrow.queryKeys';

// Lắng nghe realtime cho feature borrow: khi có yêu cầu mượn hoặc phiếu mượn
// thay đổi (tạo/duyệt/trả/gia hạn/quá hạn) thì làm mới toàn bộ cache borrow.
// Gọi trong MyBorrowsPage và BorrowRequestsPage.
export function useBorrowRealtime() {
  const { subscribe } = useRealtime();
  const qc = useQueryClient();

  useEffect(() => {
    const invalidate = () =>
      qc.invalidateQueries({ queryKey: borrowQueryKeys.all });
    const offRequests = subscribe('/topic/borrow-requests', invalidate);
    const offRecords = subscribe('/topic/borrow-records', invalidate);
    return () => {
      offRequests();
      offRecords();
    };
  }, [subscribe, qc]);
}

export default useBorrowRealtime;
