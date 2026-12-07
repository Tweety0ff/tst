package p016u;

import java.util.ArrayList;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: u.ae */
/* JADX INFO: loaded from: classes2.dex */
public class C2383ae extends C2366aD {
    public C2383ae() {
        super(EnumC2380ab.g);
        this.f29247b.put(1281, new ArrayList());
    }

    /* JADX INFO: renamed from: a */
    private List m13283a() {
        return (List) this.f29247b.get(1281);
    }

    /* JADX INFO: renamed from: a */
    private void m13284a(String str, String str2, String str3, String str4, String str5) {
        C2360Y c2360y = new C2360Y();
        c2360y.f29240e = str;
        c2360y.f29238c = str2;
        c2360y.f29237b = str3;
        c2360y.f29236a = str4;
        c2360y.f29239d = str5;
        m13283a().add(c2360y);
    }

    /* JADX INFO: renamed from: b */
    public String m13285b() {
        return m13289d() ? m13290e(0) : HttpUrl.FRAGMENT_ENCODE_SET;
    }

    /* JADX INFO: renamed from: b */
    public String m13286b(int i) {
        return (i < 0 || i >= m13283a().size()) ? HttpUrl.FRAGMENT_ENCODE_SET : ((C2360Y) m13283a().get(i)).f29236a;
    }

    /* JADX INFO: renamed from: c */
    public int m13287c() {
        return m13283a().size();
    }

    /* JADX INFO: renamed from: d */
    public String m13288d(int i) {
        return (i < 0 || i >= m13283a().size()) ? HttpUrl.FRAGMENT_ENCODE_SET : ((C2360Y) m13283a().get(i)).f29239d;
    }

    /* JADX INFO: renamed from: d */
    public boolean m13289d() {
        return !m13283a().isEmpty();
    }

    /* JADX INFO: renamed from: e */
    public String m13290e(int i) {
        return (i < 0 || i >= m13283a().size()) ? HttpUrl.FRAGMENT_ENCODE_SET : ((C2360Y) m13283a().get(i)).f29238c;
    }

    /* JADX INFO: renamed from: f */
    public String m13291f() {
        return m13289d() ? m13288d(0) : HttpUrl.FRAGMENT_ENCODE_SET;
    }

    /* JADX INFO: renamed from: f */
    public String m13292f(int i) {
        return (i < 0 || i >= m13283a().size()) ? HttpUrl.FRAGMENT_ENCODE_SET : ((C2360Y) m13283a().get(i)).f29240e;
    }

    /* JADX INFO: renamed from: g */
    public String m13293g() {
        return m13289d() ? m13286b(0) : HttpUrl.FRAGMENT_ENCODE_SET;
    }

    /* JADX INFO: renamed from: h */
    public String m13294h() {
        return m13289d() ? m13295h(0) : HttpUrl.FRAGMENT_ENCODE_SET;
    }

    /* JADX INFO: renamed from: h */
    public String m13295h(int i) {
        return (i < 0 || i >= m13283a().size()) ? HttpUrl.FRAGMENT_ENCODE_SET : ((C2360Y) m13283a().get(i)).f29237b;
    }

    /* JADX INFO: renamed from: i */
    public String m13296i() {
        return m13289d() ? m13292f(0) : HttpUrl.FRAGMENT_ENCODE_SET;
    }
}
