import { Table } from '@/components/Table';
import type { TableColumn } from '@/components/Table';
import { BorrowStatusBadge } from '@/features/borrow/components/BorrowStatusBadge';
import { formatDate } from '@/utils/format.utils';
import type { StudentBorrowHistory } from '../types/student.types';

interface StudentBorrowHistoryTableProps {
  history: StudentBorrowHistory[];
}

// Hiển thị một mốc thời gian, để trống nếu chưa có.
function renderDate(value: string | null) {
  return value ? formatDate(value) : '—';
}

// Bảng lịch sử mượn trả của một sinh viên (hiển thị trên trang chi tiết).
export function StudentBorrowHistoryTable({ history }: StudentBorrowHistoryTableProps) {
  const columns: TableColumn<StudentBorrowHistory>[] = [
    { key: 'bookTitle', header: 'Tên sách', render: (row) => row.bookTitle },
    {
      key: 'status',
      header: 'Trạng thái',
      render: (row) => <BorrowStatusBadge status={row.status} />,
    },
    { key: 'borrowedAt', header: 'Ngày mượn', render: (row) => renderDate(row.borrowedAt) },
    { key: 'dueAt', header: 'Hạn trả', render: (row) => renderDate(row.dueAt) },
    { key: 'returnedAt', header: 'Ngày trả', render: (row) => renderDate(row.returnedAt) },
  ];

  return (
    <Table
      columns={columns}
      data={history}
      rowKey={(row) => row.recordId}
      emptyText="Sinh viên chưa có lịch sử mượn trả"
    />
  );
}

export default StudentBorrowHistoryTable;
