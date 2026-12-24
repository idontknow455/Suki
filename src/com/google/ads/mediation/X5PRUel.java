package com.google.ads.mediation;

import android.os.RemoteException;
import p000.BinderC1036u5;
import p000.C0509hi;
import p000.C0955rz;
import p000.InterfaceC0692mi;
import p000.InterfaceC1050uj;
import p000.JeXLXLO;
import p000.MCtRct;
import p000.Nah0nt;
import p000.O2U4fKawy;
import p000.SfPYoFu;
import p000.s90;
import p000.u0UCnMtVZ;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportEzdzcv6_eee0ac extends JeXLXLO {
    public final MCtRct ETXmI;
    public final AbstractAdViewAdapter QVd7WzeM;

    public SupportEzdzcv6_eee0ac(AbstractAdViewAdapter abstractAdViewAdapter, MCtRct mCtRct) {
        this.QVd7WzeM = abstractAdViewAdapter;
        this.ETXmI = mCtRct;
    }

    @Override // p000.lw0
    public final void Je7HgT(Object obj) {
        u0UCnMtVZ u0ucnmtvz = (u0UCnMtVZ) obj;
        AbstractAdViewAdapter abstractAdViewAdapter = this.QVd7WzeM;
        abstractAdViewAdapter.mInterstitialAd = u0ucnmtvz;
        MCtRct mCtRct = this.ETXmI;
        C0955rz c0955rz = new C0955rz(abstractAdViewAdapter, mCtRct);
        C0509hi c0509hi = (C0509hi) u0ucnmtvz;
        c0509hi.getClass();
        try {
            InterfaceC0692mi interfaceC0692mi = c0509hi.ezDzCv6;
            if (interfaceC0692mi != null) {
                interfaceC0692mi.v3ytl(new BinderC1036u5(c0955rz));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
        SfPYoFu sfPYoFu = (SfPYoFu) mCtRct;
        sfPYoFu.getClass();
        Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAdLoaded.");
        try {
            ((InterfaceC1050uj) sfPYoFu.AAWjF6fH).pCMOplmOO();
        } catch (RemoteException e2) {
            s90.ADIKda(e2, "#007 Could not call remote method.");
        }
    }

    @Override // p000.lw0
    public final void VIhQS3(O2U4fKawy o2U4fKawy) {
        ((SfPYoFu) this.ETXmI).UgSSdblux(o2U4fKawy);
    }
}
