// Hiển thị vị trí lưu trữ sách. Backend trả về locationId (BookDetailResponse.locationId);
// chi tiết khu vực/kệ/tầng/ô thuộc module location, sẽ tra cứu riêng khi cần.
import { StyleSheet, View } from 'react-native';

import { AppText } from '@/components';
import { colors, radius, spacing } from '@/theme';

interface BookLocationViewProps {
  locationId: number | null;
}

export function BookLocationView({ locationId }: BookLocationViewProps) {
  if (locationId == null) {
    return (
      <AppText variant="caption" color="textSecondary">
        Chưa gán vị trí lưu trữ.
      </AppText>
    );
  }

  return (
    <View style={styles.container}>
      <View style={styles.row}>
        <AppText variant="caption" color="textSecondary" style={styles.rowLabel}>
          Mã vị trí
        </AppText>
        <AppText variant="body">#{locationId}</AppText>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    gap: spacing.sm,
    padding: spacing.md,
    borderRadius: radius.md,
    backgroundColor: colors.primarySurface,
  },
  row: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  rowLabel: {
    width: 80,
  },
});
