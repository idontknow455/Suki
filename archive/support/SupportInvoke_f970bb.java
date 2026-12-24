package support;

import com.tsuki.mai.p006ui.PickWhipManager;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportInvoke_f970bb implements Support_c5689e {
    public final /* synthetic */ String VjuiSz15;

    public SupportInvoke_f970bb(String str) {
        this.VjuiSz15 = str;
    }

    @Override // support.Support_c5689e
    public final Object invoke(Object obj) {
        if (obj instanceof HCC68jVF) {
            HCC68jVF hCC68jVF = (HCC68jVF) obj;
            if (hCC68jVF.ADIKda()) {
                long jUl9uLJUM = hCC68jVF.ul9uLJUM(0L);
                long jK9OlLG = hCC68jVF.K9OlLG();
                Float.intBitsToFloat((int) (jUl9uLJUM >>> 32));
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jUl9uLJUM & 4294967295L));
                int i = (int) (jK9OlLG & 4294967295L);
                if (i > 0) {
                    PickWhipManager pickWhipManager = PickWhipManager.VjuiSz15;
                    Support_4297f6 cmskgjpjPQeTSVc = PickWhipManager.PQeTSVc(this.VjuiSz15);
                    cmskgjpjPQeTSVc.CGCJaHsiIM = fIntBitsToFloat;
                    cmskgjpjPQeTSVc.gF9zmS4 = fIntBitsToFloat + i;
                    cmskgjpjPQeTSVc.UHRdfFZU = PickWhipManager.UHRdfFZU();
                    cmskgjpjPQeTSVc.GKq38MfC = true;
                    PickWhipManager.w0KhwPmH4();
                }
            }
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
