package support;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tsuki.mai.clipboard.TsukiPresetEffectsHelper;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewClickListener_88017e implements View.OnClickListener {
    public final /* synthetic */ Object CGCJaHsiIM;
    public final /* synthetic */ Object GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ ViewClickListener_88017e(int i, Object obj, Object obj2) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = obj;
        this.CGCJaHsiIM = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Support_02af34 nxvupiezev;
        switch (this.VjuiSz15) {
            case 0:
                TextView textView = (TextView) this.GNJJJSAf;
                Activity activity = (Activity) this.CGCJaHsiIM;
                textView.setEnabled(false);
                textView.setAlpha(0.65f);
                textView.setText("Checking...");
                Support_02af34 nxvupiezev2 = Support_02af34.be1UVu8;
                if (nxvupiezev2 == null) {
                    synchronized (Support_02af34.class) {
                        nxvupiezev = Support_02af34.be1UVu8;
                        if (nxvupiezev == null) {
                            nxvupiezev = new Support_02af34(activity);
                            Support_02af34.be1UVu8 = nxvupiezev;
                        }
                        break;
                    }
                    nxvupiezev2 = nxvupiezev;
                }
                nxvupiezev2.UHRdfFZU.execute(new RunnableTask_8a617f(5, nxvupiezev2, new SupportGnjjjsaf_92e0c0(textView, activity)));
                return;
            case 1:
                TsukiPresetEffectsHelper.CGCJaHsiIM((Context) this.GNJJJSAf, (RunnableTask_ccb206) this.CGCJaHsiIM);
                return;
            case 2:
                TsukiPresetEffectsHelper.VjuiSz15((Context) this.GNJJJSAf, (Dialog) this.CGCJaHsiIM);
                return;
            case 3:
                ((Dialog) this.GNJJJSAf).dismiss();
                ((RunnableTask_ccb206) this.CGCJaHsiIM).run();
                return;
            case 4:
                HashSet hashSet = SupportCgcjahsiim_8e8a49.IIZXRTC;
                String str = (String) this.GNJJJSAf;
                if (!hashSet.remove(str)) {
                    hashSet.add(str);
                }
                SupportCgcjahsiim_8e8a49.GNJJJSAf((Activity) this.CGCJaHsiIM);
                return;
            case 5:
                Dialog dialog = SupportCgcjahsiim_8e8a49.VjuiSz15;
                SupportCgcjahsiim_8e8a49.VjuiSz15((Activity) this.CGCJaHsiIM, (Support_dbadaf) this.GNJJJSAf);
                return;
            default:
                SupportCgcjahsiim_8e8a49.GKq38MfC = "";
                EditText editText = SupportCgcjahsiim_8e8a49.UHRdfFZU;
                if (editText != null) {
                    editText.setText("");
                }
                ((FrameLayout) this.GNJJJSAf).setVisibility(8);
                SupportCgcjahsiim_8e8a49.GNJJJSAf((Activity) this.CGCJaHsiIM);
                return;
        }
    }

    public /* synthetic */ ViewClickListener_88017e(Activity activity, Support_dbadaf rVOPG4v9f) {
        this.VjuiSz15 = 5;
        this.CGCJaHsiIM = activity;
        this.GNJJJSAf = rVOPG4v9f;
    }
}
