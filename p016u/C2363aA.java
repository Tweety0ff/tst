package p016u;

import android.os.IBinder;

/* JADX INFO: renamed from: u.aA */
/* JADX INFO: loaded from: classes2.dex */
class C2363aA implements InterfaceC2355T {

    /* JADX INFO: renamed from: a */
    private IBinder f29245a;

    static {
        C2420q.m13352b();
    }

    C2363aA(IBinder iBinder) {
        this.f29245a = iBinder;
    }

    @Override // p016u.InterfaceC2355T
    /* JADX INFO: renamed from: a */
    public int mo13255a() {
        return 0;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f29245a;
    }

    @Override // p016u.InterfaceC2355T
    /* JADX INFO: renamed from: b */
    public boolean mo13256b() {
        return false;
    }

    @Override // p016u.InterfaceC2355T
    /* JADX INFO: renamed from: c */
    public int mo13257c() {
        return 0;
    }

    @Override // p016u.InterfaceC2355T
    /* JADX INFO: renamed from: d */
    public int mo13258d() {
        return 0;
    }
}
