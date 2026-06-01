// Barrel export cho feature auth — navigation import screen từ đây.
export { LoginScreen } from './screens/LoginScreen';
export { RegisterScreen } from './screens/RegisterScreen';
export { ForgotPasswordScreen } from './screens/ForgotPasswordScreen';

export { useLogin } from './hooks/useLogin';
export { useRegister } from './hooks/useRegister';
export { useForgotPassword } from './hooks/useForgotPassword';

export { useAuthStore } from './store/auth.store';
export { authApi } from './api/auth.api';

export type {
  AuthUser,
  AuthResponse,
  LoginRequest,
  RegisterRequest,
  ForgotPasswordRequest,
  ForgotPasswordResponse,
  UserRole,
} from './types/auth.types';
