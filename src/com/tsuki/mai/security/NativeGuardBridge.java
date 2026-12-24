package com.tsuki.mai.security;

/* JADX INFO: loaded from: classes3.dex */
public final class NativeGuardBridge {
    public static volatile boolean VjuiSz15;

    static {
        try {
            System.loadLibrary("tsuki_guard");
            VjuiSz15 = true;
        } catch (Throwable unused) {
            VjuiSz15 = false;
        }
    }

    public static final native String nativeGetConfig(int i);

    public static final native long nativeVerify(String str, String str2, String str3);
}
