package support;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.tsuki.mai.clipboard.TsukiPresetEffectsHelper;
import com.tsuki.mai.p006ui.MoveStyleManager;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewClickListener_2b635c implements View.OnClickListener {
    public final /* synthetic */ Context CGCJaHsiIM;
    public final /* synthetic */ Object GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;
    public final /* synthetic */ Object gF9zmS4;

    public /* synthetic */ ViewClickListener_2b635c(SupportF6rokew_505513 iNj0gv, Context context, Object obj, int i) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = iNj0gv;
        this.CGCJaHsiIM = context;
        this.gF9zmS4 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.VjuiSz15) {
            case 0:
                TsukiPresetEffectsHelper.sJLpDVHI((SupportF6rokew_505513) this.GNJJJSAf, this.CGCJaHsiIM);
                ((RunnableTask_ccb206) this.gF9zmS4).run();
                break;
            case 1:
                if (TsukiPresetEffectsHelper.Pklcmu2((SupportF6rokew_505513) this.GNJJJSAf, this.CGCJaHsiIM, true)) {
                    ((Dialog) this.gF9zmS4).dismiss();
                }
                break;
            default:
                view.performHapticFeedback(4);
                MoveStyleManager.UHRdfFZU(this.CGCJaHsiIM, (String) this.GNJJJSAf);
                ((Dialog) this.gF9zmS4).dismiss();
                break;
        }
    }

    public /* synthetic */ ViewClickListener_2b635c(Context context, String str, Dialog dialog) {
        this.VjuiSz15 = 2;
        this.CGCJaHsiIM = context;
        this.GNJJJSAf = str;
        this.gF9zmS4 = dialog;
    }
}
