// API service cho feature location. CHỈ nơi này được gọi axios; component/page
// phải dùng qua hook use* (xem hooks/useLocations.ts).
// Backend (location module):
//   POST   /api/book-locations
//   GET    /api/book-locations            -> ApiResponse<BookLocationResponse[]>
//   GET    /api/book-locations/{id}
//   PUT    /api/book-locations/{id}
//   DELETE /api/book-locations/{id}
//   POST   /api/books/{id}/location  body {locationId}
// axiosClient đã có baseURL = http://localhost:8080/api nên path ở đây là tương đối.
import { axiosClient } from '@/lib/axios';
import type { ApiResponse, PageResponse } from '@/types/common.types';
import type {
  AssignLocationRequest,
  BookOption,
  BookSelectQueryParams,
  Location,
  LocationRequest,
} from '../types/location.types';

// Đường dẫn gốc của resource location (REST: danh từ số nhiều, kebab-case).
const BOOK_LOCATIONS_ENDPOINT = '/book-locations';
const BOOKS_ENDPOINT = '/books';

// Shape rút gọn của BookSummaryResponse mà ta cần khi build BookOption.
interface BookSummaryLike {
  id: number;
  title: string;
}

// Lấy toàn bộ vị trí. Backend trả ApiResponse<BookLocationResponse[]>.
export async function fetchLocations(): Promise<Location[]> {
  const response = await axiosClient.get<ApiResponse<Location[]>>(BOOK_LOCATIONS_ENDPOINT);
  return response.data.data;
}

// Lấy chi tiết một vị trí theo id.
export async function fetchLocationById(id: number): Promise<Location> {
  const response = await axiosClient.get<ApiResponse<Location>>(
    `${BOOK_LOCATIONS_ENDPOINT}/${id}`,
  );
  return response.data.data;
}

// Tạo mới một vị trí lưu trữ.
export async function createLocation(payload: LocationRequest): Promise<Location> {
  const response = await axiosClient.post<ApiResponse<Location>>(
    BOOK_LOCATIONS_ENDPOINT,
    payload,
  );
  return response.data.data;
}

// Cập nhật một vị trí lưu trữ.
export async function updateLocation(id: number, payload: LocationRequest): Promise<Location> {
  const response = await axiosClient.put<ApiResponse<Location>>(
    `${BOOK_LOCATIONS_ENDPOINT}/${id}`,
    payload,
  );
  return response.data.data;
}

// Xóa một vị trí lưu trữ.
export async function deleteLocation(id: number): Promise<void> {
  await axiosClient.delete<ApiResponse<void>>(`${BOOK_LOCATIONS_ENDPOINT}/${id}`);
}

// Gán một vị trí cho một cuốn sách (POST /books/{id}/location, body {locationId}).
export async function assignLocationToBook(payload: AssignLocationRequest): Promise<void> {
  await axiosClient.post<ApiResponse<unknown>>(`${BOOKS_ENDPOINT}/${payload.bookId}/location`, {
    locationId: payload.locationId,
  });
}

// Lấy danh sách sách để chọn khi gán vị trí. Backend không có /books/options,
// nên dùng GET /books (ApiResponse<PageResponse<BookSummaryResponse>>) rồi map thành BookOption.
export async function fetchBookOptions(params?: BookSelectQueryParams): Promise<BookOption[]> {
  const response = await axiosClient.get<ApiResponse<PageResponse<BookSummaryLike>>>(
    BOOKS_ENDPOINT,
    { params },
  );
  return response.data.data.content.map((book) => ({
    id: book.id,
    title: book.title,
  }));
}
