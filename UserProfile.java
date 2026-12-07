package com.defract;

import android.content.Context;
import android.content.pm.LauncherApps;
import android.content.pm.LauncherUserInfo;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class UserProfile {
    private static final int HEADLESS_SYSTEM_USER = 16;
    private static final int ISOLATED = 8;
    private static final int MANAGED_PROFILE = 2;
    private static final int PRIVATE_PROFILE = 32;
    private static final int PROFILE = 4;
    private static final int SYSTEM_USER = 1;
    private static final int VALUE_SHIFT = 16;

    private interface Observation {
        boolean read();
    }

    private UserProfile() {
    }

    static int inspect(Context context, boolean z) {
        int i = Build.VERSION.SDK_INT;
        int i2 = (!z || i < 28) ? 0 : read(8, new Observation() { // from class: com.defract.UserProfile.0
            @Override // com.defract.UserProfile.Observation
            public final boolean read() {
                return Process.isIsolated();
            }
        });
        if (context != null && i >= 23) {
            if (i >= 31) {
                i2 |= read(16, new Observation() { // from class: com.defract.UserProfile.1
                    @Override // com.defract.UserProfile.Observation
                    public final boolean read() {
                        return UserManager.isHeadlessSystemUserMode();
                    }
                });
            }
            try {
                final UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
                if (userManager != null) {
                    Objects.requireNonNull(userManager);
                    i2 |= read(1, new Observation() { // from class: com.defract.UserProfile.2
                        @Override // com.defract.UserProfile.Observation
                        public final boolean read() {
                            return userManager.isSystemUser();
                        }
                    });
                    if (i >= 30) {
                        Objects.requireNonNull(userManager);
                        i2 |= read(2, new Observation() { // from class: com.defract.UserProfile.3
                            @Override // com.defract.UserProfile.Observation
                            public final boolean read() {
                                return userManager.isManagedProfile();
                            }
                        });
                    }
                    if (i >= 33) {
                        Objects.requireNonNull(userManager);
                        i2 |= read(4, new Observation() { // from class: com.defract.UserProfile.4
                            @Override // com.defract.UserProfile.Observation
                            public final boolean read() {
                                return userManager.isProfile();
                            }
                        });
                    }
                    if (i >= 35 && (i2 & 4) != 0) {
                        int i3 = i2 >>> 16;
                        return (((i3 & 4) == 0 || (i3 & 2) != 0) ? 32 : readOwnProfileType(context)) | i2;
                    }
                }
            } catch (IllegalStateException | SecurityException unused) {
            }
        }
        return i2;
    }

    private static int readOwnProfileType(Context context) {
        try {
            LauncherApps launcherApps = (LauncherApps) context.getSystemService(LauncherApps.class);
            if (launcherApps == null) {
                return 0;
            }
            LauncherUserInfo launcherUserInfo = launcherApps.getLauncherUserInfo(Process.myUserHandle());
            String userType = launcherUserInfo == null ? null : launcherUserInfo.getUserType();
            if (userType == null) {
                return 0;
            }
            return ("android.os.usertype.profile.PRIVATE".equals(userType) ? 2097152 : 0) | 32;
        } catch (IllegalStateException | SecurityException unused) {
            return 0;
        }
    }

    private static int read(int i, Observation observation) {
        try {
            return i | (observation.read() ? i << 16 : 0);
        } catch (IllegalStateException | SecurityException unused) {
            return 0;
        }
    }
}
