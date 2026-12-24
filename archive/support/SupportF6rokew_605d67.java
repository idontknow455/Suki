package support;

import android.content.Context;
import com.tsuki.mai.clipboard.TsukiPresetEffectsHelper;
import com.tsuki.mai.p006ui.TsukiUiKit;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportF6rokew_605d67 implements Support_7dc2da {
    public final /* synthetic */ Object CGCJaHsiIM;
    public final /* synthetic */ boolean GNJJJSAf;
    public final /* synthetic */ Object UHRdfFZU;
    public final /* synthetic */ Object VjuiSz15;
    public final /* synthetic */ Object gF9zmS4;

    public SupportF6rokew_605d67(Object obj, boolean z, Object obj2, Object obj3, Object obj4) {
        this.VjuiSz15 = obj;
        this.GNJJJSAf = z;
        this.CGCJaHsiIM = obj2;
        this.gF9zmS4 = obj3;
        this.UHRdfFZU = obj4;
    }

    @Override // support.Support_7dc2da
    public final Object f6rOkeW() {
        String str;
        WeakReference weakReference = TsukiPresetEffectsHelper.VjuiSz15;
        Context contextBt1LRXd93 = TsukiPresetEffectsHelper.bt1LRXd93((Context) TsukiPresetEffectsHelper.wZxlcMa(TsukiPresetEffectsHelper.ZpsnwqfzIQ));
        HashSet hashSetTmbWSdE = TsukiPresetEffectsHelper.TmbWSdE(this.VjuiSz15);
        if (hashSetTmbWSdE.isEmpty()) {
            TsukiPresetEffectsHelper.qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Pilih minimal 1 properti terlebih dahulu" : "Select at least 1 property first");
            return SupportTostring_a86e5b.f6rOkeW;
        }
        if (!this.GNJJJSAf) {
            TsukiPresetEffectsHelper.qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Nama preset tidak boleh kosong" : "Preset name cannot be empty");
            return SupportTostring_a86e5b.f6rOkeW;
        }
        if ((this.CGCJaHsiIM instanceof GDlMcAC) && (this.VjuiSz15 instanceof ArrayList) && (this.gF9zmS4 instanceof Support_d4d68a) && (this.UHRdfFZU instanceof Support_d4d68a)) {
            ArrayList arrayListOoSFfuaRsz = TsukiPresetEffectsHelper.OoSFfuaRsz();
            if (arrayListOoSFfuaRsz.size() > 1) {
                boolean zBe1UVu8 = TsukiPresetEffectsHelper.be1UVu8(this.UHRdfFZU, true);
                String strHwGIq43 = TsukiPresetEffectsHelper.hwGIq43(this.gF9zmS4, (SupportWhjgu_4e0584) arrayListOoSFfuaRsz.get(0));
                try {
                    int size = arrayListOoSFfuaRsz.size();
                    for (int i = 0; i < size; i++) {
                        SupportWhjgu_4e0584 wrzndvw = (SupportWhjgu_4e0584) arrayListOoSFfuaRsz.get(i);
                        WeakReference weakReference2 = TsukiPresetEffectsHelper.VjuiSz15;
                        TsukiPresetEffectsHelper.GKxeFnE = wrzndvw;
                        String strUl9uLJUM = SupportAawjf6fh_417ed0.ul9uLJUM(wrzndvw);
                        if (i == 0) {
                            str = strHwGIq43;
                        } else if (strUl9uLJUM == null || strUl9uLJUM.length() == 0) {
                            str = strHwGIq43 + " (" + (i + 1) + ')';
                        } else {
                            str = strHwGIq43 + " (" + strUl9uLJUM + ')';
                        }
                        ((GDlMcAC) this.CGCJaHsiIM).whjgU(str, hashSetTmbWSdE, Boolean.valueOf(zBe1UVu8));
                    }
                } finally {
                    WeakReference weakReference3 = TsukiPresetEffectsHelper.VjuiSz15;
                    TsukiPresetEffectsHelper.GKxeFnE = null;
                }
            } else {
                new tvhOt(this.CGCJaHsiIM, this.VjuiSz15, this.gF9zmS4, this.UHRdfFZU, 9).f6rOkeW();
            }
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
