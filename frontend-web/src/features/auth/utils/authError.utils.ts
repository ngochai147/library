import { isAxiosError } from 'axios';
import type { ApiResponse } from '@/types/common.types';

const DEFAULT_ERROR_MESSAGE = 'Đã có lỗi xảy ra, vui lòng thử lại.';

// Trích xuất thông báo lỗi từ lỗi mutation (ưu tiên message từ ApiResponse của backend).
export function extractAuthErrorMessage(error: unknown): string {
  if (isAxiosError<ApiResponse<unknown>>(error)) {
    return error.response?.data?.message ?? error.message ?? DEFAULT_ERROR_MESSAGE;
  }
  if (error instanceof Error) {
    return error.message;
  }
  return DEFAULT_ERROR_MESSAGE;
}
