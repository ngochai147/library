// Khóa query React Query dùng chung cho feature book — tránh trùng/typo giữa các hook.
export const BOOK_QUERY_KEYS = {
  all: ['books'] as const,
  list: () => [...BOOK_QUERY_KEYS.all, 'list'] as const,
  search: (keyword: string) => [...BOOK_QUERY_KEYS.all, 'search', keyword] as const,
  detail: (bookId: number) => [...BOOK_QUERY_KEYS.all, 'detail', bookId] as const,
};
