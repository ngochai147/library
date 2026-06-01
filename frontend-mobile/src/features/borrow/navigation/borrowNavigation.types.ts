// Param list cho native-stack nội bộ của feature borrow.
// Stack này được đăng ký vào tab "Borrowing" trong navigation/AppNavigator.tsx.
export type BorrowStackParamList = {
  MyBorrows: undefined;
  BorrowDetail: { borrowId: number };
  CreateBorrowRequest: { bookId: number; bookTitle?: string };
};
