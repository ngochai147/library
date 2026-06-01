import { StyleSheet, Text, type TextProps, type TextStyle } from 'react-native';

import { colors, fontSize, fontWeight } from '@/theme';

type AppTextVariant = 'title' | 'subtitle' | 'body' | 'caption';

interface AppTextProps extends TextProps {
  variant?: AppTextVariant;
  color?: keyof typeof colors;
}

export function AppText({
  variant = 'body',
  color = 'textPrimary',
  style,
  children,
  ...rest
}: AppTextProps) {
  return (
    <Text style={[styles[variant], { color: colors[color] }, style]} {...rest}>
      {children}
    </Text>
  );
}

const styles = StyleSheet.create<Record<AppTextVariant, TextStyle>>({
  title: {
    fontSize: fontSize.xxl,
    fontWeight: fontWeight.bold,
  },
  subtitle: {
    fontSize: fontSize.lg,
    fontWeight: fontWeight.semibold,
  },
  body: {
    fontSize: fontSize.md,
    fontWeight: fontWeight.regular,
  },
  caption: {
    fontSize: fontSize.sm,
    fontWeight: fontWeight.regular,
  },
});
