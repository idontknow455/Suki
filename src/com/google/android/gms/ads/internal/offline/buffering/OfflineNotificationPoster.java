package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import p000.BinderC0730nj;
import p000.C0603k3;
import p000.C0995t1;
import p000.D0BRswPjp;
import p000.InterfaceC0904ql;
import p000.KZiv2iC9;
import p000.Pb4JcqXq;
import p000.Vrbos;
import p000.qY5ToOl;
import p000.yKA2A;
import p000.z3SpmYI;

/* JADX INFO: loaded from: classes.dex */
public class OfflineNotificationPoster extends Worker {
    public final InterfaceC0904ql LyrUgTu;

    public OfflineNotificationPoster(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C0995t1 c0995t1 = C0603k3.HFMOOd6dn.whjgU;
        BinderC0730nj binderC0730nj = new BinderC0730nj();
        c0995t1.getClass();
        this.LyrUgTu = (InterfaceC0904ql) new D0BRswPjp(c0995t1, context, binderC0730nj).ul9uLJUM(context, false);
    }

    @Override // androidx.work.Worker
    public final Vrbos doWork() {
        try {
            this.LyrUgTu.tbvUv(new Pb4JcqXq(getApplicationContext()), new yKA2A(getInputData().whjgU("uri"), getInputData().whjgU("gws_query_id"), getInputData().whjgU("image_url")));
            return new qY5ToOl(z3SpmYI.whjgU);
        } catch (RemoteException unused) {
            return new KZiv2iC9();
        }
    }
}
