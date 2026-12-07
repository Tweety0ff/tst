package p016u;

import android.hardware.display.DisplayManager;

/* JADX INFO: renamed from: u.ah */
/* JADX INFO: loaded from: classes2.dex */
public class C2386ah implements DisplayManager.DisplayListener {
    static {
        C2420q.m13352b();
    }

    /* JADX INFO: renamed from: a */
    public static void m13300a(int i) {
    }

    /* JADX INFO: renamed from: b */
    public static void m13301b(int i) {
    }

    /* JADX INFO: renamed from: c */
    public static void m13302c(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i) {
        m13300a(i);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i) {
        m13302c(i);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i) {
        m13301b(i);
    }
}
