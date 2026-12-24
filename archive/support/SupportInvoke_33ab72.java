package support;

import com.tsuki.mai.p006ui.PickWhipManager;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportInvoke_33ab72 implements Support_c5689e {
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
                    PickWhipManager.GEi5BTC = fIntBitsToFloat;
                    PickWhipManager.G6qHT2S = fIntBitsToFloat2;
                    PickWhipManager.b41aE3Xw6x = fIntBitsToFloat + i;
                    PickWhipManager.rGbTXx59A = fIntBitsToFloat2 + i2;
                    PickWhipManager.Pklcmu2 = true;
                    if (PickWhipManager.CGCJaHsiIM) {
                        PickWhipManager.w0KhwPmH4();
                    }
                }
            }
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
