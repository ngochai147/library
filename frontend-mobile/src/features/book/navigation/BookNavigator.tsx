// Stack điều hướng của feature book (BookList -> BookDetail).
// AppNavigator lồng stack này vào tab "Search".
import { createNativeStackNavigator } from '@react-navigation/native-stack';

import { colors } from '@/theme';

import { BookDetailScreen } from '../screens/BookDetailScreen';
import { BookListScreen } from '../screens/BookListScreen';
import type { BookStackParamList } from '../types/navigation.types';

const Stack = createNativeStackNavigator<BookStackParamList>();

export function BookNavigator() {
  return (
    <Stack.Navigator
      screenOptions={{
        headerStyle: { backgroundColor: colors.primary },
        headerTintColor: colors.white,
        contentStyle: { backgroundColor: colors.background },
      }}
    >
      <Stack.Screen name="BookList" component={BookListScreen} options={{ title: 'Tìm sách' }} />
      <Stack.Screen
        name="BookDetail"
        component={BookDetailScreen}
        options={{ title: 'Chi tiết sách' }}
      />
    </Stack.Navigator>
  );
}
