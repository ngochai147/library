import { useEffect, useState } from 'react';
import type { ChangeEvent, CSSProperties, FormEvent } from 'react';
import { colors } from '@/theme/colors';
import { Button } from '@/components/Button';
import { Input } from '@/components/Input';
import { useImageUpload } from '@/hooks/useImageUpload';
import type { BookFormValues } from '../types/book.types';

interface BookFormProps {
  initialValues: BookFormValues;
  isSubmitting?: boolean;
  submitLabel?: string;
  onSubmit: (values: BookFormValues) => void;
  onCancel?: () => void;
}

const EMPTY_ERRORS: Partial<Record<keyof BookFormValues, string>> = {};

// Form thêm/sửa sách dùng cho thủ thư.
export function BookForm({
  initialValues,
  isSubmitting = false,
  submitLabel = 'Lưu',
  onSubmit,
  onCancel,
}: BookFormProps) {
  const [values, setValues] = useState<BookFormValues>(initialValues);
  const [errors, setErrors] =
    useState<Partial<Record<keyof BookFormValues, string>>>(EMPTY_ERRORS);
  // Preview cục bộ cho ảnh vừa chọn (object URL). Ảnh đã lưu hiển thị qua coverImageUrl
  // ở danh sách/chi tiết (backend trả presigned GET), không hiển thị ở đây.
  const [localPreviewUrl, setLocalPreviewUrl] = useState<string | null>(null);
  const { upload, isUploading, error: uploadError } = useImageUpload();

  // Thu hồi object URL khi đổi/preview unmount để tránh rò rỉ bộ nhớ.
  useEffect(() => {
    return () => {
      if (localPreviewUrl) URL.revokeObjectURL(localPreviewUrl);
    };
  }, [localPreviewUrl]);

  const formStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const labelStyle: CSSProperties = { fontSize: 13, fontWeight: 600, color: colors.textPrimary };
  const textareaStyle: CSSProperties = {
    padding: '10px 12px',
    borderRadius: 8,
    border: `1px solid ${colors.border}`,
    fontSize: 14,
    color: colors.textPrimary,
    backgroundColor: colors.surface,
    outline: 'none',
    minHeight: 96,
    resize: 'vertical',
    fontFamily: 'inherit',
  };

  function handleTextChange(field: keyof BookFormValues) {
    return (event: ChangeEvent<HTMLInputElement | HTMLTextAreaElement>) => {
      setValues((prev) => ({ ...prev, [field]: event.target.value }));
    };
  }

  function handleNumberChange(field: 'totalQuantity' | 'availableQuantity') {
    return (event: ChangeEvent<HTMLInputElement>) => {
      const parsed = Number(event.target.value);
      setValues((prev) => ({ ...prev, [field]: Number.isNaN(parsed) ? 0 : parsed }));
    };
  }

  // Chọn ảnh bìa: presign + PUT thẳng lên S3 (useImageUpload) rồi set coverImageUrl = fileKey.
  // Preview ngay bằng object URL cục bộ (không dùng giá trị fileKey làm src ảnh).
  async function handleCoverFileChange(event: ChangeEvent<HTMLInputElement>) {
    const file = event.target.files?.[0];
    // Reset input để có thể chọn lại cùng một file nếu cần.
    event.target.value = '';
    if (!file) return;
    // Hiển thị preview cục bộ ngay lập tức.
    setLocalPreviewUrl((prev) => {
      if (prev) URL.revokeObjectURL(prev);
      return URL.createObjectURL(file);
    });
    try {
      const fileKey = await upload(file);
      // Lưu object key vào coverImageUrl; backend tự ký presigned GET khi đọc.
      setValues((prev) => ({ ...prev, coverImageUrl: fileKey }));
    } catch {
      // Lỗi đã được phản ánh qua uploadError; không ném tiếp để form vẫn dùng được.
    }
  }

  function handleIdChange(field: 'authorId' | 'publisherId' | 'categoryId' | 'locationId') {
    return (event: ChangeEvent<HTMLInputElement>) => {
      const raw = event.target.value.trim();
      const parsed = raw === '' ? null : Number(raw);
      setValues((prev) => ({
        ...prev,
        [field]: parsed === null || Number.isNaN(parsed) ? null : parsed,
      }));
    };
  }

  function validate(): boolean {
    const nextErrors: Partial<Record<keyof BookFormValues, string>> = {};
    if (!values.title.trim()) nextErrors.title = 'Vui lòng nhập tên sách';
    if (values.totalQuantity < 0) nextErrors.totalQuantity = 'Số lượng không hợp lệ';
    if (values.availableQuantity < 0) nextErrors.availableQuantity = 'Số lượng không hợp lệ';
    setErrors(nextErrors);
    return Object.keys(nextErrors).length === 0;
  }

  function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (!validate()) return;
    onSubmit(values);
  }

  return (
    <form style={formStyle} onSubmit={handleSubmit}>
      <Input
        label="Tên sách"
        value={values.title}
        error={errors.title}
        onChange={handleTextChange('title')}
      />
      <Input
        label="Mã tác giả (authorId)"
        type="number"
        min={1}
        value={values.authorId != null ? String(values.authorId) : ''}
        onChange={handleIdChange('authorId')}
      />
      <Input
        label="Mã thể loại (categoryId)"
        type="number"
        min={1}
        value={values.categoryId != null ? String(values.categoryId) : ''}
        onChange={handleIdChange('categoryId')}
      />
      <Input
        label="Mã nhà xuất bản (publisherId)"
        type="number"
        min={1}
        value={values.publisherId != null ? String(values.publisherId) : ''}
        onChange={handleIdChange('publisherId')}
      />
      <Input
        label="ISBN"
        value={values.isbn}
        onChange={handleTextChange('isbn')}
      />
      <div style={{ display: 'flex', flexDirection: 'column', gap: 8 }}>
        <label style={labelStyle}>Ảnh bìa</label>
        <input
          type="file"
          accept="image/*"
          disabled={isUploading}
          onChange={handleCoverFileChange}
          style={{ fontSize: 13, color: colors.textPrimary }}
        />
        {isUploading && (
          <span style={{ fontSize: 12, color: colors.textSecondary }}>Đang tải ảnh lên...</span>
        )}
        {uploadError && (
          <span style={{ fontSize: 12, color: colors.danger }}>
            Tải ảnh thất bại, vui lòng thử lại.
          </span>
        )}
        {localPreviewUrl && (
          <img
            src={localPreviewUrl}
            alt="Xem trước ảnh bìa vừa chọn"
            style={{
              width: 96,
              height: 128,
              objectFit: 'cover',
              borderRadius: 8,
              border: `1px solid ${colors.border}`,
              backgroundColor: colors.primarySurface,
            }}
          />
        )}
        <Input
          label="Hoặc nhập key/URL ảnh bìa thủ công"
          value={values.coverImageUrl}
          onChange={handleTextChange('coverImageUrl')}
        />
      </div>
      <Input
        label="Tổng số lượng"
        type="number"
        min={0}
        value={String(values.totalQuantity)}
        error={errors.totalQuantity}
        onChange={handleNumberChange('totalQuantity')}
      />
      <Input
        label="Số lượng khả dụng"
        type="number"
        min={0}
        value={String(values.availableQuantity)}
        error={errors.availableQuantity}
        onChange={handleNumberChange('availableQuantity')}
      />
      <Input
        label="Mã vị trí (locationId)"
        type="number"
        min={1}
        value={values.locationId != null ? String(values.locationId) : ''}
        onChange={handleIdChange('locationId')}
      />
      <div style={{ display: 'flex', flexDirection: 'column', gap: 4 }}>
        <label style={labelStyle}>Mô tả</label>
        <textarea
          style={textareaStyle}
          value={values.description}
          onChange={handleTextChange('description')}
        />
      </div>
      <div style={{ display: 'flex', gap: 8 }}>
        <Button type="submit" disabled={isSubmitting || isUploading}>
          {isSubmitting ? 'Đang lưu...' : submitLabel}
        </Button>
        {onCancel && (
          <Button type="button" variant="secondary" onClick={onCancel}>
            Hủy
          </Button>
        )}
      </div>
    </form>
  );
}

export default BookForm;
