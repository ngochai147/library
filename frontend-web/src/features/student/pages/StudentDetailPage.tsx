import type { CSSProperties } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { Button } from '@/components/Button';
import { Card } from '@/components/Card';
import { Spinner } from '@/components/Spinner';
import { colors } from '@/theme/colors';
import { formatDateTime } from '@/utils/format.utils';
import { StudentBorrowHistoryTable } from '../components/StudentBorrowHistoryTable';
import { StudentStatusBadge } from '../components/StudentStatusBadge';
import { useStudentBorrowHistory, useStudentDetail } from '../hooks/useStudents';
import { useStudentsRealtime } from '../hooks/useStudentsRealtime';
import { useStudentBorrowRealtime } from '../hooks/useStudentBorrowRealtime';
import { useLockStudent, useUnlockStudent } from '../hooks/useStudentMutations';

// Trang chi tiết sinh viên: thông tin, lịch sử mượn, khóa/mở khóa tài khoản.
export function StudentDetailPage() {
  const navigate = useNavigate();
  const params = useParams<{ studentId: string }>();
  const studentId = params.studentId ? Number(params.studentId) : undefined;

  // Lắng nghe realtime: tự refetch chi tiết khi sinh viên thay đổi ở backend.
  useStudentsRealtime();
  // Bảng lịch sử mượn tự refresh khi phiếu mượn / yêu cầu mượn đổi.
  useStudentBorrowRealtime();

  const { data: student, isLoading, isError } = useStudentDetail(studentId);
  const historyQuery = useStudentBorrowHistory(studentId);
  const lockStudent = useLockStudent();
  const unlockStudent = useUnlockStudent();

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 20 };
  const metaRowStyle: CSSProperties = {
    fontSize: 14,
    color: colors.textSecondary,
    marginBottom: 6,
  };
  const labelStyle: CSSProperties = { fontWeight: 600, color: colors.textPrimary };
  const titleStyle: CSSProperties = { margin: '0 0 4px', fontSize: 24, color: colors.textPrimary };

  if (isLoading) {
    return (
      <div style={{ display: 'flex', justifyContent: 'center', padding: 48 }}>
        <Spinner size={32} />
      </div>
    );
  }

  if (isError || !student) {
    return (
      <div style={pageStyle}>
        <p style={{ color: colors.danger }}>Không tìm thấy thông tin sinh viên.</p>
        <div>
          <Button variant="secondary" onClick={() => navigate('/students')}>
            Quay lại danh sách
          </Button>
        </div>
      </div>
    );
  }

  const isLocked = student.status === 'LOCKED';
  const isToggling = lockStudent.isPending || unlockStudent.isPending;
  const studentName = student.fullName;

  function handleToggleLock() {
    if (!studentId) return;
    if (isLocked) {
      if (window.confirm(`Mở khóa tài khoản của ${studentName}?`)) {
        unlockStudent.mutate(studentId);
      }
      return;
    }
    if (window.confirm(`Khóa tài khoản của ${studentName}?`)) {
      lockStudent.mutate(studentId);
    }
  }

  return (
    <div style={pageStyle}>
      <div style={{ display: 'flex', gap: 8, flexWrap: 'wrap' }}>
        <Button variant="secondary" onClick={() => navigate('/students')}>
          Quay lại
        </Button>
        <Button onClick={() => navigate(`/students/${student.id}/edit`)}>Chỉnh sửa</Button>
        <Button
          variant={isLocked ? 'primary' : 'danger'}
          disabled={isToggling}
          onClick={handleToggleLock}
        >
          {isToggling
            ? 'Đang xử lý...'
            : isLocked
              ? 'Mở khóa tài khoản'
              : 'Khóa tài khoản'}
        </Button>
      </div>

      <Card>
        <h2 style={titleStyle}>{student.fullName}</h2>
        <div style={{ marginBottom: 12 }}>
          <StudentStatusBadge status={student.status} />
        </div>
        <p style={metaRowStyle}>
          <span style={labelStyle}>Mã sinh viên:</span> {student.studentCode}
        </p>
        <p style={metaRowStyle}>
          <span style={labelStyle}>Tên đăng nhập:</span> {student.username}
        </p>
        <p style={metaRowStyle}>
          <span style={labelStyle}>Email:</span> {student.email}
        </p>
        <p style={metaRowStyle}>
          <span style={labelStyle}>Tạo lúc:</span> {formatDateTime(student.createdAt)}
        </p>
      </Card>

      <Card title="Lịch sử mượn trả">
        {historyQuery.isLoading ? (
          <Spinner />
        ) : historyQuery.isError ? (
          <p style={{ color: colors.danger, margin: 0 }}>Không tải được lịch sử mượn trả.</p>
        ) : (
          <StudentBorrowHistoryTable history={historyQuery.data?.content ?? []} />
        )}
      </Card>
    </div>
  );
}

export default StudentDetailPage;
