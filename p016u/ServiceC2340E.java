package p016u;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: renamed from: u.E */
/* JADX INFO: loaded from: classes2.dex */
public class ServiceC2340E extends Service {

    /* JADX INFO: renamed from: a */
    private final AbstractBinderC2376aN f29223a = new BinderC2356U(this);

    static {
        C2420q.m13352b();
    }

    /* JADX INFO: renamed from: a */
    public int m13230a() {
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m13231b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public int m13232c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int m13233d() {
        return 0;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f29223a;
    }
}
