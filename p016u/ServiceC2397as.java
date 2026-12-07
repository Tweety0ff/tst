package p016u;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: renamed from: u.as */
/* JADX INFO: loaded from: classes2.dex */
public class ServiceC2397as extends Service {

    /* JADX INFO: renamed from: a */
    private final AbstractBinderC2376aN f29272a = new BinderC2395aq(this);

    static {
        C2420q.m13352b();
    }

    /* JADX INFO: renamed from: a */
    int m13306a() {
        return 0;
    }

    /* JADX INFO: renamed from: b */
    int m13307b() {
        return 0;
    }

    /* JADX INFO: renamed from: c */
    boolean m13308c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    int m13309d() {
        return 0;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f29272a;
    }
}
