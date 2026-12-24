package com.tsuki.mai.effects.loader;

import p000.KfSuiteUi;
import p000.OeH2scV0n;
import p000.RHta768t;
import p000.dLG4I;

/* JADX INFO: loaded from: classes3.dex */
public final class SuiteOnClick implements OeH2scV0n, dLG4I {
    public static final SuiteOnClick INSTANCE = new SuiteOnClick();

    @Override // p000.OeH2scV0n
    public final Object f6rOkeW() {
        KfSuiteUi.openSuiteManager();
        return RHta768t.f6rOkeW;
    }

    @Override // p000.dLG4I
    public final Object invoke(Object obj) {
        return f6rOkeW();
    }
}
