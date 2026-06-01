// Custom hook cho feature location: bọc API qua TanStack Query.
// Component/page CẤM gọi axios trực tiếp, phải dùng các hook ở đây.
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import {
  assignLocationToBook,
  createLocation,
  deleteLocation,
  fetchBookOptions,
  fetchLocationById,
  fetchLocations,
  updateLocation,
} from '../api/location.api';
import type {
  AssignLocationRequest,
  BookSelectQueryParams,
  LocationRequest,
} from '../types/location.types';

// Key gốc cho cache query của feature location.
export const LOCATION_QUERY_KEY = 'locations';
const BOOK_OPTION_QUERY_KEY = 'book-options';

// Lấy toàn bộ danh sách vị trí (backend trả về cả danh sách, lọc phía client).
export function useLocations() {
  return useQuery({
    queryKey: [LOCATION_QUERY_KEY],
    queryFn: () => fetchLocations(),
  });
}

// Lấy chi tiết một vị trí; chỉ chạy khi có id hợp lệ.
export function useLocation(id?: number) {
  return useQuery({
    queryKey: [LOCATION_QUERY_KEY, id],
    queryFn: () => fetchLocationById(id as number),
    enabled: typeof id === 'number' && !Number.isNaN(id),
  });
}

// Tạo mới vị trí, tự làm mới danh sách sau khi thành công.
export function useCreateLocation() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (payload: LocationRequest) => createLocation(payload),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: [LOCATION_QUERY_KEY] });
    },
  });
}

// Cập nhật vị trí, tự làm mới danh sách sau khi thành công.
export function useUpdateLocation() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: ({ id, payload }: { id: number; payload: LocationRequest }) =>
      updateLocation(id, payload),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: [LOCATION_QUERY_KEY] });
    },
  });
}

// Xóa vị trí, tự làm mới danh sách sau khi thành công.
export function useDeleteLocation() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (id: number) => deleteLocation(id),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: [LOCATION_QUERY_KEY] });
    },
  });
}

// Gán vị trí cho sách.
export function useAssignLocationToBook() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (payload: AssignLocationRequest) => assignLocationToBook(payload),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: [LOCATION_QUERY_KEY] });
    },
  });
}

// Lấy danh sách sách để chọn khi gán vị trí.
export function useBookOptions(params?: BookSelectQueryParams) {
  return useQuery({
    queryKey: [BOOK_OPTION_QUERY_KEY, params ?? {}],
    queryFn: () => fetchBookOptions(params),
  });
}
