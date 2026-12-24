package support;

import com.tsuki.mai.p006ui.PickWhipManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SupportInvoke_606df1 implements Support_c5689e {
    public final /* synthetic */ Support_d4d68a AAWjF6fH;
    public final /* synthetic */ SupportEtxmi_4a4f7d ADIKda;
    public final /* synthetic */ SupportEtxmi_4a4f7d ETXmI;
    public final /* synthetic */ SupportAawjf6fh_19f52c K9OlLG;
    public final /* synthetic */ Support_420b48 LjzdkTaiR;
    public final /* synthetic */ SupportEquals_867610 LyrUgTu;
    public final /* synthetic */ Support_420b48 O6GpiiET;
    public final /* synthetic */ Support_420b48 QVd7WzeM;
    public final /* synthetic */ long VqSO4Lt;
    public final /* synthetic */ SupportF6rokew_5b3fe0 kYyJL6z;
    public final /* synthetic */ SupportHfmood6dn_ed52b0 nccOKIk2y;
    public final /* synthetic */ SupportF6rokew_5b3fe0 qLct9R1Ik;
    public final /* synthetic */ Support_340a26 rGxYDgGQl;
    public final /* synthetic */ Support_340a26 rj2oTU;
    public final /* synthetic */ SupportF6rokew_5b3fe0 u7AVZt5;
    public final /* synthetic */ SupportF6rokew_5b3fe0 v1apS;
    public final /* synthetic */ SupportAdikda_d2de93 wZgCypW;
    public final /* synthetic */ float yzolvGg;

    public /* synthetic */ SupportInvoke_606df1(SupportEtxmi_4a4f7d ku1ncc8j, Support_d4d68a bcoboemnl, Support_420b48 de0c1i, SupportEtxmi_4a4f7d ku1ncc8j2, float f, SupportEquals_867610 xiow1c, SupportAdikda_d2de93 biWD0, SupportAawjf6fh_19f52c nvu1i76t, long j, SupportF6rokew_5b3fe0 jal4kp1rj, Support_340a26 hZG6iE9, Support_340a26 hZG6iE10, Support_420b48 de0c1i2, SupportF6rokew_5b3fe0 jal4kp1rj2, Support_420b48 de0c1i3, SupportF6rokew_5b3fe0 jal4kp1rj3, SupportF6rokew_5b3fe0 jal4kp1rj4, SupportHfmood6dn_ed52b0 t5tkskvf0) {
        this.ADIKda = ku1ncc8j;
        this.AAWjF6fH = bcoboemnl;
        this.QVd7WzeM = de0c1i;
        this.ETXmI = ku1ncc8j2;
        this.yzolvGg = f;
        this.LyrUgTu = xiow1c;
        this.wZgCypW = biWD0;
        this.K9OlLG = nvu1i76t;
        this.VqSO4Lt = j;
        this.qLct9R1Ik = jal4kp1rj;
        this.rj2oTU = hZG6iE9;
        this.rGxYDgGQl = hZG6iE10;
        this.O6GpiiET = de0c1i2;
        this.v1apS = jal4kp1rj2;
        this.LjzdkTaiR = de0c1i3;
        this.kYyJL6z = jal4kp1rj3;
        this.u7AVZt5 = jal4kp1rj4;
        this.nccOKIk2y = t5tkskvf0;
        PickWhipManager.registerParentCallback(this);
    }

    @Override // support.Support_c5689e
    public final Object invoke(Object obj) {
        String str = (String) obj;
        SupportEtxmi_4a4f7d ku1ncc8j = this.ADIKda;
        Support_d4d68a bcoboemnl = this.AAWjF6fH;
        Support_420b48 de0c1i = this.QVd7WzeM;
        ArrayList arrayListOniv55y = G5BExk.Oniv55y(ku1ncc8j, bcoboemnl, de0c1i);
        int i = 0;
        for (int size = arrayListOniv55y.size(); i < size; size = size) {
            int i2 = i + 1;
            String str2 = (String) arrayListOniv55y.get(i);
            G5BExk.OpqCGLpaz(this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, de0c1i, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, str2, str);
            i = i2;
            arrayListOniv55y = arrayListOniv55y;
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
