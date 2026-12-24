package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import p000.AbstractC1006tc;
import p000.C0100cl;
import p000.C0101cm;
import p000.C0369dq;
import p000.C0459g5;
import p000.C0467gd;
import p000.InterfaceC1050uj;
import p000.L8Hlh;
import p000.MCtRct;
import p000.Nah0nt;
import p000.SfPYoFu;
import p000.UtE8I3HR0;
import p000.d22;
import p000.dFMsijD;
import p000.h32;
import p000.s90;
import p000.vQk05GH;
import p000.z71;

/* JADX INFO: loaded from: classes2.dex */
public final class Suki_eb75ea implements MediationInterstitialAdapter {
    public Uri ezDzCv6;
    public Activity f6rOkeW;
    public MCtRct whjgU;

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onDestroy() {
        s90.ezDzCv6("Destroying AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onPause() {
        s90.ezDzCv6("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onResume() {
        s90.ezDzCv6("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(Context context, MCtRct mCtRct, Bundle bundle, L8Hlh l8Hlh, Bundle bundle2) {
        this.whjgU = mCtRct;
        if (mCtRct == null) {
            s90.HFMOOd6dn("Listener not set for mediation. Returning.");
            return;
        }
        if (!(context instanceof Activity)) {
            s90.HFMOOd6dn("AdMobCustomTabs can only work with Activity context. Bailing out.");
            ((SfPYoFu) this.whjgU).whjgU();
            return;
        }
        if (!C0467gd.f6rOkeW(context)) {
            s90.HFMOOd6dn("Default browser does not support custom tabs. Bailing out.");
            ((SfPYoFu) this.whjgU).whjgU();
            return;
        }
        String string = bundle.getString("tab_url");
        if (TextUtils.isEmpty(string)) {
            s90.HFMOOd6dn("The tab_url retrieved from mediation metadata is empty. Bailing out.");
            ((SfPYoFu) this.whjgU).whjgU();
            return;
        }
        this.f6rOkeW = (Activity) context;
        this.ezDzCv6 = Uri.parse(string);
        SfPYoFu sfPYoFu = (SfPYoFu) this.whjgU;
        sfPYoFu.getClass();
        Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAdLoaded.");
        try {
            ((InterfaceC1050uj) sfPYoFu.AAWjF6fH).pCMOplmOO();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        UtE8I3HR0 utE8I3HR0WhjgU = new dFMsijD(1, false).whjgU();
        ((Intent) utE8I3HR0WhjgU.AAWjF6fH).setData(this.ezDzCv6);
        d22.ETXmI.post(new z71(this, new AdOverlayInfoParcel(new C0101cm((Intent) utE8I3HR0WhjgU.AAWjF6fH, null), null, new C0100cl(this), null, new vQk05GH(0, 0, false), null, null, ""), false, 24));
        h32 h32Var = h32.YjE2wtb2;
        C0369dq c0369dq = h32Var.pCMOplmOO.yzolvGg;
        c0369dq.getClass();
        h32Var.QVd7WzeM.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (c0369dq.f6rOkeW) {
            try {
                if (c0369dq.ezDzCv6 == 3) {
                    if (c0369dq.whjgU + ((Long) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.qbqfZ)).longValue() <= jCurrentTimeMillis) {
                        c0369dq.ezDzCv6 = 1;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h32Var.QVd7WzeM.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        synchronized (c0369dq.f6rOkeW) {
            try {
                if (c0369dq.ezDzCv6 != 2) {
                    return;
                }
                c0369dq.ezDzCv6 = 3;
                if (c0369dq.ezDzCv6 == 3) {
                    c0369dq.whjgU = jCurrentTimeMillis2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
