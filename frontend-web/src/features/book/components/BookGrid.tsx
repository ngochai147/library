import type { CSSProperties } from 'react';
import { colors } from '@/theme/colors';
import { Spinner } from '@/components/Spinner';
import { BookCard } from './BookCard';
import type { BookSummary } from '../types/book.types';

interface BookGridProps {
  books: BookSummary[];
  isLoading?: boolean;
  emptyText?: string;
  onSelectBook?: (bookId: number) => void;
}

// Lưới hiển thị danh sách BookCard.
export function BookGrid({
  books,
  isLoading = false,
  emptyText = 'Không tìm thấy sách phù hợp',
  onSelectBook,
}: BookGridProps) {
  const gridStyle: CSSProperties = {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fill, minmax(180px, 1fr))',
    gap: 16,
  };
  const centerStyle: CSSProperties = {
    display: 'flex',
    justifyContent: 'center',
    padding: 32,
  };

  if (isLoading) {
    return (
      <div style={centerStyle}>
        <Spinner size={32} />
      </div>
    );
  }

  if (books.length === 0) {
    return <p style={{ color: colors.textSecondary, padding: 16 }}>{emptyText}</p>;
  }

  return (
    <div style={gridStyle}>
      {books.map((book) => (
        <BookCard key={book.id} book={book} onSelect={onSelectBook} />
      ))}
    </div>
  );
}

export default BookGrid;
