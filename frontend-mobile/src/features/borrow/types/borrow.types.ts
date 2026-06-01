// Kiểu dữ liệu cho feature borrow (mượn sách) — khớp DTO backend module borrow.

// Trạng thái phiếu mượn đã phát hành (đồng bộ enum BorrowRecordStatus của backend).
export type BorrowRecordStatus = 'BORROWED' | 'RETURNED' | 'OVERDUE';

// Trạng thái yêu cầu mượn (đồng bộ enum BorrowRequestStatus của backend).
export type BorrowRequestStatus = 'PENDING' | 'APPROVED' | 'REJECTED' | 'CANCELLED';

// Hợp nhất trạng thái dùng cho badge màu UI (bao trùm cả record lẫn request).
export type BorrowStatus = BorrowRecordStatus | BorrowRequestStatus;

// Tab lọc trên màn hình "Sách của tôi" (map sang BorrowRecordStatus của backend).
export type BorrowFilter = 'BORROWING' | 'RETURNED' | 'OVERDUE';

// Một phiếu mượn rút gọn dùng cho danh sách
// (GET /api/borrow-records — BorrowRecordResponse của backend).
export interface BorrowSummary {
  id: number;
  requestId: number;
  studentId: number;
  bookId: number;
  status: BorrowRecordStatus;
  borrowedAt?: string;
  dueAt?: string;
  returnedAt?: string | null;
  renewCount: number;
}

// Chi tiết phiếu mượn (GET /api/borrow-records/{id}).
// Backend trả cùng shape BorrowRecordResponse, bổ sung librarianId.
export interface BorrowDetail extends BorrowSummary {
  librarianId?: number | null;
}

// Một yêu cầu mượn (BorrowRequestResponse của backend — POST /api/borrow-requests).
export interface BorrowRequest {
  id: number;
  studentId: number;
  bookId: number;
  status: BorrowRequestStatus;
  requestedAt: string;
}

// Payload gửi yêu cầu mượn (POST /api/borrow-requests — backend cần studentId + bookId).
export interface CreateBorrowRequest {
  studentId: number;
  bookId: number;
}

// Tham số lọc/phân trang khi lấy danh sách phiếu mượn của người dùng.
export interface MyBorrowsQuery {
  filter: BorrowFilter;
  studentId?: number;
  page?: number;
  size?: number;
}
