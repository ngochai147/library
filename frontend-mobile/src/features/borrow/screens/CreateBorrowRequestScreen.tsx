import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { Alert, StyleSheet, View } from 'react-native';

import { AppButton, AppText, Card } from '@/components';
import { colors, spacing } from '@/theme';
import { useAuthStore } from '@/features/auth/store/auth.store';

import { useCreateBorrowRequest } from '../hooks/useCreateBorrowRequest';
import type { BorrowStackParamList } from '../navigation/borrowNavigation.types';

type Props = NativeStackScreenProps<BorrowStackParamList, 'CreateBorrowRequest'>;

// Màn hình gửi yêu cầu mượn sách cho một đầu sách đã chọn.
export function CreateBorrowRequestScreen({ route, navigation }: Props) {
  const { bookId, bookTitle } = route.params;
  const user = useAuthStore((state) => state.user);
  const { mutate, isPending } = useCreateBorrowRequest();

  const handleSubmit = () => {
    if (!user) {
      Alert.alert('Chua dang nhap', 'Vui long dang nhap de muon sach.');
      return;
    }
    mutate(
      { studentId: user.id, bookId },
      {
        onSuccess: () => {
          Alert.alert(
            'Da gui yeu cau muon',
            'Yeu cau dang cho thu thu duyet.',
            [{ text: 'OK', onPress: () => navigation.goBack() }],
          );
        },
        onError: () => {
          Alert.alert('Gui yeu cau that bai', 'Vui long thu lai sau.');
        },
      },
    );
  };

  return (
    <View style={styles.container}>
      <Card style={styles.card}>
        <AppText variant="subtitle">Yeu cau muon sach</AppText>
        {bookTitle ? (
          <AppText variant="body" color="textSecondary">
            {bookTitle}
          </AppText>
        ) : (
          <AppText variant="body" color="textSecondary">
            Sach #{bookId}
          </AppText>
        )}

        <AppButton
          title="Gui yeu cau muon"
          onPress={handleSubmit}
          loading={isPending}
        />
      </Card>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: spacing.lg,
    backgroundColor: colors.background,
  },
  card: {
    gap: spacing.md,
  },
});
