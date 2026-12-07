package p016u;

import android.util.Log;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: u.Q */
/* JADX INFO: loaded from: classes2.dex */
class C2352Q extends TimerTask {

    /* JADX INFO: renamed from: c */
    private static final String f29226c = "ShieldSDK";

    /* JADX INFO: renamed from: e */
    private static final Timer f29227e = new Timer("Pull Binding Cache Stats Logger");

    /* JADX INFO: renamed from: f */
    private static final int f29228f = 1500;

    /* JADX INFO: renamed from: g */
    private static final int f29229g = 500;

    /* JADX INFO: renamed from: h */
    private static final int f29230h = 500;

    /* JADX INFO: renamed from: a */
    private int f29231a = f29228f;

    /* JADX INFO: renamed from: b */
    private int f29232b;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2414k f29233d;

    private C2352Q(InterfaceC2414k interfaceC2414k) {
        this.f29233d = interfaceC2414k;
        this.f29232b = interfaceC2414k.mo13279b();
    }

    /* JADX INFO: renamed from: a */
    static void m13253a(InterfaceC2414k interfaceC2414k) {
        f29227e.schedule(new C2352Q(interfaceC2414k), 500L, 500L);
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        if (this.f29233d.mo13279b() == this.f29232b) {
            int i = this.f29231a - 500;
            this.f29231a = i;
            if (i <= 0) {
                cancel();
                return;
            }
            return;
        }
        Log.d(f29226c, "Pull bindings " + this.f29233d.mo13280c());
        Iterator it = this.f29233d.mo13278a().iterator();
        while (it.hasNext()) {
            Log.v(f29226c, "Pull bindings " + ((String) it.next()));
        }
        this.f29232b = this.f29233d.mo13279b();
        this.f29231a = f29228f;
    }
}
