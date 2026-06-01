// Type/Interface cho feature location (quản lý vị trí lưu trữ sách).
// Đồng bộ với backend BookLocationResponse: id, area, shelf, level, cell, path.
// Cấu trúc vị trí theo tài liệu: Khu vực -> Kệ -> Tầng -> Ô chứa sách.

// Vị trí lưu trữ sách trong thư viện (BookLocationResponse).
export interface Location {
  id: number;
  // Khu vực, ví dụ "Khu A".
  area: string;
  // Số/tên kệ sách.
  shelf: string;
  // Tầng kệ.
  level: string;
  // Ô chứa sách.
  cell: string;
  // Đường dẫn vị trí dạng người đọc được, ví dụ "A / 2 / 3 / 5".
  path: string;
}

// Dữ liệu gửi lên khi tạo/cập nhật vị trí (CreateBookLocationRequest / UpdateBookLocationRequest).
export interface LocationRequest {
  area: string;
  shelf: string;
  level: string;
  cell: string;
}

// Dữ liệu gửi lên khi gán vị trí cho một cuốn sách.
export interface AssignLocationRequest {
  bookId: number;
  locationId: number;
}

// Tham số truy vấn danh sách sách để chọn gán vị trí (khớp GET /books).
export interface BookSelectQueryParams {
  keyword?: string;
  type?: string;
  page?: number;
  size?: number;
}

// Sách rút gọn dùng cho ô chọn sách khi gán vị trí (map từ BookSummaryResponse).
export interface BookOption {
  id: number;
  title: string;
}
