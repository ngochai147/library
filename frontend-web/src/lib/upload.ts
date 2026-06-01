import axiosClient from '@/lib/axios';
import type { ApiResponse } from '@/types/common.types';

// Kết quả ký presigned URL trả về từ backend (POST /uploads/presign).
export interface PresignResult {
  uploadUrl: string;
  fileKey: string;
  publicUrl: string;
  expiresIn: number;
}

// Xin presigned PUT URL từ backend. Dùng axiosClient (baseURL đã có /api),
// unwrap ApiResponse để chỉ trả phần data.
export async function requestPresign(
  fileName: string,
  contentType: string,
): Promise<PresignResult> {
  const response = await axiosClient.post<ApiResponse<PresignResult>>('/uploads/presign', {
    fileName,
    contentType,
  });
  return response.data.data;
}

// Tải file thẳng lên S3 bằng presigned URL.
// uploadUrl là URL S3 tuyệt đối => dùng fetch thuần, KHÔNG đi qua axios baseURL /api (R-S2).
export async function uploadToS3(uploadUrl: string, file: File): Promise<void> {
  const res = await fetch(uploadUrl, {
    method: 'PUT',
    body: file,
    headers: { 'Content-Type': file.type },
  });
  if (!res.ok) {
    throw new Error(`Tải ảnh lên S3 thất bại (HTTP ${res.status})`);
  }
}

// Kết quả luồng upload trả về cho hook/form.
// fileKey: object key để lưu vào coverImageUrl (backend tự ký presigned GET khi đọc).
// publicUrl: chỉ dùng cho preview tạm thời nếu cần, KHÔNG lưu vào DB.
export interface UploadResult {
  fileKey: string;
  publicUrl: string;
}

// Luồng đầy đủ: presign theo file => PUT lên S3 => trả {fileKey, publicUrl}.
// Form sẽ lưu fileKey vào coverImageUrl; backend ký presigned GET khi đọc (mục 30.4/30.5).
export async function uploadImage(file: File): Promise<UploadResult> {
  const { uploadUrl, fileKey, publicUrl } = await requestPresign(file.name, file.type);
  await uploadToS3(uploadUrl, file);
  return { fileKey, publicUrl };
}
