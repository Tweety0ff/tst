package com.defract;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
final class SecureLogShortcut {

    /* JADX INFO: renamed from: ID */
    private static final String f4958ID = "defract.secure-log";
    private static final AtomicBoolean publishing = new AtomicBoolean();

    private SecureLogShortcut() {
    }

    static void publish(Context context) {
        if (Build.VERSION.SDK_INT < 25 || !publishing.compareAndSet(false, true)) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        new Thread(new Runnable() { // from class: com.defract.SecureLogShortcut.0
            @Override // java.lang.Runnable
            public final void run() {
                SecureLogShortcut.lambda$publish$0(applicationContext);
            }
        }, "secure-log-shortcut").start();
    }

    static /* synthetic */ void lambda$publish$0(Context context) {
        try {
            Api25.publish(context);
        } catch (Exception unused) {
        } finally {
            publishing.set(false);
        }
    }

    private static final class Api25 {
        private Api25() {
        }

        static void publish(Context context) throws IOException {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            if (shortcutManager == null || shortcutManager.isRateLimitingActive()) {
                return;
            }
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(context.getPackageName()), 0);
            if (listQueryIntentActivities.isEmpty()) {
                return;
            }
            Collections.sort(listQueryIntentActivities, new Comparator() { // from class: com.defract.SecureLogShortcut.Api25.0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Api25.lambda$publish$0((ResolveInfo) obj, (ResolveInfo) obj2);
                }
            });
            ComponentName componentName = new ComponentName(context.getPackageName(), listQueryIntentActivities.get(0).activityInfo.name);
            for (ShortcutInfo shortcutInfo : shortcutManager.getDynamicShortcuts()) {
                if (SecureLogShortcut.f4958ID.equals(shortcutInfo.getId()) && componentName.equals(shortcutInfo.getActivity())) {
                    return;
                }
            }
            HashSet hashSet = new HashSet();
            for (ShortcutInfo shortcutInfo2 : shortcutManager.getManifestShortcuts()) {
                if (componentName.equals(shortcutInfo2.getActivity())) {
                    hashSet.add(shortcutInfo2.getId());
                }
            }
            for (ShortcutInfo shortcutInfo3 : shortcutManager.getDynamicShortcuts()) {
                if (componentName.equals(shortcutInfo3.getActivity()) && !SecureLogShortcut.f4958ID.equals(shortcutInfo3.getId())) {
                    hashSet.add(shortcutInfo3.getId());
                }
            }
            if (hashSet.size() >= shortcutManager.getMaxShortcutCountPerActivity()) {
                return;
            }
            InputStream inputStreamOpen = context.getAssets().open("defract/secure_log/mark.png");
            try {
                Icon iconCreateWithBitmap = Icon.createWithBitmap(BitmapFactory.decodeStream(inputStreamOpen));
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                shortcutManager.addDynamicShortcuts(Collections.singletonList(new ShortcutInfo.Builder(context, SecureLogShortcut.f4958ID).setShortLabel("Secure Log").setLongLabel("Open Defract Secure Log").setActivity(componentName).setIcon(iconCreateWithBitmap).setIntent(new Intent("com.defract.securelog.OPEN").setClassName(context.getPackageName(), "com.defract.SecureLogActivity").addFlags(335544320)).build()));
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        static /* synthetic */ int lambda$publish$0(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
            return resolveInfo.activityInfo.name.compareTo(resolveInfo2.activityInfo.name);
        }
    }
}
