package p016u;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: u.p */
/* JADX INFO: loaded from: classes2.dex */
public class C2419p extends C2366aD {
    public C2419p() {
        super(EnumC2380ab.s);
        this.f29247b.put(16640, new ArrayList());
    }

    /* JADX INFO: renamed from: a */
    private List m13338a() {
        return (List) this.f29247b.get(16640);
    }

    /* JADX INFO: renamed from: a */
    private void m13339a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        C2398at c2398at = new C2398at();
        c2398at.f29280h = str;
        c2398at.f29279g = str2;
        c2398at.f29275c = str3;
        c2398at.f29274b = str4;
        c2398at.f29276d = str5;
        c2398at.f29273a = str6;
        c2398at.f29277e = str7;
        c2398at.f29278f = str8;
        m13338a().add(c2398at);
    }

    /* JADX INFO: renamed from: b */
    public int m13340b() {
        return m13338a().size();
    }

    /* JADX INFO: renamed from: b */
    public String m13341b(int i) {
        return ((C2398at) m13338a().get(i)).f29275c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m13342c() {
        return !m13338a().isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public String m13343d(int i) {
        return ((C2398at) m13338a().get(i)).f29280h;
    }

    /* JADX INFO: renamed from: e */
    public String m13344e(int i) {
        return ((C2398at) m13338a().get(i)).f29273a;
    }

    /* JADX INFO: renamed from: f */
    public String m13345f(int i) {
        return ((C2398at) m13338a().get(i)).f29274b;
    }

    /* JADX INFO: renamed from: h */
    public String m13346h(int i) {
        return ((C2398at) m13338a().get(i)).f29277e;
    }

    /* JADX INFO: renamed from: i */
    public String m13347i(int i) {
        return ((C2398at) m13338a().get(i)).f29276d;
    }

    /* JADX INFO: renamed from: j */
    public String m13348j(int i) {
        return ((C2398at) m13338a().get(i)).f29278f;
    }

    /* JADX INFO: renamed from: k */
    public String m13349k(int i) {
        return ((C2398at) m13338a().get(i)).f29279g;
    }
}
