import { axiosClient } from '@/lib/axios';
import type { ApiResponse, PageResponse } from '@/types/common.types';
import type {
  ApproveRequest,
  BorrowRecord,
  BorrowRequest,
  BorrowRequestsQuery,
  CreateBorrowRequest,
  MyBorrowsQuery,
  RenewBorrowRequest,
  ReturnBookRequest,
} from '../types/borrow.types';
import { toBorrowRecordStatus } from '../utils/borrowStatus.utils';

// Gọi API module borrow qua axios instance dùng chung.
// CẤM gọi axios/fetch trực tiếp trong component/hook — luôn đi qua file này.
// axiosClient.baseURL đã có sẵn '/api' nên path ở đây là TƯƠNG ĐỐI (không kèm '/api').
const BORROW_RECORDS_ENDPOINT = '/borrow-records';
const BORROW_REQUESTS_ENDPOINT = '/borrow-requests';

// Lấy danh sách phiếu mượn theo trạng thái (đang mượn/đã trả/quá hạn),
// tuỳ chọn giới hạn theo studentId. GET /borrow-records?status=&studentId=&page=&size=.
export async function fetchMyBorrows(
  query: MyBorrowsQuery,
): Promise<PageResponse<BorrowRecord>> {
  const response = await axiosClient.get<ApiResponse<PageResponse<BorrowRecord>>>(
    BORROW_RECORDS_ENDPOINT,
    {
      params: {
        status: toBorrowRecordStatus(query.filter),
        studentId: query.studentId,
        page: query.page,
        size: query.size,
      },
    },
  );
  return response.data.data;
}

// Lấy chi tiết một phiếu mượn theo id. GET /borrow-records/{id}.
export async function fetchBorrowDetail(borrowId: number): Promise<BorrowRecord> {
  const response = await axiosClient.get<ApiResponse<BorrowRecord>>(
    `${BORROW_RECORDS_ENDPOINT}/${borrowId}`,
  );
  return response.data.data;
}

// Lấy danh sách yêu cầu mượn cho thủ thư. GET /borrow-requests.
export async function fetchBorrowRequests(
  query: BorrowRequestsQuery,
): Promise<PageResponse<BorrowRequest>> {
  const response = await axiosClient.get<ApiResponse<PageResponse<BorrowRequest>>>(
    BORROW_REQUESTS_ENDPOINT,
    {
      params: {
        page: query.page,
        size: query.size,
      },
    },
  );
  return response.data.data;
}

// Sinh viên tạo yêu cầu mượn sách. POST /borrow-requests.
export async function createBorrowRequest(
  payload: CreateBorrowRequest,
): Promise<BorrowRequest> {
  const response = await axiosClient.post<ApiResponse<BorrowRequest>>(
    BORROW_REQUESTS_ENDPOINT,
    { studentId: payload.studentId, bookId: payload.bookId },
  );
  return response.data.data;
}

// Thủ thư duyệt một yêu cầu mượn và phát hành phiếu mượn. POST /borrow-requests/{id}/approve.
export async function approveBorrowRequest(payload: ApproveRequest): Promise<BorrowRecord> {
  const response = await axiosClient.post<ApiResponse<BorrowRecord>>(
    `${BORROW_REQUESTS_ENDPOINT}/${payload.requestId}/approve`,
    { librarianId: payload.librarianId },
  );
  return response.data.data;
}

// Thủ thư xác nhận trả sách cho một phiếu mượn. POST /borrow-records/{id}/return.
export async function returnBook(payload: ReturnBookRequest): Promise<BorrowRecord> {
  const response = await axiosClient.post<ApiResponse<BorrowRecord>>(
    `${BORROW_RECORDS_ENDPOINT}/${payload.borrowId}/return`,
  );
  return response.data.data;
}

// Gia hạn một phiếu mượn. POST /borrow-records/{id}/renew.
export async function renewBorrow(payload: RenewBorrowRequest): Promise<BorrowRecord> {
  const response = await axiosClient.post<ApiResponse<BorrowRecord>>(
    `${BORROW_RECORDS_ENDPOINT}/${payload.borrowId}/renew`,
  );
  return response.data.data;
}
