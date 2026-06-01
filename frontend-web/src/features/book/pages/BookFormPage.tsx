import type { CSSProperties } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { colors } from '@/theme/colors';
import { Card } from '@/components/Card';
import { Spinner } from '@/components/Spinner';
import { BookForm } from '../components/BookForm';
import { useBookDetail } from '../hooks/useBookDetail';
import { useCreateBook, useUpdateBook } from '../hooks/useBookMutations';
import type { BookFormValues } from '../types/book.types';

const EMPTY_FORM_VALUES: BookFormValues = {
  title: '',
  isbn: '',
  coverImageUrl: '',
  authorId: null,
  publisherId: null,
  categoryId: null,
  description: '',
  totalQuantity: 1,
  availableQuantity: 1,
  locationId: null,
};

// Trang thêm/sửa sách dành cho thủ thư.
// Chế độ sửa khi URL có bookId, chế độ thêm khi không có.
export function BookFormPage() {
  const navigate = useNavigate();
  const params = useParams<{ bookId: string }>();
  const bookId = params.bookId ? Number(params.bookId) : undefined;
  const isEditMode = typeof bookId === 'number' && !Number.isNaN(bookId);

  const detailQuery = useBookDetail(isEditMode ? bookId : undefined);
  const createBookMutation = useCreateBook();
  const updateBookMutation = useUpdateBook(bookId ?? 0);

  const titleStyle: CSSProperties = { margin: '0 0 16px', fontSize: 22, color: colors.textPrimary };

  if (isEditMode && detailQuery.isLoading) {
    return (
      <div style={{ display: 'flex', justifyContent: 'center', padding: 48 }}>
        <Spinner size={32} />
      </div>
    );
  }

  const detail = detailQuery.data;
  const initialValues: BookFormValues =
    isEditMode && detail
      ? {
          title: detail.title,
          isbn: detail.isbn ?? '',
          // Seed ô ảnh từ coverImageKey (object key thô) thay vì coverImageUrl (URL presigned
          // hết hạn). Khi không đổi ảnh, form gửi lại đúng key chứ không phải URL đã ký.
          coverImageUrl: detail.coverImageKey ?? '',
          authorId: detail.author?.id ?? null,
          publisherId: detail.publisher?.id ?? null,
          categoryId: detail.category?.id ?? null,
          description: detail.description ?? '',
          totalQuantity: detail.totalQuantity,
          availableQuantity: detail.availableQuantity,
          locationId: detail.locationId ?? null,
        }
      : EMPTY_FORM_VALUES;

  const isSubmitting = createBookMutation.isPending || updateBookMutation.isPending;
  const isMutationError = createBookMutation.isError || updateBookMutation.isError;

  function handleSubmit(values: BookFormValues) {
    if (isEditMode) {
      // UpdateBookRequest yêu cầu status — giữ nguyên status hiện tại của sách.
      const status = detail?.status ?? 'AVAILABLE';
      updateBookMutation.mutate(
        { ...values, status },
        {
          onSuccess: (updated) => navigate(`/books/${updated.id}`),
        },
      );
    } else {
      createBookMutation.mutate(values, {
        onSuccess: (created) => navigate(`/books/${created.id}`),
      });
    }
  }

  function handleCancel() {
    navigate(isEditMode ? `/books/${bookId}` : '/books');
  }

  return (
    <Card>
      <h2 style={titleStyle}>{isEditMode ? 'Chỉnh sửa sách' : 'Thêm sách mới'}</h2>
      {isMutationError && (
        <p style={{ color: colors.danger, marginTop: 0 }}>Lưu sách thất bại. Vui lòng thử lại.</p>
      )}
      <BookForm
        initialValues={initialValues}
        isSubmitting={isSubmitting}
        submitLabel={isEditMode ? 'Cập nhật' : 'Thêm sách'}
        onSubmit={handleSubmit}
        onCancel={handleCancel}
      />
    </Card>
  );
}

export default BookFormPage;
