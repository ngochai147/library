// Màn hình thông tin cá nhân của sinh viên.
import { useNavigation } from '@react-navigation/native';
import type { NativeStackNavigationProp } from '@react-navigation/native-stack';
import {
  ActivityIndicator,
  ScrollView,
  StyleSheet,
  View,
} from 'react-native';

import { AppButton, AppText, Card } from '@/components';
import { useAuthStore } from '@/features/auth/store/auth.store';
import { colors, radius, spacing } from '@/theme';
import { formatDate } from '@/utils/format.utils';

import { ProfileInfoRow } from '../components/ProfileInfoRow';
import { useProfile } from '../hooks/useProfile';
import type { ProfileStackParamList } from '../navigation/ProfileNavigator';

type ProfileScreenNavigation = NativeStackNavigationProp<ProfileStackParamList, 'ProfileHome'>;

export function ProfileScreen() {
  const navigation = useNavigation<ProfileScreenNavigation>();
  const signOut = useAuthStore((state) => state.signOut);
  const { data: profile, isLoading, isError, refetch } = useProfile();

  const handleEditProfile = () => {
    navigation.navigate('EditProfile');
  };

  const handleViewBorrowHistory = () => {
    navigation.navigate('BorrowHistory');
  };

  const handleSignOut = () => {
    void signOut();
  };

  if (isLoading) {
    return (
      <View style={styles.centered}>
        <ActivityIndicator color={colors.primary} />
      </View>
    );
  }

  if (isError || !profile) {
    return (
      <View style={styles.centered}>
        <AppText variant="body" color="textSecondary">
          Không tải được thông tin cá nhân.
        </AppText>
        <AppButton title="Thử lại" variant="outline" fullWidth={false} onPress={() => refetch()} />
      </View>
    );
  }

  const initial = profile.fullName.trim().charAt(0).toUpperCase();

  return (
    <ScrollView
      style={styles.screen}
      contentContainerStyle={styles.content}
      showsVerticalScrollIndicator={false}
    >
      <Card style={styles.headerCard}>
        <View style={styles.avatar}>
          <AppText variant="title" color="white">
            {initial}
          </AppText>
        </View>
        <AppText variant="subtitle" color="textPrimary">
          {profile.fullName}
        </AppText>
        <AppText variant="caption" color="textSecondary">
          {profile.email}
        </AppText>
      </Card>

      <Card>
        <AppText variant="subtitle" color="textPrimary" style={styles.sectionTitle}>
          Thông tin cá nhân
        </AppText>
        <ProfileInfoRow label="Mã sinh viên" value={profile.studentCode ?? undefined} />
        <ProfileInfoRow label="Họ và tên" value={profile.fullName} />
        <ProfileInfoRow label="Tên đăng nhập" value={profile.username} />
        <ProfileInfoRow label="Email" value={profile.email} />
        <ProfileInfoRow
          label="Ngày tạo tài khoản"
          value={profile.createdAt ? formatDate(profile.createdAt) : undefined}
        />
      </Card>

      <View style={styles.actions}>
        <AppButton title="Chỉnh sửa thông tin" onPress={handleEditProfile} />
        <AppButton
          title="Lịch sử mượn trả"
          variant="secondary"
          onPress={handleViewBorrowHistory}
        />
        <AppButton title="Đăng xuất" variant="outline" onPress={handleSignOut} />
      </View>
    </ScrollView>
  );
}

const styles = StyleSheet.create({
  screen: {
    flex: 1,
    backgroundColor: colors.background,
  },
  content: {
    padding: spacing.lg,
    gap: spacing.lg,
  },
  centered: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    gap: spacing.md,
    padding: spacing.xl,
    backgroundColor: colors.background,
  },
  headerCard: {
    alignItems: 'center',
    gap: spacing.xs,
  },
  avatar: {
    width: 72,
    height: 72,
    borderRadius: radius.pill,
    backgroundColor: colors.primary,
    alignItems: 'center',
    justifyContent: 'center',
    marginBottom: spacing.sm,
  },
  sectionTitle: {
    marginBottom: spacing.sm,
  },
  actions: {
    gap: spacing.md,
  },
});
