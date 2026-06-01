// Màn hình chỉnh sửa thông tin cá nhân.
import { useNavigation } from '@react-navigation/native';
import { useEffect, useState } from 'react';
import {
  ActivityIndicator,
  KeyboardAvoidingView,
  Platform,
  ScrollView,
  StyleSheet,
  View,
} from 'react-native';

import { AppButton, AppInput, AppText } from '@/components';
import { colors, spacing } from '@/theme';

import { useProfile } from '../hooks/useProfile';
import { useUpdateProfile } from '../hooks/useUpdateProfile';

export function EditProfileScreen() {
  const navigation = useNavigation();
  const { data: profile, isLoading } = useProfile();
  const updateProfile = useUpdateProfile();

  const [fullName, setFullName] = useState('');
  const [fullNameError, setFullNameError] = useState<string | undefined>(undefined);

  useEffect(() => {
    if (profile) {
      setFullName(profile.fullName);
    }
  }, [profile]);

  const handleSubmit = () => {
    const trimmedName = fullName.trim();
    if (trimmedName.length === 0) {
      setFullNameError('Vui lòng nhập họ và tên.');
      return;
    }
    setFullNameError(undefined);

    updateProfile.mutate(
      {
        fullName: trimmedName,
      },
      {
        onSuccess: () => {
          navigation.goBack();
        },
      },
    );
  };

  if (isLoading) {
    return (
      <View style={styles.centered}>
        <ActivityIndicator color={colors.primary} />
      </View>
    );
  }

  return (
    <KeyboardAvoidingView
      style={styles.screen}
      behavior={Platform.OS === 'ios' ? 'padding' : undefined}
    >
      <ScrollView
        contentContainerStyle={styles.content}
        keyboardShouldPersistTaps="handled"
        showsVerticalScrollIndicator={false}
      >
        <AppInput
          label="Họ và tên"
          value={fullName}
          onChangeText={setFullName}
          placeholder="Nhập họ và tên"
          error={fullNameError}
        />

        {updateProfile.isError ? (
          <AppText variant="caption" color="danger">
            Cập nhật thất bại. Vui lòng thử lại.
          </AppText>
        ) : null}

        <AppButton
          title="Lưu thay đổi"
          loading={updateProfile.isPending}
          onPress={handleSubmit}
        />
      </ScrollView>
    </KeyboardAvoidingView>
  );
}

const styles = StyleSheet.create({
  screen: {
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
});
