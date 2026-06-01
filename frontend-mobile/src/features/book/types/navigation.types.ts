// Param list cho stack điều hướng nội bộ của feature book (List -> Detail).
// Stack này được lồng vào tab "Search" của AppNavigator (xem navigation/types.ts).
import type { NativeStackScreenProps } from '@react-navigation/native-stack';

export type BookStackParamList = {
  BookList: undefined;
  BookDetail: { bookId: number };
};

export type BookListScreenProps = NativeStackScreenProps<BookStackParamList, 'BookList'>;
export type BookDetailScreenProps = NativeStackScreenProps<BookStackParamList, 'BookDetail'>;
