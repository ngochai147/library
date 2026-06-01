// Kiểu dữ liệu cho feature mượn trả (borrow). Đồng bộ với backend module borrow.

// Trạng thái phiếu mượn đã phát hành (đồng bộ enum BorrowRecordStatus của backend).
// Map màu UI: Borrowed->primary, Returned->success, Overdue->danger.
export type BorrowRecordStatus = 'BORROWED' | 'RETURNED' | 'OVERDUE';

// Trạng thái yêu cầu mượn (đồng bộ enum BorrowRequestStatus của backend).
// Map màu UI: Pending->warning, Approved->primary, Rejected/Cancelled->textSecondary.
export type BorrowRequestStatus = 'PENDING' | 'APPROVED' | 'REJECTED' | 'CANCELLED';

// Hợp nhất trạng thái dùng cho badge màu UI (bao trùm cả record lẫn request).
export type BorrowStatus = BorrowRecordStatus | BorrowRequestStatus;

// Bộ lọc danh sách mượn của sinh viên trên MyBorrowsPage (map sang BorrowRecordStatus của backend).
export type MyBorrowsFilter = 'BORROWING' | 'RETURNED' | 'OVERDUE';

// Một phiếu mượn (đồng bộ BorrowRecordResponse của backend:
// id, requestId, studentId, bookId, librarianId, borrowedAt, dueAt, returnedAt, status, renewCount).
export interface BorrowRecord {
  id: number;
  requestId: number;
  studentId: number;
  bookId: number;
  librarianId?: number | null;
  borrowedAt?: string;
  dueAt?: string;
  returnedAt?: string | null;
  status: BorrowRecordStatus;
  renewCount: number;
}

// Yêu cầu mượn (đồng bộ BorrowRequestResponse của backend:
// id, studentId, bookId, status, requestedAt).
export interface BorrowRequest {
  id: number;
  studentId: number;
  bookId: number;
  status: BorrowRequestStatus;
  requestedAt: string;
}

// Tham số truy vấn danh sách phiếu mượn (GET /borrow-records?status=&studentId=&page=&size=).
export interface MyBorrowsQuery {
  filter: MyBorrowsFilter;
  studentId?: number;
  page?: number;
  size?: number;
}

// Tham số truy vấn danh sách yêu cầu mượn cho thủ thư.
export interface BorrowRequestsQuery {
  page?: number;
  size?: number;
}

// Body duyệt một yêu cầu mượn (POST /borrow-requests/{id}/approve cần librarianId).
export interface ApproveRequest {
  requestId: number;
  librarianId: number;
}

// Body tạo yêu cầu mượn (POST /borrow-requests).
export interface CreateBorrowRequest {
  studentId: number;
  bookId: number;
}

// Body xác nhận trả sách (POST /borrow-records/{id}/return — không cần body).
export interface ReturnBookRequest {
  borrowId: number;
}

// Body gia hạn phiếu mượn (POST /borrow-records/{id}/renew — không cần body).
export interface RenewBorrowRequest {
  borrowId: number;
}
