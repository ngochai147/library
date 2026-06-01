import { Button } from '@/components/Button';
import { useRenewBorrow } from '../hooks/useRenewBorrow';
import type { BorrowStatus } from '../types/borrow.types';

interface RenewBorrowButtonProps {
  borrowId: number;
  status: BorrowStatus;
}

// Nút gia hạn phiếu mượn. Chỉ cho phép khi đang mượn hoặc quá hạn.
export function RenewBorrowButton({ borrowId, status }: RenewBorrowButtonProps) {
  const renewBorrow = useRenewBorrow();
  const canRenew = status === 'BORROWED' || status === 'OVERDUE';

  const handleRenew = () => {
    renewBorrow.mutate({ borrowId });
  };

  if (!canRenew) {
    return null;
  }

  return (
    <Button variant="secondary" onClick={handleRenew} disabled={renewBorrow.isPending}>
      {renewBorrow.isPending ? 'Đang gia hạn...' : 'Gia hạn'}
    </Button>
  );
}

export default RenewBorrowButton;
