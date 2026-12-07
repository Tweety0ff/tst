package com.defract;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Process;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class ShieldRuntime {
    private static boolean loaded;
    private static boolean signerObserved;

    private static native boolean initialize(int i, byte[] bArr, int i2, int i3, int i4, byte[] bArr2, int i5, int i6, int i7, int i8, long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void recordArchive(int i, byte[] bArr, int i2, int i3);

    private ShieldRuntime() {
    }

    static void load(String str) {
        load(str, null);
    }

    static synchronized void load(String str, Context context) {
        boolean z = loaded;
        if (z && (context == null || signerObserved)) {
            return;
        }
        if (!z) {
            System.loadLibrary(str);
        }
        if (context == null) {
            initialize(-1, null, -1, 0, -1, null, 0, 0, UserProfile.inspect(null, true), 0, 0L);
        } else {
            if (initializeWithSigner(context, !loaded)) {
                ApkArchive.start(context, new ApkArchive.Observer() { // from class: com.defract.ShieldRuntime.0
                    @Override // com.defract.ApkArchive.Observer
                    public final void record(int i, byte[] bArr, int i2, int i3) {
                        ShieldRuntime.recordArchive(i, bArr, i2, i3);
                    }
                });
            }
            signerObserved = true;
        }
        loaded = true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    private static boolean initializeWithSigner(Context context, boolean z) {
        String packageName;
        ApplicationInfo applicationInfo;
        PackageInfo packageInfo;
        int iSplitCount;
        int iSigningScheme;
        int iSigningHistory;
        byte[] bArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        byte[] bArr2;
        int i6 = 0;
        String packageCodePath = null;
        try {
            packageName = context.getPackageName();
            try {
                applicationInfo = context.getApplicationInfo();
                try {
                    packageInfo = (packageName == null || packageName.isEmpty()) ? null : context.getPackageManager().getPackageInfo(packageName, Build.VERSION.SDK_INT >= 28 ? 134217728 : 64);
                    if (packageInfo != null) {
                        try {
                            iSplitCount = splitCount(packageInfo, applicationInfo);
                            try {
                                iSigningScheme = signingScheme(packageInfo);
                                try {
                                    iSigningHistory = signingHistory(packageInfo);
                                    try {
                                        Signature[] signatureArrCurrentSigners = currentSigners(packageInfo);
                                        int length = signatureArrCurrentSigners == null ? 0 : signatureArrCurrentSigners.length;
                                        if (length == 1) {
                                            byte[] bArrFingerprint = fingerprint(signatureArrCurrentSigners[0]);
                                            i4 = iSigningHistory;
                                            i5 = iSplitCount;
                                            bArr2 = bArrFingerprint;
                                            i6 = length;
                                        } else {
                                            i4 = iSigningHistory;
                                            i6 = length;
                                            i5 = iSplitCount;
                                            bArr2 = null;
                                        }
                                    } catch (PackageManager.NameNotFoundException | SecurityException | NoSuchAlgorithmException unused) {
                                        bArr = null;
                                        i = iSplitCount;
                                        i2 = iSigningHistory;
                                        i3 = 0;
                                    }
                                } catch (PackageManager.NameNotFoundException | SecurityException | NoSuchAlgorithmException unused2) {
                                    iSigningHistory = -1;
                                    bArr = null;
                                    i = iSplitCount;
                                    i2 = iSigningHistory;
                                    i3 = 0;
                                    int i7 = iSigningScheme;
                                    packageCodePath = context.getPackageCodePath();
                                    AppIdentity appIdentityInspect = AppIdentity.inspect(packageName, packageCodePath, applicationInfo, packageInfo, Process.myUid());
                                    appIdentityInspect.inspectDataDirectory(context, applicationInfo, packageInfo);
                                    return initialize(i3, bArr, i, i7, i2, AppIdentity.fingerprint(packageName), appIdentityInspect.compared, appIdentityInspect.different, UserProfile.inspect(context, z), InstallSource.inspect(context, packageName), PreviousProcessExit.inspect(context, packageName, applicationInfo != null ? applicationInfo.uid : -1));
                                }
                            } catch (PackageManager.NameNotFoundException | SecurityException | NoSuchAlgorithmException unused3) {
                                iSigningScheme = 0;
                                iSigningHistory = -1;
                                bArr = null;
                                i = iSplitCount;
                                i2 = iSigningHistory;
                                i3 = 0;
                                int i8 = iSigningScheme;
                                packageCodePath = context.getPackageCodePath();
                                AppIdentity appIdentityInspect2 = AppIdentity.inspect(packageName, packageCodePath, applicationInfo, packageInfo, Process.myUid());
                                appIdentityInspect2.inspectDataDirectory(context, applicationInfo, packageInfo);
                                return initialize(i3, bArr, i, i8, i2, AppIdentity.fingerprint(packageName), appIdentityInspect2.compared, appIdentityInspect2.different, UserProfile.inspect(context, z), InstallSource.inspect(context, packageName), PreviousProcessExit.inspect(context, packageName, applicationInfo != null ? applicationInfo.uid : -1));
                            }
                        } catch (PackageManager.NameNotFoundException | SecurityException | NoSuchAlgorithmException unused4) {
                            iSplitCount = -1;
                            iSigningScheme = 0;
                            iSigningHistory = -1;
                            bArr = null;
                            i = iSplitCount;
                            i2 = iSigningHistory;
                            i3 = 0;
                            int i9 = iSigningScheme;
                            packageCodePath = context.getPackageCodePath();
                            AppIdentity appIdentityInspect3 = AppIdentity.inspect(packageName, packageCodePath, applicationInfo, packageInfo, Process.myUid());
                            appIdentityInspect3.inspectDataDirectory(context, applicationInfo, packageInfo);
                            return initialize(i3, bArr, i, i9, i2, AppIdentity.fingerprint(packageName), appIdentityInspect3.compared, appIdentityInspect3.different, UserProfile.inspect(context, z), InstallSource.inspect(context, packageName), PreviousProcessExit.inspect(context, packageName, applicationInfo != null ? applicationInfo.uid : -1));
                        }
                    } else {
                        bArr2 = null;
                        iSigningScheme = 0;
                        i5 = -1;
                        i4 = -1;
                    }
                    bArr = bArr2;
                    i = i5;
                    i2 = i4;
                    i3 = i6;
                } catch (PackageManager.NameNotFoundException | SecurityException | NoSuchAlgorithmException unused5) {
                    packageInfo = null;
                }
            } catch (PackageManager.NameNotFoundException | SecurityException | NoSuchAlgorithmException unused6) {
                applicationInfo = null;
                packageInfo = applicationInfo;
                iSplitCount = -1;
                iSigningScheme = 0;
                iSigningHistory = -1;
                bArr = null;
                i = iSplitCount;
                i2 = iSigningHistory;
                i3 = 0;
                int i10 = iSigningScheme;
                packageCodePath = context.getPackageCodePath();
                AppIdentity appIdentityInspect4 = AppIdentity.inspect(packageName, packageCodePath, applicationInfo, packageInfo, Process.myUid());
                appIdentityInspect4.inspectDataDirectory(context, applicationInfo, packageInfo);
                return initialize(i3, bArr, i, i10, i2, AppIdentity.fingerprint(packageName), appIdentityInspect4.compared, appIdentityInspect4.different, UserProfile.inspect(context, z), InstallSource.inspect(context, packageName), PreviousProcessExit.inspect(context, packageName, applicationInfo != null ? applicationInfo.uid : -1));
            }
        } catch (PackageManager.NameNotFoundException | SecurityException | NoSuchAlgorithmException unused7) {
            packageName = null;
            applicationInfo = null;
        }
        int i11 = iSigningScheme;
        try {
            packageCodePath = context.getPackageCodePath();
        } catch (SecurityException unused8) {
        }
        AppIdentity appIdentityInspect5 = AppIdentity.inspect(packageName, packageCodePath, applicationInfo, packageInfo, Process.myUid());
        appIdentityInspect5.inspectDataDirectory(context, applicationInfo, packageInfo);
        return initialize(i3, bArr, i, i11, i2, AppIdentity.fingerprint(packageName), appIdentityInspect5.compared, appIdentityInspect5.different, UserProfile.inspect(context, z), InstallSource.inspect(context, packageName), PreviousProcessExit.inspect(context, packageName, applicationInfo != null ? applicationInfo.uid : -1));
    }

    private static int splitCount(PackageInfo packageInfo, ApplicationInfo applicationInfo) {
        if (packageInfo.applicationInfo != null && applicationInfo != null) {
            String[] strArr = packageInfo.applicationInfo.splitSourceDirs;
            String[] strArr2 = applicationInfo.splitSourceDirs;
            int length = packageInfo.splitNames == null ? 0 : packageInfo.splitNames.length;
            if (length == 0) {
                return ((strArr == null || strArr.length == 0) && (strArr2 == null || strArr2.length == 0)) ? 0 : -1;
            }
            if (strArr != null && strArr.length == length && Arrays.equals(strArr, strArr2)) {
                return length;
            }
        }
        return -1;
    }

    static Signature[] currentSigners(PackageInfo packageInfo) {
        if (Build.VERSION.SDK_INT < 28) {
            return packageInfo.signatures;
        }
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo == null) {
            return null;
        }
        if (signingInfo.hasMultipleSigners()) {
            return signingInfo.getApkContentsSigners();
        }
        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
        if (signingCertificateHistory == null || signingCertificateHistory.length == 0) {
            return null;
        }
        return new Signature[]{signingCertificateHistory[signingCertificateHistory.length - 1]};
    }

    static byte[] fingerprint(Signature signature) throws NoSuchAlgorithmException {
        if (signature == null) {
            return null;
        }
        return MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
    }

    static int signingScheme(PackageInfo packageInfo) {
        if (Build.VERSION.SDK_INT < 35 || packageInfo.signingInfo == null) {
            return 0;
        }
        return packageInfo.signingInfo.getSchemeVersion();
    }

    static int signingHistory(PackageInfo packageInfo) {
        if (Build.VERSION.SDK_INT < 28 || packageInfo.signingInfo == null || packageInfo.signingInfo.hasMultipleSigners()) {
            return -1;
        }
        return packageInfo.signingInfo.hasPastSigningCertificates() ? 1 : 0;
    }
}
