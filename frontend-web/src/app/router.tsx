import { BrowserRouter, Navigate, Route, Routes } from 'react-router-dom';
import { AuthLayout } from '@/layouts/AuthLayout';
import { MainLayout } from '@/layouts/MainLayout';
import { ProtectedRoute } from '@/components/ProtectedRoute';

// Auth feature
import { LoginPage } from '@/features/auth/pages/LoginPage';
import { RegisterPage } from '@/features/auth/pages/RegisterPage';
import { ForgotPasswordPage } from '@/features/auth/pages/ForgotPasswordPage';
// Dashboard feature
import { DashboardPage } from '@/features/dashboard/pages/DashboardPage';
// Book feature
import { BookListPage } from '@/features/book/pages/BookListPage';
import { BookFormPage } from '@/features/book/pages/BookFormPage';
import { BookDetailPage } from '@/features/book/pages/BookDetailPage';
// Borrow feature
import { MyBorrowsPage } from '@/features/borrow/pages/MyBorrowsPage';
import { BorrowRequestsPage } from '@/features/borrow/pages/BorrowRequestsPage';
import { BorrowDetailPage } from '@/features/borrow/pages/BorrowDetailPage';
// Location feature
import { LocationListPage } from '@/features/location/pages/LocationListPage';
import { LocationFormPage } from '@/features/location/pages/LocationFormPage';
// Student feature
import { StudentListPage } from '@/features/student/pages/StudentListPage';
import { StudentFormPage } from '@/features/student/pages/StudentFormPage';
import { StudentDetailPage } from '@/features/student/pages/StudentDetailPage';

/**
 * Khai báo toàn bộ route của ứng dụng.
 *
 * Cách feature đăng ký route mới:
 * - Route công khai (đăng nhập/đăng ký/quên mật khẩu): thêm <Route> con trong nhánh <AuthLayout />.
 * - Route cần đăng nhập: thêm <Route> con trong nhánh <MainLayout /> (đã bọc ProtectedRoute).
 * - Mỗi feature export page của mình từ src/features/<feature>/pages/*Page.tsx rồi import vào đây.
 *
 * Lưu ý thứ tự: đặt route tĩnh ("/new") TRƯỚC route param (":id") để không match nhầm.
 */
export function AppRouter() {
  return (
    <BrowserRouter>
      <Routes>
        {/* Nhóm route xác thực (công khai) */}
        <Route element={<AuthLayout />}>
          <Route path="/login" element={<LoginPage />} />
          <Route path="/register" element={<RegisterPage />} />
          <Route path="/forgot-password" element={<ForgotPasswordPage />} />
        </Route>

        {/* Nhóm route được bảo vệ (yêu cầu đăng nhập) */}
        <Route
          element={
            <ProtectedRoute>
              <MainLayout />
            </ProtectedRoute>
          }
        >
          <Route index element={<Navigate to="/dashboard" replace />} />
          <Route path="/dashboard" element={<DashboardPage />} />

          {/* Sách */}
          <Route path="/books" element={<BookListPage />} />
          <Route path="/books/new" element={<BookFormPage />} />
          <Route path="/books/:bookId" element={<BookDetailPage />} />
          <Route path="/books/:bookId/edit" element={<BookFormPage />} />

          {/* Mượn trả */}
          <Route path="/borrows" element={<MyBorrowsPage />} />
          <Route path="/borrows/:borrowId" element={<BorrowDetailPage />} />
          <Route path="/borrow-requests" element={<BorrowRequestsPage />} />

          {/* Vị trí sách */}
          <Route path="/locations" element={<LocationListPage />} />
          <Route path="/locations/new" element={<LocationFormPage />} />
          <Route path="/locations/:id/edit" element={<LocationFormPage />} />

          {/* Sinh viên */}
          <Route path="/students" element={<StudentListPage />} />
          <Route path="/students/new" element={<StudentFormPage />} />
          <Route path="/students/:studentId" element={<StudentDetailPage />} />
          <Route path="/students/:studentId/edit" element={<StudentFormPage />} />
        </Route>

        {/* Fallback */}
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </BrowserRouter>
  );
}

export default AppRouter;
