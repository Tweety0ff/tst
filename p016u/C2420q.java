package p016u;

import java.io.IOException;

/* JADX INFO: renamed from: u.q */
/* JADX INFO: loaded from: classes2.dex */
public class C2420q {

    /* JADX INFO: renamed from: a */
    private static boolean f29283a;

    /* JADX INFO: renamed from: b */
    private static boolean f29284b;

    /* JADX INFO: renamed from: c */
    private static long f29285c;

    static {
        m13352b();
        m13356d();
    }

    /* JADX INFO: renamed from: a */
    public static void m13350a(ApplicationC2357V applicationC2357V) {
        applicationC2357V.getClass();
        m13357d(applicationC2357V);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13351a() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m13352b() {
        if (f29283a) {
            m13357d(null);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m13353b(ApplicationC2357V applicationC2357V) {
        m13355c(applicationC2357V);
    }

    /* JADX INFO: renamed from: c */
    private static void m13354c() {
        C2421r.m13363d();
        m13356d();
    }

    /* JADX INFO: renamed from: c */
    public static void m13355c(ApplicationC2357V applicationC2357V) {
    }

    /* JADX INFO: renamed from: d */
    private static void m13356d() {
        System.loadLibrary("talefract");
    }

    /* JADX INFO: renamed from: d */
    private static synchronized void m13357d(ApplicationC2357V applicationC2357V) {
        try {
            try {
                if (f29285c == 0) {
                    f29285c = System.currentTimeMillis();
                }
                if (f29283a) {
                    f29283a = false;
                    m13354c();
                }
                if (f29284b && applicationC2357V != null) {
                    f29284b = false;
                    m13353b(applicationC2357V);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
