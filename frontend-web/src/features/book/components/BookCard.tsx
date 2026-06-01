import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';
import { BookStatusBadge } from './BookStatusBadge';
import type { BookSummary } from '../types/book.types';

interface BookCardProps {
  book: BookSummary;
  onSelect?: (bookId: number) => void;
}

// Thẻ hiển thị một cuốn sách trong grid danh sách/tìm kiếm.
export function BookCard({ book, onSelect }: BookCardProps) {
  const cardStyle: CSSProperties = {
    display: 'flex',
    flexDirection: 'column',
    backgroundColor: colors.surface,
    border: `1px solid ${colors.border}`,
    borderRadius: 12,
    overflow: 'hidden',
    cursor: onSelect ? 'pointer' : 'default',
    boxShadow: '0 1px 2px rgba(15, 23, 42, 0.06)',
    transition: 'box-shadow 0.15s ease',
  };
  const coverWrapperStyle: CSSProperties = {
    width: '100%',
    aspectRatio: '3 / 4',
    backgroundColor: colors.primarySurface,
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'center',
  };
  const coverImageStyle: CSSProperties = {
    width: '100%',
    height: '100%',
    objectFit: 'cover',
  };
  const bodyStyle: CSSProperties = {
    display: 'flex',
    flexDirection: 'column',
    gap: 4,
    padding: 12,
  };
  const titleStyle: CSSProperties = {
    margin: 0,
    fontSize: 15,
    fontWeight: 600,
    color: colors.textPrimary,
    overflow: 'hidden',
    textOverflow: 'ellipsis',
    whiteSpace: 'nowrap',
  };
  const metaStyle: CSSProperties = { fontSize: 13, color: colors.textSecondary };
  const footerStyle: CSSProperties = {
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'space-between',
    marginTop: 6,
  };

  function handleClick() {
    onSelect?.(book.id);
  }

  return (
    <article style={cardStyle} onClick={handleClick}>
      <div style={coverWrapperStyle}>
        {book.coverImageUrl ? (
          <img src={book.coverImageUrl} alt={book.title} style={coverImageStyle} />
        ) : (
          <span style={{ color: colors.primary, fontSize: 13, fontWeight: 600 }}>Không có ảnh bìa</span>
        )}
      </div>
      <div style={bodyStyle}>
        <h3 style={titleStyle} title={book.title}>
          {book.title}
        </h3>
        <span style={metaStyle}>Tác giả: {book.authorName ?? 'Không rõ'}</span>
        <span style={metaStyle}>Thể loại: {book.categoryName ?? 'Không rõ'}</span>
        <div style={footerStyle}>
          <span style={metaStyle}>Còn lại: {book.availableQuantity}</span>
          <BookStatusBadge status={book.status} />
        </div>
      </div>
    </article>
  );
}

export default BookCard;
