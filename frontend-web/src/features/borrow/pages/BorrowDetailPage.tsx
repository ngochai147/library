import type { CSSProperties, ReactNode } from 'react';
import { useParams } from 'react-router-dom';
import { Button } from '@/components/Button';
import { Card } from '@/components/Card';
import { Spinner } from '@/components/Spinner';
import { useAuth } from '@/hooks/useAuth';
import { colors } from '@/theme/colors';
import { formatDate, formatDateTime } from '@/utils/format.utils';
import { useBorrowDetail } from '../hooks/useBorrowDetail';
import { useBorrowRealtime } from '../hooks/useBorrowRealtime';
import { useReturnBook } from '../hooks/useReturnBook';
import { BorrowStatusBadge } from '../components/BorrowStatusBadge';
import { RenewBorrowButton } from '../components/RenewBorrowButton';

interface DetailRowProps {
  label: string;
  children: ReactNode;
}

function DetailRow({ label, children }: DetailRowProps) {
  const rowStyle: CSSProperties = {
    display: 'flex',
    justifyContent: 'space-between',
    padding: '10px 0',
    borderBottom: `1px solid ${colors.border}`,
    fontSize: 14,
  };
  const labelStyle: CSSProperties = { color: colors.textSecondary };
  const valueStyle: CSSProperties = { color: colors.textPrimary, fontWeight: 600 };

  return (
    <div style={rowStyle}>
      <span style={labelStyle}>{label}</span>
      <span style={valueStyle}>{children}</span>
    </div>
  );
}

// Trang chi tiết một phiếu mượn, có nút gia hạn (sinh viên) và xác nhận trả (thủ thư).
export function BorrowDetailPage() {
  const { borrowId } = useParams<{ borrowId: string }>();
  const numericBorrowId = borrowId ? Number(borrowId) : undefined;
  // Lắng nghe realtime: tự refetch chi tiết khi phiếu mượn/yêu cầu thay đổi ở backend.
  useBorrowRealtime();
  const { data, isLoading, isError } = useBorrowDetail(numericBorrowId);
  const returnBook = useReturnBook();
  const { user } = useAuth();

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const titleStyle: CSSProperties = { color: colors.textPrimary, margin: 0 };
  const errorStyle: CSSProperties = { color: colors.danger, fontSize: 14 };
  const actionsStyle: CSSProperties = { display: 'flex', gap: 8, marginTop: 16 };

  const isLibrarian = user?.role === 'LIBRARIAN' || user?.role === 'ADMIN';
  const canReturn =
    isLibrarian && (data?.status === 'BORROWED' || data?.status === 'OVERDUE');

  const handleReturn = () => {
    if (numericBorrowId) {
      returnBook.mutate({ borrowId: numericBorrowId });
    }
  };

  return (
    <div style={pageStyle}>
      <h2 style={titleStyle}>Chi tiết phiếu mượn</h2>

      <Card>
        {isLoading && <Spinner />}
        {isError && <p style={errorStyle}>Không tải được chi tiết phiếu mượn.</p>}
        {!isLoading && !isError && data && (
          <>
            <DetailRow label="Mã sách">#{data.bookId}</DetailRow>
            <DetailRow label="Mã sinh viên">#{data.studentId}</DetailRow>
            <DetailRow label="Trạng thái">
              <BorrowStatusBadge status={data.status} />
            </DetailRow>
            <DetailRow label="Ngày mượn">
              {data.borrowedAt ? formatDate(data.borrowedAt) : '—'}
            </DetailRow>
            <DetailRow label="Hạn trả">{data.dueAt ? formatDate(data.dueAt) : '—'}</DetailRow>
            <DetailRow label="Ngày trả">
              {data.returnedAt ? formatDateTime(data.returnedAt) : '—'}
            </DetailRow>
            <DetailRow label="Số lần gia hạn">{data.renewCount}</DetailRow>

            <div style={actionsStyle}>
              <RenewBorrowButton borrowId={data.id} status={data.status} />
              {canReturn && (
                <Button onClick={handleReturn} disabled={returnBook.isPending}>
                  {returnBook.isPending ? 'Đang xử lý...' : 'Xác nhận trả sách'}
                </Button>
              )}
            </div>
          </>
        )}
      </Card>
    </div>
  );
}

export default BorrowDetailPage;
