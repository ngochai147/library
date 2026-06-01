import type { NavigatorScreenParams } from '@react-navigation/native';

// Param list cho stack đăng nhập (chưa xác thực).
// Feature auth đăng ký các screen của mình vào đây (vd Login, Register, ForgotPassword).
export type AuthStackParamList = {
  Login: undefined;
  Register: undefined;
  ForgotPassword: undefined;
};

// Param list cho tab chính (đã xác thực).
// Mỗi feature thêm tab/route tương ứng. Mỗi tab mount một native-stack của feature.
export type AppTabParamList = {
  Search: undefined;
  Borrowing: undefined;
  Profile: undefined;
};

// Param list gốc lồng hai nhánh trên.
export type RootStackParamList = {
  Auth: NavigatorScreenParams<AuthStackParamList>;
  App: NavigatorScreenParams<AppTabParamList>;
};

declare global {
  // eslint-disable-next-line @typescript-eslint/no-namespace
  namespace ReactNavigation {
    // eslint-disable-next-line @typescript-eslint/no-empty-interface
    interface RootParamList extends RootStackParamList {}
  }
}
