package com.defract;

import android.content.Context;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.content.pm.SigningInfo;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
final class InstallSource {
    private static final int MISMATCH = 4;
    private static final int NO_NAME = 1;
    private static final int UNAVAILABLE = 0;

    private static int category(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 5;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    return 0;
                }
            }
        }
        return i2;
    }

    private InstallSource() {
    }

    static int inspect(Context context, String str) {
        if (str != null && !str.isEmpty()) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (Build.VERSION.SDK_INT < 30) {
                    return inspectRole(packageManager, packageManager.getInstallerPackageName(str), null, true);
                }
                InstallSourceInfo installSourceInfo = packageManager.getInstallSourceInfo(str);
                int iInspectRole = inspectRole(packageManager, installSourceInfo.getInstallingPackageName(), null, true);
                int iInspectRole2 = inspectRole(packageManager, installSourceInfo.getInitiatingPackageName(), installSourceInfo.getInitiatingPackageSigningInfo(), false);
                String originatingPackageName = installSourceInfo.getOriginatingPackageName();
                return ((originatingPackageName == null ? 0 : inspectRole(packageManager, originatingPackageName, null, true)) << 6) | (iInspectRole2 << 3) | iInspectRole | ((Build.VERSION.SDK_INT >= 33 ? category(installSourceInfo.getPackageSource()) : 0) << 9);
            } catch (PackageManager.NameNotFoundException | IllegalArgumentException | SecurityException unused) {
            }
        }
        return 0;
    }

    private static int inspectRole(PackageManager packageManager, String str, SigningInfo signingInfo, boolean z) {
        if (str == null || str.isEmpty()) {
            return 1;
        }
        int iInspect = PackageIdentity.inspect(packageManager, str, str, signingInfo, z, "af570b728609b2678f3a8b63b6ab0fece4d740caef190d652f00999d111f55e2", SecureLogBuild.INSTALLERS);
        if (iInspect == 6) {
            return 4;
        }
        return iInspect;
    }
}
