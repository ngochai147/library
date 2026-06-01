// Màn hình lịch sử mượn trả của sinh viên.
// Dùng lại hook/type của feature borrow (không trùng lặp logic mượn trả).
import { useState } from 'react';
import {
  ActivityIndicator,
  FlatList,
  Pressable,
  StyleSheet,
  View,
} from 'react-native';

import { AppText, Card } from '@/components';
import { useAuthStore } from '@/features/auth';
import { useBorrowRealtime } from '@/features/borrow/hooks/useBorrowRealtime';
import { useMyBorrows } from '@/features/borrow/hooks/useMyBorrows';
import type { BorrowFilter, BorrowRecordStatus, BorrowSummary } from '@/features/borrow/types/borrow.types';
import { colors, radius, spacing } from '@/theme';
import { formatDate } from '@/utils/format.utils';

interface HistoryTab {
  key: BorrowFilter;
  label: string;
}

const HISTORY_TABS: HistoryTab[] = [
  { key: 'BORROWING', label: 'Đang mượn' },
  { key: 'RETURNED', label: 'Đã trả' },
  { key: 'OVERDUE', label: 'Quá hạn' },
];

// Lịch sử chỉ hiển thị phiếu mượn đã phát hành (BorrowRecordStatus): Đang mượn/Đã trả/Quá hạn.
const STATUS_LABEL: Record<BorrowRecordStatus, string> = {
  BORROWED: 'Đang mượn',
  RETURNED: 'Đã trả',
  OVERDUE: 'Quá hạn',
};

// Map trạng thái phiếu mượn sang token màu (theo quy ước Claude (1).md muc 27).
const STATUS_COLOR: Record<BorrowRecordStatus, keyof typeof colors> = {
  BORROWED: 'primary',
  RETURNED: 'success',
  OVERDUE: 'danger',
};

export function BorrowHistoryScreen() {
  const [activeFilter, setActiveFilter] = useState<BorrowFilter>('BORROWING');
  const studentId = useAuthStore((state) => state.user?.id);
  // Tự làm mới lịch sử khi có sự kiện realtime (duyệt/trả/gia hạn/quá hạn).
  useBorrowRealtime();
  const { data: borrows, isLoading, isError } = useMyBorrows(activeFilter, studentId);

  const renderItem = ({ item }: { item: BorrowSummary }) => (
    <Card style={styles.itemCard}>
      <View style={styles.itemHeader}>
        <AppText variant="body" color="textPrimary" style={styles.itemTitle} numberOfLines={2}>
          Sách #{item.bookId}
        </AppText>
        <View style={[styles.badge, { backgroundColor: colors[STATUS_COLOR[item.status]] }]}>
          <AppText variant="caption" color="white" style={styles.badgeLabel}>
            {STATUS_LABEL[item.status]}
          </AppText>
        </View>
      </View>
      {item.borrowedAt ? (
        <AppText variant="caption" color="textSecondary">
          Ngày mượn: {formatDate(item.borrowedAt)}
        </AppText>
      ) : null}
      {item.dueAt ? (
        <AppText variant="caption" color="textSecondary">
          Hạn trả: {formatDate(item.dueAt)}
        </AppText>
      ) : null}
      {item.returnedAt ? (
        <AppText variant="caption" color="textSecondary">
          Ngày trả: {formatDate(item.returnedAt)}
        </AppText>
      ) : null}
    </Card>
  );

  return (
    <View style={styles.screen}>
      <View style={styles.tabs}>
        {HISTORY_TABS.map((tab) => {
          const isActive = tab.key === activeFilter;
          return (
            <Pressable
              key={tab.key}
              onPress={() => setActiveFilter(tab.key)}
              style={[styles.tab, isActive && styles.tabActive]}
            >
              <AppText
                variant="caption"
                color={isActive ? 'white' : 'textSecondary'}
                style={styles.tabLabel}
              >
                {tab.label}
              </AppText>
            </Pressable>
          );
        })}
      </View>

      {isLoading ? (
        <View style={styles.centered}>
          <ActivityIndicator color={colors.primary} />
        </View>
      ) : isError ? (
        <View style={styles.centered}>
          <AppText variant="body" color="textSecondary">
            Không tải được lịch sử mượn trả.
          </AppText>
        </View>
      ) : (
        <FlatList
          data={borrows ?? []}
          keyExtractor={(item) => String(item.id)}
          renderItem={renderItem}
          contentContainerStyle={styles.list}
          showsVerticalScrollIndicator={false}
          ListEmptyComponent={
            <View style={styles.centered}>
              <AppText variant="body" color="textSecondary">
                Chưa có phiếu mượn nào.
              </AppText>
            </View>
          }
        />
      )}
    </View>
  );
}

const styles = StyleSheet.create({
  screen: {
    flex: 1,
    backgroundColor: colors.background,
  },
  centered: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    padding: spacing.xl,
  },
  tabs: {
    flexDirection: 'row',
    gap: spacing.sm,
    padding: spacing.lg,
  },
  tab: {
    flex: 1,
    paddingVertical: spacing.sm,
    borderRadius: radius.pill,
    backgroundColor: colors.primarySurface,
    alignItems: 'center',
  },
  tabActive: {
    backgroundColor: colors.primary,
  },
  tabLabel: {
    fontWeight: '600',
  },
  list: {
    paddingHorizontal: spacing.lg,
    paddingBottom: spacing.xl,
    gap: spacing.md,
  },
  itemCard: {
    gap: spacing.xs,
  },
  itemHeader: {
    flexDirection: 'row',
    alignItems: 'flex-start',
    justifyContent: 'space-between',
    gap: spacing.sm,
  },
  itemTitle: {
    flex: 1,
    fontWeight: '600',
  },
  badge: {
    paddingHorizontal: spacing.sm,
    paddingVertical: spacing.xs,
    borderRadius: radius.pill,
  },
  badgeLabel: {
    fontWeight: '600',
  },
});
