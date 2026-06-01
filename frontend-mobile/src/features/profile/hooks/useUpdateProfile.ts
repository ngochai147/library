// Hook cập nhật thông tin cá nhân. Sau khi thành công sẽ ghi đè cache hồ sơ.
import { useMutation, useQueryClient } from '@tanstack/react-query';

import { profileApi } from '../api/profile.api';
import type { Profile, UpdateProfileRequest } from '../types/profile.types';
import { profileKeys } from './profileKeys';

export const useUpdateProfile = () => {
  const queryClient = useQueryClient();

  return useMutation<Profile, Error, UpdateProfileRequest>({
    mutationFn: (payload) => profileApi.updateProfile(payload),
    onSuccess: (profile) => {
      queryClient.setQueryData(profileKeys.me(), profile);
    },
  });
};
