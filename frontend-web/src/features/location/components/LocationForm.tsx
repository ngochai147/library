import { useState } from 'react';
import type { CSSProperties, FormEvent } from 'react';
import { Button } from '@/components/Button';
import { Input } from '@/components/Input';
import { colors } from '@/theme/colors';
import type { Location, LocationRequest } from '../types/location.types';

interface LocationFormProps {
  // Giá trị ban đầu khi sửa; bỏ trống khi tạo mới.
  initialValue?: Location;
  isSubmitting?: boolean;
  onSubmit: (payload: LocationRequest) => void;
  onCancel?: () => void;
}

// Trạng thái form vị trí (Khu vực -> Kệ -> Tầng -> Ô chứa sách).
interface LocationFormState {
  area: string;
  shelf: string;
  level: string;
  cell: string;
}

const EMPTY_FORM: LocationFormState = {
  area: '',
  shelf: '',
  level: '',
  cell: '',
};

function toFormState(value?: Location): LocationFormState {
  if (!value) {
    return EMPTY_FORM;
  }
  return {
    area: value.area,
    shelf: value.shelf,
    level: value.level,
    cell: value.cell,
  };
}

export function LocationForm({
  initialValue,
  isSubmitting = false,
  onSubmit,
  onCancel,
}: LocationFormProps) {
  const [form, setForm] = useState<LocationFormState>(() => toFormState(initialValue));
  const [errors, setErrors] = useState<Partial<Record<keyof LocationFormState, string>>>({});

  const formStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 14 };
  const rowStyle: CSSProperties = { display: 'flex', gap: 12, flexWrap: 'wrap' };
  const fieldStyle: CSSProperties = { flex: 1, minWidth: 160 };
  const actionsStyle: CSSProperties = { display: 'flex', gap: 12, marginTop: 8 };

  function handleChange(field: keyof LocationFormState, value: string) {
    setForm((prev) => ({ ...prev, [field]: value }));
  }

  function validate(): boolean {
    const nextErrors: Partial<Record<keyof LocationFormState, string>> = {};
    if (!form.area.trim()) nextErrors.area = 'Vui lòng nhập khu vực';
    if (!form.shelf.trim()) nextErrors.shelf = 'Vui lòng nhập kệ sách';
    if (!form.level.trim()) nextErrors.level = 'Vui lòng nhập tầng kệ';
    if (!form.cell.trim()) nextErrors.cell = 'Vui lòng nhập ô chứa sách';
    setErrors(nextErrors);
    return Object.keys(nextErrors).length === 0;
  }

  function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (!validate()) {
      return;
    }
    onSubmit({
      area: form.area.trim(),
      shelf: form.shelf.trim(),
      level: form.level.trim(),
      cell: form.cell.trim(),
    });
  }

  return (
    <form style={formStyle} onSubmit={handleSubmit} noValidate>
      <div style={rowStyle}>
        <div style={fieldStyle}>
          <Input
            label="Khu vực"
            placeholder="Khu A"
            value={form.area}
            error={errors.area}
            onChange={(event) => handleChange('area', event.target.value)}
          />
        </div>
        <div style={fieldStyle}>
          <Input
            label="Kệ sách"
            placeholder="Kệ 2"
            value={form.shelf}
            error={errors.shelf}
            onChange={(event) => handleChange('shelf', event.target.value)}
          />
        </div>
      </div>

      <div style={rowStyle}>
        <div style={fieldStyle}>
          <Input
            label="Tầng kệ"
            placeholder="Tầng 3"
            value={form.level}
            error={errors.level}
            onChange={(event) => handleChange('level', event.target.value)}
          />
        </div>
        <div style={fieldStyle}>
          <Input
            label="Ô chứa sách"
            placeholder="Ô 5"
            value={form.cell}
            error={errors.cell}
            onChange={(event) => handleChange('cell', event.target.value)}
          />
        </div>
      </div>

      <p style={{ margin: 0, fontSize: 13, color: colors.textSecondary }}>
        Vị trí được mô tả theo Khu vực - Kệ - Tầng - Ô chứa sách.
      </p>

      <div style={actionsStyle}>
        <Button type="submit" disabled={isSubmitting}>
          {isSubmitting ? 'Đang lưu...' : 'Lưu vị trí'}
        </Button>
        {onCancel && (
          <Button type="button" variant="secondary" onClick={onCancel} disabled={isSubmitting}>
            Hủy
          </Button>
        )}
      </div>
    </form>
  );
}

export default LocationForm;
