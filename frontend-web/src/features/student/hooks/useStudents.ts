import { keepPreviousData, useQuery } from '@tanstack/react-query';
import {
  fetchStudentBorrowHistory,
  fetchStudentDetail,
  fetchStudents,
} from '../api/student.api';
import type { StudentSearchParams } from '../types/student.types';

// Khóa query gốc cho feature student.
export const STUDENTS_QUERY_KEY = 'students';

// Hook lấy danh sách sinh viên có phân trang + lọc.
export function useStudents(params: StudentSearchParams) {
  return useQuery({
    queryKey: [STUDENTS_QUERY_KEY, 'list', params],
    queryFn: () => fetchStudents(params),
    placeholderData: keepPreviousData,
  });
}

// Hook lấy chi tiết một sinh viên theo id.
export function useStudentDetail(studentId: number | undefined) {
  return useQuery({
    queryKey: [STUDENTS_QUERY_KEY, 'detail', studentId],
    queryFn: () => fetchStudentDetail(studentId as number),
    enabled: typeof studentId === 'number' && !Number.isNaN(studentId),
  });
}

// Hook lấy lịch sử mượn trả của một sinh viên (PageResponse phân trang).
export function useStudentBorrowHistory(
  studentId: number | undefined,
  params?: { page?: number; size?: number },
) {
  return useQuery({
    queryKey: [STUDENTS_QUERY_KEY, 'borrow-history', studentId, params],
    queryFn: () => fetchStudentBorrowHistory(studentId as number, params),
    enabled: typeof studentId === 'number' && !Number.isNaN(studentId),
    placeholderData: keepPreviousData,
  });
}

export default useStudents;
