package com.defract;

import android.os.Debug;

/* JADX INFO: loaded from: classes3.dex */
final class JavaDebugger {
    private JavaDebugger() {
    }

    static int inspect() {
        int i = 0;
        try {
            i = Debug.isDebuggerConnected() ? 2 : 1;
            return i | ((Debug.waitingForDebugger() ? 2 : 1) << 2);
        } catch (LinkageError | RuntimeException unused) {
            return i;
        }
    }
}
