package support;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportOnconfigurationchang_6e848e implements ComponentCallbacks2 {
    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        Support_e7be89.c3kDDFvK3 = 0L;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i >= 10 || i == 20) {
            Support_e7be89.c3kDDFvK3 = 0L;
        }
    }
}
