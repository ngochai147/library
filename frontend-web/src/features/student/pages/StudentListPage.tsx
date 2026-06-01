import { useState } from 'react';
import type { CSSProperties } from 'react';
import { useNavigate } from 'react-router-dom';
import { Button } from '@/components/Button';
import { Card } from '@/components/Card';
import { Spinner } from '@/components/Spinner';
import { Table } from '@/components/Table';
import type { TableColumn } from '@/components/Table';
import { colors } from '@/theme/colors';
import { StudentSearchBar } from '../components/StudentSearchBar';
import { StudentStatusBadge } from '../components/StudentStatusBadge';
import { useStudents } from '../hooks/useStudents';
import { useStudentsRealtime } from '../hooks/useStudentsRealtime';
import type { StudentSearchParams, StudentSummary } from '../types/student.types';

const DEFAULT_PAGE_SIZE = 10;

const INITIAL_PARAMS: StudentSearchParams = {
  keyword: '',
  page: 0,
  size: DEFAULT_PAGE_SIZE,
};

// Trang danh sách sinh viên: tìm kiếm + lọc + bảng + phân trang.
export function StudentListPage() {
  const navigate = useNavigate();
  // draftParams: giá trị đang nhập trên thanh tìm kiếm.
  const [draftParams, setDraftParams] = useState<StudentSearchParams>(INITIAL_PARAMS);
  // appliedParams: giá trị đã bấm "Tìm kiếm", dùng để gọi API.
  const [appliedParams, setAppliedParams] = useState<StudentSearchParams>(INITIAL_PARAMS);

  // Lắng nghe realtime: tự refetch danh sách khi sinh viên thay đổi ở backend.
  useStudentsRealtime();

  const { data, isLoading, isError } = useStudents(appliedParams);
  const students = data?.content ?? [];
  const currentPage = data?.page ?? appliedParams.page ?? 0;
  const totalPages = data?.totalPages ?? 0;

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const headerStyle: CSSProperties = {
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'space-between',
    gap: 12,
    flexWrap: 'wrap',
  };
  const titleStyle: CSSProperties = { margin: 0, fontSize: 22, color: colors.textPrimary };
  const paginationStyle: CSSProperties = {
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'flex-end',
    gap: 12,
    marginTop: 12,
  };

  function handleSubmitSearch() {
    setAppliedParams({ ...draftParams, page: 0 });
  }

  function handleResetSearch() {
    setDraftParams(INITIAL_PARAMS);
    setAppliedParams(INITIAL_PARAMS);
  }

  function handleChangePage(nextPage: number) {
    setAppliedParams((prev) => ({ ...prev, page: nextPage }));
  }

  const columns: TableColumn<StudentSummary>[] = [
    { key: 'studentCode', header: 'Mã sinh viên', render: (row) => row.studentCode },
    { key: 'fullName', header: 'Họ tên', render: (row) => row.fullName },
    { key: 'username', header: 'Tên đăng nhập', render: (row) => row.username },
    { key: 'email', header: 'Email', render: (row) => row.email },
    {
      key: 'status',
      header: 'Trạng thái',
      render: (row) => <StudentStatusBadge status={row.status} />,
    },
    {
      key: 'actions',
      header: 'Thao tác',
      render: (row) => (
        <div style={{ display: 'flex', gap: 8 }}>
          <Button variant="secondary" onClick={() => navigate(`/students/${row.id}`)}>
            Chi tiết
          </Button>
          <Button variant="secondary" onClick={() => navigate(`/students/${row.id}/edit`)}>
            Sửa
          </Button>
        </div>
      ),
    },
  ];

  return (
    <div style={pageStyle}>
      <div style={headerStyle}>
        <h2 style={titleStyle}>Quản lý sinh viên</h2>
        <Button onClick={() => navigate('/students/new')}>Thêm sinh viên</Button>
      </div>

      <Card>
        <StudentSearchBar
          value={draftParams}
          onChange={setDraftParams}
          onSubmit={handleSubmitSearch}
          onReset={handleResetSearch}
        />
      </Card>

      <Card>
        {isError ? (
          <p style={{ color: colors.danger, margin: 0 }}>
            Không tải được danh sách sinh viên. Vui lòng thử lại.
          </p>
        ) : isLoading ? (
          <Spinner />
        ) : (
          <>
            <Table
              columns={columns}
              data={students}
              rowKey={(row) => row.id}
              emptyText="Chưa có sinh viên nào"
            />
            {totalPages > 1 && (
              <div style={paginationStyle}>
                <Button
                  variant="secondary"
                  disabled={currentPage <= 0}
                  onClick={() => handleChangePage(currentPage - 1)}
                >
                  Trang trước
                </Button>
                <span style={{ fontSize: 14, color: colors.textSecondary }}>
                  Trang {currentPage + 1}/{totalPages}
                </span>
                <Button
                  variant="secondary"
                  disabled={currentPage >= totalPages - 1}
                  onClick={() => handleChangePage(currentPage + 1)}
                >
                  Trang sau
                </Button>
              </div>
            )}
          </>
        )}
      </Card>
    </div>
  );
}

export default StudentListPage;
