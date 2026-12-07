package p016u;

/* JADX INFO: renamed from: u.av */
/* JADX INFO: loaded from: classes2.dex */
public class C2400av extends C2366aD {
    private C2400av(boolean z, boolean z2) {
        super(EnumC2380ab.i);
        this.f29247b.put(8450, Boolean.valueOf(z));
        this.f29247b.put(8451, Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: a */
    public boolean m13311a() {
        return m13268c(8450);
    }

    /* JADX INFO: renamed from: b */
    public boolean m13312b() {
        return m13268c(8451);
    }

    /* JADX INFO: renamed from: c */
    public boolean m13313c() {
        return m13311a() || m13312b();
    }
}
