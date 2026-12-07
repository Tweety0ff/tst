package p016u;

import android.util.LruCache;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: renamed from: u.ai */
/* JADX INFO: loaded from: classes2.dex */
class C2387ai extends LruCache implements InterfaceC2414k {
    C2387ai(int i) {
        super(i);
    }

    @Override // p016u.InterfaceC2414k
    /* JADX INFO: renamed from: a */
    public String mo13277a(int i) {
        return (String) super.get(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.util.LruCache
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String create(Integer num) {
        return C2385ag.m13297a(num.intValue());
    }

    @Override // p016u.InterfaceC2414k
    /* JADX INFO: renamed from: a */
    public Collection mo13278a() {
        return Collections.emptyList();
    }

    @Override // p016u.InterfaceC2414k
    /* JADX INFO: renamed from: b */
    public int mo13279b() {
        return super.hitCount() + super.missCount();
    }

    @Override // p016u.InterfaceC2414k
    /* JADX INFO: renamed from: c */
    public String mo13280c() {
        return toString();
    }
}
