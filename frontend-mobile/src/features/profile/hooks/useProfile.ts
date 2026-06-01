// Hook lấy thông tin cá nhân của người dùng đang đăng nhập.
import { useQuery } from '@tanstack/react-query';

import { profileApi } from '../api/profile.api';
import type { Profile } from '../types/profile.types';
import { profileKeys } from './profileKeys';

export const useProfile = () => {
  return useQuery<Profile>({
    queryKey: profileKeys.me(),
    queryFn: () => profileApi.fetchProfile(),
  });
};
