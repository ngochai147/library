import { createNativeStackNavigator } from '@react-navigation/native-stack';

import { colors } from '@/theme';
import { LoginScreen, RegisterScreen, ForgotPasswordScreen } from '@/features/auth';

import type { AuthStackParamList } from './types';

const Stack = createNativeStackNavigator<AuthStackParamList>();

/**
 * Stack điều hướng cho luồng chưa đăng nhập.
 * Các screen thật do feature auth cung cấp (barrel @/features/auth).
 */
export function AuthNavigator() {
  return (
    <Stack.Navigator
      screenOptions={{
        headerStyle: { backgroundColor: colors.primary },
        headerTintColor: colors.white,
        contentStyle: { backgroundColor: colors.background },
      }}
    >
      <Stack.Screen
        name="Login"
        component={LoginScreen}
        options={{ title: 'Dang nhap' }}
      />
      <Stack.Screen
        name="Register"
        component={RegisterScreen}
        options={{ title: 'Dang ky' }}
      />
      <Stack.Screen
        name="ForgotPassword"
        component={ForgotPasswordScreen}
        options={{ title: 'Quen mat khau' }}
      />
    </Stack.Navigator>
  );
}
