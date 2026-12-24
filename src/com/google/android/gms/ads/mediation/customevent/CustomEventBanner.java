package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import p000.L8Hlh;
import p000.bbMhSW;
import p000.mCO9Zyg;
import p000.u0Vq0;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface CustomEventBanner extends mCO9Zyg {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestBannerAd(Context context, u0Vq0 u0vq0, String str, bbMhSW bbmhsw, L8Hlh l8Hlh, Bundle bundle);
}
