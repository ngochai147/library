import { useMutation } from '@tanstack/react-query';
import { useNavigate } from 'react-router-dom';
import { register } from '@/features/auth/api/auth.api';
import type { RegisterRequest, RegisterResponse } from '@/features/auth/types/auth.types';

// Hook đăng ký: gọi API, sau khi thành công điều hướng về trang đăng nhập.
export function useRegister() {
  const navigate = useNavigate();

  return useMutation<RegisterResponse, Error, RegisterRequest>({
    mutationFn: register,
    onSuccess: () => {
      navigate('/login', { replace: true });
    },
  });
}

export default useRegister;
