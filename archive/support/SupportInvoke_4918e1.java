package support;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportInvoke_4918e1 implements Support_c5689e {
    public final /* synthetic */ long GNJJJSAf;
    public final /* synthetic */ String VjuiSz15;

    public SupportInvoke_4918e1(String str, long j) {
        this.VjuiSz15 = str;
        this.GNJJJSAf = j;
    }

    @Override // support.Support_c5689e
    public final Object invoke(Object obj) {
        SupportCgcjahsiim_3c7454.gF9zmS4(obj, "null cannot be cast to non-null type android.content.Context");
        F1y8PiV f1y8PiV = new F1y8PiV((Context) obj, false);
        f1y8PiV.GNJJJSAf();
        ViewClickListener_c7dba1.TmbWSdE(f1y8PiV, this.VjuiSz15, this.GNJJJSAf, false);
        return f1y8PiV;
    }
}
