package p016u;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;

/* JADX INFO: renamed from: u.h */
/* JADX INFO: loaded from: classes2.dex */
public class C2411h extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a */
    private final View.AccessibilityDelegate f29281a;

    static {
        C2420q.m13352b();
    }

    public C2411h(View.AccessibilityDelegate accessibilityDelegate) {
        this.f29281a = accessibilityDelegate;
    }

    /* JADX INFO: renamed from: a */
    public AccessibilityNodeProvider m13322a(View view, View.AccessibilityDelegate accessibilityDelegate) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m13323a(View view, int i, View.AccessibilityDelegate accessibilityDelegate) {
    }

    /* JADX INFO: renamed from: a */
    public void m13324a(View view, AccessibilityEvent accessibilityEvent, View.AccessibilityDelegate accessibilityDelegate) {
    }

    /* JADX INFO: renamed from: a */
    public void m13325a(View view, AccessibilityNodeInfo accessibilityNodeInfo, View.AccessibilityDelegate accessibilityDelegate) {
    }

    /* JADX INFO: renamed from: a */
    public void m13326a(View view, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle, View.AccessibilityDelegate accessibilityDelegate) {
    }

    /* JADX INFO: renamed from: a */
    public boolean m13327a(View view, int i, Bundle bundle, View.AccessibilityDelegate accessibilityDelegate) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13328a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent, View.AccessibilityDelegate accessibilityDelegate) {
        return false;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void addExtraDataToAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        m13326a(view, accessibilityNodeInfo, str, bundle, this.f29281a);
    }

    /* JADX INFO: renamed from: b */
    public void m13329b(View view, AccessibilityEvent accessibilityEvent, View.AccessibilityDelegate accessibilityDelegate) {
    }

    /* JADX INFO: renamed from: c */
    public void m13330c(View view, AccessibilityEvent accessibilityEvent, View.AccessibilityDelegate accessibilityDelegate) {
    }

    /* JADX INFO: renamed from: d */
    public boolean m13331d(View view, AccessibilityEvent accessibilityEvent, View.AccessibilityDelegate accessibilityDelegate) {
        return false;
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return m13331d(view, accessibilityEvent, this.f29281a);
    }

    @Override // android.view.View.AccessibilityDelegate
    public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        return m13322a(view, this.f29281a);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        m13330c(view, accessibilityEvent, this.f29281a);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        m13325a(view, accessibilityNodeInfo, this.f29281a);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        m13324a(view, accessibilityEvent, this.f29281a);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return m13328a(viewGroup, view, accessibilityEvent, this.f29281a);
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        return m13327a(view, i, bundle, this.f29281a);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEvent(View view, int i) {
        m13323a(view, i, this.f29281a);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        m13329b(view, accessibilityEvent, this.f29281a);
    }
}
