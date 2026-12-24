package com.google.android.gms.ads.mediation.rtb;

import android.os.RemoteException;
import javax.annotation.ParametersAreNonnullByDefault;
import p000.Aku6H;
import p000.DqmpEI;
import p000.KbpuTpgBQ;
import p000.MdXcdqO0;
import p000.NVwYL;
import p000.SqO7bfXf;
import p000.ZaS0FdG;
import p000.dPByL;
import p000.pXmDWxn;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public abstract class RtbAdapter extends Aku6H {
    public abstract void collectSignals(KbpuTpgBQ kbpuTpgBQ, NVwYL nVwYL);

    public void loadRtbAppOpenAd(ZaS0FdG zaS0FdG, dPByL dpbyl) {
        loadAppOpenAd(zaS0FdG, dpbyl);
    }

    public void loadRtbBannerAd(SqO7bfXf sqO7bfXf, dPByL dpbyl) {
        loadBannerAd(sqO7bfXf, dpbyl);
    }

    public void loadRtbInterstitialAd(pXmDWxn pxmdwxn, dPByL dpbyl) {
        loadInterstitialAd(pxmdwxn, dpbyl);
    }

    @Deprecated
    public void loadRtbNativeAd(DqmpEI dqmpEI, dPByL dpbyl) {
        loadNativeAd(dqmpEI, dpbyl);
    }

    public void loadRtbNativeAdMapper(DqmpEI dqmpEI, dPByL dpbyl) throws RemoteException {
        loadNativeAdMapper(dqmpEI, dpbyl);
    }

    public void loadRtbRewardedAd(MdXcdqO0 mdXcdqO0, dPByL dpbyl) {
        loadRewardedAd(mdXcdqO0, dpbyl);
    }

    public void loadRtbRewardedInterstitialAd(MdXcdqO0 mdXcdqO0, dPByL dpbyl) {
        loadRewardedInterstitialAd(mdXcdqO0, dpbyl);
    }
}
