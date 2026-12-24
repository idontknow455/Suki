package com.tsuki.mai.p006ui;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.p003ui.platform.AndroidCompositionLocals_androidKt;
import support.SupportUhkhm3qdn_117c78;
import support.SupportAawjf6fh_461551;
import support.Support_67dc41;
import support.SupportEtxmi_0ad8ed;
import support.SupportInvoke_fa2edf;
import support.SupportCgcjahsiim_3c7454;
import support.SupportEzdzcv6_cbba2d;
import p000.jEnp78SJ3y;
import support.ViewClickListener_2b635c;

/* JADX INFO: loaded from: classes3.dex */
public final class MoveStyleSettingsCompose {
    public static final void VjuiSz15(String str, Context context, LinearLayout linearLayout, float f, int i, Dialog dialog, String str2, String str3, String str4, int i2) {
        boolean zEquals = str.equals(str2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        int i3 = (int) (14 * f);
        int i4 = (int) (13 * f);
        linearLayout2.setPadding(i3, i4, i3, i4);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(zEquals ? -15066598 : -15461356);
        gradientDrawable.setCornerRadius(f * 12.0f);
        int i5 = (int) (zEquals ? 1.2f : 0.9f * f);
        if (i5 < 1) {
            i5 = 1;
        }
        gradientDrawable.setStroke(i5, zEquals ? i : -14277082);
        linearLayout2.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = (int) (i2 * f);
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout2.setOnClickListener(new ViewClickListener_2b635c(context, str2, dialog));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView = new TextView(context);
        textView.setText(str3);
        textView.setTextColor(zEquals ? i : -986896);
        textView.setTextSize(14.5f);
        textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        TextView textView2 = new TextView(context);
        textView2.setText(str4);
        textView2.setTextColor(-7566196);
        textView2.setTextSize(12.0f);
        textView2.setPadding(0, (int) (2 * f), 0, 0);
        linearLayout3.addView(textView);
        linearLayout3.addView(textView2);
        linearLayout2.addView(linearLayout3);
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setGravity(17);
        int i6 = (int) (20 * f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i6, i6);
        layoutParams2.setMarginStart((int) (12 * f));
        linearLayout4.setLayoutParams(layoutParams2);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(zEquals ? i : 0);
        int i7 = (int) (1.5f * f);
        if (i7 < 1) {
            i7 = 1;
        }
        if (!zEquals) {
            i = -11908534;
        }
        gradientDrawable2.setStroke(i7, i);
        linearLayout4.setBackground(gradientDrawable2);
        if (zEquals) {
            View view = new View(context);
            int i8 = (int) (7 * f);
            view.setLayoutParams(new LinearLayout.LayoutParams(i8, i8));
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setShape(1);
            gradientDrawable3.setColor(-15658735);
            view.setBackground(gradientDrawable3);
            linearLayout4.addView(view);
        }
        linearLayout2.addView(linearLayout4);
        linearLayout.addView(linearLayout2);
    }

    public static final void renderSection(int i, SupportUhkhm3qdn_117c78 a9wpCYS) {
        a9wpCYS.tGbU5au(1517470529);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            Object objQVd7WzeM = a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            SupportCgcjahsiim_3c7454.gF9zmS4(objQVd7WzeM, "null cannot be cast to non-null type android.content.Context");
            Context context = (Context) objQVd7WzeM;
            Object objNypfFTf = a9wpCYS.NypfFTf();
            if (objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = new SupportEtxmi_0ad8ed(new jEnp78SJ3y(context), true, 1121458597);
                a9wpCYS.IlzY9q(objNypfFTf);
            } else if (objNypfFTf instanceof SupportEtxmi_0ad8ed) {
                ((SupportEtxmi_0ad8ed) objNypfFTf).QVd7WzeM = new jEnp78SJ3y(context);
            }
            SupportCgcjahsiim_3c7454.gF9zmS4(objNypfFTf, "null cannot be cast to non-null type defpackage.SupportEtxmi_0ad8ed");
            SupportAawjf6fh_461551.QVd7WzeM("Move Style", (SupportEtxmi_0ad8ed) objNypfFTf, a9wpCYS, 48);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new SupportInvoke_fa2edf(i);
        }
    }
}
