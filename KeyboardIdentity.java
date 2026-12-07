package com.defract;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.provider.Settings;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes3.dex */
final class KeyboardIdentity {
    private static final int CURRENT_API = 2;
    private static final int ENABLED_LIST = 1;
    private static final int INCONSISTENT = 7;
    private static final int NO_SELECTION = 1;
    private static final int UNAVAILABLE = 0;

    private KeyboardIdentity() {
    }

    static int inspect(Context context) {
        int i;
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (inputMethodManager == null) {
                return 0;
            }
            String setting = readSetting(context);
            ComponentName componentNameComponent = component(setting);
            if (setting != null && !setting.isEmpty() && componentNameComponent == null) {
                return 7;
            }
            ComponentName componentNameComponent2 = null;
            InputMethodInfo currentInputMethodInfo = Build.VERSION.SDK_INT >= 34 ? inputMethodManager.getCurrentInputMethodInfo() : null;
            if (currentInputMethodInfo == null) {
                i = 1;
                if (componentNameComponent == null) {
                    return 1;
                }
                for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                    if (componentNameComponent.equals(component(inputMethodInfo.getId()))) {
                        currentInputMethodInfo = inputMethodInfo;
                        break;
                    }
                }
            } else {
                i = 2;
            }
            if (currentInputMethodInfo == null) {
                return 0;
            }
            ComponentName componentNameComponent3 = component(currentInputMethodInfo.getId());
            ServiceInfo serviceInfo = currentInputMethodInfo.getServiceInfo();
            if (componentNameComponent3 != null && ((componentNameComponent == null || componentNameComponent3.equals(componentNameComponent)) && serviceInfo != null && componentNameComponent3.getPackageName().equals(serviceInfo.packageName) && componentNameComponent3.getClassName().equals(serviceInfo.name) && "android.permission.BIND_INPUT_METHOD".equals(serviceInfo.permission))) {
                int iInspect = PackageIdentity.inspect(context.getPackageManager(), componentNameComponent3.getPackageName(), componentNameComponent3.flattenToString(), null, true, "a5203d05ec126952d3a5e89fac774f3faf7a0baab3beb79a2a979e499e67268e", SecureLogBuild.KEYBOARDS);
                if (iInspect != 2) {
                    if (i == 2) {
                        InputMethodInfo currentInputMethodInfo2 = inputMethodManager.getCurrentInputMethodInfo();
                        if (currentInputMethodInfo2 != null) {
                            componentNameComponent2 = component(currentInputMethodInfo2.getId());
                        }
                    } else {
                        componentNameComponent2 = component(readSetting(context));
                    }
                    if (!componentNameComponent3.equals(componentNameComponent2)) {
                        return 7;
                    }
                }
                return (origin(serviceInfo.applicationInfo) << 4) | iInspect | (i << 8);
            }
            return 7;
        } catch (RuntimeException unused) {
            return 0;
        }
    }

    private static String readSetting(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "default_input_method");
    }

    private static ComponentName component(String str) {
        if (str == null) {
            return null;
        }
        return ComponentName.unflattenFromString(str);
    }

    private static int origin(ApplicationInfo applicationInfo) {
        if (applicationInfo == null) {
            return 0;
        }
        if ((applicationInfo.flags & 128) != 0) {
            return 2;
        }
        return (applicationInfo.flags & 1) != 0 ? 1 : 3;
    }
}
