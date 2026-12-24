package support;

import com.tsuki.mai.scripts.KfTimelinePanelHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportForlabel_c1c98c implements Support_c5689e {
    private static final SupportForlabel_c1c98c CB_3D = new SupportForlabel_c1c98c(1);
    private static final SupportForlabel_c1c98c CB_MB = new SupportForlabel_c1c98c(2);
    private final int col;

    private SupportForlabel_c1c98c(int i) {
        this.col = i;
    }

    public static Support_c5689e forLabel(String str) {
        if ("3D".equals(str)) {
            return CB_3D;
        }
        if ("Motion Blur".equals(str)) {
            return CB_MB;
        }
        return null;
    }

    @Override // support.Support_c5689e
    public Object invoke(Object obj) {
        if (obj instanceof HCC68jVF) {
            HCC68jVF hCC68jVF = (HCC68jVF) obj;
            if (hCC68jVF.ADIKda()) {
                long jUl9uLJUM = hCC68jVF.ul9uLJUM(0L);
                long jK9OlLG = hCC68jVF.K9OlLG();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jUl9uLJUM >>> 32));
                int i = (int) (jK9OlLG >>> 32);
                if (i > 0) {
                    KfTimelinePanelHelper.recordColumnBounds(this.col, fIntBitsToFloat, i + fIntBitsToFloat);
                }
            }
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
