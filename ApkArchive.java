package com.defract;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
final class ApkArchive {
    private static final int DIFFERENT_PACKAGE = -2;
    private static final int SIGNATURE_REJECTED = -1;
    private static final int STRUCTURE_REJECTED = -3;
    private static final int UNAVAILABLE = 0;

    interface Observer {
        void record(int i, byte[] bArr, int i2, int i3);
    }

    private ApkArchive() {
    }

    static void start(final Context context, final Observer observer) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        try {
            new Thread(new Runnable() { // from class: com.defract.ApkArchive.0
                @Override // java.lang.Runnable
                public final void run() {
                    ApkArchive.lambda$start$0(context, observer);
                }
            }, "Defract APK verification").start();
        } catch (SecurityException unused) {
            observer.record(0, null, 0, -1);
        }
    }

    static /* synthetic */ void lambda$start$0(Context context, Observer observer) {
        try {
            Process.setThreadPriority(10);
            inspect(context, observer);
        } catch (ErrnoException | IOException | SecurityException | UnsupportedOperationException | NoSuchAlgorithmException unused) {
            observer.record(0, null, 0, -1);
        }
    }

    private static void inspect(Context context, Observer observer) throws NoSuchAlgorithmException, IOException, ErrnoException {
        String str = context.getApplicationInfo().sourceDir;
        if (str == null) {
            observer.record(0, null, 0, -1);
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        int i = Build.VERSION.SDK_INT >= 28 ? 134217792 : 64;
        FileInputStream fileInputStream = new FileInputStream(str);
        try {
            StructStat structStatFstat = Os.fstat(fileInputStream.getFD());
            if (OsConstants.S_ISREG(structStatFstat.st_mode) && structStatFstat.st_size > 0) {
                if (ApkArchiveLayout.inspect(fileInputStream.getChannel(), structStatFstat.st_size) == ApkArchiveLayout.Result.REJECTED) {
                    observer.record(stable(fileInputStream, str, structStatFstat) ? -3 : 0, null, 0, -1);
                    fileInputStream.close();
                    return;
                }
                PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str, i);
                PackageInfo packageArchiveInfo2 = packageArchiveInfo == null ? packageManager.getPackageArchiveInfo(str, 0) : packageArchiveInfo;
                if (!stable(fileInputStream, str, structStatFstat) || packageArchiveInfo2 == null) {
                    observer.record(0, null, 0, -1);
                } else if (!context.getPackageName().equals(packageArchiveInfo2.packageName)) {
                    observer.record(-2, null, 0, -1);
                } else if (packageArchiveInfo == null) {
                    observer.record(-1, null, 0, -1);
                } else {
                    Signature[] signatureArrCurrentSigners = ShieldRuntime.currentSigners(packageArchiveInfo);
                    int length = signatureArrCurrentSigners == null ? 0 : signatureArrCurrentSigners.length;
                    observer.record(length, length == 1 ? ShieldRuntime.fingerprint(signatureArrCurrentSigners[0]) : null, ShieldRuntime.signingScheme(packageArchiveInfo), ShieldRuntime.signingHistory(packageArchiveInfo));
                }
                fileInputStream.close();
                return;
            }
            observer.record(0, null, 0, -1);
            fileInputStream.close();
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static boolean stable(FileInputStream fileInputStream, String str, StructStat structStat) throws IOException, ErrnoException {
        return unchanged(structStat, Os.fstat(fileInputStream.getFD())) && unchanged(structStat, Os.stat(str));
    }

    private static boolean unchanged(StructStat structStat, StructStat structStat2) {
        return structStat.st_dev == structStat2.st_dev && structStat.st_ino == structStat2.st_ino && structStat.st_size == structStat2.st_size && structStat.st_mtime == structStat2.st_mtime && structStat.st_ctime == structStat2.st_ctime;
    }
}
