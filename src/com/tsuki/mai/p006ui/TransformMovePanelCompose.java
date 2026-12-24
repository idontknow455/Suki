package com.tsuki.mai.p006ui;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.compose.foundation.layout.Suki_32756f;
import androidx.compose.p003ui.viewinterop.SupportEzdzcv6_eee0ac;
import java.util.Set;
import support.SupportUhkhm3qdn_117c78;
import support.SupportF6rokew_26d7e9;
import support.Support_340a26;
import support.SupportInvoke_aa285c;
import support.SupportInvoke_ae0f75;
import support.Support_7dc2da;
import support.SupportInvoke_35c6e7;
import support.Support_c5689e;
import support.ViewClickListener_7c92b1;
import support.SupportInvoke_8062db;

/* JADX INFO: loaded from: classes3.dex */
public final class TransformMovePanelCompose {
    public static final void VjuiSz15(Canvas canvas, Path path, Paint paint, Paint paint2, float f, float f2, float f3, boolean z, int i, float f4) {
        path.reset();
        path.moveTo(f, f2 - f3);
        path.lineTo(f + f3, f2);
        path.lineTo(f, f2 + f3);
        path.lineTo(f - f3, f2);
        path.close();
        if (z) {
            paint.setColor(i);
            canvas.drawPath(path, paint);
        } else {
            paint2.setColor(i);
            paint2.setStrokeWidth(f4);
            canvas.drawPath(path, paint2);
        }
    }

    public static final void render(boolean z, boolean z2, boolean z3, Object obj, Support_c5689e dlg4i, int i, Support_c5689e dlg4i2, int i2, Support_c5689e dlg4i3, int i3, Support_c5689e dlg4i4, int i4, Support_c5689e dlg4i5, int i5, Support_c5689e dlg4i6, Support_7dc2da oeH2scV0n, int i6, Support_c5689e dlg4i7, int i7, Support_c5689e dlg4i8, int i8, Support_c5689e dlg4i9, float f, Support_c5689e dlg4i10, Set set, Set set2, SupportUhkhm3qdn_117c78 a9wpCYS) {
        float f2;
        Resources resources;
        Configuration configuration;
        a9wpCYS.rinpGNjq6(1672082450);
        try {
            Activity activityGKq38MfC = ViewClickListener_7c92b1.GKq38MfC();
            f2 = (activityGKq38MfC == null || (resources = activityGKq38MfC.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) ? 196.0f : 232.0f;
        } catch (Throwable unused) {
        }
        SupportEzdzcv6_eee0ac.f6rOkeW(new SupportInvoke_ae0f75(), Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(SupportF6rokew_26d7e9.f6rOkeW, 1.0f), f2), new SupportInvoke_35c6e7(z, z2, z3, obj, dlg4i, i, dlg4i2, i2, dlg4i3, i3, dlg4i4, i4, dlg4i5, i5, dlg4i6, oeH2scV0n, i6, dlg4i7, i7, dlg4i8, i8, dlg4i9, f, dlg4i10, set, set2), a9wpCYS, 0, 0);
        a9wpCYS.VqSO4Lt(false);
    }

    public static final void renderAnchor(float f, Support_c5689e dlg4i, float f2, Support_c5689e dlg4i2, Support_340a26 hZG6iE9, int i, int i2, int i3, Set set, Set set2, Support_c5689e dlg4i3, SupportUhkhm3qdn_117c78 a9wpCYS) {
        float f3;
        Resources resources;
        Configuration configuration;
        a9wpCYS.rinpGNjq6(1672082704);
        try {
            Activity activityGKq38MfC = ViewClickListener_7c92b1.GKq38MfC();
            f3 = (activityGKq38MfC == null || (resources = activityGKq38MfC.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) ? 172.0f : 184.0f;
        } catch (Throwable unused) {
        }
        SupportEzdzcv6_eee0ac.f6rOkeW(new SupportInvoke_8062db(), Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(SupportF6rokew_26d7e9.f6rOkeW, 1.0f), f3), new SupportInvoke_aa285c(f, dlg4i, f2, dlg4i2, hZG6iE9, i, i2, i3, set, set2, dlg4i3), a9wpCYS, 0, 0);
        a9wpCYS.VqSO4Lt(false);
    }
}
