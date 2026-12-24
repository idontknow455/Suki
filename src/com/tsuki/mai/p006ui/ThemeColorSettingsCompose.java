package com.tsuki.mai.p006ui;

import android.content.Context;
import androidx.compose.p003ui.platform.AndroidCompositionLocals_androidKt;
import support.SupportUhkhm3qdn_117c78;
import support.SupportAawjf6fh_461551;
import support.Support_67dc41;
import support.SupportEtxmi_0ad8ed;
import p000.J881hOZdp;
import support.SupportCgcjahsiim_3c7454;
import support.SupportEzdzcv6_cbba2d;
import support.SupportInvoke_533a53;

/* JADX INFO: loaded from: classes3.dex */
public final class ThemeColorSettingsCompose {
    public static final void renderSection(int i, SupportUhkhm3qdn_117c78 a9wpCYS) {
        a9wpCYS.tGbU5au(1265586713);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            Object objQVd7WzeM = a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            SupportCgcjahsiim_3c7454.gF9zmS4(objQVd7WzeM, "null cannot be cast to non-null type android.content.Context");
            Context context = (Context) objQVd7WzeM;
            ThemeColorManager themeColorManager = ThemeColorManager.VjuiSz15;
            String str = TsukiUiKit.GKq38MfC(context) ? "Tampilan" : "Appearance";
            Object objNypfFTf = a9wpCYS.NypfFTf();
            if (objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = new SupportEtxmi_0ad8ed(new J881hOZdp(context), true, 971157831);
                a9wpCYS.IlzY9q(objNypfFTf);
            } else if (objNypfFTf instanceof SupportEtxmi_0ad8ed) {
                ((SupportEtxmi_0ad8ed) objNypfFTf).QVd7WzeM = new J881hOZdp(context);
            }
            SupportCgcjahsiim_3c7454.gF9zmS4(objNypfFTf, "null cannot be cast to non-null type defpackage.SupportEtxmi_0ad8ed");
            SupportAawjf6fh_461551.QVd7WzeM(str, (SupportEtxmi_0ad8ed) objNypfFTf, a9wpCYS, 48);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new SupportInvoke_533a53(i);
        }
    }
}
