package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import p000.L8Hlh;
import p000.MCtRct;
import p000.bItHZD;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface MediationInterstitialAdapter extends bItHZD {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, MCtRct mCtRct, Bundle bundle, L8Hlh l8Hlh, Bundle bundle2);

    void showInterstitial();
}
