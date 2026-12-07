package p016u;

import android.content.ComponentName;

/* JADX INFO: renamed from: u.ay */
/* JADX INFO: loaded from: classes2.dex */
public class C2403ay extends C2366aD {
    public C2403ay(ComponentName componentName, String str, String str2) {
        super(EnumC2380ab.c);
        this.f29247b.put(12289, componentName);
        this.f29247b.put(12290, str);
        this.f29247b.put(12291, str2);
    }

    /* JADX INFO: renamed from: a */
    public ComponentName m13314a() {
        return (ComponentName) this.f29247b.get(12289);
    }

    /* JADX INFO: renamed from: b */
    public String m13315b() {
        return m13270g(12290);
    }

    /* JADX INFO: renamed from: c */
    public String m13316c() {
        return m13270g(12291);
    }
}
