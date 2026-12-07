package com.defract;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes3.dex */
final class SecureLogLifecycle implements Application.ActivityLifecycleCallbacks {
    private static boolean installed;
    private boolean foreground;
    private final OverlayTouches overlayTouches = new OverlayTouches();
    private int started;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    SecureLogLifecycle() {
    }

    static synchronized void install(Application application) {
        if (installed) {
            return;
        }
        ShieldRuntime.load("talefract", application);
        SecureLog.recordDeveloperOptions(DeveloperOptions.stayAwake(application), DeveloperOptions.mockLocation(application), DeveloperOptions.developerMenu(application), DeveloperOptions.usbDebugging(application));
        SecureLog.recordKeyboard(KeyboardIdentity.inspect(application));
        application.registerActivityLifecycleCallbacks(new SecureLogLifecycle());
        installed = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.started++;
        if (this.foreground) {
            return;
        }
        this.foreground = true;
        this.overlayTouches.restart();
        SecureLog.recordAccessibilityServices(AccessibilityServices.inspect(activity));
        SecureLog.recordJavaDebugger(JavaDebugger.inspect());
        SecureLog.begin(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.started - 1;
        this.started = i;
        if (i != 0 || activity.isChangingConfigurations()) {
            return;
        }
        this.foreground = false;
        this.overlayTouches.report();
        SecureLog.end(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(final Activity activity) {
        if (Build.VERSION.SDK_INT < 29) {
            final Window window = activity.getWindow();
            this.overlayTouches.attach(window);
            View viewPeekDecorView = window == null ? null : window.peekDecorView();
            if (viewPeekDecorView != null) {
                viewPeekDecorView.post(new Runnable() { // from class: com.defract.SecureLogLifecycle.0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SecureLogLifecycle.this.m15376lambda$onActivityResumed$0$comdefractSecureLogLifecycle(activity, window);
                    }
                });
            }
        }
        SecureLogShortcut.publish(activity);
    }

    /* JADX INFO: renamed from: lambda$onActivityResumed$0$com-defract-SecureLogLifecycle, reason: not valid java name */
    /* synthetic */ void m15376lambda$onActivityResumed$0$comdefractSecureLogLifecycle(Activity activity, Window window) {
        if (activity.isDestroyed() || activity.getWindow() != window) {
            return;
        }
        this.overlayTouches.attach(window);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        this.overlayTouches.attach(activity.getWindow());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity instanceof SecureLogActivity) {
            ((SecureLogActivity) activity).observeDialogTouches(this.overlayTouches);
        }
    }
}
