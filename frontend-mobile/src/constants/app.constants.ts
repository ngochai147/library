// Hằng số cấp ứng dụng.
export const APP_NAME = process.env.EXPO_PUBLIC_APP_NAME ?? 'Smart Library Navigator';

export const USER_ROLES = {
  STUDENT: 'STUDENT',
  LIBRARIAN: 'LIBRARIAN',
  ADMIN: 'ADMIN',
} as const;

export type UserRole = (typeof USER_ROLES)[keyof typeof USER_ROLES];
