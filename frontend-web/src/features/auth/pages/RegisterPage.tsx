import type { CSSProperties } from 'react';
import { useForm } from 'react-hook-form';
import { Button } from '@/components/Button';
import { Input } from '@/components/Input';
import { colors } from '@/theme/colors';
import { AuthFormError } from '@/features/auth/components/AuthFormError';
import { AuthLink } from '@/features/auth/components/AuthLink';
import { useRegister } from '@/features/auth/hooks/useRegister';
import { extractAuthErrorMessage } from '@/features/auth/utils/authError.utils';
import type { RegisterRequest } from '@/features/auth/types/auth.types';

const MIN_PASSWORD_LENGTH = 6;

// Trang đăng ký tài khoản. Sau khi đăng ký thành công, hook useRegister điều hướng về /login.
export function RegisterPage() {
  const registerMutation = useRegister();
  const {
    register: registerField,
    handleSubmit,
    formState: { errors },
  } = useForm<RegisterRequest>({
    defaultValues: { fullName: '', email: '', username: '', studentCode: '', password: '' },
  });

  const handleRegister = handleSubmit((values) => {
    registerMutation.mutate(values);
  });

  const formStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const footerStyle: CSSProperties = {
    display: 'flex',
    justifyContent: 'center',
    gap: 6,
    fontSize: 13,
    color: colors.textSecondary,
  };

  return (
    <form style={formStyle} onSubmit={handleRegister} noValidate>
      <h2 style={{ margin: 0, color: colors.textPrimary, fontSize: 18 }}>Đăng ký</h2>

      <AuthFormError
        message={registerMutation.isError ? extractAuthErrorMessage(registerMutation.error) : null}
      />

      <Input
        label="Họ và tên"
        placeholder="Nguyễn Văn A"
        error={errors.fullName?.message}
        {...registerField('fullName', { required: 'Vui lòng nhập họ và tên.' })}
      />

      <Input
        label="Email"
        type="email"
        placeholder="email@iuh.edu.vn"
        error={errors.email?.message}
        {...registerField('email', {
          required: 'Vui lòng nhập email.',
          pattern: { value: /^[^\s@]+@[^\s@]+\.[^\s@]+$/, message: 'Email không hợp lệ.' },
        })}
      />

      <Input
        label="Tên đăng nhập"
        placeholder="Tối thiểu 4 ký tự"
        error={errors.username?.message}
        {...registerField('username', {
          required: 'Vui lòng nhập tên đăng nhập.',
          minLength: { value: 4, message: 'Tên đăng nhập tối thiểu 4 ký tự.' },
        })}
      />

      <Input
        label="Mã sinh viên"
        placeholder="20001234 (không bắt buộc)"
        error={errors.studentCode?.message}
        {...registerField('studentCode')}
      />

      <Input
        label="Mật khẩu"
        type="password"
        placeholder="Tối thiểu 6 ký tự"
        error={errors.password?.message}
        {...registerField('password', {
          required: 'Vui lòng nhập mật khẩu.',
          minLength: {
            value: MIN_PASSWORD_LENGTH,
            message: `Mật khẩu tối thiểu ${MIN_PASSWORD_LENGTH} ký tự.`,
          },
        })}
      />

      <Button type="submit" fullWidth disabled={registerMutation.isPending}>
        {registerMutation.isPending ? 'Đang tạo tài khoản...' : 'Đăng ký'}
      </Button>

      <div style={footerStyle}>
        <span>Đã có tài khoản?</span>
        <AuthLink to="/login" label="Đăng nhập" />
      </div>
    </form>
  );
}

export default RegisterPage;
