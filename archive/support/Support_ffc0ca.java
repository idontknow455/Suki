package support;

import android.content.Context;
import com.tsuki.mai.playback.FrameStepManager;

/* JADX INFO: loaded from: classes3.dex */
public final class Support_ffc0ca implements Support_7dc2da {
    public static final Support_ffc0ca VjuiSz15 = new Support_ffc0ca();

    @Override // support.Support_7dc2da
    public final Object f6rOkeW() {
        try {
            Context contextGNJJJSAf = FrameStepManager.GNJJJSAf();
            if (contextGNJJJSAf != null) {
                FrameStepManager.c3kDDFvK3(contextGNJJJSAf, 30L);
            }
            ViewClickListener_7c92b1.sJLpDVHI.post(new ViewClickListener_4eff5e(9));
        } catch (Throwable unused) {
        }
        return Support_a86e5b.f6rOkeW;
    }
}
