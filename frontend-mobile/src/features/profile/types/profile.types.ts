// Kiểu dữ liệu cho feature profile (thông tin cá nhân sinh viên) — khớp DTO backend module user.

import type { UserRole } from '@/features/auth/types/auth.types';

// Hồ sơ cá nhân (GET /users/me — UserProfileResponse).
// Khớp các cột thật trong bảng users: bảng KHÔNG có cột phone/avatar.
export interface Profile {
  id: number;
  fullName: string;
  email: string;
  username: string;
  role: UserRole;
  status: string;
  studentCode: string | null;
  createdAt?: string;
}

// Payload cập nhật thông tin cá nhân (PUT /users/me — UpdateUserProfileRequest).
// Bảng users chỉ có cột cập nhật được là full_name -> chỉ cho sửa fullName.
export interface UpdateProfileRequest {
  fullName: string;
}
