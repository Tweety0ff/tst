package p016u;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: u.aN */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC2376aN extends Binder implements InterfaceC2355T {

    /* JADX INFO: renamed from: b */
    private static final String f29248b;

    static {
        C2420q.m13352b();
        f29248b = InterfaceC2355T.class.getName();
    }

    public AbstractBinderC2376aN() {
        attachInterface(this, f29248b);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC2355T m13275a(IBinder iBinder) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13276a(int i, Parcel parcel, Parcel parcel2, int i2) {
        return super.onTransact(i, parcel, parcel2, i2);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        return false;
    }
}
