package com.defract;

import android.os.Build;
import android.view.MotionEvent;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
final class OverlayTouches {
    private static final int FLAGS;
    private static final int FULL = 1;
    private static final int PARTIAL = 2;
    private final WeakHashMap<Window, WeakReference<OverlayWindowCallback>> attached = new WeakHashMap<>();
    private int full;
    private long generation;
    private int matching;
    private int partial;
    private int total;

    OverlayTouches() {
    }

    static /* synthetic */ int access$004(OverlayTouches overlayTouches) {
        int i = overlayTouches.total + 1;
        overlayTouches.total = i;
        return i;
    }

    static /* synthetic */ int access$304(OverlayTouches overlayTouches) {
        int i = overlayTouches.matching + 1;
        overlayTouches.matching = i;
        return i;
    }

    static /* synthetic */ int access$404(OverlayTouches overlayTouches) {
        int i = overlayTouches.full + 1;
        overlayTouches.full = i;
        return i;
    }

    static /* synthetic */ int access$504(OverlayTouches overlayTouches) {
        int i = overlayTouches.partial + 1;
        overlayTouches.partial = i;
        return i;
    }

    static {
        FLAGS = (Build.VERSION.SDK_INT >= 29 ? 2 : 0) | 1;
    }

    void restart() {
        this.generation++;
        this.partial = 0;
        this.full = 0;
        this.matching = 0;
        this.total = 0;
    }

    void attach(Window window) {
        if (window == null) {
            return;
        }
        Window.Callback callback = window.getCallback();
        WeakReference<OverlayWindowCallback> weakReference = this.attached.get(window);
        OverlayWindowCallback overlayWindowCallback = weakReference == null ? null : weakReference.get();
        if (overlayWindowCallback == null || callback != overlayWindowCallback) {
            if (overlayWindowCallback != null) {
                overlayWindowCallback.stopObserving();
            }
            if (callback == null) {
                this.attached.remove(window);
                return;
            }
            OverlayWindowCallback overlayWindowCallback2 = callback instanceof OverlayWindowCallback ? (OverlayWindowCallback) callback : new OverlayWindowCallback(callback);
            overlayWindowCallback2.observeWith(this);
            if (overlayWindowCallback2 != callback) {
                window.setCallback(overlayWindowCallback2);
            }
            this.attached.put(window, new WeakReference<>(overlayWindowCallback2));
        }
    }

    void report() {
        int i = this.total;
        if (i != 0) {
            SecureLog.recordOverlayTouches(i, this.matching, this.full, (FLAGS & 2) != 0 ? this.partial : -1);
        }
    }

    final class Gesture {
        private boolean active;
        private int seen;
        private long started;

        Gesture() {
        }

        void observe(MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.active = OverlayTouches.this.total != Integer.MAX_VALUE;
                this.started = OverlayTouches.this.generation;
                this.seen = 0;
                if (this.active) {
                    OverlayTouches.access$004(OverlayTouches.this);
                }
            }
            if (this.active && this.started == OverlayTouches.this.generation && actionMasked != 4) {
                if (actionMasked != 3) {
                    int flags = motionEvent.getFlags() & OverlayTouches.FLAGS;
                    int i = this.seen;
                    int i2 = flags & (~i);
                    if (i2 != 0) {
                        if (i == 0) {
                            OverlayTouches.access$304(OverlayTouches.this);
                        }
                        if ((i2 & 1) != 0) {
                            OverlayTouches.access$404(OverlayTouches.this);
                        }
                        if ((i2 & 2) != 0) {
                            OverlayTouches.access$504(OverlayTouches.this);
                        }
                        this.seen = i2 | this.seen;
                    }
                    if (actionMasked == 1) {
                        this.active = false;
                        return;
                    }
                    return;
                }
                this.active = false;
            }
        }
    }
}
