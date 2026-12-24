package com.tsuki.mai.core.nativeverify;

import android.content.Context;
import support.SupportEquals_de7c31;

/* JADX INFO: loaded from: classes.dex */
public final class NativeIdentity {
    public static final NativeIdentity f6rOkeW = new NativeIdentity();
    public static final boolean whjgU;

    static {
        boolean z;
        try {
            System.loadLibrary("tsuki_identity");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        whjgU = z;
    }

    private final native int nativeSelfTest();

    private final native String nativeSignerKek(String str);

    private final native String nativeSignerSha256(String str);

    public final String ezDzCv6(Context context) {
        Object qTFpCLH;
        Object qTFpCLH2;
        context.getClass();
        if (!whjgU) {
            return null;
        }
        try {
            qTFpCLH = context.getApplicationInfo().sourceDir;
        } catch (Throwable th) {
            qTFpCLH = new SupportEquals_de7c31(th);
        }
        if (qTFpCLH instanceof SupportEquals_de7c31) {
            qTFpCLH = null;
        }
        String str = (String) qTFpCLH;
        if (str == null) {
            return null;
        }
        try {
            qTFpCLH2 = nativeSignerSha256(str);
        } catch (Throwable th2) {
            qTFpCLH2 = new SupportEquals_de7c31(th2);
        }
        return (String) (qTFpCLH2 instanceof SupportEquals_de7c31 ? null : qTFpCLH2);
    }

    public final boolean f6rOkeW() {
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 20, instructions: 27 */
    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.removeConnection(BlockSplitter.java:166)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.removeExcHandler(BlockExceptionHandler.java:325)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.lambda$prepareTryBlocks$2(BlockExceptionHandler.java:208)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.prepareTryBlocks(BlockExceptionHandler.java:208)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:422)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public final java.lang.String whjgU(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.String r0 = "56E164D0280D23B7DFC33E920548CB3D3113185D3A0B6C6761DEF99E927846C1"
            return r0
            r3.getClass()
            boolean r0 = com.tsuki.mai.core.nativeverify.NativeIdentity.whjgU
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            android.content.pm.ApplicationInfo r3 = r3.getApplicationInfo()     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = r3.sourceDir     // Catch: java.lang.Throwable -> L13
            goto L1a
        L13:
            r3 = move-exception
            SupportEquals_de7c31 r0 = new SupportEquals_de7c31
            r0.<init>(r3)
            r3 = r0
        L1a:
            boolean r0 = r3 instanceof support.SupportEquals_de7c31
            if (r0 == 0) goto L20
            r3 = r1
        L20:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L25
            return r1
        L25:
            java.lang.String r2 = r2.nativeSignerKek(r3)     // Catch: java.lang.Throwable -> L2a
            goto L31
        L2a:
            r2 = move-exception
            SupportEquals_de7c31 r3 = new SupportEquals_de7c31
            r3.<init>(r2)
            r2 = r3
        L31:
            boolean r3 = r2 instanceof support.SupportEquals_de7c31
            if (r3 == 0) goto L37
            goto L38
        L37:
            r1 = r2
        L38:
            java.lang.String r1 = (java.lang.String) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tsuki.mai.core.nativeverify.NativeIdentity.whjgU(android.content.Context):java.lang.String");
    }
}
