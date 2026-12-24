package support;

import android.content.Context;
import android.widget.Toast;
import com.tsuki.mai.clipboard.TsukiPresetEffectsHelper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableTask_c50f04 implements Runnable {
    public final /* synthetic */ String GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ RunnableTask_c50f04(String str, int i) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.VjuiSz15) {
            case 0:
                WeakReference weakReference = TsukiPresetEffectsHelper.VjuiSz15;
                TsukiPresetEffectsHelper.C2fDXoB(this.GNJJJSAf);
                break;
            default:
                String str = this.GNJJJSAf;
                Context context = SupportCgcjahsiim_3f2a06.CGCJaHsiIM;
                if (context != null) {
                    try {
                        Toast toast = SupportCgcjahsiim_3f2a06.GKq38MfC;
                        if (toast != null) {
                            toast.cancel();
                        }
                        break;
                    } catch (Throwable unused) {
                    }
                    Toast toastMakeText = Toast.makeText(context, str, 0);
                    toastMakeText.show();
                    SupportCgcjahsiim_3f2a06.GKq38MfC = toastMakeText;
                    break;
                }
                break;
        }
    }
}
