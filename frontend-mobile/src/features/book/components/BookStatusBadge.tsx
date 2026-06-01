// Badge hiển thị tình trạng sách: còn sách (success) / hết sách (danger).
import { StyleSheet, View } from 'react-native';

import { AppText } from '@/components';
import { colors, radius, spacing } from '@/theme';

import { BOOK_STATUS, type BookStatus } from '../types/book.types';

interface BookStatusBadgeProps {
  status: BookStatus;
}

export function BookStatusBadge({ status }: BookStatusBadgeProps) {
  const isAvailable = status === BOOK_STATUS.AVAILABLE;
  const label = isAvailable ? 'Còn sách' : 'Hết sách';

  return (
    <View
      style={[
        styles.badge,
        { backgroundColor: isAvailable ? colors.success : colors.danger },
      ]}
    >
      <AppText variant="caption" color="white" style={styles.label}>
        {label}
      </AppText>
    </View>
  );
}

const styles = StyleSheet.create({
  badge: {
    alignSelf: 'flex-start',
    paddingHorizontal: spacing.sm,
    paddingVertical: spacing.xs,
    borderRadius: radius.pill,
  },
  label: {
    fontWeight: '600',
  },
});
