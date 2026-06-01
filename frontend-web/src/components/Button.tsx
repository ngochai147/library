import type { ButtonHTMLAttributes, CSSProperties } from 'react';
import { colors } from '@/theme/colors';

type ButtonVariant = 'primary' | 'secondary' | 'danger';

interface ButtonProps extends ButtonHTMLAttributes<HTMLButtonElement> {
  variant?: ButtonVariant;
  fullWidth?: boolean;
}

const variantStyle: Record<ButtonVariant, CSSProperties> = {
  primary: { backgroundColor: colors.primary, color: colors.surface },
  secondary: {
    backgroundColor: colors.surface,
    color: colors.primary,
    border: `1px solid ${colors.primary}`,
  },
  danger: { backgroundColor: colors.danger, color: colors.surface },
};

export function Button({
  variant = 'primary',
  fullWidth = false,
  disabled,
  style,
  children,
  ...rest
}: ButtonProps) {
  const baseStyle: CSSProperties = {
    padding: '10px 16px',
    borderRadius: 8,
    border: 'none',
    fontWeight: 600,
    fontSize: 14,
    cursor: disabled ? 'not-allowed' : 'pointer',
    opacity: disabled ? 0.6 : 1,
    width: fullWidth ? '100%' : undefined,
    transition: 'background-color 0.15s ease',
  };

  return (
    <button
      disabled={disabled}
      style={{ ...baseStyle, ...variantStyle[variant], ...style }}
      {...rest}
    >
      {children}
    </button>
  );
}

export default Button;
