package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import p000.E0X4tp5e;
import p000.L8Hlh;
import p000.mCO9Zyg;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface CustomEventInterstitial extends mCO9Zyg {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, E0X4tp5e e0X4tp5e, String str, L8Hlh l8Hlh, Bundle bundle);

    void showInterstitial();
}
