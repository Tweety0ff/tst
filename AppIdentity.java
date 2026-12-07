package com.defract;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
final class AppIdentity {
    private static final int APPLICATION_NAME = 2;
    private static final int APPLICATION_PATH = 32;
    private static final int APP_DATA_OWNER = 512;
    private static final int APP_DEBUGGABLE = 2048;
    private static final int CONTEXT_DATA_PATH = 128;
    private static final int INSTALLED_DATA_OWNER = 1024;
    private static final int INSTALLED_DATA_PATH = 256;
    private static final int INSTALLED_DEBUGGABLE = 4096;
    private static final int INSTALLED_NAME = 4;
    private static final int INSTALLED_PATH = 64;
    private static final int INSTALLED_UID = 8;
    private static final int PROCESS_UID = 16;
    int compared;
    int different;

    private AppIdentity() {
    }

    static byte[] fingerprint(String str) {
        if (!present(str)) {
            return null;
        }
        try {
            return MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    static AppIdentity inspect(String str, String str2, ApplicationInfo applicationInfo, PackageInfo packageInfo, int i) {
        AppIdentity appIdentity = new AppIdentity();
        if (packageInfo != null) {
            appIdentity.name(4, str, packageInfo.packageName);
        }
        if (applicationInfo != null) {
            appIdentity.name(2, str, applicationInfo.packageName);
            if (applicationInfo.uid >= 0 && i >= 0) {
                appIdentity.compare(16, applicationInfo.uid == i);
            }
            appIdentity.path(32, str2, applicationInfo.sourceDir);
            appIdentity.compare(APP_DEBUGGABLE, (applicationInfo.flags & 2) == 0);
        }
        ApplicationInfo applicationInfo2 = packageInfo == null ? null : packageInfo.applicationInfo;
        if (applicationInfo2 != null) {
            appIdentity.path(64, str2, applicationInfo2.sourceDir);
            appIdentity.compare(4096, (applicationInfo2.flags & 2) == 0);
            if (applicationInfo != null && applicationInfo.uid >= 0 && applicationInfo2.uid >= 0) {
                appIdentity.compare(8, applicationInfo.uid == applicationInfo2.uid);
            }
        }
        return appIdentity;
    }

    void inspectDataDirectory(Context context, ApplicationInfo applicationInfo, PackageInfo packageInfo) {
        File dataDir;
        boolean zIsDeviceProtectedStorage = false;
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                zIsDeviceProtectedStorage = context.isDeviceProtectedStorage();
                dataDir = context.getDataDir();
            } catch (RuntimeException unused) {
                dataDir = null;
            }
        } else {
            dataDir = null;
        }
        ApplicationInfo applicationInfo2 = packageInfo != null ? packageInfo.applicationInfo : null;
        String strDataPath = dataPath(applicationInfo, zIsDeviceProtectedStorage);
        String strDataPath2 = dataPath(applicationInfo2, zIsDeviceProtectedStorage);
        String path = dataDir == null ? strDataPath : dataDir.getPath();
        StructStat structStatStat = stat(path);
        if (dataDir != null) {
            compareDirectories(128, structStatStat, readPath(strDataPath, path, structStatStat));
        }
        StructStat path2 = readPath(strDataPath2, path, structStatStat);
        compareDirectories(256, structStatStat, path2);
        compareOwner(512, structStatStat, applicationInfo);
        compareOwner(1024, path2, applicationInfo2);
    }

    private static String dataPath(ApplicationInfo applicationInfo, boolean z) {
        if (applicationInfo == null) {
            return null;
        }
        return z ? applicationInfo.deviceProtectedDataDir : applicationInfo.dataDir;
    }

    private static StructStat readPath(String str, String str2, StructStat structStat) {
        if (str == null) {
            return null;
        }
        return str.equals(str2) ? structStat : stat(str);
    }

    private static StructStat stat(String str) {
        if (str != null && str.startsWith("/")) {
            try {
                return Os.stat(str);
            } catch (ErrnoException | SecurityException unused) {
            }
        }
        return null;
    }

    private void compareDirectories(int i, StructStat structStat, StructStat structStat2) {
        if (structStat == null || structStat2 == null) {
            return;
        }
        compare(i, OsConstants.S_ISDIR(structStat.st_mode) && OsConstants.S_ISDIR(structStat2.st_mode) && structStat.st_dev == structStat2.st_dev && structStat.st_ino == structStat2.st_ino);
    }

    private void compareOwner(int i, StructStat structStat, ApplicationInfo applicationInfo) {
        if (structStat == null || applicationInfo == null || applicationInfo.uid < 0) {
            return;
        }
        compare(i, OsConstants.S_ISDIR(structStat.st_mode) && structStat.st_uid == applicationInfo.uid);
    }

    private static boolean present(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    private void name(int i, String str, String str2) {
        if (present(str) && present(str2)) {
            compare(i, str.equals(str2));
        }
    }

    private void path(int i, String str, String str2) {
        if (present(str) && present(str2)) {
            boolean z = true;
            if (str.equals(str2)) {
                compare(i, true);
                return;
            }
            try {
                StructStat structStatStat = Os.stat(str);
                StructStat structStatStat2 = Os.stat(str2);
                if (structStatStat.st_dev != structStatStat2.st_dev || structStatStat.st_ino != structStatStat2.st_ino) {
                    z = false;
                }
                compare(i, z);
            } catch (ErrnoException | SecurityException unused) {
            }
        }
    }

    private void compare(int i, boolean z) {
        this.compared |= i;
        if (z) {
            return;
        }
        this.different = i | this.different;
    }
}
