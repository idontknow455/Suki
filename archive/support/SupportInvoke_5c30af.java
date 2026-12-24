package support;

import androidx.compose.foundation.layout.Suki_32756f;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportInvoke_5c30af implements Support_340a26 {
    public final /* synthetic */ float CGCJaHsiIM;
    public final /* synthetic */ String GNJJJSAf;
    public final /* synthetic */ SupportEquals_d2032f VjuiSz15;
    public final /* synthetic */ long gF9zmS4;

    public SupportInvoke_5c30af(SupportEquals_d2032f pKZt48, String str, float f, long j) {
        this.VjuiSz15 = pKZt48;
        this.GNJJJSAf = str;
        this.CGCJaHsiIM = f;
        this.gF9zmS4 = j;
    }

    @Override // support.Support_340a26
    public final Object invoke(Object obj, Object obj2) {
        SupportCgcjahsiim_3c7454.gF9zmS4(obj, "null cannot be cast to non-null type defpackage.SupportUhkhm3qdn_117c78");
        SupportUhkhm3qdn_117c78 a9wpCYS = (SupportUhkhm3qdn_117c78) obj;
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        if (a9wpCYS.EdgpIq(iIntValue & 1, (iIntValue & 3) != 2)) {
            SupportF6rokew_d4c550.f6rOkeW(this.VjuiSz15, this.GNJJJSAf, Suki_32756f.wZgCypW(SupportF6rokew_26d7e9.f6rOkeW, this.CGCJaHsiIM), this.gF9zmS4, a9wpCYS, 432, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
