// Kiểu dữ liệu cho feature student — đồng bộ với DTO backend (student module).

// Trạng thái tài khoản sinh viên (đồng bộ enum StudentStatus của backend).
// ACTIVE: hoạt động bình thường; LOCKED: bị thủ thư khóa, không được mượn sách.
export type StudentStatus = 'ACTIVE' | 'LOCKED';

// Trạng thái một dòng lịch sử mượn (đồng bộ enum BorrowHistoryStatus của backend).
export type BorrowHistoryStatus = 'BORROWED' | 'RETURNED' | 'OVERDUE';

// Sinh viên trả về từ backend (StudentResponse) — dùng cho cả danh sách lẫn chi tiết.
export interface Student {
  id: number;
  fullName: string;
  email: string;
  username: string;
  studentCode: string;
  status: StudentStatus;
  createdAt: string;
}

// Alias cho danh sách (cùng shape StudentResponse của backend).
export type StudentSummary = Student;

// Alias cho chi tiết (cùng shape StudentResponse của backend).
export type StudentDetail = Student;

// Một dòng lịch sử mượn của sinh viên (BorrowHistoryResponse).
export interface StudentBorrowHistory {
  recordId: number;
  bookId: number;
  bookTitle: string;
  borrowedAt: string | null;
  dueAt: string | null;
  returnedAt: string | null;
  status: BorrowHistoryStatus;
  renewCount: number;
  overdue: boolean;
}

// Tham số tìm kiếm / phân trang danh sách sinh viên (query params gửi lên backend).
// Backend hỗ trợ: keyword, page, size.
export interface StudentSearchParams {
  keyword?: string;
  page?: number;
  size?: number;
}

// Payload tạo sinh viên (CreateStudentRequest) — dùng cho thủ thư.
export interface CreateStudentFormValues {
  fullName: string;
  email: string;
  username: string;
  password: string;
  studentCode: string;
}

// Payload cập nhật sinh viên (UpdateStudentRequest) — chỉ sửa fullName, email.
export interface UpdateStudentFormValues {
  fullName: string;
  email: string;
}
