package com.tsuki.mai.effects.loader;

import support.ViewClickListener_ec52d9;
import support.Support_7dc2da;
import support.SupportTostring_a86e5b;
import support.Support_c5689e;

/* JADX INFO: loaded from: classes3.dex */
public final class SuiteOnClick implements Support_7dc2da, Support_c5689e {
    public static final SuiteOnClick INSTANCE = new SuiteOnClick();

    @Override // support.Support_7dc2da
    public final Object f6rOkeW() {
        ViewClickListener_ec52d9.openSuiteManager();
        return SupportTostring_a86e5b.f6rOkeW;
    }

    @Override // support.Support_c5689e
    public final Object invoke(Object obj) {
        return f6rOkeW();
    }
}
