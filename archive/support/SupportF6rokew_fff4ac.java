package support;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class SupportF6rokew_fff4ac {
    public static volatile boolean HFMOOd6dn;
    public static volatile SupportEtxmi_e99cb3 UgSSdblux;
    public static final Handler ezDzCv6 = new Handler(Looper.getMainLooper());
    public static volatile ViewImpl_80df23 f6rOkeW;
    public static volatile SupportEtxmi_e99cb3 l844Z;
    public static volatile Support_c5689e pCMOplmOO;
    public static volatile Rpx5juwcg ul9uLJUM;
    public static volatile boolean whjgU;

    public static void f6rOkeW(ViewImpl_80df23 qcmlacwn) {
        ViewImpl_80df23 qcmlacwn2;
        if (qcmlacwn == null && (qcmlacwn2 = f6rOkeW) != null) {
            qcmlacwn2.wZgCypW.vnhhF08tq = null;
        }
        f6rOkeW = qcmlacwn;
        if (qcmlacwn != null) {
            boolean z = whjgU;
            SupportEtxmi_6b479a yh9SB1 = qcmlacwn.wZgCypW;
            if (yh9SB1.wDcZsq != z) {
                yh9SB1.wDcZsq = z;
                yh9SB1.ezDzCv6.ul9uLJUM();
            }
        }
        if (qcmlacwn != null) {
            qcmlacwn.wZgCypW.UhKhm3qDn = l844Z;
            qcmlacwn.wZgCypW.kYyJL6z = UgSSdblux;
            qcmlacwn.wZgCypW.u7AVZt5 = HFMOOd6dn;
            qcmlacwn.wZgCypW.ABtCvv = new eLrpWci2(23);
            Rpx5juwcg rpx5juwcg = ul9uLJUM;
            if (rpx5juwcg != null) {
                SupportEtxmi_6b479a yh9SB2 = qcmlacwn.wZgCypW;
                yh9SB2.getClass();
                yh9SB2.UhKhm3qDn = new SupportEtxmi_e99cb3(rpx5juwcg.ADIKda, rpx5juwcg.AAWjF6fH);
                yh9SB2.w1oFEcp8 = rpx5juwcg;
                yh9SB2.ezDzCv6.ul9uLJUM();
            }
        }
    }
}
