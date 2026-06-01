import { useMutation, useQueryClient } from '@tanstack/react-query';
import {
  createStudent,
  lockStudent,
  unlockStudent,
  updateStudent,
} from '../api/student.api';
import { STUDENTS_QUERY_KEY } from './useStudents';
import type {
  CreateStudentFormValues,
  UpdateStudentFormValues,
} from '../types/student.types';

// Hook tạo sinh viên mới (thủ thư).
export function useCreateStudent() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (values: CreateStudentFormValues) => createStudent(values),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: [STUDENTS_QUERY_KEY] });
    },
  });
}

// Hook cập nhật thông tin sinh viên (thủ thư).
export function useUpdateStudent(studentId: number) {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (values: UpdateStudentFormValues) => updateStudent(studentId, values),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: [STUDENTS_QUERY_KEY] });
    },
  });
}

// Hook khóa tài khoản sinh viên (thủ thư).
export function useLockStudent() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (studentId: number) => lockStudent(studentId),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: [STUDENTS_QUERY_KEY] });
    },
  });
}

// Hook mở khóa tài khoản sinh viên (thủ thư).
export function useUnlockStudent() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (studentId: number) => unlockStudent(studentId),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: [STUDENTS_QUERY_KEY] });
    },
  });
}
