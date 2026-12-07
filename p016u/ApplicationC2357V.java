package p016u;

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* JADX INFO: renamed from: u.V */
/* JADX INFO: loaded from: classes2.dex */
public class ApplicationC2357V extends Application {
    static {
        C2420q.m13352b();
        C2420q.m13352b();
    }

    /* JADX INFO: renamed from: a */
    public static void m13259a(Class cls) {
        Log.d("ClassLoaderLogging", "class loaded: " + cls.getName() + " at: " + System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    void m13260a() {
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        C2420q.m13350a(this);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        m13260a();
    }
}
