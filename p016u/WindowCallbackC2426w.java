package p016u;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: u.w */
/* JADX INFO: loaded from: classes2.dex */
public class WindowCallbackC2426w implements Window.Callback {

    /* JADX INFO: renamed from: a */
    private final Window.Callback f29288a;

    static {
        C2420q.m13352b();
    }

    public WindowCallbackC2426w(Window.Callback callback) {
        this.f29288a = callback;
    }

    /* JADX INFO: renamed from: a */
    public ActionMode m13369a(ActionMode.Callback callback, int i, Window.Callback callback2) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public ActionMode m13370a(ActionMode.Callback callback, Window.Callback callback2) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public View m13371a(int i, Window.Callback callback) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m13372a(ActionMode actionMode, Window.Callback callback) {
    }

    /* JADX INFO: renamed from: a */
    public void m13373a(Window.Callback callback) {
    }

    /* JADX INFO: renamed from: a */
    public void m13374a(WindowManager.LayoutParams layoutParams, Window.Callback callback) {
    }

    /* JADX INFO: renamed from: a */
    public void m13375a(boolean z, Window.Callback callback) {
    }

    /* JADX INFO: renamed from: a */
    public boolean m13376a(int i, Menu menu, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13377a(int i, MenuItem menuItem, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13378a(int i, View view, Menu menu, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13379a(KeyEvent keyEvent, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13380a(MotionEvent motionEvent, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13381a(SearchEvent searchEvent, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m13382a(AccessibilityEvent accessibilityEvent, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m13383b(ActionMode actionMode, Window.Callback callback) {
    }

    /* JADX INFO: renamed from: b */
    public void m13384b(Window.Callback callback) {
    }

    /* JADX INFO: renamed from: b */
    public boolean m13385b(int i, Menu menu, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m13386b(KeyEvent keyEvent, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m13387b(MotionEvent motionEvent, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public void m13388c(int i, Menu menu, Window.Callback callback) {
    }

    /* JADX INFO: renamed from: c */
    public void m13389c(Window.Callback callback) {
    }

    /* JADX INFO: renamed from: c */
    public boolean m13390c(MotionEvent motionEvent, Window.Callback callback) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m13391d(Window.Callback callback) {
        return false;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return m13380a(motionEvent, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m13386b(keyEvent, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return m13379a(keyEvent, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return m13382a(accessibilityEvent, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return m13390c(motionEvent, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return m13387b(motionEvent, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
        m13372a(actionMode, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode actionMode) {
        m13383b(actionMode, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        m13384b(this.f29288a);
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        m13389c(this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        return m13385b(i, menu, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i) {
        return m13371a(i, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        m13373a(this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return m13377a(i, menuItem, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return m13376a(i, menu, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        m13388c(i, menu, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return m13378a(i, view, menu, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return m13391d(this.f29288a);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(SearchEvent searchEvent) {
        return m13381a(searchEvent, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        m13374a(layoutParams, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        m13375a(z, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return m13370a(callback, this.f29288a);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        return m13369a(callback, i, this.f29288a);
    }
}
