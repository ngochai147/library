import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';

interface SpinnerProps {
  size?: number;
}

export function Spinner({ size = 24 }: SpinnerProps) {
  const spinnerStyle: CSSProperties = {
    width: size,
    height: size,
    border: `3px solid ${colors.primarySurface}`,
    borderTopColor: colors.primary,
    borderRadius: '50%',
    animation: 'library-spin 0.8s linear infinite',
  };

  return (
    <>
      <style>{'@keyframes library-spin { to { transform: rotate(360deg); } }'}</style>
      <div role="status" aria-label="loading" style={spinnerStyle} />
    </>
  );
}

export default Spinner;
