package support;

import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class Support_ac91aa implements Support_c5689e {
    public final /* synthetic */ long GNJJJSAf;
    public final /* synthetic */ String VjuiSz15;

    public Support_ac91aa(String str, long j) {
        this.VjuiSz15 = str;
        this.GNJJJSAf = j;
    }

    @Override // support.Support_c5689e
    public final Object invoke(Object obj) {
        if (obj instanceof LinearLayout) {
            ViewClickListener_c7dba1.TmbWSdE((LinearLayout) obj, this.VjuiSz15, this.GNJJJSAf, true);
        }
        return Support_a86e5b.f6rOkeW;
    }
}
