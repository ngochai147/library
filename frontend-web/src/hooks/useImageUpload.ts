import { useMutation } from '@tanstack/react-query';
import { uploadImage } from '@/lib/upload';

// Hook dùng chung cho mọi form có ảnh: chọn file => presign + PUT lên S3 => fileKey.
// Bọc uploadImage trong useMutation để có sẵn trạng thái isUploading / error.
export function useImageUpload() {
  const mutation = useMutation({
    mutationFn: (file: File) => uploadImage(file),
  });

  return {
    // Trả về fileKey sau khi tải xong (lưu vào coverImageUrl; backend ký presigned GET khi đọc).
    upload: (file: File): Promise<string> => mutation.mutateAsync(file).then((r) => r.fileKey),
    isUploading: mutation.isPending,
    error: mutation.error,
    reset: mutation.reset,
  };
}

export default useImageUpload;
