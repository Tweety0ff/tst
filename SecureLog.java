package com.defract;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Comparator;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
final class SecureLog {
    private static boolean runOpen;

    private static native boolean activate(String str, byte[] bArr);

    static native boolean enabled(String str);

    private static native void overlayTouches(int i, int i2, int i3, int i4);

    static native void recordAccessibilityServices(long j);

    static native void recordDeveloperOptions(int i, int i2, int i3, int i4);

    static native void recordJavaDebugger(int i);

    static native void recordKeyboard(int i);

    private static native byte[] request(String str);

    static native boolean start(String str);

    static native void stop();

    private SecureLog() {
    }

    static void recordOverlayTouches(int i, int i2, int i3, int i4) {
        if (runOpen) {
            overlayTouches(i, i2, i3, i4);
        }
    }

    static void begin(Activity activity) {
        if (runOpen) {
            return;
        }
        runOpen = start(directory(activity).getAbsolutePath());
    }

    static void end(Activity activity) {
        if (activity.isChangingConfigurations()) {
            return;
        }
        stop();
        runOpen = false;
    }

    static File directory(Context context) {
        return new File(context.getFilesDir(), "secure_log");
    }

    static void show(Activity activity) {
        activity.startActivity(new Intent("com.defract.securelog.OPEN").setClassName(activity, "com.defract.SecureLogActivity"));
    }

    static String createRequest(Context context) {
        byte[] bArrRequest;
        File fileDirectory = directory(context);
        if ((!fileDirectory.exists() && !fileDirectory.mkdir()) || (bArrRequest = request(fileDirectory.getAbsolutePath())) == null) {
            return null;
        }
        stop();
        runOpen = false;
        return Base64.encodeToString(bArrRequest, 2);
    }

    static boolean activateCode(Context context, String str) {
        if (str.length() > 512) {
            return false;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.trim(), 0);
            return bArrDecode.length == 192 && activate(directory(context).getAbsolutePath(), bArrDecode);
        } catch (IllegalArgumentException unused) {
        }
    }

    static File[] runs(Context context) {
        File[] fileArrListFiles = directory(context).listFiles(new FileFilter() { // from class: com.defract.SecureLog.0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return SecureLog.lambda$runs$0(file);
            }
        });
        if (fileArrListFiles == null) {
            return new File[0];
        }
        Arrays.sort(fileArrListFiles, new Comparator() { // from class: com.defract.SecureLog.1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SecureLog.lambda$runs$1((File) obj, (File) obj2);
            }
        });
        return fileArrListFiles;
    }

    static /* synthetic */ boolean lambda$runs$0(File file) {
        return file.isFile() && file.getName().matches("[0-9]{20}-[0-9]{20}-[a-f0-9]{32}\\.dflog");
    }

    static /* synthetic */ int lambda$runs$1(File file, File file2) {
        return file2.getName().compareTo(file.getName());
    }

    static void export(Context context, File file, Uri uri) throws IOException {
        if (!directory(context).getCanonicalFile().equals(file.getCanonicalFile().getParentFile()) || !file.isFile()) {
            throw new IOException("Not a local run");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
            try {
                if (outputStreamOpenOutputStream == null) {
                    throw new IOException("No output stream");
                }
                long size = fileInputStream.getChannel().size();
                byte[] bArr = new byte[Segment.SIZE];
                while (size > 0) {
                    int i = fileInputStream.read(bArr, 0, (int) Math.min(PlaybackStateCompat.ACTION_PLAY_FROM_URI, size));
                    if (i < 0) {
                        throw new IOException("Run shortened during export");
                    }
                    outputStreamOpenOutputStream.write(bArr, 0, i);
                    size -= (long) i;
                }
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.close();
                }
                fileInputStream.close();
            } catch (Throwable th) {
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                fileInputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
