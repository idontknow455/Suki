package support;

import androidx.compose.foundation.layout.Suki_32756f;

/* JADX INFO: loaded from: classes3.dex */
public final class Support_f43311 implements Support_340a26 {
    public final /* synthetic */ long GNJJJSAf;
    public final /* synthetic */ Support_d2032f VjuiSz15;

    public Support_f43311(Support_d2032f pKZt48, long j) {
        this.VjuiSz15 = pKZt48;
        this.GNJJJSAf = j;
    }

    @Override // support.Support_340a26
    public final Object invoke(Object obj, Object obj2) {
        Support_3c7454.gF9zmS4(obj, "null cannot be cast to non-null type defpackage.Support_117c78");
        Support_117c78 a9wpCYS = (Support_117c78) obj;
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        if (a9wpCYS.EdgpIq(iIntValue & 1, (iIntValue & 3) != 2)) {
            Support_d4c550.f6rOkeW(this.VjuiSz15, "Opsi Layer", Suki_32756f.wZgCypW(Support_26d7e9.f6rOkeW, 21.0f), this.GNJJJSAf, a9wpCYS, 432, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        return Support_a86e5b.f6rOkeW;
    }
}
