import { useState } from 'react';
import type { CSSProperties } from 'react';
import { useNavigate } from 'react-router-dom';
import { Button } from '@/components/Button';
import { Card } from '@/components/Card';
import { Input } from '@/components/Input';
import { Spinner } from '@/components/Spinner';
import { Table } from '@/components/Table';
import type { TableColumn } from '@/components/Table';
import { colors } from '@/theme/colors';
import { AssignLocationForm } from '../components/AssignLocationForm';
import { useAssignLocationToBook, useDeleteLocation, useLocations } from '../hooks/useLocations';
import { useLocationsRealtime } from '../hooks/useLocationsRealtime';
import type { Location } from '../types/location.types';

// Trang danh sách vị trí lưu trữ: tìm kiếm, thêm/sửa/xóa và gán vị trí cho sách.
export function LocationListPage() {
  const navigate = useNavigate();
  const [keyword, setKeyword] = useState('');
  const [showAssign, setShowAssign] = useState(false);

  // Đăng ký realtime để tự làm mới khi vị trí thay đổi từ phiên khác.
  useLocationsRealtime();

  const { data: allLocations = [], isLoading } = useLocations();
  const deleteLocation = useDeleteLocation();
  const assignLocation = useAssignLocationToBook();

  // Backend GET /book-locations trả toàn bộ danh sách nên lọc theo từ khóa ở client.
  const normalizedKeyword = keyword.trim().toLowerCase();
  const locations = normalizedKeyword
    ? allLocations.filter((location) =>
        [location.area, location.shelf, location.level, location.cell, location.path]
          .join(' ')
          .toLowerCase()
          .includes(normalizedKeyword),
      )
    : allLocations;

  const pageStyle: CSSProperties = { display: 'flex', flexDirection: 'column', gap: 16 };
  const headerStyle: CSSProperties = {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    gap: 12,
    flexWrap: 'wrap',
  };
  const toolbarStyle: CSSProperties = { display: 'flex', gap: 12, alignItems: 'flex-end' };

  function handleEdit(location: Location) {
    navigate(`/locations/${location.id}/edit`);
  }

  function handleDelete(location: Location) {
    if (window.confirm(`Xóa vị trí ${location.path}?`)) {
      deleteLocation.mutate(location.id);
    }
  }

  const columns: TableColumn<Location>[] = [
    { key: 'path', header: 'Vị trí', render: (row) => row.path },
    { key: 'area', header: 'Khu vực', render: (row) => row.area },
    { key: 'shelf', header: 'Kệ', render: (row) => row.shelf },
    { key: 'level', header: 'Tầng', render: (row) => row.level },
    { key: 'cell', header: 'Ô', render: (row) => row.cell },
    {
      key: 'actions',
      header: 'Thao tác',
      render: (row) => (
        <div style={{ display: 'flex', gap: 8 }}>
          <Button variant="secondary" onClick={() => handleEdit(row)}>
            Sửa
          </Button>
          <Button
            variant="danger"
            onClick={() => handleDelete(row)}
            disabled={deleteLocation.isPending}
          >
            Xóa
          </Button>
        </div>
      ),
    },
  ];

  return (
    <div style={pageStyle}>
      <div style={headerStyle}>
        <h2 style={{ margin: 0, color: colors.textPrimary }}>Quản lý vị trí sách</h2>
        <div style={{ display: 'flex', gap: 12 }}>
          <Button variant="secondary" onClick={() => setShowAssign((prev) => !prev)}>
            {showAssign ? 'Đóng gán vị trí' : 'Gán vị trí cho sách'}
          </Button>
          <Button onClick={() => navigate('/locations/new')}>Thêm vị trí</Button>
        </div>
      </div>

      {showAssign && (
        <Card title="Gán vị trí cho sách">
          <AssignLocationForm
            locations={locations}
            isSubmitting={assignLocation.isPending}
            onSubmit={(payload) =>
              assignLocation.mutate(payload, { onSuccess: () => setShowAssign(false) })
            }
          />
        </Card>
      )}

      <Card>
        <div style={toolbarStyle}>
          <div style={{ flex: 1, maxWidth: 360 }}>
            <Input
              label="Tìm kiếm"
              placeholder="Tìm theo mã, khu vực, kệ..."
              value={keyword}
              onChange={(event) => setKeyword(event.target.value)}
            />
          </div>
        </div>
      </Card>

      <Card>
        {isLoading ? (
          <Spinner />
        ) : (
          <Table
            columns={columns}
            data={locations}
            rowKey={(row) => row.id}
            emptyText="Chưa có vị trí nào"
          />
        )}
      </Card>
    </div>
  );
}

export default LocationListPage;
