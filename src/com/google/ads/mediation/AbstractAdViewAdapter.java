package com.google.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000.AbstractC0752o4;
import p000.AbstractC1006tc;
import p000.AbstractC1192yd;
import p000.B85RScQ1;
import p000.BinderC0616kg;
import p000.BinderC0653lg;
import p000.BinderC0690mg;
import p000.C0011a5;
import p000.C0459g5;
import p000.C0474gk;
import p000.C0509hi;
import p000.C0603k3;
import p000.C1193ye;
import p000.EOjDpU;
import p000.FvmIop;
import p000.InterfaceC0692mi;
import p000.InterfaceC1010tg;
import p000.L8Hlh;
import p000.M1A8Hm7;
import p000.MCtRct;
import p000.Ss7vX8B;
import p000.WwPa3Zt;
import p000.bbMhSW;
import p000.bqy5N;
import p000.dzCorlQ5;
import p000.e0gonnJC;
import p000.eSe10M;
import p000.hchbQ;
import p000.kt0;
import p000.kvO9QgP;
import p000.mr0;
import p000.p90;
import p000.pJrsw19;
import p000.pj0;
import p000.s90;
import p000.u0UCnMtVZ;
import p000.v81PWyPYL;
import p000.v90;
import p000.x90;
import p000.yI89mjw;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private dzCorlQ5 adLoader;
    protected v81PWyPYL mAdView;
    protected u0UCnMtVZ mInterstitialAd;

    public EOjDpU buildAdRequest(Context context, L8Hlh l8Hlh, Bundle bundle, Bundle bundle2) {
        kvO9QgP kvo9qgp = new kvO9QgP(1);
        Ss7vX8B ss7vX8B = (Ss7vX8B) kvo9qgp.ADIKda;
        Set setUl9uLJUM = l8Hlh.ul9uLJUM();
        if (setUl9uLJUM != null) {
            Iterator it = setUl9uLJUM.iterator();
            while (it.hasNext()) {
                ((HashSet) ss7vX8B.ul9uLJUM).add((String) it.next());
            }
        }
        if (l8Hlh.ezDzCv6()) {
            pj0 pj0Var = C0603k3.HFMOOd6dn.f6rOkeW;
            ((HashSet) ss7vX8B.HFMOOd6dn).add(pj0.ezDzCv6(context));
        }
        if (l8Hlh.f6rOkeW() != -1) {
            ss7vX8B.f6rOkeW = l8Hlh.f6rOkeW() != 1 ? 0 : 1;
        }
        ss7vX8B.whjgU = l8Hlh.whjgU();
        kvo9qgp.x54gS(buildExtrasBundle(bundle, bundle2));
        return new EOjDpU(kvo9qgp);
    }

    public abstract Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2);

    public String getAdUnitId(Bundle bundle) {
        return bundle.getString(AD_UNIT_ID_PARAMETER);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mAdView;
    }

    public u0UCnMtVZ getInterstitialAd() {
        return this.mInterstitialAd;
    }

    public x90 getVideoController() {
        x90 x90Var;
        v81PWyPYL v81pwypyl = this.mAdView;
        if (v81pwypyl == null) {
            return null;
        }
        FvmIop fvmIop = (FvmIop) v81pwypyl.ADIKda.ul9uLJUM;
        synchronized (fvmIop.f6rOkeW) {
            x90Var = fvmIop.whjgU;
        }
        return x90Var;
    }

    public hchbQ newAdLoader(Context context, String str) {
        return new hchbQ(context, str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0043 A[Catch: RemoteException -> 0x0047, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x0047, blocks: (B:10:0x003d, B:12:0x0043), top: B:24:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0038  */
    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, p000.bItHZD, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onDestroy() {
        InterfaceC0692mi interfaceC0692mi;
        v81PWyPYL v81pwypyl = this.mAdView;
        if (v81pwypyl != null) {
            AbstractC1006tc.f6rOkeW(v81pwypyl.getContext());
            if (((Boolean) AbstractC1192yd.l844Z.udFZ2CUi()).booleanValue()) {
                if (((Boolean) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.ShT7yzZT5)).booleanValue()) {
                    AbstractC0752o4.whjgU.execute(new p90(v81pwypyl, 2));
                } else {
                    B85RScQ1 b85RScQ1 = v81pwypyl.ADIKda;
                    b85RScQ1.getClass();
                    try {
                        interfaceC0692mi = (InterfaceC0692mi) b85RScQ1.AAWjF6fH;
                        if (interfaceC0692mi != null) {
                            interfaceC0692mi.wG8XtF();
                        }
                    } catch (RemoteException e) {
                        s90.ADIKda(e, "#007 Could not call remote method.");
                    }
                }
            } else {
                B85RScQ1 b85RScQ2 = v81pwypyl.ADIKda;
                b85RScQ2.getClass();
                interfaceC0692mi = (InterfaceC0692mi) b85RScQ2.AAWjF6fH;
                if (interfaceC0692mi != null) {
                    interfaceC0692mi.wG8XtF();
                }
            }
            this.mAdView = null;
        }
        if (this.mInterstitialAd != null) {
            this.mInterstitialAd = null;
        }
        if (this.adLoader != null) {
            this.adLoader = null;
        }
    }

    public void onImmersiveModeUpdated(boolean z) {
        u0UCnMtVZ u0ucnmtvz = this.mInterstitialAd;
        if (u0ucnmtvz != null) {
            try {
                InterfaceC0692mi interfaceC0692mi = ((C0509hi) u0ucnmtvz).ezDzCv6;
                if (interfaceC0692mi != null) {
                    interfaceC0692mi.IlzY9q(z);
                }
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, p000.bItHZD, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onPause() {
        v81PWyPYL v81pwypyl = this.mAdView;
        if (v81pwypyl != null) {
            AbstractC1006tc.f6rOkeW(v81pwypyl.getContext());
            if (((Boolean) AbstractC1192yd.HFMOOd6dn.udFZ2CUi()).booleanValue()) {
                if (((Boolean) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.ZlL054B)).booleanValue()) {
                    AbstractC0752o4.whjgU.execute(new p90(v81pwypyl, 0));
                    return;
                }
            }
            B85RScQ1 b85RScQ1 = v81pwypyl.ADIKda;
            b85RScQ1.getClass();
            try {
                InterfaceC0692mi interfaceC0692mi = (InterfaceC0692mi) b85RScQ1.AAWjF6fH;
                if (interfaceC0692mi != null) {
                    interfaceC0692mi.whjgU();
                }
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, p000.bItHZD, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onResume() {
        v81PWyPYL v81pwypyl = this.mAdView;
        if (v81pwypyl != null) {
            AbstractC1006tc.f6rOkeW(v81pwypyl.getContext());
            if (((Boolean) AbstractC1192yd.pCMOplmOO.udFZ2CUi()).booleanValue()) {
                if (((Boolean) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.IALHzKX)).booleanValue()) {
                    AbstractC0752o4.whjgU.execute(new p90(v81pwypyl, 1));
                    return;
                }
            }
            B85RScQ1 b85RScQ1 = v81pwypyl.ADIKda;
            b85RScQ1.getClass();
            try {
                InterfaceC0692mi interfaceC0692mi = (InterfaceC0692mi) b85RScQ1.AAWjF6fH;
                if (interfaceC0692mi != null) {
                    interfaceC0692mi.ezDzCv6();
                }
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, e0gonnJC e0gonnjc, Bundle bundle, bbMhSW bbmhsw, L8Hlh l8Hlh, Bundle bundle2) {
        v81PWyPYL v81pwypyl = new v81PWyPYL(context);
        this.mAdView = v81pwypyl;
        v81pwypyl.setAdSize(new bbMhSW(bbmhsw.f6rOkeW, bbmhsw.whjgU));
        this.mAdView.setAdUnitId(getAdUnitId(bundle));
        this.mAdView.setAdListener(new C0011a5(this, e0gonnjc));
        this.mAdView.f6rOkeW(buildAdRequest(context, l8Hlh, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, MCtRct mCtRct, Bundle bundle, L8Hlh l8Hlh, Bundle bundle2) {
        u0UCnMtVZ.f6rOkeW(context, getAdUnitId(bundle), buildAdRequest(context, l8Hlh, bundle2, bundle), new SupportEzdzcv6_eee0ac(this, mCtRct));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(Context context, WwPa3Zt wwPa3Zt, Bundle bundle, pJrsw19 pjrsw19, Bundle bundle2) {
        bqy5N bqy5n;
        yI89mjw yi89mjw;
        int i;
        v90 v90Var = new v90(this, wwPa3Zt);
        hchbQ hchbqNewAdLoader = newAdLoader(context, bundle.getString(AD_UNIT_ID_PARAMETER));
        hchbqNewAdLoader.getClass();
        InterfaceC1010tg interfaceC1010tg = hchbqNewAdLoader.whjgU;
        int i2 = 5;
        try {
            interfaceC1010tg.yNIvh7A(new kt0(v90Var));
        } catch (RemoteException unused) {
            s90.AAWjF6fH(5);
        }
        C0474gk c0474gk = (C0474gk) pjrsw19;
        c0474gk.getClass();
        bqy5N bqy5n2 = new bqy5N();
        C1193ye c1193ye = c0474gk.ul9uLJUM;
        int i3 = 3;
        if (c1193ye == null) {
            bqy5n = new bqy5N(bqy5n2);
        } else {
            int i4 = c1193ye.ADIKda;
            if (i4 == 2) {
                bqy5n2.l844Z = c1193ye.yzolvGg;
            } else {
                if (i4 != 3) {
                    if (i4 == 4) {
                        bqy5n2.HFMOOd6dn = c1193ye.wZgCypW;
                        bqy5n2.ezDzCv6 = c1193ye.K9OlLG;
                    }
                }
                mr0 mr0Var = c1193ye.LyrUgTu;
                if (mr0Var != null) {
                    bqy5n2.UgSSdblux = new eSe10M(mr0Var);
                }
                bqy5n2.l844Z = c1193ye.yzolvGg;
            }
            bqy5n2.f6rOkeW = c1193ye.AAWjF6fH;
            bqy5n2.whjgU = c1193ye.QVd7WzeM;
            bqy5n2.ul9uLJUM = c1193ye.ETXmI;
            bqy5n = new bqy5N(bqy5n2);
        }
        try {
            interfaceC1010tg.kpJ6UDC(new C1193ye(bqy5n));
        } catch (RemoteException unused2) {
            s90.AAWjF6fH(5);
        }
        C0474gk c0474gk2 = (C0474gk) pjrsw19;
        HashMap map = c0474gk2.HFMOOd6dn;
        ArrayList arrayList = c0474gk2.l844Z;
        C1193ye c1193ye2 = c0474gk2.ul9uLJUM;
        yI89mjw yi89mjw2 = new yI89mjw();
        if (c1193ye2 == null) {
            yi89mjw = new yI89mjw(yi89mjw2);
        } else {
            int i5 = c1193ye2.ADIKda;
            if (i5 == 2) {
                yi89mjw2.ul9uLJUM = c1193ye2.yzolvGg;
            } else {
                if (i5 != 3) {
                    if (i5 == 4) {
                        yi89mjw2.UgSSdblux = c1193ye2.wZgCypW;
                        yi89mjw2.whjgU = c1193ye2.K9OlLG;
                        int i6 = c1193ye2.VqSO4Lt;
                        yi89mjw2.HFMOOd6dn = c1193ye2.qLct9R1Ik;
                        yi89mjw2.pCMOplmOO = i6;
                        int i7 = c1193ye2.rj2oTU;
                        if (i7 == 0) {
                            i3 = 1;
                        } else if (i7 != 2) {
                            if (i7 == 1) {
                                i3 = 2;
                            } else {
                                i3 = 1;
                            }
                        }
                        yi89mjw2.ADIKda = i3;
                    }
                }
                mr0 mr0Var2 = c1193ye2.LyrUgTu;
                if (mr0Var2 != null) {
                    yi89mjw2.l844Z = new eSe10M(mr0Var2);
                }
                yi89mjw2.ul9uLJUM = c1193ye2.yzolvGg;
            }
            yi89mjw2.f6rOkeW = c1193ye2.AAWjF6fH;
            yi89mjw2.ezDzCv6 = c1193ye2.ETXmI;
            yi89mjw = new yI89mjw(yi89mjw2);
        }
        hchbqNewAdLoader.whjgU(yi89mjw);
        if (arrayList.contains("6")) {
            try {
                interfaceC1010tg.ICM9sxe(new BinderC0690mg(0, v90Var));
            } catch (RemoteException unused3) {
                s90.AAWjF6fH(i2);
            }
        }
        if (arrayList.contains("3")) {
            for (String str : map.keySet()) {
                BinderC0616kg binderC0616kg = null;
                v90 v90Var2 = true != ((Boolean) map.get(str)).booleanValue() ? null : v90Var;
                M1A8Hm7 m1A8Hm7 = new M1A8Hm7(v90Var, i2, v90Var2);
                try {
                    BinderC0653lg binderC0653lg = new BinderC0653lg(m1A8Hm7);
                    if (v90Var2 != null) {
                        binderC0616kg = new BinderC0616kg(m1A8Hm7);
                    }
                    interfaceC1010tg.OgsYTs(str, binderC0653lg, binderC0616kg);
                    i = 5;
                } catch (RemoteException unused4) {
                    i = 5;
                    s90.AAWjF6fH(5);
                }
                i2 = i;
            }
        }
        dzCorlQ5 dzcorlq5F6rOkeW = hchbqNewAdLoader.f6rOkeW();
        this.adLoader = dzcorlq5F6rOkeW;
        dzcorlq5F6rOkeW.f6rOkeW(buildAdRequest(context, pjrsw19, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        u0UCnMtVZ u0ucnmtvz = this.mInterstitialAd;
        if (u0ucnmtvz != null) {
            u0ucnmtvz.whjgU(null);
        }
    }
}
