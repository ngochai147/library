import axiosClient from '@/lib/axios';
import type { ApiResponse, PageResponse } from '@/types/common.types';
import type {
  BookDetail,
  BookFormValues,
  BookSearchParams,
  BookSummary,
  BookUpdateValues,
} from '../types/book.types';

// Endpoint gốc của module book (danh từ số nhiều, kebab-case).
const BOOKS_ENDPOINT = '/books';

// Chuẩn hóa query gửi lên GET /books: chỉ kèm field có giá trị.
function toQuery(params: BookSearchParams) {
  return {
    keyword: params.keyword?.trim() || undefined,
    type: params.type || undefined,
    page: params.page,
    size: params.size,
  };
}

// Lấy danh sách / tìm kiếm sách có phân trang.
// Backend dùng chung GET /books?keyword=&type=&page=&size= (không có /books/search).
export async function fetchBooks(params: BookSearchParams): Promise<PageResponse<BookSummary>> {
  const response = await axiosClient.get<ApiResponse<PageResponse<BookSummary>>>(BOOKS_ENDPOINT, {
    params: toQuery(params),
  });
  return response.data.data;
}

// Tìm kiếm sách theo từ khóa + tiêu chí (dùng cho ô tìm kiếm) — cùng endpoint GET /books.
export async function searchBooks(params: BookSearchParams): Promise<PageResponse<BookSummary>> {
  return fetchBooks(params);
}

// Lấy chi tiết một cuốn sách theo id.
export async function fetchBookDetail(bookId: number): Promise<BookDetail> {
  const response = await axiosClient.get<ApiResponse<BookDetail>>(`${BOOKS_ENDPOINT}/${bookId}`);
  return response.data.data;
}

// Tạo sách mới (thủ thư).
export async function createBook(payload: BookFormValues): Promise<BookDetail> {
  const response = await axiosClient.post<ApiResponse<BookDetail>>(BOOKS_ENDPOINT, payload);
  return response.data.data;
}

// Cập nhật sách (thủ thư).
export async function updateBook(
  bookId: number,
  payload: BookUpdateValues,
): Promise<BookDetail> {
  const response = await axiosClient.put<ApiResponse<BookDetail>>(
    `${BOOKS_ENDPOINT}/${bookId}`,
    payload,
  );
  return response.data.data;
}
