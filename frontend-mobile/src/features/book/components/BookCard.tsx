// Thẻ hiển thị một cuốn sách trong danh sách/kết quả tìm kiếm.
import { Image, Pressable, StyleSheet, View } from 'react-native';

import { AppText, Card } from '@/components';
import { colors, radius, spacing } from '@/theme';

import type { BookSummary } from '../types/book.types';
import { BookStatusBadge } from './BookStatusBadge';

interface BookCardProps {
  book: BookSummary;
  onPress: (bookId: number) => void;
}

export function BookCard({ book, onPress }: BookCardProps) {
  return (
    <Pressable
      accessibilityRole="button"
      onPress={() => onPress(book.id)}
      style={({ pressed }) => pressed && styles.pressed}
    >
      <Card style={styles.card}>
        {book.coverImageUrl ? (
          <Image source={{ uri: book.coverImageUrl }} style={styles.cover} resizeMode="cover" />
        ) : (
          <View style={[styles.cover, styles.coverPlaceholder]}>
            <AppText variant="caption" color="textSecondary">
              Không ảnh
            </AppText>
          </View>
        )}

        <View style={styles.info}>
          <AppText variant="subtitle" numberOfLines={2}>
            {book.title}
          </AppText>
          <AppText variant="caption" color="textSecondary" numberOfLines={1}>
            {book.authorName ?? 'Không rõ tác giả'}
          </AppText>
          <AppText variant="caption" color="textSecondary" numberOfLines={1}>
            {book.categoryName ?? 'Không rõ thể loại'}
          </AppText>

          <View style={styles.footer}>
            <BookStatusBadge status={book.status} />
            <AppText variant="caption" color="textSecondary">
              Còn lại: {book.availableQuantity}
            </AppText>
          </View>
        </View>
      </Card>
    </Pressable>
  );
}

const styles = StyleSheet.create({
  pressed: {
    opacity: 0.85,
  },
  card: {
    flexDirection: 'row',
    gap: spacing.md,
    padding: spacing.md,
  },
  cover: {
    width: 64,
    height: 88,
    borderRadius: radius.sm,
    backgroundColor: colors.primarySurface,
  },
  coverPlaceholder: {
    alignItems: 'center',
    justifyContent: 'center',
  },
  info: {
    flex: 1,
    gap: spacing.xs,
  },
  footer: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'space-between',
    marginTop: spacing.xs,
    gap: spacing.sm,
  },
});
