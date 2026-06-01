import { StyleSheet, View } from 'react-native';

import { AppText } from '@/components';
import { colors, radius, spacing } from '@/theme';

import type { BorrowStatus } from '../types/borrow.types';
import { borrowStatusColor, borrowStatusLabel } from '../utils/borrowStatus.utils';

interface BorrowStatusBadgeProps {
  status: BorrowStatus;
}

// Badge hiển thị trạng thái phiếu mượn với màu lấy từ token theme.
export function BorrowStatusBadge({ status }: BorrowStatusBadgeProps) {
  const token = borrowStatusColor[status];

  return (
    <View style={[styles.badge, { borderColor: colors[token] }]}>
      <AppText variant="caption" color={token} style={styles.label}>
        {borrowStatusLabel[status]}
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
    borderWidth: 1,
    backgroundColor: colors.surface,
  },
  label: {
    fontWeight: '600',
  },
});
