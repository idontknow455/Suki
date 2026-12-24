package com.google.android.gms.ads;

import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import p000.BinderC0730nj;
import p000.C0603k3;
import p000.C0995t1;
import p000.D0BRswPjp;
import p000.InterfaceC0904ql;
import p000.s90;

/* JADX INFO: loaded from: classes.dex */
public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        try {
            C0995t1 c0995t1 = C0603k3.HFMOOd6dn.whjgU;
            BinderC0730nj binderC0730nj = new BinderC0730nj();
            c0995t1.getClass();
            ((InterfaceC0904ql) new D0BRswPjp(c0995t1, this, binderC0730nj).ul9uLJUM(this, false)).krCyMP(intent);
        } catch (RemoteException e) {
            s90.ul9uLJUM("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
        }
    }
}
