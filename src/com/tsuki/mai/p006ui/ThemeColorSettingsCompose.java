package com.tsuki.mai.p006ui;

import android.content.Context;
import androidx.compose.p003ui.platform.AndroidCompositionLocals_androidKt;
import p000.A9wpCYS;
import p000.BglaSBzKQ;
import p000.FIgRr;
import p000.I5TUgJER;
import p000.J881hOZdp;
import p000.SpeIa36AK;
import p000.d1j8kzvbl;
import p000.megf4RcPAy;

/* JADX INFO: loaded from: classes3.dex */
public final class ThemeColorSettingsCompose {
    public static final void renderSection(int i, A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(1265586713);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            Object objQVd7WzeM = a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            SpeIa36AK.gF9zmS4(objQVd7WzeM, "null cannot be cast to non-null type android.content.Context");
            Context context = (Context) objQVd7WzeM;
            ThemeColorManager themeColorManager = ThemeColorManager.VjuiSz15;
            String str = TsukiUiKit.GKq38MfC(context) ? "Tampilan" : "Appearance";
            Object objNypfFTf = a9wpCYS.NypfFTf();
            if (objNypfFTf == FIgRr.f6rOkeW) {
                objNypfFTf = new I5TUgJER(new J881hOZdp(context), true, 971157831);
                a9wpCYS.IlzY9q(objNypfFTf);
            } else if (objNypfFTf instanceof I5TUgJER) {
                ((I5TUgJER) objNypfFTf).QVd7WzeM = new J881hOZdp(context);
            }
            SpeIa36AK.gF9zmS4(objNypfFTf, "null cannot be cast to non-null type defpackage.I5TUgJER");
            BglaSBzKQ.QVd7WzeM(str, (I5TUgJER) objNypfFTf, a9wpCYS, 48);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new megf4RcPAy(i);
        }
    }
}
