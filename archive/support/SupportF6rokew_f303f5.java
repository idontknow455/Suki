package support;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.tsuki.mai.p006ui.LandscapeIdlePanel;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportF6rokew_f303f5 implements Support_7dc2da {
    @Override // support.Support_7dc2da
    public final Object f6rOkeW() {
        Window window;
        View decorView;
        LandscapeIdlePanel.GKq38MfC(!LandscapeIdlePanel.be1UVu8);
        Activity activityGKq38MfC = ViewClickListener_7c92b1.GKq38MfC();
        if (activityGKq38MfC != null && (window = activityGKq38MfC.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.performHapticFeedback(4);
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
