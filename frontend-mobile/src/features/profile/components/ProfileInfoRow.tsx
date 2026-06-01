// Một dòng thông tin (nhãn + giá trị) hiển thị trong hồ sơ cá nhân.
import { StyleSheet, View } from 'react-native';

import { AppText } from '@/components';
import { spacing } from '@/theme';

interface ProfileInfoRowProps {
  label: string;
  value?: string;
}

export function ProfileInfoRow({ label, value }: ProfileInfoRowProps) {
  return (
    <View style={styles.row}>
      <AppText variant="caption" color="textSecondary">
        {label}
      </AppText>
      <AppText variant="body" color="textPrimary">
        {value && value.length > 0 ? value : '—'}
      </AppText>
    </View>
  );
}

const styles = StyleSheet.create({
  row: {
    gap: spacing.xs,
    paddingVertical: spacing.sm,
  },
});
