package support;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.tsuki.mai.p006ui.PickWhipManager;
import com.tsuki.mai.playback.MotionBlurLayerManager;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportF6rokew_7adcd8 implements Support_7dc2da {
    public final /* synthetic */ String VjuiSz15;

    public SupportF6rokew_7adcd8(String str) {
        this.VjuiSz15 = str;
    }

    @Override // support.Support_7dc2da
    public final Object f6rOkeW() {
        Window window;
        View decorView;
        String str = this.VjuiSz15;
        PickWhipManager pickWhipManager = PickWhipManager.VjuiSz15;
        try {
            Object obj = PickWhipManager.DPcYq08IPM.get();
            Map map = (obj instanceof Map) && !(obj instanceof Support_e72be8) ? (Map) obj : null;
            if (map != null) {
                map.put(str, Boolean.valueOf(!SupportCgcjahsiim_3c7454.GNJJJSAf(map.get(str), Boolean.TRUE)));
                MotionBlurLayerManager.GEi5BTC();
                PickWhipManager pickWhipManager2 = PickWhipManager.VjuiSz15;
                PickWhipManager.GNJJJSAf();
                Activity activityGKq38MfC = ViewClickListener_7c92b1.GKq38MfC();
                if (activityGKq38MfC != null && (window = activityGKq38MfC.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                    decorView.performHapticFeedback(4);
                }
            }
        } catch (Throwable unused) {
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
