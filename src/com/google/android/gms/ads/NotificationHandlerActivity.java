package com.google.android.gms.ads;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import p000.BinderC0730nj;
import p000.C0603k3;
import p000.C0995t1;
import p000.D0BRswPjp;
import p000.InterfaceC0904ql;
import p000.s90;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationHandlerActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            C0995t1 c0995t1 = C0603k3.HFMOOd6dn.whjgU;
            BinderC0730nj binderC0730nj = new BinderC0730nj();
            c0995t1.getClass();
            InterfaceC0904ql interfaceC0904ql = (InterfaceC0904ql) new D0BRswPjp(c0995t1, this, binderC0730nj).ul9uLJUM(this, false);
            if (interfaceC0904ql == null) {
                s90.ul9uLJUM("OfflineUtils is null");
            } else {
                interfaceC0904ql.krCyMP(getIntent());
            }
        } catch (RemoteException e) {
            s90.ul9uLJUM("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        finish();
    }
}
