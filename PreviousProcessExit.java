package com.defract;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import io.flutter.embedding.android.KeyboardMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class PreviousProcessExit {
    private static final int LIMIT = -3;
    private static final int MAX_RECORDS = 256;
    private static final int NO_RECORD = -1;
    private static final int UNAVAILABLE = -2;

    /* JADX INFO: Access modifiers changed from: private */
    public static long encode(int i, int i2) {
        return (((long) i) & KeyboardMap.kValueMask) | (((long) i2) << 32);
    }

    private PreviousProcessExit() {
    }

    static long inspect(Context context, String str, int i) {
        if (Build.VERSION.SDK_INT < 30 || str == null || str.isEmpty() || i < 0) {
            return encode(-2, 0);
        }
        return Api30.inspect(context, str, i);
    }

    private static final class Api30 {
        private Api30() {
        }

        static long inspect(Context context, String str, int i) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
                String processName = Application.getProcessName();
                if (activityManager != null && processName != null && !processName.isEmpty()) {
                    List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(str, 0, 256);
                    if (historicalProcessExitReasons == null) {
                        return PreviousProcessExit.encode(-2, 0);
                    }
                    for (int i2 = 0; i2 < Math.min(historicalProcessExitReasons.size(), 256); i2++) {
                        ApplicationExitInfo applicationExitInfo = historicalProcessExitReasons.get(i2);
                        if (applicationExitInfo != null && applicationExitInfo.getProcessName() != null) {
                            if (applicationExitInfo.getPackageUid() == i && processName.equals(applicationExitInfo.getProcessName())) {
                                int reason = applicationExitInfo.getReason();
                                return reason < 0 ? PreviousProcessExit.encode(-2, 0) : PreviousProcessExit.encode(reason, applicationExitInfo.getStatus());
                            }
                        }
                        return PreviousProcessExit.encode(-2, 0);
                    }
                    return PreviousProcessExit.encode(historicalProcessExitReasons.size() >= 256 ? -3 : -1, 0);
                }
                return PreviousProcessExit.encode(-2, 0);
            } catch (RuntimeException unused) {
                return PreviousProcessExit.encode(-2, 0);
            }
        }
    }
}
