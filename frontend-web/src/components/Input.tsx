import { forwardRef } from 'react';
import type { CSSProperties, InputHTMLAttributes } from 'react';
import { colors } from '@/theme/colors';

interface InputProps extends InputHTMLAttributes<HTMLInputElement> {
  label?: string;
  error?: string;
}

export const Input = forwardRef<HTMLInputElement, InputProps>(
  ({ label, error, style, ...rest }, ref) => {
    const inputStyle: CSSProperties = {
      padding: '10px 12px',
      borderRadius: 8,
      border: `1px solid ${error ? colors.danger : colors.border}`,
      fontSize: 14,
      color: colors.textPrimary,
      backgroundColor: colors.surface,
      outline: 'none',
      width: '100%',
    };

    return (
      <div style={{ display: 'flex', flexDirection: 'column', gap: 4 }}>
        {label && (
          <label style={{ fontSize: 13, fontWeight: 600, color: colors.textPrimary }}>
            {label}
          </label>
        )}
        <input ref={ref} style={{ ...inputStyle, ...style }} {...rest} />
        {error && <span style={{ fontSize: 12, color: colors.danger }}>{error}</span>}
      </div>
    );
  },
);

Input.displayName = 'Input';

export default Input;
