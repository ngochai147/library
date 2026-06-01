// Kiểu dữ liệu cho feature book — khớp DTO backend (BookSearchResponse / BookDetailResponse).

// Tình trạng sách (map sang màu ở UI).
export const BOOK_STATUS = {
  AVAILABLE: 'AVAILABLE',
  UNAVAILABLE: 'UNAVAILABLE',
} as const;

export type BookStatus = (typeof BOOK_STATUS)[keyof typeof BOOK_STATUS];

// Tham chiếu rút gọn (AuthorResponse / PublisherResponse / CategoryResponse).
export interface NamedRef {
  id: number;
  name: string;
}

// Sách rút gọn cho danh sách/tìm kiếm (BookSummaryResponse).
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

// Sách đầy đủ cho màn hình chi tiết (BookDetailResponse).
export interface BookDetail {
  id: number;
  title: string;
  isbn: string | null;
  coverImageUrl: string | null;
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

// Tham số tìm kiếm gửi lên GET /books (mobile chỉ tìm theo keyword).
export interface BookSearchParams {
  keyword?: string;
  page?: number;
  size?: number;
}
