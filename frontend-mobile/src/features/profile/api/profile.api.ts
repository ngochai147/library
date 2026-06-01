// Lớp gọi API cho feature profile. Mọi request HTTP đi qua httpClient (lib/axios),
// CẤM gọi axios/fetch trực tiếp trong screen/component — hook use* dùng lại file này.
import { httpClient } from '@/lib/axios';
import { API_PATHS } from '@/constants/api.constants';
import type { ApiResponse } from '@/types/api.types';

import type { Profile, UpdateProfileRequest } from '../types/profile.types';

const PROFILE_PATH = `${API_PATHS.USERS}/me`;

export const profileApi = {
  // GET /users/me — lấy thông tin cá nhân của người dùng đang đăng nhập.
  async fetchProfile(): Promise<Profile> {
    const { data } = await httpClient.get<ApiResponse<Profile>>(PROFILE_PATH);
    return data.data;
  },

  // PUT /users/me — cập nhật thông tin cá nhân.
  async updateProfile(payload: UpdateProfileRequest): Promise<Profile> {
    const { data } = await httpClient.put<ApiResponse<Profile>>(PROFILE_PATH, payload);
    return data.data;
  },
};
