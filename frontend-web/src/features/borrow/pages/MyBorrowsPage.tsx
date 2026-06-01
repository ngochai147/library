import { useState } from 'react';
import type { CSSProperties } from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '@/hooks/useAuth';
import { Card } from '@/components/Card';
import { Spinner } from '@/components/Spinner';
import { Table } from '@/components/Table';
import type { TableColumn } from '@/components/Table';
import { colors } from '@/theme/colors';
import { formatDate } from '@/utils/format.utils';
import { useBorrows } from '../hooks/useBorrows';
import { useBorrowRealtime } from '../hooks/useBorrowRealtime';
import { BorrowFilterTabs } from '../components/BorrowFilterTabs';
import { BorrowStatusBadge } from '../components/BorrowStatusBadge';
import { RenewBorrowButton } from '../components/RenewBorrowButton';
import type { BorrowRecord, MyBorrowsFilter } from '../types/borrow.types';

// Trang sinh viên theo dõi phiếu mượn của mình: đang mượn / đã trả / quá hạn.
export function MyBorrowsPage() {
  const [filter, setFilter] = useState<MyBorrowsFilter>('BORROWING');
  const { user } = useAuth();
  const { data, isLoading, isError } = useBorrows({ filter, studentId: user?.id });
  useBorrowRealtime();

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const titleStyle: CSSProperties = { color: colors.textPrimary, margin: 0 };
  const messageStyle: CSSProperties = { color: colors.textSecondary, fontSize: 14 };
  const errorStyle: CSSProperties = { color: colors.danger, fontSize: 14 };

  const columns: TableColumn<BorrowRecord>[] = [
    {
      key: 'bookId',
      header: 'Mã sách',
      render: (row) => (
        <Link to={`/borrows/${row.id}`} style={{ color: colors.primary, fontWeight: 600 }}>
          #{row.bookId}
        </Link>
      ),
    },
    {
      key: 'borrowedAt',
      header: 'Ngày mượn',
      render: (row) => (row.borrowedAt ? formatDate(row.borrowedAt) : '—'),
    },
    {
      key: 'dueAt',
      header: 'Hạn trả',
      render: (row) => (row.dueAt ? formatDate(row.dueAt) : '—'),
    },
    {
      key: 'status',
      header: 'Trạng thái',
      render: (row) => <BorrowStatusBadge status={row.status} />,
    },
    {
      key: 'actions',
      header: 'Thao tác',
      render: (row) => <RenewBorrowButton borrowId={row.id} status={row.status} />,
    },
  ];

  return (
    <div style={pageStyle}>
      <h2 style={titleStyle}>Sách của tôi</h2>
      <BorrowFilterTabs value={filter} onChange={setFilter} />

      <Card>
        {isLoading && <Spinner />}
        {isError && <p style={errorStyle}>Không tải được danh sách phiếu mượn.</p>}
        {!isLoading && !isError && (
          <Table<BorrowRecord>
            columns={columns}
            data={data?.content ?? []}
            rowKey={(row) => row.id}
            emptyText="Chưa có phiếu mượn nào."
          />
        )}
        {!isLoading && !isError && (data?.content.length ?? 0) > 0 && (
          <p style={messageStyle}>Tổng cộng {data?.totalElements} phiếu.</p>
        )}
      </Card>
    </div>
  );
}

export default MyBorrowsPage;
