package support;

import com.tsuki.mai.p006ui.PickWhipManager;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportInvoke_e1f91b implements Support_c5689e {
    public final /* synthetic */ String VjuiSz15;

    public SupportInvoke_e1f91b(String str) {
        this.VjuiSz15 = str;
    }

    @Override // support.Support_c5689e
    public final Object invoke(Object obj) {
        if (obj instanceof HCC68jVF) {
            HCC68jVF hCC68jVF = (HCC68jVF) obj;
            if (hCC68jVF.ADIKda()) {
                long jUl9uLJUM = hCC68jVF.ul9uLJUM(0L);
                long jK9OlLG = hCC68jVF.K9OlLG();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jUl9uLJUM >>> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jUl9uLJUM & 4294967295L));
                int i = (int) (jK9OlLG >>> 32);
                int i2 = (int) (jK9OlLG & 4294967295L);
                if (i > 0 && i2 > 0) {
                    PickWhipManager pickWhipManager = PickWhipManager.VjuiSz15;
                    Support_4297f6 cmskgjpjPQeTSVc = PickWhipManager.PQeTSVc(this.VjuiSz15);
                    cmskgjpjPQeTSVc.c3kDDFvK3 = fIntBitsToFloat;
                    cmskgjpjPQeTSVc.sJLpDVHI = fIntBitsToFloat2;
                    cmskgjpjPQeTSVc.IIZXRTC = fIntBitsToFloat + i;
                    cmskgjpjPQeTSVc.be1UVu8 = fIntBitsToFloat2 + i2;
                    cmskgjpjPQeTSVc.PQeTSVc = PickWhipManager.UHRdfFZU();
                    cmskgjpjPQeTSVc.hwGIq43 = true;
                    PickWhipManager.w0KhwPmH4();
                }
            }
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
