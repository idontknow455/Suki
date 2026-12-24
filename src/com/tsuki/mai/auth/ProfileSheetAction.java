package com.tsuki.mai.auth;

import android.content.Context;
import support.Support_7dc2da;
import support.SupportTostring_a86e5b;

/* JADX INFO: loaded from: classes3.dex */
public final class ProfileSheetAction implements Support_7dc2da {
    public final Context context;

    public ProfileSheetAction(Context context) {
        this.context = context;
    }

    @Override // support.Support_7dc2da
    public final Object f6rOkeW() {
        TelegramGateOverlay.showAccountSheet(this.context);
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
