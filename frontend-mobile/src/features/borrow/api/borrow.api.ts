// Lớp gọi API cho feature borrow. CẤM gọi axios/fetch trực tiếp trong screen/component —
// mọi truy cập mạng đi qua file này, được hook use* sử dụng lại.
// httpClient.baseURL đã có sẵn '/api' nên path ở đây là TƯƠNG ĐỐI (không kèm '/api').
import { httpClient } from '@/lib/axios';
import { API_PATHS, DEFAULT_PAGE_SIZE } from '@/constants/api.constants';
import type { ApiResponse, PageResponse } from '@/types/api.types';

import type {
  BorrowDetail,
  BorrowRequest,
  BorrowSummary,
  CreateBorrowRequest,
  MyBorrowsQuery,
} from '../types/borrow.types';
import { toBorrowRecordStatus } from '../utils/borrowStatus.utils';

// API_PATHS dùng chung chỉ có BORROW_REQUESTS; phiếu mượn (records) khai báo cục bộ tại đây.
const BORROW_RECORDS_PATH = '/borrow-records';

// GET /api/borrow-records?status=&studentId=&page=&size= — phiếu mượn theo trạng thái.
// MyBorrows hiển thị phiếu mượn (BorrowRecord), filter BORROWING -> status BORROWED.
export const fetchMyBorrows = async ({
  filter,
  studentId,
  page = 0,
  size = DEFAULT_PAGE_SIZE,
}: MyBorrowsQuery): Promise<PageResponse<BorrowSummary>> => {
  const response = await httpClient.get<ApiResponse<PageResponse<BorrowSummary>>>(
    BORROW_RECORDS_PATH,
    { params: { status: toBorrowRecordStatus(filter), studentId, page, size } },
  );
  return response.data.data;
};

// GET /api/borrow-records/{id} — chi tiết một phiếu mượn.
export const fetchBorrowDetail = async (borrowId: number): Promise<BorrowDetail> => {
  const response = await httpClient.get<ApiResponse<BorrowDetail>>(
    `${BORROW_RECORDS_PATH}/${borrowId}`,
  );
  return response.data.data;
};

// POST /api/borrow-requests — gửi yêu cầu mượn sách mới (backend cần studentId + bookId).
export const createBorrowRequest = async (
  payload: CreateBorrowRequest,
): Promise<BorrowRequest> => {
  const response = await httpClient.post<ApiResponse<BorrowRequest>>(
    API_PATHS.BORROW_REQUESTS,
    payload,
  );
  return response.data.data;
};
