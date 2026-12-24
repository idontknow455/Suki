package support;

import com.tsuki.mai.clipboard.TsukiPresetEffectsHelper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportInvoke_518cb4 implements Support_c5689e {
    public final /* synthetic */ Object VjuiSz15;

    public SupportInvoke_518cb4(Object obj) {
        this.VjuiSz15 = obj;
    }

    @Override // support.Support_c5689e
    public final Object invoke(Object obj) {
        WeakReference weakReference = TsukiPresetEffectsHelper.VjuiSz15;
        TsukiPresetEffectsHelper.iAaOLnv = true;
        Object obj2 = this.VjuiSz15;
        if ((obj2 instanceof Support_d4d68a) && (obj instanceof Boolean)) {
            ((Support_d4d68a) obj2).setValue(obj);
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
