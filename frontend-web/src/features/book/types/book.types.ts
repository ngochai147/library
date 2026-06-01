// Kiểu dữ liệu cho feature book — đồng bộ với DTO backend (book module).

// Tình trạng sách hiển thị trên UI (khớp enum BookStatus backend).
export type BookStatus = 'AVAILABLE' | 'UNAVAILABLE';

// Tiêu chí tìm kiếm — khớp enum SearchType backend (chọn search strategy).
export type SearchType = 'TITLE' | 'AUTHOR' | 'CATEGORY' | 'PUBLISHER';

// Tham chiếu rút gọn (AuthorResponse / PublisherResponse / CategoryResponse).
export interface NamedRef {
  id: number;
  name: string;
}

// Sách rút gọn dùng cho danh sách / kết quả tìm kiếm (BookSummaryResponse).
export interface BookSummary {
  id: number;
  title: string;
  isbn: string | null;
  coverImageUrl: string | null;
  authorName: string | null;
  categoryName: string | null;
  availableQuantity: number;
  status: BookStatus;
}

// Chi tiết sách (BookDetailResponse).
export interface BookDetail {
  id: number;
  title: string;
  isbn: string | null;
  // URL presigned để hiển thị ảnh bìa (hết hạn theo thời gian) — dùng cho danh sách/chi tiết.
  coverImageUrl: string | null;
  // Object key thô đã lưu (CHƯA resolve) — dùng để seed lại form sửa sách / gửi lại khi không đổi ảnh.
  coverImageKey?: string;
  author: NamedRef | null;
  publisher: NamedRef | null;
  category: NamedRef | null;
  description: string | null;
  totalQuantity: number;
  availableQuantity: number;
  status: BookStatus;
  locationId: number | null;
  createdAt: string;
}

// Tham số tìm kiếm / lọc danh sách sách (query params gửi lên GET /books).
// keyword + type khớp đúng chữ ký SearchBookUseCase backend.
export interface BookSearchParams {
  keyword?: string;
  type?: SearchType;
  page?: number;
  size?: number;
}

// Payload tạo sách (CreateBookRequest) — dùng cho thủ thư.
export interface BookFormValues {
  title: string;
  isbn: string;
  coverImageUrl: string;
  authorId: number | null;
  publisherId: number | null;
  categoryId: number | null;
  description: string;
  totalQuantity: number;
  availableQuantity: number;
  locationId: number | null;
}

// Payload cập nhật sách (UpdateBookRequest) — như tạo nhưng kèm status bắt buộc.
export interface BookUpdateValues extends BookFormValues {
  status: BookStatus;
}
