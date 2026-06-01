import type { CSSProperties } from 'react';
import { Button } from '@/components/Button';
import { Card } from '@/components/Card';
import { Spinner } from '@/components/Spinner';
import { Table } from '@/components/Table';
import type { TableColumn } from '@/components/Table';
import { colors } from '@/theme/colors';
import { formatDateTime } from '@/utils/format.utils';
import { useAuth } from '@/hooks/useAuth';
import { useBorrowRequests } from '../hooks/useBorrowRequests';
import { useBorrowRealtime } from '../hooks/useBorrowRealtime';
import { useApproveRequest } from '../hooks/useApproveRequest';
import { BorrowStatusBadge } from '../components/BorrowStatusBadge';
import type { BorrowRequest } from '../types/borrow.types';

// Trang thủ thư duyệt các yêu cầu mượn đang chờ.
export function BorrowRequestsPage() {
  const { data, isLoading, isError } = useBorrowRequests();
  const approveRequest = useApproveRequest();
  const { user } = useAuth();
  useBorrowRealtime();

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const titleStyle: CSSProperties = { color: colors.textPrimary, margin: 0 };
  const errorStyle: CSSProperties = { color: colors.danger, fontSize: 14 };
  const actionsStyle: CSSProperties = { display: 'flex', gap: 8 };

  const handleApprove = (requestId: number) => {
    if (!user) {
      return;
    }
    approveRequest.mutate({ requestId, librarianId: user.id });
  };

  const columns: TableColumn<BorrowRequest>[] = [
    {
      key: 'bookId',
      header: 'Mã sách',
      render: (row) => `#${row.bookId}`,
    },
    {
      key: 'studentId',
      header: 'Mã sinh viên',
      render: (row) => `#${row.studentId}`,
    },
    {
      key: 'requestedAt',
      header: 'Thời gian yêu cầu',
      render: (row) => formatDateTime(row.requestedAt),
    },
    {
      key: 'status',
      header: 'Trạng thái',
      render: (row) => <BorrowStatusBadge status={row.status} />,
    },
    {
      key: 'actions',
      header: 'Thao tác',
      render: (row) => (
        <div style={actionsStyle}>
          <Button
            onClick={() => handleApprove(row.id)}
            disabled={approveRequest.isPending || !user}
          >
            Duyệt
          </Button>
        </div>
      ),
    },
  ];

  return (
    <div style={pageStyle}>
      <h2 style={titleStyle}>Yêu cầu mượn chờ duyệt</h2>

      <Card>
        {isLoading && <Spinner />}
        {isError && <p style={errorStyle}>Không tải được danh sách yêu cầu mượn.</p>}
        {!isLoading && !isError && (
          <Table<BorrowRequest>
            columns={columns}
            data={data?.content ?? []}
            rowKey={(row) => row.id}
            emptyText="Không có yêu cầu mượn nào đang chờ."
          />
        )}
      </Card>
    </div>
  );
}

export default BorrowRequestsPage;
