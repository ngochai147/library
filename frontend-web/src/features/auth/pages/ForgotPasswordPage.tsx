import type { CSSProperties } from 'react';
import { useForm } from 'react-hook-form';
import { Button } from '@/components/Button';
import { Input } from '@/components/Input';
import { colors } from '@/theme/colors';
import { AuthFormError } from '@/features/auth/components/AuthFormError';
import { AuthLink } from '@/features/auth/components/AuthLink';
import { useForgotPassword } from '@/features/auth/hooks/useForgotPassword';
import { extractAuthErrorMessage } from '@/features/auth/utils/authError.utils';
import type { ForgotPasswordRequest } from '@/features/auth/types/auth.types';

// Trang quên mật khẩu. Người dùng nhập email để nhận liên kết/mã đặt lại mật khẩu.
export function ForgotPasswordPage() {
  const forgotPasswordMutation = useForgotPassword();
  const {
    register: registerField,
    handleSubmit,
    formState: { errors },
  } = useForm<ForgotPasswordRequest>({ defaultValues: { email: '' } });

  const handleForgotPassword = handleSubmit((values) => {
    forgotPasswordMutation.mutate(values);
  });

  const formStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const footerStyle: CSSProperties = {
    display: 'flex',
    justifyContent: 'center',
    fontSize: 13,
    color: colors.textSecondary,
  };
  const successStyle: CSSProperties = {
    backgroundColor: colors.primarySurface,
    border: `1px solid ${colors.success}`,
    color: colors.success,
    borderRadius: 8,
    padding: '8px 12px',
    fontSize: 13,
  };

  return (
    <form style={formStyle} onSubmit={handleForgotPassword} noValidate>
      <h2 style={{ margin: 0, color: colors.textPrimary, fontSize: 18 }}>Quên mật khẩu</h2>
      <p style={{ margin: 0, fontSize: 13, color: colors.textSecondary }}>
        Nhập email tài khoản để nhận liên kết đặt lại mật khẩu.
      </p>

      <AuthFormError
        message={
          forgotPasswordMutation.isError
            ? extractAuthErrorMessage(forgotPasswordMutation.error)
            : null
        }
      />

      {forgotPasswordMutation.isSuccess && (
        <div role="status" style={successStyle}>
          {forgotPasswordMutation.data.message ??
            'Đã gửi liên kết đặt lại mật khẩu, vui lòng kiểm tra email.'}
        </div>
      )}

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

      <Button type="submit" fullWidth disabled={forgotPasswordMutation.isPending}>
        {forgotPasswordMutation.isPending ? 'Đang gửi...' : 'Gửi liên kết đặt lại'}
      </Button>

      <div style={footerStyle}>
        <AuthLink to="/login" label="Quay lại đăng nhập" />
      </div>
    </form>
  );
}

export default ForgotPasswordPage;
