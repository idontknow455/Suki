package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import p000.L8Hlh;
import p000.bItHZD;
import p000.bbMhSW;
import p000.e0gonnJC;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface MediationBannerAdapter extends bItHZD {
    View getBannerView();

    @Override // p000.bItHZD, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    /* synthetic */ void onDestroy();

    @Override // p000.bItHZD, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    /* synthetic */ void onPause();

    @Override // p000.bItHZD, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    /* synthetic */ void onResume();

    void requestBannerAd(Context context, e0gonnJC e0gonnjc, Bundle bundle, bbMhSW bbmhsw, L8Hlh l8Hlh, Bundle bundle2);
}
