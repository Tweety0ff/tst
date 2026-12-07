package p016u;

/* JADX INFO: renamed from: u.af */
/* JADX INFO: loaded from: classes2.dex */
class C2384af extends Thread {
    C2384af() {
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        String strM13360b = null;
        for (int i = 0; i < 10 && (C2421r.f29287b < 0 || (strM13360b = C2421r.m13360b()) == null); i++) {
            try {
                Thread.sleep(1000L);
            } catch (Exception unused) {
            }
        }
        C2421r.m13361b(strM13360b);
    }
}
