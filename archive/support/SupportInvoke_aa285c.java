package support;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportInvoke_aa285c implements Support_c5689e {
    public final /* synthetic */ float CGCJaHsiIM;
    public final /* synthetic */ int GKq38MfC;
    public final /* synthetic */ Support_c5689e GNJJJSAf;
    public final /* synthetic */ Set IIZXRTC;
    public final /* synthetic */ Support_c5689e PQeTSVc;
    public final /* synthetic */ Support_340a26 UHRdfFZU;
    public final /* synthetic */ float VjuiSz15;
    public final /* synthetic */ Set be1UVu8;
    public final /* synthetic */ int c3kDDFvK3;
    public final /* synthetic */ Support_c5689e gF9zmS4;
    public final /* synthetic */ int sJLpDVHI;

    public SupportInvoke_aa285c(float f, Support_c5689e dlg4i, float f2, Support_c5689e dlg4i2, Support_340a26 hZG6iE9, int i, int i2, int i3, Set set, Set set2, Support_c5689e dlg4i3) {
        this.VjuiSz15 = f;
        this.GNJJJSAf = dlg4i;
        this.CGCJaHsiIM = f2;
        this.gF9zmS4 = dlg4i2;
        this.UHRdfFZU = hZG6iE9;
        this.GKq38MfC = i;
        this.c3kDDFvK3 = i2;
        this.sJLpDVHI = i3;
        this.IIZXRTC = set;
        this.be1UVu8 = set2;
        this.PQeTSVc = dlg4i3;
    }

    @Override // support.Support_c5689e
    public final Object invoke(Object obj) {
        SupportCgcjahsiim_3c7454.gF9zmS4(obj, "null cannot be cast to non-null type com.tsuki.mai.ui.TransformMovePanelCompose.TransformAnchorPadView");
        S0GkZ5fDX s0GkZ5fDX = (S0GkZ5fDX) obj;
        float f = this.VjuiSz15;
        Support_c5689e dlg4i = this.GNJJJSAf;
        float f2 = this.CGCJaHsiIM;
        Support_c5689e dlg4i2 = this.gF9zmS4;
        Support_340a26 hZG6iE9 = this.UHRdfFZU;
        int i = this.GKq38MfC;
        int i2 = this.c3kDDFvK3;
        int i3 = this.sJLpDVHI;
        Set set = this.IIZXRTC;
        Set set2 = this.be1UVu8;
        Support_c5689e dlg4i3 = this.PQeTSVc;
        s0GkZ5fDX.c3kDDFvK3 = dlg4i;
        s0GkZ5fDX.sJLpDVHI = dlg4i2;
        s0GkZ5fDX.IIZXRTC = hZG6iE9;
        s0GkZ5fDX.gF9zmS4 = i;
        s0GkZ5fDX.UHRdfFZU = i2;
        s0GkZ5fDX.GKq38MfC = i3;
        SupportAddall_f52505 my7Calf = SupportAddall_f52505.VjuiSz15;
        if (set == null) {
            set = my7Calf;
        }
        s0GkZ5fDX.PQeTSVc = set;
        if (set2 == null) {
            set2 = my7Calf;
        }
        s0GkZ5fDX.hwGIq43 = set2;
        s0GkZ5fDX.be1UVu8 = dlg4i3;
        if (!s0GkZ5fDX.KFWzVXZUa) {
            s0GkZ5fDX.GNJJJSAf = f * 100.0f;
            s0GkZ5fDX.CGCJaHsiIM = f2 * 100.0f;
        }
        s0GkZ5fDX.invalidate();
        return SupportTostring_a86e5b.f6rOkeW;
    }
}
