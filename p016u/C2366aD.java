package p016u;

import java.util.HashMap;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: u.aD */
/* JADX INFO: loaded from: classes2.dex */
public class C2366aD {

    /* JADX INFO: renamed from: a */
    public final EnumC2380ab f29246a;

    /* JADX INFO: renamed from: b */
    public final HashMap f29247b = new HashMap();

    public C2366aD(EnumC2380ab enumC2380ab) {
        this.f29246a = enumC2380ab;
    }

    /* JADX INFO: renamed from: a */
    public int m13267a(int i) {
        Object obj = this.f29247b.get(Integer.valueOf(i));
        if (obj != null) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m13268c(int i) {
        Object obj = this.f29247b.get(Integer.valueOf(i));
        if (obj != null) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public EnumC2380ab m13269e() {
        return this.f29246a;
    }

    /* JADX INFO: renamed from: g */
    public String m13270g(int i) {
        Object obj = this.f29247b.get(Integer.valueOf(i));
        return obj != null ? (String) obj : HttpUrl.FRAGMENT_ENCODE_SET;
    }
}
