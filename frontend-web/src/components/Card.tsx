import type { CSSProperties, ReactNode } from 'react';
import { colors } from '@/theme/colors';

interface CardProps {
  title?: string;
  children: ReactNode;
  style?: CSSProperties;
}

export function Card({ title, children, style }: CardProps) {
  const cardStyle: CSSProperties = {
    backgroundColor: colors.surface,
    border: `1px solid ${colors.border}`,
    borderRadius: 12,
    padding: 16,
    boxShadow: '0 1px 2px rgba(15, 23, 42, 0.06)',
  };

  return (
    <div style={{ ...cardStyle, ...style }}>
      {title && (
        <h3 style={{ margin: '0 0 12px', fontSize: 16, color: colors.textPrimary }}>{title}</h3>
      )}
      {children}
    </div>
  );
}

export default Card;
