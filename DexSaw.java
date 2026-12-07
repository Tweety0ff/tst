package com.defract;

/* JADX INFO: loaded from: classes3.dex */
public final class DexSaw {
    /* JADX INFO: renamed from: i */
    public static native int m2982i(long j, int i, int i2, int i3, int i4);

    public static void ready() {
    }

    private static native String string(long j);

    static {
        ShieldRuntime.load("talefract");
    }

    private DexSaw() {
    }

    /* JADX INFO: renamed from: z */
    public static boolean m2984z(long j, int i, int i2, int i3, int i4) {
        return m2982i(j, i, i2, i3, i4) != 0;
    }

    /* JADX INFO: renamed from: b */
    public static byte m2979b(long j, int i, int i2, int i3, int i4) {
        return (byte) m2982i(j, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: c */
    public static char m2980c(long j, int i, int i2, int i3, int i4) {
        return (char) m2982i(j, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: h */
    public static short m2981h(long j, int i, int i2, int i3, int i4) {
        return (short) m2982i(j, i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: s */
    public static String m2983s(long j) {
        return string(j).intern();
    }
}
