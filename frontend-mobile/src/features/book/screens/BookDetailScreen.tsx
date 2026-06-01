// Màn hình chi tiết sách: thông tin đầy đủ + vị trí lưu trữ + nút "Đăng ký mượn".
import { Alert, Image, ScrollView, StyleSheet, View } from 'react-native';

import { AppButton, AppText, Card } from '@/components';
import { colors, radius, spacing } from '@/theme';

import { BookLocationView } from '../components/BookLocationView';
import { BookStatusBadge } from '../components/BookStatusBadge';
import { useBookDetail } from '../hooks/useBookDetail';
import { useBorrowRequest } from '../hooks/useBorrowRequest';
import { BOOK_STATUS } from '../types/book.types';
import type { BookDetailScreenProps } from '../types/navigation.types';

export function BookDetailScreen({ route }: BookDetailScreenProps) {
  const { bookId } = route.params;

  const bookQuery = useBookDetail(bookId);
  const borrowRequest = useBorrowRequest(bookId);

  const handleBorrow = () => {
    borrowRequest.mutate(undefined, {
      onSuccess: () => {
        Alert.alert('Thành công', 'Yêu cầu mượn sách đã được gửi. Vui lòng chờ thủ thư xác nhận.');
      },
      onError: () => {
        Alert.alert('Thất bại', 'Không gửi được yêu cầu mượn. Vui lòng thử lại.');
      },
    });
  };

  if (bookQuery.isLoading) {
    return (
      <View style={styles.stateContainer}>
        <AppText color="textSecondary">Đang tải chi tiết sách...</AppText>
      </View>
    );
  }

  if (bookQuery.isError || !bookQuery.data) {
    return (
      <View style={styles.stateContainer}>
        <AppText color="danger">Không tải được chi tiết sách.</AppText>
      </View>
    );
  }

  const book = bookQuery.data;
  const canBorrow = book.status === BOOK_STATUS.AVAILABLE && book.availableQuantity > 0;

  return (
    <ScrollView
      style={styles.container}
      contentContainerStyle={styles.content}
      keyboardShouldPersistTaps="handled"
    >
      <Card style={styles.headerCard}>
        {book.coverImageUrl ? (
          <Image source={{ uri: book.coverImageUrl }} style={styles.cover} resizeMode="cover" />
        ) : (
          <View style={[styles.cover, styles.coverPlaceholder]}>
            <AppText variant="caption" color="textSecondary">
              Không ảnh
            </AppText>
          </View>
        )}
        <View style={styles.headerInfo}>
          <AppText variant="title">{book.title}</AppText>
          <AppText variant="body" color="textSecondary">
            {book.author?.name ?? 'Không rõ tác giả'}
          </AppText>
          <BookStatusBadge status={book.status} />
        </View>
      </Card>

      <Card style={styles.sectionCard}>
        <InfoRow label="Thể loại" value={book.category?.name ?? 'Không rõ'} />
        <InfoRow label="Nhà xuất bản" value={book.publisher?.name ?? 'Không rõ'} />
        <InfoRow label="Số lượng còn lại" value={String(book.availableQuantity)} />
        <InfoRow label="Tổng số lượng" value={String(book.totalQuantity)} />
      </Card>

      <Card style={styles.sectionCard}>
        <AppText variant="subtitle">Mô tả</AppText>
        <AppText variant="body" color="textSecondary">
          {book.description || 'Chưa có mô tả.'}
        </AppText>
      </Card>

      <Card style={styles.sectionCard}>
        <AppText variant="subtitle">Vị trí lưu trữ</AppText>
        <BookLocationView locationId={book.locationId} />
      </Card>

      <View style={styles.borrowAction}>
        <AppButton
          title={canBorrow ? 'Đăng ký mượn' : 'Hết sách'}
          onPress={handleBorrow}
          loading={borrowRequest.isPending}
          disabled={!canBorrow}
        />
      </View>
    </ScrollView>
  );
}

function InfoRow({ label, value }: { label: string; value: string }) {
  return (
    <View style={styles.infoRow}>
      <AppText variant="caption" color="textSecondary" style={styles.infoLabel}>
        {label}
      </AppText>
      <AppText variant="body" style={styles.infoValue}>
        {value}
      </AppText>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: colors.background,
  },
  content: {
    padding: spacing.lg,
    gap: spacing.lg,
  },
  stateContainer: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: colors.background,
    padding: spacing.xl,
  },
  headerCard: {
    flexDirection: 'row',
    gap: spacing.lg,
  },
  cover: {
    width: 96,
    height: 132,
    borderRadius: radius.sm,
    backgroundColor: colors.primarySurface,
  },
  coverPlaceholder: {
    alignItems: 'center',
    justifyContent: 'center',
  },
  headerInfo: {
    flex: 1,
    gap: spacing.sm,
  },
  sectionCard: {
    gap: spacing.md,
  },
  infoRow: {
    flexDirection: 'row',
    alignItems: 'center',
  },
  infoLabel: {
    width: 120,
  },
  infoValue: {
    flex: 1,
  },
  borrowAction: {
    marginTop: spacing.sm,
  },
});
