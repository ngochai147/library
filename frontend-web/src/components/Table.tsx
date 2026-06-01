import type { CSSProperties, ReactNode } from 'react';
import { colors } from '@/theme/colors';

export interface TableColumn<T> {
  key: string;
  header: string;
  render: (row: T) => ReactNode;
}

interface TableProps<T> {
  columns: TableColumn<T>[];
  data: T[];
  rowKey: (row: T) => string | number;
  emptyText?: string;
}

export function Table<T>({ columns, data, rowKey, emptyText = 'Không có dữ liệu' }: TableProps<T>) {
  const tableStyle: CSSProperties = {
    width: '100%',
    borderCollapse: 'collapse',
    backgroundColor: colors.surface,
    fontSize: 14,
    color: colors.textPrimary,
  };
  const thStyle: CSSProperties = {
    textAlign: 'left',
    padding: '10px 12px',
    borderBottom: `2px solid ${colors.border}`,
    backgroundColor: colors.primarySurface,
    color: colors.textPrimary,
    fontWeight: 600,
  };
  const tdStyle: CSSProperties = {
    padding: '10px 12px',
    borderBottom: `1px solid ${colors.border}`,
  };

  return (
    <table style={tableStyle}>
      <thead>
        <tr>
          {columns.map((column) => (
            <th key={column.key} style={thStyle}>
              {column.header}
            </th>
          ))}
        </tr>
      </thead>
      <tbody>
        {data.length === 0 ? (
          <tr>
            <td
              colSpan={columns.length}
              style={{ ...tdStyle, textAlign: 'center', color: colors.textSecondary }}
            >
              {emptyText}
            </td>
          </tr>
        ) : (
          data.map((row) => (
            <tr key={rowKey(row)}>
              {columns.map((column) => (
                <td key={column.key} style={tdStyle}>
                  {column.render(row)}
                </td>
              ))}
            </tr>
          ))
        )}
      </tbody>
    </table>
  );
}

export default Table;
