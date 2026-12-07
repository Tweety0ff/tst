package p016u;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: renamed from: u.O */
/* JADX INFO: loaded from: classes2.dex */
public class C2350O implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private long f29225a;

    static {
        C2420q.m13352b();
    }

    public C2350O() {
        m13251a();
    }

    /* JADX INFO: renamed from: a */
    private void m13251a() {
    }

    /* JADX INFO: renamed from: b */
    private void m13252b() {
    }

    protected void finalize() throws Throwable {
        try {
            m13252b();
            super.finalize();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                super.finalize();
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
