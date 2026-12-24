package com.google.p005ai.edge.litert;

import java.util.concurrent.atomic.AtomicBoolean;
import p000.xd5R7wH;

/* JADX INFO: loaded from: classes.dex */
public abstract class JniHandle implements AutoCloseable {
    private final AtomicBoolean destroyed = new AtomicBoolean(false);
    private final long handle;

    public JniHandle(long j) {
        this.handle = j;
    }

    public final void assertNotDestroyed() {
        if (this.destroyed.get()) {
            xd5R7wH.UgSSdblux("The handle has been destroyed.");
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.destroyed.compareAndSet(false, true)) {
            destroy();
        }
    }

    public abstract void destroy();

    /* JADX INFO: renamed from: getHandle$third_party_odml_litert_litert_kotlin_litert_api_for_maven */
    public final long m8xd49d20cb() {
        return this.handle;
    }
}
