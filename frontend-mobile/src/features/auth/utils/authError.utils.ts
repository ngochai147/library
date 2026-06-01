// Tiện ích nội bộ feature auth: trích thông điệp lỗi từ lỗi API để hiển thị.
import { AxiosError } from 'axios';

import type { ApiResponse } from '@/types/api.types';

const DEFAULT_ERROR_MESSAGE = 'Đã có lỗi xảy ra, vui lòng thử lại.';

export function getAuthErrorMessage(error: unknown): string {
  if (error instanceof AxiosError) {
    const data = error.response?.data as Partial<ApiResponse<unknown>> | undefined;
    if (data?.message) {
      return data.message;
    }
  }
  if (error instanceof Error && error.message) {
    return error.message;
  }
  return DEFAULT_ERROR_MESSAGE;
}
