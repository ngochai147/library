import { useMemo, useState } from 'react';
import type { CSSProperties } from 'react';
import { useNavigate } from 'react-router-dom';
import { colors } from '@/theme/colors';
import { Button } from '@/components/Button';
import { BookSearchBar } from '../components/BookSearchBar';
import { BookGrid } from '../components/BookGrid';
import { useBooks } from '../hooks/useBooks';
import { useSearchBooks } from '../hooks/useSearchBooks';
import { useBooksRealtime } from '../hooks/useBooksRealtime';
import type { BookSearchParams } from '../types/book.types';

const DEFAULT_PAGE_SIZE = 12;

const INITIAL_PARAMS: BookSearchParams = {
  keyword: '',
  type: undefined,
  page: 0,
  size: DEFAULT_PAGE_SIZE,
};

// Trang danh sách sách: tìm kiếm + lọc + grid BookCard.
export function BookListPage() {
  const navigate = useNavigate();
  // Lắng nghe realtime: tự làm mới danh sách khi sách thay đổi ở nơi khác.
  useBooksRealtime();
  // draftParams: giá trị đang nhập trên thanh tìm kiếm.
  const [draftParams, setDraftParams] = useState<BookSearchParams>(INITIAL_PARAMS);
  // appliedParams: giá trị đã bấm "Tìm kiếm", dùng để gọi API.
  const [appliedParams, setAppliedParams] = useState<BookSearchParams>(INITIAL_PARAMS);

  const hasCriteria = useMemo(
    () => Boolean(appliedParams.keyword?.trim()),
    [appliedParams],
  );

  const listQuery = useBooks(appliedParams);
  const searchQuery = useSearchBooks(appliedParams);
  const activeQuery = hasCriteria ? searchQuery : listQuery;

  const books = activeQuery.data?.content ?? [];

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 20 };
  const headerStyle: CSSProperties = {
    display: 'flex',
    alignItems: 'center',
    justifyContent: 'space-between',
  };
  const titleStyle: CSSProperties = { margin: 0, fontSize: 22, color: colors.textPrimary };

  function handleSubmitSearch() {
    setAppliedParams({ ...draftParams, page: 0 });
  }

  function handleResetSearch() {
    setDraftParams(INITIAL_PARAMS);
    setAppliedParams(INITIAL_PARAMS);
  }

  function handleSelectBook(bookId: number) {
    navigate(`/books/${bookId}`);
  }

  function handleCreateBook() {
    navigate('/books/new');
  }

  return (
    <div style={pageStyle}>
      <div style={headerStyle}>
        <h2 style={titleStyle}>Danh sách sách</h2>
        <Button onClick={handleCreateBook}>Thêm sách</Button>
      </div>

      <BookSearchBar
        value={draftParams}
        onChange={setDraftParams}
        onSubmit={handleSubmitSearch}
        onReset={handleResetSearch}
      />

      {activeQuery.isError ? (
        <p style={{ color: colors.danger }}>Không tải được danh sách sách. Vui lòng thử lại.</p>
      ) : (
        <BookGrid
          books={books}
          isLoading={activeQuery.isLoading}
          onSelectBook={handleSelectBook}
        />
      )}
    </div>
  );
}

export default BookListPage;
