package com.defract;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class AccessibilityServices {
    private static final int INCOMPLETE = 4;
    private static final int LIMIT = 32;
    private static final int LIST_AVAILABLE = 1;
    private static final int POLICY = 2;

    private AccessibilityServices() {
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d5  */
    static long inspect(Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iConfiguredOnly;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        PackageManager packageManager;
        int iInspect;
        String[] strArr = SecureLogBuild.ACCESSIBILITY_SERVICES;
        int i6 = 0;
        boolean z = strArr.length != 0;
        int i7 = z ? 2 : 0;
        HashSet hashSet = new HashSet();
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
            if (accessibilityManager != null && (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1)) != null) {
                int i8 = i7 | 1;
                try {
                    int i9 = (enabledAccessibilityServiceList.size() > 32 || !(enabledAccessibilityServiceList.isEmpty() || accessibilityManager.isEnabled())) ? i7 | 5 : i8;
                    PackageManager packageManager2 = z ? context.getPackageManager() : null;
                    i5 = i9;
                    int i10 = 0;
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    while (i10 < Math.min(enabledAccessibilityServiceList.size(), 32)) {
                        try {
                            ComponentName componentNameIdentify = identify(enabledAccessibilityServiceList.get(i10));
                            if (componentNameIdentify == null || !hashSet.add(componentNameIdentify)) {
                                packageManager = packageManager2;
                                i5 |= 4;
                            } else if (z) {
                                if (packageManager2 == null) {
                                    packageManager = packageManager2;
                                    iInspect = 5;
                                } else {
                                    packageManager = packageManager2;
                                    iInspect = PackageIdentity.inspect(packageManager, componentNameIdentify.getPackageName(), componentNameIdentify.flattenToString(), null, true, "488dfe73d88e8bfc0839f8b5d75ed1ffb9cb575b2f311cbbcfcd92b5f261f14c", strArr);
                                }
                                if (iInspect == 3) {
                                    i++;
                                } else if (iInspect == 4) {
                                    i2++;
                                } else if (iInspect != 6) {
                                    i4++;
                                } else {
                                    i3++;
                                }
                            } else {
                                packageManager = packageManager2;
                            }
                            i10++;
                            packageManager2 = packageManager;
                        } catch (RuntimeException unused) {
                            i7 = i5;
                            if ((i7 & 1) == 0) {
                                return i7;
                            }
                            i5 = i7 | 4;
                        }
                    }
                } catch (RuntimeException unused2) {
                    i7 = i8;
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    if ((i7 & 1) == 0) {
                        return i7;
                    }
                    i5 = i7 | 4;
                    int i11 = i;
                    int i12 = i2;
                    int i13 = i3;
                    int i14 = i4;
                    iConfiguredOnly = configuredOnly(context, hashSet);
                    if (iConfiguredOnly < 0) {
                        i5 |= 4;
                    } else {
                        i6 = iConfiguredOnly;
                    }
                    return (((long) i11) << 16) | ((long) i5) | (((long) hashSet.size()) << 8) | (((long) i12) << 24) | (((long) i13) << 32) | (((long) i14) << 40) | (((long) i6) << 48);
                }
                int i15 = i;
                int i16 = i2;
                int i17 = i3;
                int i18 = i4;
                iConfiguredOnly = configuredOnly(context, hashSet);
                if (iConfiguredOnly < 0) {
                    i5 |= 4;
                } else {
                    i6 = iConfiguredOnly;
                }
                return (((long) i15) << 16) | ((long) i5) | (((long) hashSet.size()) << 8) | (((long) i16) << 24) | (((long) i17) << 32) | (((long) i18) << 40) | (((long) i6) << 48);
            }
            return i7;
        } catch (RuntimeException unused3) {
        }
    }

    private static ComponentName identify(AccessibilityServiceInfo accessibilityServiceInfo) {
        if (accessibilityServiceInfo != null && accessibilityServiceInfo.getId() != null) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(accessibilityServiceInfo.getId());
            ResolveInfo resolveInfo = accessibilityServiceInfo.getResolveInfo();
            ServiceInfo serviceInfo = resolveInfo == null ? null : resolveInfo.serviceInfo;
            if (componentNameUnflattenFromString != null && serviceInfo != null && componentNameUnflattenFromString.getPackageName().equals(serviceInfo.packageName) && componentNameUnflattenFromString.getClassName().equals(serviceInfo.name) && "android.permission.BIND_ACCESSIBILITY_SERVICE".equals(serviceInfo.permission)) {
                return componentNameUnflattenFromString;
            }
        }
        return null;
    }

    private static int configuredOnly(Context context, Set<ComponentName> set) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
            if (string != null && !string.isEmpty()) {
                if (string.length() > 16384) {
                    return -1;
                }
                String[] strArrSplit = string.split(":", 33);
                if (strArrSplit.length > 32) {
                    return -1;
                }
                HashSet hashSet = new HashSet();
                for (String str : strArrSplit) {
                    ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                    if (componentNameUnflattenFromString == null) {
                        return -1;
                    }
                    if (!set.contains(componentNameUnflattenFromString)) {
                        hashSet.add(componentNameUnflattenFromString);
                    }
                }
                return hashSet.size();
            }
            return 0;
        } catch (RuntimeException unused) {
            return -1;
        }
    }
}
