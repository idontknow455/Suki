package support;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class SupportF6rokew_f27e74 extends UqI6Edatb {
    public final SupportUgssdblux_75f6ef VqSO4Lt;
    public boolean qLct9R1Ik;

    public SupportF6rokew_f27e74(Context context) {
        super(context);
        this.VqSO4Lt = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // p000.UqI6Edatb
    public final void f6rOkeW(int i, SupportUhkhm3qdn_117c78 a9wpCYS) {
        a9wpCYS.tGbU5au(420213850);
        int i2 = 2;
        int i3 = (a9wpCYS.ADIKda(this) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 3) != 2)) {
            Support_340a26 hZG6iE9 = (Support_340a26) this.VqSO4Lt.getValue();
            if (hZG6iE9 == null) {
                a9wpCYS.rinpGNjq6(-1238798753);
            } else {
                a9wpCYS.rinpGNjq6(98586082);
                hZG6iE9.invoke(a9wpCYS, 0);
            }
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new ek919ugx(this, i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return SupportF6rokew_f27e74.class.getName();
    }

    @Override // p000.UqI6Edatb
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.qLct9R1Ik;
    }

    public final void setContent(Support_340a26 hZG6iE9) {
        this.qLct9R1Ik = true;
        this.VqSO4Lt.setValue(hZG6iE9);
        if (isAttachedToWindow()) {
            ezDzCv6();
        }
    }
}
