package support;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.tsuki.mai.p006ui.PickWhipManager;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportF6rokew_91a6fc implements Support_7dc2da {
    @Override // support.Support_7dc2da
    public final Object f6rOkeW() {
        Window window;
        View decorView;
        PickWhipManager.wMfnL4Ss(!PickWhipManager.UHRdfFZU);
        Activity activityGKq38MfC = ViewClickListener_7c92b1.GKq38MfC();
        if (activityGKq38MfC != null && (window = activityGKq38MfC.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.performHapticFeedback(4);
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
