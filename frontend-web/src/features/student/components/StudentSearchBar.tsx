import type { ChangeEvent, CSSProperties } from 'react';
import { Button } from '@/components/Button';
import { Input } from '@/components/Input';
import type { StudentSearchParams } from '../types/student.types';

interface StudentSearchBarProps {
  value: StudentSearchParams;
  onChange: (next: StudentSearchParams) => void;
  onSubmit: () => void;
  onReset: () => void;
}

// Thanh tìm kiếm danh sách sinh viên (backend chỉ hỗ trợ lọc theo keyword).
export function StudentSearchBar({ value, onChange, onSubmit, onReset }: StudentSearchBarProps) {
  const barStyle: CSSProperties = {
    display: 'flex',
    gap: 12,
    alignItems: 'flex-end',
    flexWrap: 'wrap',
  };
  const fieldStyle: CSSProperties = { flex: 1, minWidth: 220 };

  function handleKeywordChange(event: ChangeEvent<HTMLInputElement>) {
    onChange({ ...value, keyword: event.target.value });
  }

  return (
    <div style={barStyle}>
      <div style={fieldStyle}>
        <Input
          label="Tìm kiếm"
          placeholder="Tìm theo mã sinh viên, họ tên, email..."
          value={value.keyword ?? ''}
          onChange={handleKeywordChange}
        />
      </div>

      <div style={{ display: 'flex', gap: 8 }}>
        <Button onClick={onSubmit}>Tìm kiếm</Button>
        <Button variant="secondary" onClick={onReset}>
          Đặt lại
        </Button>
      </div>
    </div>
  );
}

export default StudentSearchBar;
