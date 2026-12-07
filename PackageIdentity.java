package com.defract;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class PackageIdentity {
    static final int APPROVED = 3;
    static final int NAME_MISMATCH = 4;
    static final int NO_POLICY = 2;
    static final int NO_SIGNERS = 5;
    static final int SIGNER_MISMATCH = 6;

    private PackageIdentity() {
    }

    static int inspect(PackageManager packageManager, String str, String str2, SigningInfo signingInfo, boolean z, String str3, String[] strArr) {
        Signature[] apkContentsSigners;
        if (strArr.length == 0) {
            return 2;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArrUnhex = unhex(str3);
            messageDigest.update(bArrUnhex);
            messageDigest.update((byte) 0);
            byte[] bArrDigest = messageDigest.digest(str2.getBytes(StandardCharsets.UTF_8));
            String strHex = hex(bArrDigest);
            for (String str4 : strArr) {
                if (str4.startsWith(strHex)) {
                    if (z) {
                        apkContentsSigners = currentSigners(packageManager, str);
                    } else {
                        apkContentsSigners = signingInfo == null ? null : signingInfo.getApkContentsSigners();
                    }
                    if (apkContentsSigners != null && apkContentsSigners.length != 0) {
                        if (apkContentsSigners.length > 8) {
                            return 6;
                        }
                        int length = apkContentsSigners.length;
                        String[] strArr2 = new String[length];
                        for (int i = 0; i < apkContentsSigners.length; i++) {
                            byte[] bArrFingerprint = ShieldRuntime.fingerprint(apkContentsSigners[i]);
                            if (bArrFingerprint == null) {
                                return 5;
                            }
                            strArr2[i] = hex(bArrFingerprint);
                        }
                        Arrays.sort(strArr2);
                        messageDigest.update(bArrUnhex);
                        messageDigest.update((byte) 1);
                        messageDigest.update(bArrDigest);
                        for (int i2 = 0; i2 < length; i2++) {
                            messageDigest.update(unhex(strArr2[i2]));
                        }
                        String str5 = strHex + hex(messageDigest.digest());
                        for (String str6 : strArr) {
                            if (str5.equals(str6)) {
                                return 3;
                            }
                        }
                        return 6;
                    }
                    return 5;
                }
            }
            return 4;
        } catch (PackageManager.NameNotFoundException | SecurityException | NoSuchAlgorithmException unused) {
            return 5;
        }
    }

    private static Signature[] currentSigners(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        if (Build.VERSION.SDK_INT < 28) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
        SigningInfo signingInfo = packageManager.getPackageInfo(str, 134217728).signingInfo;
        if (signingInfo == null) {
            return null;
        }
        return signingInfo.getApkContentsSigners();
    }

    private static String hex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append("0123456789abcdef".charAt((b & 255) >> 4));
            sb.append("0123456789abcdef".charAt(b & 15));
        }
        return sb.toString();
    }

    private static byte[] unhex(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (Character.digit(str.charAt(i2 + 1), 16) | (Character.digit(str.charAt(i2), 16) << 4));
        }
        return bArr;
    }
}
