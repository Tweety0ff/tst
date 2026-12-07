package p016u;

import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: u.aI */
/* JADX INFO: loaded from: classes2.dex */
public class C2371aI extends C2366aD {
    private C2371aI(boolean z) {
        super(EnumC2380ab.q);
        this.f29247b.put(Integer.valueOf(Http2.INITIAL_MAX_FRAME_SIZE), Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: a */
    public boolean m13272a() {
        return m13268c(Http2.INITIAL_MAX_FRAME_SIZE);
    }
}
