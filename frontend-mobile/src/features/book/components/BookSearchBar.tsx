// Thanh tìm kiếm sách dùng ở đầu BookListScreen.
import { StyleSheet, View } from 'react-native';

import { AppInput } from '@/components';
import { spacing } from '@/theme';

interface BookSearchBarProps {
  value: string;
  onChangeText: (text: string) => void;
}

export function BookSearchBar({ value, onChangeText }: BookSearchBarProps) {
  return (
    <View style={styles.container}>
      <AppInput
        value={value}
        onChangeText={onChangeText}
        placeholder="Tìm theo tên sách, tác giả, thể loại..."
        autoCapitalize="none"
        returnKeyType="search"
        clearButtonMode="while-editing"
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    paddingHorizontal: spacing.lg,
    paddingTop: spacing.md,
    paddingBottom: spacing.sm,
  },
});
