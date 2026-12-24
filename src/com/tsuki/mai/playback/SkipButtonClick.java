package com.tsuki.mai.playback;

import support.Support_7dc2da;
import support.SupportTostring_a86e5b;

/* JADX INFO: loaded from: classes3.dex */
public final class SkipButtonClick implements Support_7dc2da {
    private static final SkipButtonClick LEFT = new SkipButtonClick(false, null);
    private static final SkipButtonClick RIGHT = new SkipButtonClick(true, null);
    public final boolean forward;
    public Support_7dc2da normalAction;
    public boolean normalEnabled = true;

    public SkipButtonClick(boolean z, Support_7dc2da oeH2scV0n) {
        this.forward = z;
        this.normalAction = oeH2scV0n;
    }

    public static SkipButtonClick get(boolean z, Support_7dc2da oeH2scV0n) {
        SkipButtonClick skipButtonClick = z ? RIGHT : LEFT;
        skipButtonClick.normalAction = oeH2scV0n;
        return skipButtonClick;
    }

    @Override // support.Support_7dc2da
    public Object f6rOkeW() {
        FrameStepManager.onButtonClick(this.forward, this);
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
