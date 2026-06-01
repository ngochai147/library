import { Pressable, StyleSheet, View } from 'react-native';

import { AppText } from '@/components';
import { colors, radius, spacing } from '@/theme';

import type { BorrowFilter } from '../types/borrow.types';

interface BorrowFilterTabsProps {
  value: BorrowFilter;
  onChange: (filter: BorrowFilter) => void;
}

const FILTER_OPTIONS: { key: BorrowFilter; label: string }[] = [
  { key: 'BORROWING', label: 'Dang muon' },
  { key: 'RETURNED', label: 'Da tra' },
  { key: 'OVERDUE', label: 'Qua han' },
];

// Tab lọc danh sách phiếu mượn: đang mượn / đã trả / quá hạn.
export function BorrowFilterTabs({ value, onChange }: BorrowFilterTabsProps) {
  return (
    <View style={styles.container}>
      {FILTER_OPTIONS.map((option) => {
        const isActive = option.key === value;
        return (
          <Pressable
            key={option.key}
            accessibilityRole="tab"
            accessibilityState={{ selected: isActive }}
            onPress={() => onChange(option.key)}
            style={[styles.tab, isActive && styles.tabActive]}
          >
            <AppText
              variant="caption"
              color={isActive ? 'white' : 'textSecondary'}
              style={styles.label}
            >
              {option.label}
            </AppText>
          </Pressable>
        );
      })}
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flexDirection: 'row',
    gap: spacing.xs,
    padding: spacing.xs,
    borderRadius: radius.md,
    backgroundColor: colors.primarySurface,
  },
  tab: {
    flex: 1,
    alignItems: 'center',
    paddingVertical: spacing.sm,
    borderRadius: radius.sm,
  },
  tabActive: {
    backgroundColor: colors.primary,
  },
  label: {
    fontWeight: '600',
  },
});
