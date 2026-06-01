import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { useState } from 'react';
import { KeyboardAvoidingView, Platform, ScrollView, StyleSheet, View } from 'react-native';

import { AppButton, AppInput, AppText } from '@/components';
import type { AuthStackParamList } from '@/navigation/types';
import { colors, spacing } from '@/theme';

import { useLogin } from '../hooks/useLogin';
import { getAuthErrorMessage } from '../utils/authError.utils';

type LoginScreenProps = NativeStackScreenProps<AuthStackParamList, 'Login'>;

export function LoginScreen({ navigation }: LoginScreenProps) {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [formError, setFormError] = useState<string | null>(null);

  const loginMutation = useLogin();

  const handleSubmit = () => {
    setFormError(null);

    if (username.trim().length === 0) {
      setFormError('Vui lòng nhập tên đăng nhập.');
      return;
    }
    if (password.length < 6) {
      setFormError('Mật khẩu phải có ít nhất 6 ký tự.');
      return;
    }

    loginMutation.mutate(
      { username: username.trim(), password },
      {
        // Đăng nhập thành công: store.setSession đã cập nhật isAuthenticated,
        // RootNavigator tự chuyển sang AppNavigator.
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
            Smart Library
          </AppText>
          <AppText variant="caption" color="textSecondary">
            Đăng nhập để mượn sách và quản lý thư viện.
          </AppText>
        </View>

        <View style={styles.form}>
          <AppInput
            label="Tên đăng nhập"
            placeholder="Nhập tên đăng nhập"
            autoCapitalize="none"
            value={username}
            onChangeText={setUsername}
          />
          <AppInput
            label="Mật khẩu"
            placeholder="Nhập mật khẩu"
            secureTextEntry
            value={password}
            onChangeText={setPassword}
          />

          {formError ? (
            <AppText variant="caption" color="danger">
              {formError}
            </AppText>
          ) : null}

          <AppButton
            title="Đăng nhập"
            onPress={handleSubmit}
            loading={loginMutation.isPending}
          />
        </View>

        <View style={styles.footer}>
          <AppButton
            title="Quên mật khẩu?"
            variant="outline"
            onPress={() => navigation.navigate('ForgotPassword')}
          />
          <AppButton
            title="Tạo tài khoản mới"
            variant="secondary"
            onPress={() => navigation.navigate('Register')}
          />
        </View>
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
  footer: {
    gap: spacing.sm,
  },
});
