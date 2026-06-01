import { createNativeStackNavigator } from '@react-navigation/native-stack';

import { colors } from '@/theme';

import { BorrowDetailScreen } from '../screens/BorrowDetailScreen';
import { CreateBorrowRequestScreen } from '../screens/CreateBorrowRequestScreen';
import { MyBorrowsScreen } from '../screens/MyBorrowsScreen';
import type { BorrowStackParamList } from './borrowNavigation.types';

const Stack = createNativeStackNavigator<BorrowStackParamList>();

/**
 * Stack nội bộ của feature borrow (MyBorrows -> BorrowDetail / CreateBorrowRequest).
 *
 * Đăng ký vào tab chính: trong navigation/AppNavigator.tsx thay component của
 * <Tab.Screen name="Borrowing" /> bằng BorrowNavigator này.
 */
export function BorrowNavigator() {
  return (
    <Stack.Navigator
      screenOptions={{
        headerStyle: { backgroundColor: colors.primary },
        headerTintColor: colors.white,
        contentStyle: { backgroundColor: colors.background },
      }}
    >
      <Stack.Screen
        name="MyBorrows"
        component={MyBorrowsScreen}
        options={{ title: 'Sach cua toi' }}
      />
      <Stack.Screen
        name="BorrowDetail"
        component={BorrowDetailScreen}
        options={{ title: 'Chi tiet phieu muon' }}
      />
      <Stack.Screen
        name="CreateBorrowRequest"
        component={CreateBorrowRequestScreen}
        options={{ title: 'Yeu cau muon' }}
      />
    </Stack.Navigator>
  );
}
