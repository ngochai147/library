import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { useState } from 'react';
import { ActivityIndicator, FlatList, RefreshControl, StyleSheet, View } from 'react-native';

import { AppText } from '@/components';
import { useAuthStore } from '@/features/auth';
import { colors, spacing } from '@/theme';

import { BorrowFilterTabs } from '../components/BorrowFilterTabs';
import { BorrowListItem } from '../components/BorrowListItem';
import { useBorrowRealtime } from '../hooks/useBorrowRealtime';
import { useMyBorrows } from '../hooks/useMyBorrows';
import type { BorrowStackParamList } from '../navigation/borrowNavigation.types';
import type { BorrowFilter } from '../types/borrow.types';

type Props = NativeStackScreenProps<BorrowStackParamList, 'MyBorrows'>;

// Màn hình "Sách của tôi": xem phiếu mượn theo tab đang mượn / đã trả / quá hạn.
export function MyBorrowsScreen({ navigation }: Props) {
  const [filter, setFilter] = useState<BorrowFilter>('BORROWING');
  const studentId = useAuthStore((state) => state.user?.id);
  const { data, isLoading, isError, refetch, isRefetching } = useMyBorrows(filter, studentId);
  useBorrowRealtime();

  const handleOpenDetail = (borrowId: number) => {
    navigation.navigate('BorrowDetail', { borrowId });
  };

  return (
    <View style={styles.container}>
      <View style={styles.tabsWrapper}>
        <BorrowFilterTabs value={filter} onChange={setFilter} />
      </View>

      {isLoading ? (
        <View style={styles.centered}>
          <ActivityIndicator color={colors.primary} />
        </View>
      ) : isError ? (
        <View style={styles.centered}>
          <AppText color="danger">Khong tai duoc danh sach phieu muon.</AppText>
        </View>
      ) : (
        <FlatList
          data={data ?? []}
          keyExtractor={(item) => String(item.id)}
          contentContainerStyle={styles.listContent}
          renderItem={({ item }) => (
            <BorrowListItem borrow={item} onPress={handleOpenDetail} />
          )}
          ItemSeparatorComponent={() => <View style={styles.separator} />}
          refreshControl={
            <RefreshControl
              refreshing={isRefetching}
              onRefresh={refetch}
              colors={[colors.primary]}
              tintColor={colors.primary}
            />
          }
          ListEmptyComponent={
            <View style={styles.centered}>
              <AppText color="textSecondary">Chua co phieu muon nao.</AppText>
            </View>
          }
        />
      )}
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background,
  },
  tabsWrapper: {
    padding: spacing.lg,
  },
  centered: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    paddingTop: spacing.xxl,
  },
  listContent: {
    paddingHorizontal: spacing.lg,
    paddingBottom: spacing.xl,
    flexGrow: 1,
  },
  separator: {
    height: spacing.md,
  },
});
