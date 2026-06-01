import { NavigationContainer } from '@react-navigation/native';
import { QueryClientProvider } from '@tanstack/react-query';
import { StatusBar } from 'expo-status-bar';
import { SafeAreaProvider } from 'react-native-safe-area-context';

import { queryClient } from '@/lib/queryClient';
import { RootNavigator } from '@/navigation/RootNavigator';
import { RealtimeProvider } from '@/providers/RealtimeProvider';
import { colors } from '@/theme';

const navigationTheme = {
  dark: false,
  colors: {
    primary: colors.primary,
    background: colors.background,
    card: colors.surface,
    text: colors.textPrimary,
    border: colors.border,
    notification: colors.primary,
  },
};

export default function App() {
  return (
    <SafeAreaProvider>
      <QueryClientProvider client={queryClient}>
        <RealtimeProvider>
          <NavigationContainer theme={navigationTheme}>
            <StatusBar style="light" backgroundColor={colors.primary} />
            <RootNavigator />
          </NavigationContainer>
        </RealtimeProvider>
      </QueryClientProvider>
    </SafeAreaProvider>
  );
}
