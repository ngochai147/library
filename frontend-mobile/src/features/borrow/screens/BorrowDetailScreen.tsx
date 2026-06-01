import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { ActivityIndicator, ScrollView, StyleSheet, View } from 'react-native';

import { AppText, Card } from '@/components';
import { colors, spacing } from '@/theme';
import { formatDate } from '@/utils/format.utils';

import { BorrowStatusBadge } from '../components/BorrowStatusBadge';
import { useBorrowDetail } from '../hooks/useBorrowDetail';
import type { BorrowStackParamList } from '../navigation/borrowNavigation.types';

type Props = NativeStackScreenProps<BorrowStackParamList, 'BorrowDetail'>;

interface DetailRowProps {
  label: string;
  value?: string;
}

function DetailRow({ label, value }: DetailRowProps) {
  if (!value) {
    return null;
  }
  return (
    <View style={styles.row}>
      <AppText variant="caption" color="textSecondary">
        {label}
      </AppText>
      <AppText variant="body">{value}</AppText>
    </View>
  );
}

// Màn hình chi tiết phiếu mượn: theo dõi trạng thái và thông tin mượn/trả.
export function BorrowDetailScreen({ route }: Props) {
  const { borrowId } = route.params;
  const { data, isLoading, isError } = useBorrowDetail(borrowId);

  if (isLoading) {
    return (
      <View style={styles.centered}>
        <ActivityIndicator color={colors.primary} />
      </View>
    );
  }

  if (isError || !data) {
    return (
      <View style={styles.centered}>
        <AppText color="danger">Khong tai duoc chi tiet phieu muon.</AppText>
      </View>
    );
  }

  return (
    <ScrollView
      style={styles.container}
      contentContainerStyle={styles.content}
      showsVerticalScrollIndicator={false}
    >
      <Card style={styles.headerCard}>
        <AppText variant="subtitle">Sach #{data.bookId}</AppText>
        <View style={styles.badgeWrapper}>
          <BorrowStatusBadge status={data.status} />
        </View>
      </Card>

      <Card style={styles.detailCard}>
        <AppText variant="subtitle" style={styles.sectionTitle}>
          Thong tin phieu muon
        </AppText>
        <DetailRow label="Ma sinh vien" value={`#${data.studentId}`} />
        <DetailRow
          label="Ngay muon"
          value={data.borrowedAt ? formatDate(data.borrowedAt) : undefined}
        />
        <DetailRow
          label="Han tra"
          value={data.dueAt ? formatDate(data.dueAt) : undefined}
        />
        <DetailRow
          label="Ngay tra"
          value={data.returnedAt ? formatDate(data.returnedAt) : undefined}
        />
        <DetailRow label="So lan gia han" value={String(data.renewCount)} />
      </Card>
    </ScrollView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background,
  },
  content: {
    padding: spacing.lg,
    gap: spacing.lg,
  },
  centered: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: colors.background,
  },
  headerCard: {
    gap: spacing.xs,
  },
  badgeWrapper: {
    marginTop: spacing.sm,
  },
  detailCard: {
    gap: spacing.md,
  },
  sectionTitle: {
    marginBottom: spacing.xs,
  },
  row: {
    gap: spacing.xs,
  },
});
