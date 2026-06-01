import { useQuery } from '@tanstack/react-query';
import { fetchMyBorrows } from '../api/borrow.api';
import { borrowQueryKeys } from './borrow.queryKeys';
import type { MyBorrowsQuery } from '../types/borrow.types';

// Hook lấy danh sách phiếu mượn của sinh viên đang đăng nhập theo bộ lọc
// (đang mượn / đã trả / quá hạn). Dùng cho MyBorrowsPage.
// Truyền studentId để đúng cache theo từng sinh viên và phòng thủ phía FE;
// chỉ chạy query khi đã biết studentId (tránh fetch nhầm khi chưa có user).
export function useBorrows(query: MyBorrowsQuery) {
  return useQuery({
    queryKey: borrowQueryKeys.myBorrows(query),
    queryFn: () => fetchMyBorrows(query),
    enabled: query.studentId != null,
  });
}

export default useBorrows;
