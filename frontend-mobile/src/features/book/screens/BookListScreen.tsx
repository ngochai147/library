// Màn hình danh sách / tìm kiếm sách: thanh tìm kiếm + FlatList các BookCard.
import { useState } from 'react';
import { ActivityIndicator, FlatList, StyleSheet, View } from 'react-native';

import { AppText } from '@/components';
import { colors, spacing } from '@/theme';

import { BookCard } from '../components/BookCard';
import { BookSearchBar } from '../components/BookSearchBar';
import { useBooks } from '../hooks/useBooks';
import { useBooksRealtime } from '../hooks/useBooksRealtime';
import { useSearchBooks } from '../hooks/useSearchBooks';
import type { BookSummary } from '../types/book.types';
import type { BookListScreenProps } from '../types/navigation.types';

export function BookListScreen({ navigation }: BookListScreenProps) {
  const [keyword, setKeyword] = useState('');
  const isSearching = keyword.trim().length > 0;

  // Lắng nghe realtime: tự làm mới danh sách khi sách thay đổi ở nơi khác.
  useBooksRealtime();

  const booksQuery = useBooks();
  const searchQuery = useSearchBooks(keyword);

  const activeQuery = isSearching ? searchQuery : booksQuery;
  const books: BookSummary[] = activeQuery.data?.content ?? [];

  const handleOpenDetail = (bookId: number) => {
    navigation.navigate('BookDetail', { bookId });
  };

  const renderListState = () => {
    if (activeQuery.isLoading) {
      return (
        <View style={styles.stateContainer}>
          <ActivityIndicator color={colors.primary} />
        </View>
      );
    }

    if (activeQuery.isError) {
      return (
        <View style={styles.stateContainer}>
          <AppText color="danger">Không tải được danh sách sách. Vui lòng thử lại.</AppText>
        </View>
      );
    }

    return (
      <View style={styles.stateContainer}>
        <AppText color="textSecondary">
          {isSearching ? 'Không tìm thấy sách phù hợp.' : 'Chưa có sách nào.'}
        </AppText>
      </View>
    );
  };

  return (
    <View style={styles.container}>
      <BookSearchBar value={keyword} onChangeText={setKeyword} />
      <FlatList
        data={books}
        keyExtractor={(item) => String(item.id)}
        renderItem={({ item }) => <BookCard book={item} onPress={handleOpenDetail} />}
        contentContainerStyle={styles.listContent}
        ItemSeparatorComponent={() => <View style={styles.separator} />}
        ListEmptyComponent={renderListState}
        keyboardShouldPersistTaps="handled"
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background,
  },
  listContent: {
    paddingHorizontal: spacing.lg,
    paddingBottom: spacing.xl,
    flexGrow: 1,
  },
  separator: {
    height: spacing.md,
  },
  stateContainer: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    paddingVertical: spacing.xxl,
  },
});
