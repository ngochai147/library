import { useEffect } from 'react';
import { useQueryClient } from '@tanstack/react-query';
import { useRealtime } from '@/app/RealtimeProvider';
import { STUDENTS_QUERY_KEY } from './useStudents';

// Lắng nghe realtime cho trang chi tiết sinh viên: khi phiếu mượn / yêu cầu mượn
// thay đổi (tạo/duyệt/trả/gia hạn/quá hạn) thì làm mới mọi query dưới [STUDENTS_QUERY_KEY],
// bao trùm lịch sử mượn (key ['students', 'borrow-history', ...]) để bảng tự refresh.
export function useStudentBorrowRealtime() {
  const { subscribe } = useRealtime();
  const queryClient = useQueryClient();

  useEffect(() => {
    const invalidate = () =>
      queryClient.invalidateQueries({ queryKey: [STUDENTS_QUERY_KEY] });
    const offRecords = subscribe('/topic/borrow-records', invalidate);
    const offRequests = subscribe('/topic/borrow-requests', invalidate);
    return () => {
      offRecords();
      offRequests();
    };
  }, [subscribe, queryClient]);
}

export default useStudentBorrowRealtime;
