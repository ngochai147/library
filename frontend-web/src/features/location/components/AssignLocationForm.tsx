import { useState } from 'react';
import type { CSSProperties, FormEvent } from 'react';
import { Button } from '@/components/Button';
import { Spinner } from '@/components/Spinner';
import { colors } from '@/theme/colors';
import { useBookOptions } from '../hooks/useLocations';
import type { AssignLocationRequest, Location } from '../types/location.types';

interface AssignLocationFormProps {
  // Danh sách vị trí có thể gán cho sách.
  locations: Location[];
  isSubmitting?: boolean;
  onSubmit: (payload: AssignLocationRequest) => void;
}

const labelStyle: CSSProperties = {
  fontSize: 13,
  fontWeight: 600,
  color: colors.textPrimary,
  marginBottom: 4,
  display: 'block',
};

const selectStyle: CSSProperties = {
  padding: '10px 12px',
  borderRadius: 8,
  border: `1px solid ${colors.border}`,
  fontSize: 14,
  color: colors.textPrimary,
  backgroundColor: colors.surface,
  outline: 'none',
  width: '100%',
};

export function AssignLocationForm({
  locations,
  isSubmitting = false,
  onSubmit,
}: AssignLocationFormProps) {
  const [bookId, setBookId] = useState<string>('');
  const [locationId, setLocationId] = useState<string>('');
  const [error, setError] = useState<string>('');

  const { data: bookOptions = [], isLoading: isLoadingBooks } = useBookOptions();

  const formStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 14 };

  function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (!bookId || !locationId) {
      setError('Vui lòng chọn sách và vị trí cần gán');
      return;
    }
    setError('');
    onSubmit({ bookId: Number(bookId), locationId: Number(locationId) });
  }

  if (isLoadingBooks) {
    return <Spinner />;
  }

  return (
    <form style={formStyle} onSubmit={handleSubmit} noValidate>
      <div>
        <label style={labelStyle} htmlFor="assign-book">
          Chọn sách
        </label>
        <select
          id="assign-book"
          style={selectStyle}
          value={bookId}
          onChange={(event) => setBookId(event.target.value)}
        >
          <option value="">-- Chọn sách --</option>
          {bookOptions.map((book) => (
            <option key={book.id} value={book.id}>
              {book.title}
            </option>
          ))}
        </select>
      </div>

      <div>
        <label style={labelStyle} htmlFor="assign-location">
          Chọn vị trí
        </label>
        <select
          id="assign-location"
          style={selectStyle}
          value={locationId}
          onChange={(event) => setLocationId(event.target.value)}
        >
          <option value="">-- Chọn vị trí --</option>
          {locations.map((location) => (
            <option key={location.id} value={location.id}>
              {location.path}
            </option>
          ))}
        </select>
      </div>

      {error && <span style={{ fontSize: 12, color: colors.danger }}>{error}</span>}

      <Button type="submit" disabled={isSubmitting}>
        {isSubmitting ? 'Đang gán...' : 'Gán vị trí cho sách'}
      </Button>
    </form>
  );
}

export default AssignLocationForm;
