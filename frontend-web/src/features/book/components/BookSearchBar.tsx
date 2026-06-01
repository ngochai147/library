import type { ChangeEvent, CSSProperties, FormEvent } from 'react';
import { colors } from '@/theme/colors';
import { Button } from '@/components/Button';
import { Input } from '@/components/Input';
import type { BookSearchParams, SearchType } from '../types/book.types';

// Nhãn hiển thị cho từng tiêu chí tìm kiếm (khớp enum SearchType backend).
const SEARCH_TYPE_OPTIONS: { value: SearchType; label: string }[] = [
  { value: 'TITLE', label: 'Tên sách' },
  { value: 'AUTHOR', label: 'Tác giả' },
  { value: 'CATEGORY', label: 'Thể loại' },
  { value: 'PUBLISHER', label: 'Nhà xuất bản' },
];

interface BookSearchBarProps {
  value: BookSearchParams;
  onChange: (next: BookSearchParams) => void;
  onSubmit: () => void;
  onReset: () => void;
}

// Thanh tìm kiếm + bộ lọc cho danh sách sách.
export function BookSearchBar({ value, onChange, onSubmit, onReset }: BookSearchBarProps) {
  const formStyle: CSSProperties = {
    display: 'flex',
    flexWrap: 'wrap',
    alignItems: 'flex-end',
    gap: 12,
    backgroundColor: colors.surface,
    border: `1px solid ${colors.border}`,
    borderRadius: 12,
    padding: 16,
  };
  const fieldStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 4, minWidth: 160 };
  const labelStyle: CSSProperties = { fontSize: 13, fontWeight: 600, color: colors.textPrimary };
  const selectStyle: CSSProperties = {
    padding: '10px 12px',
    borderRadius: 8,
    border: `1px solid ${colors.border}`,
    fontSize: 14,
    color: colors.textPrimary,
    backgroundColor: colors.surface,
    outline: 'none',
  };

  function handleKeywordChange(event: ChangeEvent<HTMLInputElement>) {
    onChange({ ...value, keyword: event.target.value });
  }

  function handleTypeChange(event: ChangeEvent<HTMLSelectElement>) {
    const nextType = event.target.value;
    onChange({
      ...value,
      type: nextType ? (nextType as SearchType) : undefined,
    });
  }

  function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    onSubmit();
  }

  return (
    <form style={formStyle} onSubmit={handleSubmit}>
      <div style={{ ...fieldStyle, flex: 1, minWidth: 220 }}>
        <Input
          label="Từ khóa"
          placeholder="Nhập từ khóa tìm kiếm..."
          value={value.keyword ?? ''}
          onChange={handleKeywordChange}
        />
      </div>
      <div style={fieldStyle}>
        <label style={labelStyle}>Tìm theo</label>
        <select style={selectStyle} value={value.type ?? ''} onChange={handleTypeChange}>
          <option value="">Tất cả</option>
          {SEARCH_TYPE_OPTIONS.map((option) => (
            <option key={option.value} value={option.value}>
              {option.label}
            </option>
          ))}
        </select>
      </div>
      <div style={{ display: 'flex', gap: 8 }}>
        <Button type="submit">Tìm kiếm</Button>
        <Button type="button" variant="secondary" onClick={onReset}>
          Đặt lại
        </Button>
      </div>
    </form>
  );
}

export default BookSearchBar;
