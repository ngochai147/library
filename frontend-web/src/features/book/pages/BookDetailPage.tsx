import type { CSSProperties } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { colors } from '@/theme/colors';
import { Button } from '@/components/Button';
import { Card } from '@/components/Card';
import { Spinner } from '@/components/Spinner';
import { formatDateTime } from '@/utils/format.utils';
import { BookStatusBadge } from '../components/BookStatusBadge';
import { useBookDetail } from '../hooks/useBookDetail';
import { useBooksRealtime } from '../hooks/useBooksRealtime';

// Trang chi tiết một cuốn sách.
export function BookDetailPage() {
  const navigate = useNavigate();
  const params = useParams<{ bookId: string }>();
  const bookId = params.bookId ? Number(params.bookId) : undefined;

  // Lắng nghe realtime: tự làm mới chi tiết khi cuốn sách này được cập nhật/xóa.
  useBooksRealtime();

  const { data: book, isLoading, isError } = useBookDetail(bookId);

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 20 };
  const layoutStyle: CSSProperties = {
    display: 'grid',
    gridTemplateColumns: 'minmax(200px, 280px) 1fr',
    gap: 24,
    alignItems: 'start',
  };
  const coverWrapperStyle: CSSProperties = {
    width: '100%',
    aspectRatio: '3 / 4',
    backgroundColor: colors.primarySurface,
    borderRadius: 12,
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
    overflow: 'hidden',
  };
  const titleStyle: CSSProperties = { margin: '0 0 4px', fontSize: 24, color: colors.textPrimary };
  const metaRowStyle: CSSProperties = { fontSize: 14, color: colors.textSecondary, marginBottom: 6 };
  const labelStyle: CSSProperties = { fontWeight: 600, color: colors.textPrimary };

  if (isLoading) {
    return (
      <div style={{ display: 'flex', justifyContent: 'center', padding: 48 }}>
        <Spinner size={32} />
      </div>
    );
  }

  if (isError || !book) {
    return (
      <div style={pageStyle}>
        <p style={{ color: colors.danger }}>Không tìm thấy thông tin sách.</p>
        <div>
          <Button variant="secondary" onClick={() => navigate('/books')}>
            Quay lại danh sách
          </Button>
        </div>
      </div>
    );
  }

  return (
    <div style={pageStyle}>
      <div style={{ display: 'flex', gap: 8 }}>
        <Button variant="secondary" onClick={() => navigate('/books')}>
          Quay lại
        </Button>
        <Button onClick={() => navigate(`/books/${book.id}/edit`)}>Chỉnh sửa</Button>
      </div>

      <Card>
        <div style={layoutStyle}>
          <div style={coverWrapperStyle}>
            {book.coverImageUrl ? (
              <img
                src={book.coverImageUrl}
                alt={book.title}
                style={{ width: '100%', height: '100%', objectFit: 'cover' }}
              />
            ) : (
              <span style={{ color: colors.primary, fontWeight: 600 }}>Không có ảnh bìa</span>
            )}
          </div>

          <div>
            <h2 style={titleStyle}>{book.title}</h2>
            <div style={{ marginBottom: 12 }}>
              <BookStatusBadge status={book.status} />
            </div>
            <p style={metaRowStyle}>
              <span style={labelStyle}>Tác giả:</span> {book.author?.name ?? 'Không rõ'}
            </p>
            <p style={metaRowStyle}>
              <span style={labelStyle}>Nhà xuất bản:</span> {book.publisher?.name ?? 'Không rõ'}
            </p>
            <p style={metaRowStyle}>
              <span style={labelStyle}>Thể loại:</span> {book.category?.name ?? 'Không rõ'}
            </p>
            <p style={metaRowStyle}>
              <span style={labelStyle}>Vị trí lưu trữ:</span>{' '}
              {book.locationId != null ? `#${book.locationId}` : 'Chưa gán vị trí'}
            </p>
            <p style={metaRowStyle}>
              <span style={labelStyle}>Số lượng còn lại:</span> {book.availableQuantity}/
              {book.totalQuantity}
            </p>
            <p style={metaRowStyle}>
              <span style={labelStyle}>Ngày tạo:</span> {formatDateTime(book.createdAt)}
            </p>
            <div style={{ marginTop: 16 }}>
              <p style={{ ...labelStyle, marginBottom: 4 }}>Mô tả</p>
              <p style={{ fontSize: 14, color: colors.textSecondary, lineHeight: 1.6 }}>
                {book.description || 'Chưa có mô tả.'}
              </p>
            </div>
          </div>
        </div>
      </Card>
    </div>
  );
}

export default BookDetailPage;
