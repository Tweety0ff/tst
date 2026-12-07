package p016u;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: renamed from: u.X */
/* JADX INFO: loaded from: classes2.dex */
public class C2359X extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a */
    private final View f29235a;

    static {
        C2420q.m13352b();
    }

    C2359X(View view) {
        this.f29235a = view;
    }

    /* JADX INFO: renamed from: a */
    public AccessibilityNodeInfo m13261a(int i) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public List m13262a(String str, int i) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13263a(int i, int i2, Bundle bundle) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public AccessibilityNodeInfo m13264b(int i) {
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        return m13264b(i);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public List findAccessibilityNodeInfosByText(String str, int i) {
        return m13262a(str, i);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo findFocus(int i) {
        return m13261a(i);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int i, int i2, Bundle bundle) {
        return m13263a(i, i2, bundle);
    }
}
