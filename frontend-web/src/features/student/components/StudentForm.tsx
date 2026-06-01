import { useState } from 'react';
import type { ChangeEvent, CSSProperties, FormEvent } from 'react';
import { Button } from '@/components/Button';
import { Input } from '@/components/Input';
import type {
  CreateStudentFormValues,
  UpdateStudentFormValues,
} from '../types/student.types';

// Giá trị hiển thị trên form (gộp đủ field cho cả tạo mới lẫn chỉnh sửa).
export interface StudentFormState {
  fullName: string;
  email: string;
  username: string;
  password: string;
  studentCode: string;
}

interface StudentFormProps {
  // create: gửi đủ field (CreateStudentRequest); edit: chỉ gửi fullName + email (UpdateStudentRequest).
  mode: 'create' | 'edit';
  initialValues: StudentFormState;
  isSubmitting?: boolean;
  submitLabel?: string;
  onSubmit: (values: CreateStudentFormValues | UpdateStudentFormValues) => void;
  onCancel?: () => void;
}

const EMPTY_ERRORS: Partial<Record<keyof StudentFormState, string>> = {};

// Biểu thức kiểm tra email cơ bản.
const EMAIL_PATTERN = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

// Form thêm/sửa sinh viên dùng cho thủ thư.
export function StudentForm({
  mode,
  initialValues,
  isSubmitting = false,
  submitLabel = 'Lưu',
  onSubmit,
  onCancel,
}: StudentFormProps) {
  const isCreate = mode === 'create';
  const [values, setValues] = useState<StudentFormState>(initialValues);
  const [errors, setErrors] =
    useState<Partial<Record<keyof StudentFormState, string>>>(EMPTY_ERRORS);

  const formStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const rowStyle: CSSProperties = { display: 'flex', gap: 12, flexWrap: 'wrap' };
  const fieldStyle: CSSProperties = { flex: 1, minWidth: 220 };

  function handleTextChange(field: keyof StudentFormState) {
    return (event: ChangeEvent<HTMLInputElement>) => {
      setValues((prev) => ({ ...prev, [field]: event.target.value }));
    };
  }

  function validate(): boolean {
    const nextErrors: Partial<Record<keyof StudentFormState, string>> = {};
    if (!values.fullName.trim()) nextErrors.fullName = 'Vui lòng nhập họ tên';
    if (!values.email.trim()) {
      nextErrors.email = 'Vui lòng nhập email';
    } else if (!EMAIL_PATTERN.test(values.email.trim())) {
      nextErrors.email = 'Email không hợp lệ';
    }
    if (isCreate) {
      if (!values.studentCode.trim()) nextErrors.studentCode = 'Vui lòng nhập mã sinh viên';
      if (!values.username.trim()) nextErrors.username = 'Vui lòng nhập tên đăng nhập';
      if (!values.password.trim()) {
        nextErrors.password = 'Vui lòng nhập mật khẩu';
      } else if (values.password.trim().length < 6) {
        nextErrors.password = 'Mật khẩu tối thiểu 6 ký tự';
      }
    }
    setErrors(nextErrors);
    return Object.keys(nextErrors).length === 0;
  }

  function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (!validate()) return;
    if (isCreate) {
      onSubmit({
        fullName: values.fullName.trim(),
        email: values.email.trim(),
        username: values.username.trim(),
        password: values.password,
        studentCode: values.studentCode.trim(),
      } satisfies CreateStudentFormValues);
      return;
    }
    onSubmit({
      fullName: values.fullName.trim(),
      email: values.email.trim(),
    } satisfies UpdateStudentFormValues);
  }

  return (
    <form style={formStyle} onSubmit={handleSubmit} noValidate>
      {isCreate && (
        <div style={rowStyle}>
          <div style={fieldStyle}>
            <Input
              label="Mã sinh viên"
              placeholder="SV0001"
              value={values.studentCode}
              error={errors.studentCode}
              onChange={handleTextChange('studentCode')}
            />
          </div>
          <div style={fieldStyle}>
            <Input
              label="Tên đăng nhập"
              value={values.username}
              error={errors.username}
              onChange={handleTextChange('username')}
            />
          </div>
        </div>
      )}

      <div style={rowStyle}>
        <div style={fieldStyle}>
          <Input
            label="Họ và tên"
            value={values.fullName}
            error={errors.fullName}
            onChange={handleTextChange('fullName')}
          />
        </div>
        <div style={fieldStyle}>
          <Input
            label="Email"
            type="email"
            value={values.email}
            error={errors.email}
            onChange={handleTextChange('email')}
          />
        </div>
      </div>

      {isCreate && (
        <Input
          label="Mật khẩu"
          type="password"
          value={values.password}
          error={errors.password}
          onChange={handleTextChange('password')}
        />
      )}

      <div style={{ display: 'flex', gap: 8 }}>
        <Button type="submit" disabled={isSubmitting}>
          {isSubmitting ? 'Đang lưu...' : submitLabel}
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

export default StudentForm;
