package p016u;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: u.aK */
/* JADX INFO: loaded from: classes2.dex */
public class ServiceConnectionC2373aK implements ServiceConnection {
    static {
        C2420q.m13352b();
    }

    /* JADX INFO: renamed from: a */
    private void m13274a(InterfaceC2355T interfaceC2355T) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m13274a(AbstractBinderC2376aN.m13275a(iBinder));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
