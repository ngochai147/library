// Stack điều hướng nội bộ của feature profile (gồm ProfileScreen, EditProfileScreen,
// BorrowHistoryScreen). Được mount vào tab "Profile" của AppNavigator.
import { createNativeStackNavigator } from '@react-navigation/native-stack';

import { colors } from '@/theme';

import { BorrowHistoryScreen } from '../screens/BorrowHistoryScreen';
import { EditProfileScreen } from '../screens/EditProfileScreen';
import { ProfileScreen } from '../screens/ProfileScreen';

// Param list cho stack của feature profile.
export type ProfileStackParamList = {
  ProfileHome: undefined;
  EditProfile: undefined;
  BorrowHistory: undefined;
};

const Stack = createNativeStackNavigator<ProfileStackParamList>();

export function ProfileNavigator() {
  return (
    <Stack.Navigator
      screenOptions={{
        headerStyle: { backgroundColor: colors.primary },
        headerTintColor: colors.white,
        contentStyle: { backgroundColor: colors.background },
      }}
    >
      <Stack.Screen
        name="ProfileHome"
        component={ProfileScreen}
        options={{ title: 'Cá nhân' }}
      />
      <Stack.Screen
        name="EditProfile"
        component={EditProfileScreen}
        options={{ title: 'Chỉnh sửa thông tin' }}
      />
      <Stack.Screen
        name="BorrowHistory"
        component={BorrowHistoryScreen}
        options={{ title: 'Lịch sử mượn trả' }}
      />
    </Stack.Navigator>
  );
}
