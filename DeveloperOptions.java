package com.defract;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;

/* JADX INFO: loaded from: classes3.dex */
final class DeveloperOptions {
    private static final int INVALID = -2;
    private static final int LEGACY_MOCK_ONE = 6;
    private static final int LEGACY_MOCK_ZERO = 5;
    private static final int UNAVAILABLE = -1;

    private DeveloperOptions() {
    }

    static int stayAwake(Context context) {
        return global(context, "stay_on_while_plugged_in", 15);
    }

    static int developerMenu(Context context) {
        return global(context, "development_settings_enabled", 1);
    }

    static int usbDebugging(Context context) {
        return global(context, "adb_enabled", 1);
    }

    private static int global(Context context, String str, int i) {
        try {
            String string = Settings.Global.getString(context.getContentResolver(), str);
            if (string == null) {
                return -1;
            }
            int i2 = Integer.parseInt(string);
            if (i2 < 0 || i2 > i) {
                return -2;
            }
            return i2;
        } catch (NumberFormatException unused) {
            return -2;
        } catch (RuntimeException unused2) {
            return -1;
        }
    }

    static int mockLocation(Context context) {
        int iCheckOpNoThrow;
        try {
            if (Build.VERSION.SDK_INT < 23) {
                String string = Settings.Secure.getString(context.getContentResolver(), "mock_location");
                if (string == null) {
                    return -1;
                }
                if ("0".equals(string)) {
                    return 5;
                }
                return "1".equals(string) ? 6 : -2;
            }
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            String packageName = context.getPackageName();
            int iMyUid = Process.myUid();
            if (appOpsManager != null && packageName != null && !packageName.isEmpty() && context.getApplicationInfo().uid == iMyUid) {
                appOpsManager.checkPackage(iMyUid, packageName);
                if (Build.VERSION.SDK_INT >= 36) {
                    iCheckOpNoThrow = appOpsManager.checkOpRawNoThrow("android:mock_location", iMyUid, packageName, null);
                } else if (Build.VERSION.SDK_INT >= 29) {
                    iCheckOpNoThrow = appOpsManager.unsafeCheckOpRawNoThrow("android:mock_location", iMyUid, packageName);
                } else {
                    iCheckOpNoThrow = appOpsManager.checkOpNoThrow("android:mock_location", iMyUid, packageName);
                }
                if (iCheckOpNoThrow < 0 || iCheckOpNoThrow > 4) {
                    return -2;
                }
                return iCheckOpNoThrow;
            }
            return -1;
        } catch (RuntimeException unused) {
        }
    }
}
