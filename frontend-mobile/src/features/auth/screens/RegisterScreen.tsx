import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { useState } from 'react';
import { KeyboardAvoidingView, Platform, ScrollView, StyleSheet, View } from 'react-native';

import { AppButton, AppInput, AppText } from '@/components';
import type { AuthStackParamList } from '@/navigation/types';
import { colors, spacing } from '@/theme';

import { useRegister } from '../hooks/useRegister';
import { getAuthErrorMessage } from '../utils/authError.utils';

type RegisterScreenProps = NativeStackScreenProps<AuthStackParamList, 'Register'>;

const EMAIL_PATTERN = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

export function RegisterScreen({ navigation }: RegisterScreenProps) {
  const [fullName, setFullName] = useState('');
  const [email, setEmail] = useState('');
  const [username, setUsername] = useState('');
  const [studentCode, setStudentCode] = useState('');
  const [password, setPassword] = useState('');
  const [confirmPassword, setConfirmPassword] = useState('');
  const [formError, setFormError] = useState<string | null>(null);

  const registerMutation = useRegister();

  const handleSubmit = () => {
    setFormError(null);

    if (fullName.trim().length < 2) {
      setFormError('Vui lòng nhập họ tên.');
      return;
    }
    if (!EMAIL_PATTERN.test(email)) {
      setFormError('Email không hợp lệ.');
      return;
    }
    if (username.trim().length < 4) {
      setFormError('Tên đăng nhập tối thiểu 4 ký tự.');
      return;
    }
    if (password.length < 6) {
      setFormError('Mật khẩu phải có ít nhất 6 ký tự.');
      return;
    }
    if (password !== confirmPassword) {
      setFormError('Mật khẩu xác nhận không khớp.');
      return;
    }

    registerMutation.mutate(
      {
        fullName: fullName.trim(),
        email: email.trim(),
        username: username.trim(),
        password,
        ...(studentCode.trim().length > 0 ? { studentCode: studentCode.trim() } : {}),
      },
      {
        // Backend register KHÔNG trả token -> điều hướng về Login để người dùng đăng nhập.
        onSuccess: () => navigation.navigate('Login'),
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
            Tạo tài khoản
          </AppText>
          <AppText variant="caption" color="textSecondary">
            Đăng ký để bắt đầu mượn sách tại thư viện.
          </AppText>
        </View>

        <View style={styles.form}>
          <AppInput label="Họ và tên" placeholder="Nguyễn Văn A" value={fullName} onChangeText={setFullName} />
          <AppInput
            label="Email"
            placeholder="email@iuh.edu.vn"
            autoCapitalize="none"
            keyboardType="email-address"
            value={email}
            onChangeText={setEmail}
          />
          <AppInput
            label="Tên đăng nhập"
            placeholder="Tối thiểu 4 ký tự"
            autoCapitalize="none"
            value={username}
            onChangeText={setUsername}
          />
          <AppInput
            label="Mã sinh viên (không bắt buộc)"
            placeholder="VD: 21000001"
            autoCapitalize="none"
            value={studentCode}
            onChangeText={setStudentCode}
          />
          <AppInput
            label="Mật khẩu"
            placeholder="Tối thiểu 6 ký tự"
            secureTextEntry
            value={password}
            onChangeText={setPassword}
          />
          <AppInput
            label="Xác nhận mật khẩu"
            placeholder="Nhập lại mật khẩu"
            secureTextEntry
            value={confirmPassword}
            onChangeText={setConfirmPassword}
          />

          {formError ? (
            <AppText variant="caption" color="danger">
              {formError}
            </AppText>
          ) : null}

          <AppButton
            title="Đăng ký"
            onPress={handleSubmit}
            loading={registerMutation.isPending}
          />
        </View>

        <AppButton
          title="Đã có tài khoản? Đăng nhập"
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
});
