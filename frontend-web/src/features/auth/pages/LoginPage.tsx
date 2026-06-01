import type { CSSProperties } from 'react';
import { useForm } from 'react-hook-form';
import { Button } from '@/components/Button';
import { Input } from '@/components/Input';
import { colors } from '@/theme/colors';
import { AuthFormError } from '@/features/auth/components/AuthFormError';
import { AuthLink } from '@/features/auth/components/AuthLink';
import { useLogin } from '@/features/auth/hooks/useLogin';
import { extractAuthErrorMessage } from '@/features/auth/utils/authError.utils';
import type { LoginRequest } from '@/features/auth/types/auth.types';

// Trang đăng nhập. Sau khi đăng nhập thành công, hook useLogin điều hướng theo vai trò.
export function LoginPage() {
  const loginMutation = useLogin();
  const {
    register: registerField,
    handleSubmit,
    formState: { errors },
  } = useForm<LoginRequest>({ defaultValues: { username: '', password: '' } });

  const handleLogin = handleSubmit((values) => {
    loginMutation.mutate(values);
  });

  const formStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const footerStyle: CSSProperties = {
    display: 'flex',
    justifyContent: 'space-between',
    fontSize: 13,
    color: colors.textSecondary,
  };

  return (
    <form style={formStyle} onSubmit={handleLogin} noValidate>
      <h2 style={{ margin: 0, color: colors.textPrimary, fontSize: 18 }}>Đăng nhập</h2>

      <AuthFormError
        message={loginMutation.isError ? extractAuthErrorMessage(loginMutation.error) : null}
      />

      <Input
        label="Tên đăng nhập"
        type="text"
        placeholder="Nhập tên đăng nhập"
        error={errors.username?.message}
        {...registerField('username', {
          required: 'Vui lòng nhập tên đăng nhập.',
        })}
      />

      <Input
        label="Mật khẩu"
        type="password"
        placeholder="Nhập mật khẩu"
        error={errors.password?.message}
        {...registerField('password', { required: 'Vui lòng nhập mật khẩu.' })}
      />

      <Button type="submit" fullWidth disabled={loginMutation.isPending}>
        {loginMutation.isPending ? 'Đang đăng nhập...' : 'Đăng nhập'}
      </Button>

      <div style={footerStyle}>
        <AuthLink to="/forgot-password" label="Quên mật khẩu?" />
        <AuthLink to="/register" label="Tạo tài khoản" />
      </div>
    </form>
  );
}

export default LoginPage;
