import type { CSSProperties } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { Card } from '@/components/Card';
import { Spinner } from '@/components/Spinner';
import { colors } from '@/theme/colors';
import { LocationForm } from '../components/LocationForm';
import { useCreateLocation, useLocation, useUpdateLocation } from '../hooks/useLocations';
import type { LocationRequest } from '../types/location.types';

// Trang tạo mới / chỉnh sửa vị trí lưu trữ. Dùng chung LocationForm.
export function LocationFormPage() {
  const navigate = useNavigate();
  const params = useParams<{ id?: string }>();
  const locationId = params.id ? Number(params.id) : undefined;
  const isEditMode = typeof locationId === 'number' && !Number.isNaN(locationId);

  const { data: location, isLoading } = useLocation(isEditMode ? locationId : undefined);
  const createLocation = useCreateLocation();
  const updateLocation = useUpdateLocation();

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const isSubmitting = createLocation.isPending || updateLocation.isPending;

  function handleSubmit(payload: LocationRequest) {
    if (isEditMode && typeof locationId === 'number') {
      updateLocation.mutate(
        { id: locationId, payload },
        { onSuccess: () => navigate('/locations') },
      );
      return;
    }
    createLocation.mutate(payload, { onSuccess: () => navigate('/locations') });
  }

  if (isEditMode && isLoading) {
    return <Spinner />;
  }

  return (
    <div style={pageStyle}>
      <h2 style={{ margin: 0, color: colors.textPrimary }}>
        {isEditMode ? 'Chỉnh sửa vị trí' : 'Thêm vị trí mới'}
      </h2>
      <Card>
        <LocationForm
          initialValue={isEditMode ? location : undefined}
          isSubmitting={isSubmitting}
          onSubmit={handleSubmit}
          onCancel={() => navigate('/locations')}
        />
      </Card>
    </div>
  );
}

export default LocationFormPage;
