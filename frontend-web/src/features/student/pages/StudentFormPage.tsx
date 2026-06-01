import type { CSSProperties } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { Button } from '@/components/Button';
import { Card } from '@/components/Card';
import { Spinner } from '@/components/Spinner';
import { colors } from '@/theme/colors';
import { StudentForm } from '../components/StudentForm';
import type { StudentFormState } from '../components/StudentForm';
import { useStudentDetail } from '../hooks/useStudents';
import { useCreateStudent, useUpdateStudent } from '../hooks/useStudentMutations';
import type {
  CreateStudentFormValues,
  UpdateStudentFormValues,
} from '../types/student.types';

const EMPTY_FORM: StudentFormState = {
  fullName: '',
  email: '',
  username: '',
  password: '',
  studentCode: '',
};

// Trang tạo mới / chỉnh sửa sinh viên. Dùng chung StudentForm.
export function StudentFormPage() {
  const navigate = useNavigate();
  const params = useParams<{ studentId?: string }>();
  const studentId = params.studentId ? Number(params.studentId) : undefined;
  const isEditMode = typeof studentId === 'number' && !Number.isNaN(studentId);

  const { data: student, isLoading, isError } = useStudentDetail(
    isEditMode ? studentId : undefined,
  );
  const createStudent = useCreateStudent();
  const updateStudent = useUpdateStudent(studentId ?? 0);

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const isSubmitting = createStudent.isPending || updateStudent.isPending;

  function handleSubmit(values: CreateStudentFormValues | UpdateStudentFormValues) {
    if (isEditMode) {
      updateStudent.mutate(values as UpdateStudentFormValues, {
        onSuccess: () => navigate(`/students/${studentId}`),
      });
      return;
    }
    createStudent.mutate(values as CreateStudentFormValues, {
      onSuccess: (created) => navigate(`/students/${created.id}`),
    });
  }

  if (isEditMode && isLoading) {
    return (
      <div style={{ display: 'flex', justifyContent: 'center', padding: 48 }}>
        <Spinner size={32} />
      </div>
    );
  }

  if (isEditMode && (isError || !student)) {
    return (
      <div style={pageStyle}>
        <p style={{ color: colors.danger }}>Không tìm thấy sinh viên cần chỉnh sửa.</p>
        <div>
          <Button variant="secondary" onClick={() => navigate('/students')}>
            Quay lại danh sách
          </Button>
        </div>
      </div>
    );
  }

  const initialValues: StudentFormState =
    isEditMode && student
      ? {
          fullName: student.fullName,
          email: student.email,
          username: student.username,
          password: '',
          studentCode: student.studentCode,
        }
      : EMPTY_FORM;

  const submitError = createStudent.isError || updateStudent.isError;

  return (
    <div style={pageStyle}>
      <h2 style={{ margin: 0, color: colors.textPrimary }}>
        {isEditMode ? 'Chỉnh sửa sinh viên' : 'Thêm sinh viên mới'}
      </h2>
      <Card>
        {submitError && (
          <p style={{ color: colors.danger, marginTop: 0 }}>
            Lưu sinh viên thất bại. Vui lòng kiểm tra lại thông tin.
          </p>
        )}
        <StudentForm
          mode={isEditMode ? 'edit' : 'create'}
          initialValues={initialValues}
          isSubmitting={isSubmitting}
          submitLabel={isEditMode ? 'Cập nhật' : 'Tạo sinh viên'}
          onSubmit={handleSubmit}
          onCancel={() => navigate(isEditMode ? `/students/${studentId}` : '/students')}
        />
      </Card>
    </div>
  );
}

export default StudentFormPage;
