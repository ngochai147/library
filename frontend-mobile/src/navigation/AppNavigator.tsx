import { createBottomTabNavigator } from '@react-navigation/bottom-tabs';

import { colors } from '@/theme';

import { BookNavigator } from '@/features/book';
import { BorrowNavigator } from '@/features/borrow';
import { ProfileNavigator } from '@/features/profile/navigation/ProfileNavigator';

import type { AppTabParamList } from './types';

const Tab = createBottomTabNavigator<AppTabParamList>();

/**
 * Tab điều hướng chính cho luồng đã đăng nhập (app sinh viên).
 *
 * Mỗi tab mount một native-stack riêng của feature (đã có header riêng) nên
 * đặt headerShown: false ở cấp tab để tránh double header.
 *
 * Cách feature đăng ký screen:
 *   1. Tạo src/features/<feature>/screens/<Name>Screen.tsx + navigation/<Feature>Navigator.tsx.
 *   2. Thêm key route vào AppTabParamList (navigation/types.ts).
 *   3. Import Navigator của feature và mount vào <Tab.Screen /> tương ứng bên dưới.
 */
export function AppNavigator() {
  return (
    <Tab.Navigator
      sceneContainerStyle={{ backgroundColor: colors.background }}
      screenOptions={{
        headerShown: false,
        headerStyle: { backgroundColor: colors.primary },
        headerTintColor: colors.white,
        tabBarActiveTintColor: colors.primary,
        tabBarInactiveTintColor: colors.textSecondary,
        tabBarStyle: { backgroundColor: colors.surface, borderTopColor: colors.border },
      }}
    >
      <Tab.Screen
        name="Search"
        component={BookNavigator}
        options={{ title: 'Tim sach' }}
      />
      <Tab.Screen
        name="Borrowing"
        component={BorrowNavigator}
        options={{ title: 'Dang muon' }}
      />
      <Tab.Screen
        name="Profile"
        component={ProfileNavigator}
        options={{ title: 'Ca nhan' }}
      />
    </Tab.Navigator>
  );
}
