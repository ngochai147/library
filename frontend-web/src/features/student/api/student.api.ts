import axiosClient from '@/lib/axios';
import type { ApiResponse, PageResponse } from '@/types/common.types';
import type {
  CreateStudentFormValues,
  StudentBorrowHistory,
  StudentDetail,
  StudentSearchParams,
  StudentSummary,
  UpdateStudentFormValues,
} from '../types/student.types';

// Endpoint gốc của module student (danh từ số nhiều, kebab-case).
const STUDENTS_ENDPOINT = '/students';

// Lấy danh sách sinh viên có phân trang + lọc theo keyword.
export async function fetchStudents(
  params: StudentSearchParams,
): Promise<PageResponse<StudentSummary>> {
  const response = await axiosClient.get<ApiResponse<PageResponse<StudentSummary>>>(
    STUDENTS_ENDPOINT,
    { params },
  );
  return response.data.data;
}

// Lấy chi tiết một sinh viên theo id.
export async function fetchStudentDetail(studentId: number): Promise<StudentDetail> {
  const response = await axiosClient.get<ApiResponse<StudentDetail>>(
    `${STUDENTS_ENDPOINT}/${studentId}`,
  );
  return response.data.data;
}

// Lấy lịch sử mượn trả của một sinh viên (backend trả PageResponse).
export async function fetchStudentBorrowHistory(
  studentId: number,
  params?: Pick<StudentSearchParams, 'page' | 'size'>,
): Promise<PageResponse<StudentBorrowHistory>> {
  const response = await axiosClient.get<ApiResponse<PageResponse<StudentBorrowHistory>>>(
    `${STUDENTS_ENDPOINT}/${studentId}/borrow-history`,
    { params },
  );
  return response.data.data;
}

// Tạo sinh viên mới (thủ thư).
export async function createStudent(
  payload: CreateStudentFormValues,
): Promise<StudentDetail> {
  const response = await axiosClient.post<ApiResponse<StudentDetail>>(STUDENTS_ENDPOINT, payload);
  return response.data.data;
}

// Cập nhật thông tin sinh viên (thủ thư).
export async function updateStudent(
  studentId: number,
  payload: UpdateStudentFormValues,
): Promise<StudentDetail> {
  const response = await axiosClient.put<ApiResponse<StudentDetail>>(
    `${STUDENTS_ENDPOINT}/${studentId}`,
    payload,
  );
  return response.data.data;
}

// Khóa tài khoản sinh viên (thủ thư) — backend dùng POST.
export async function lockStudent(studentId: number): Promise<StudentDetail> {
  const response = await axiosClient.post<ApiResponse<StudentDetail>>(
    `${STUDENTS_ENDPOINT}/${studentId}/lock`,
  );
  return response.data.data;
}

// Mở khóa tài khoản sinh viên (thủ thư) — backend dùng POST.
export async function unlockStudent(studentId: number): Promise<StudentDetail> {
  const response = await axiosClient.post<ApiResponse<StudentDetail>>(
    `${STUDENTS_ENDPOINT}/${studentId}/unlock`,
  );
  return response.data.data;
}
