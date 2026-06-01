import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { useState } from 'react';
import { KeyboardAvoidingView, Platform, ScrollView, StyleSheet, View } from 'react-native';

import { AppButton, AppInput, AppText, Card } from '@/components';
import type { AuthStackParamList } from '@/navigation/types';
import { colors, spacing } from '@/theme';

import { useForgotPassword } from '../hooks/useForgotPassword';
import { getAuthErrorMessage } from '../utils/authError.utils';

type ForgotPasswordScreenProps = NativeStackScreenProps<
  AuthStackParamList,
  'ForgotPassword'
>;

const EMAIL_PATTERN = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

export function ForgotPasswordScreen({ navigation }: ForgotPasswordScreenProps) {
  const [email, setEmail] = useState('');
  const [formError, setFormError] = useState<string | null>(null);
  const [successMessage, setSuccessMessage] = useState<string | null>(null);

  const forgotPasswordMutation = useForgotPassword();

  const handleSubmit = () => {
    setFormError(null);
    setSuccessMessage(null);

    if (!EMAIL_PATTERN.test(email)) {
      setFormError('Email không hợp lệ.');
      return;
    }

    forgotPasswordMutation.mutate(
      { email: email.trim() },
      {
        onSuccess: (response) =>
          setSuccessMessage(
            response.message ||
              'Đã gửi hướng dẫn đặt lại mật khẩu tới email của bạn.',
          ),
        onError: (error) => setFormError(getAuthErrorMessage(error)),
      },
    );
  };

  return (
    <KeyboardAvoidingView
      style={styles.flex}
      behavior={Platform.OS === 'ios' ? 'padding' : undefined}
    >
      <ScrollView
        contentContainerStyle={styles.content}
        keyboardShouldPersistTaps="handled"
      >
        <View style={styles.header}>
          <AppText variant="title" color="primary">
            Quên mật khẩu
          </AppText>
          <AppText variant="caption" color="textSecondary">
            Nhập email đăng ký để nhận liên kết đặt lại mật khẩu.
          </AppText>
        </View>

        <View style={styles.form}>
          <AppInput
            label="Email"
            placeholder="email@iuh.edu.vn"
            autoCapitalize="none"
            keyboardType="email-address"
            value={email}
            onChangeText={setEmail}
          />

          {formError ? (
            <AppText variant="caption" color="danger">
              {formError}
            </AppText>
          ) : null}

          {successMessage ? (
            <Card style={styles.successCard}>
              <AppText variant="caption" color="success">
                {successMessage}
              </AppText>
            </Card>
          ) : null}

          <AppButton
            title="Gửi yêu cầu"
            onPress={handleSubmit}
            loading={forgotPasswordMutation.isPending}
          />
        </View>

        <AppButton
          title="Quay lại đăng nhập"
          variant="outline"
          onPress={() => navigation.navigate('Login')}
        />
      </ScrollView>
    </KeyboardAvoidingView>
  );
}

const styles = StyleSheet.create({
  flex: {
    flex: 1,
    backgroundColor: colors.background,
  },
  content: {
    flexGrow: 1,
    justifyContent: 'center',
    padding: spacing.xl,
    gap: spacing.xl,
  },
  header: {
    gap: spacing.xs,
  },
  form: {
    gap: spacing.md,
  },
  successCard: {
    backgroundColor: colors.primarySurface,
    borderColor: colors.success,
  },
});
