// Lớp gọi API cho feature book. Mọi request HTTP đi qua đây — CẤM gọi axios/fetch trực tiếp trong screen/component.
import { httpClient } from '@/lib/axios';
import { API_PATHS, DEFAULT_PAGE_SIZE } from '@/constants/api.constants';
import type { ApiResponse, PageResponse } from '@/types/api.types';

import type { BookDetail, BookSearchParams, BookSummary } from '../types/book.types';

// Lấy danh sách / tìm kiếm sách (có phân trang). keyword rỗng = lấy tất cả.
export const fetchBooks = async (
  params: BookSearchParams = {},
): Promise<PageResponse<BookSummary>> => {
  const { keyword, page = 0, size = DEFAULT_PAGE_SIZE } = params;
  const response = await httpClient.get<ApiResponse<PageResponse<BookSummary>>>(API_PATHS.BOOKS, {
    params: { keyword: keyword?.trim() || undefined, page, size },
  });
  return response.data.data;
};

// Lấy chi tiết một cuốn sách theo id.
export const fetchBookDetail = async (bookId: number): Promise<BookDetail> => {
  const response = await httpClient.get<ApiResponse<BookDetail>>(`${API_PATHS.BOOKS}/${bookId}`);
  return response.data.data;
};

// Gửi yêu cầu đăng ký mượn sách.
// Backend CreateBorrowRequestRequest yêu cầu CẢ studentId LẪN bookId trong body
// (use case KHÔNG suy ra studentId từ token), nên phải truyền studentId lên.
export const createBorrowRequest = async (
  studentId: number,
  bookId: number,
): Promise<void> => {
  await httpClient.post<ApiResponse<void>>(API_PATHS.BORROW_REQUESTS, { studentId, bookId });
};
