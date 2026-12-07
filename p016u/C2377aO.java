package p016u;

import java.util.Collection;
import java.util.Collections;

/* JADX INFO: renamed from: u.aO */
/* JADX INFO: loaded from: classes2.dex */
public class C2377aO implements InterfaceC2414k {

    /* JADX INFO: renamed from: a */
    private int f29249a = 0;

    @Override // p016u.InterfaceC2414k
    /* JADX INFO: renamed from: a */
    public String mo13277a(int i) {
        this.f29249a++;
        return C2385ag.m13297a(i);
    }

    @Override // p016u.InterfaceC2414k
    /* JADX INFO: renamed from: a */
    public Collection mo13278a() {
        return Collections.emptyList();
    }

    @Override // p016u.InterfaceC2414k
    /* JADX INFO: renamed from: b */
    public int mo13279b() {
        return this.f29249a;
    }

    @Override // p016u.InterfaceC2414k
    /* JADX INFO: renamed from: c */
    public String mo13280c() {
        return "NoCache";
    }
}
