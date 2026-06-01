import { Pressable, StyleSheet, View } from 'react-native';

import { AppText, Card } from '@/components';
import { spacing } from '@/theme';
import { formatDate } from '@/utils/format.utils';

import type { BorrowSummary } from '../types/borrow.types';
import { BorrowStatusBadge } from './BorrowStatusBadge';

interface BorrowListItemProps {
  borrow: BorrowSummary;
  onPress: (borrowId: number) => void;
}

// Thẻ một phiếu mượn trong danh sách "Sách của tôi".
export function BorrowListItem({ borrow, onPress }: BorrowListItemProps) {
  return (
    <Pressable accessibilityRole="button" onPress={() => onPress(borrow.id)}>
      <Card style={styles.card}>
        <View style={styles.header}>
          <AppText variant="subtitle" style={styles.title}>
            Sach #{borrow.bookId}
          </AppText>
          <BorrowStatusBadge status={borrow.status} />
        </View>

        <View style={styles.metaRow}>
          {borrow.borrowedAt ? (
            <AppText variant="caption" color="textSecondary">
              Ngay muon: {formatDate(borrow.borrowedAt)}
            </AppText>
          ) : null}
          {borrow.dueAt ? (
            <AppText variant="caption" color="textSecondary">
              Han tra: {formatDate(borrow.dueAt)}
            </AppText>
          ) : null}
        </View>
      </Card>
    </Pressable>
  );
}

const styles = StyleSheet.create({
  card: {
    gap: spacing.xs,
  },
  header: {
    flexDirection: 'row',
    alignItems: 'flex-start',
    justifyContent: 'space-between',
    gap: spacing.sm,
  },
  title: {
    flex: 1,
  },
  metaRow: {
    marginTop: spacing.xs,
    gap: spacing.xs,
  },
});
