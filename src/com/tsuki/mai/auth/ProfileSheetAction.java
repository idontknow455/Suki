package com.tsuki.mai.auth;

import android.content.Context;
import p000.OeH2scV0n;
import p000.RHta768t;

/* JADX INFO: loaded from: classes3.dex */
public final class ProfileSheetAction implements OeH2scV0n {
    public final Context context;

    public ProfileSheetAction(Context context) {
        this.context = context;
    }

    @Override // p000.OeH2scV0n
    public final Object f6rOkeW() {
        TelegramGateOverlay.showAccountSheet(this.context);
        return RHta768t.f6rOkeW;
    }
}
