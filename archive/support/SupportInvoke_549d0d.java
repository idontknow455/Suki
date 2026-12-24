package support;

import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportInvoke_549d0d implements Support_c5689e {
    public final /* synthetic */ long GNJJJSAf;
    public final /* synthetic */ String VjuiSz15;

    public SupportInvoke_549d0d(String str, long j) {
        this.VjuiSz15 = str;
        this.GNJJJSAf = j;
    }

    @Override // support.Support_c5689e
    public final Object invoke(Object obj) {
        if (obj instanceof LinearLayout) {
            ViewClickListener_c7dba1.TmbWSdE((LinearLayout) obj, this.VjuiSz15, this.GNJJJSAf, false);
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
