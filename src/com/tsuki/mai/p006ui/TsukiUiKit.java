package com.tsuki.mai.p006ui;

import android.Suki_e1e1d3;
import android.app.Activity;
import android.app.ActivityThread;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import support.SupportG6qht2s_f472d8;
import support.SupportCgcjahsiim_3c7454;

/* JADX INFO: loaded from: classes3.dex */
public final class TsukiUiKit {
    public static volatile int CGCJaHsiIM = -1;
    public static volatile int GKq38MfC = 0;
    public static volatile int GNJJJSAf = -2697514;
    public static volatile int UHRdfFZU = -15724526;
    public static volatile int VjuiSz15 = -1;
    public static volatile int gF9zmS4 = -14540254;

    public static final TextView CGCJaHsiIM(Context context, DisplayMetrics displayMetrics, String str, String str2, float f, float f2) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setContentDescription(str2);
        textView.setTextColor(UHRdfFZU);
        textView.setTextSize(2, 14.5f);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setClickable(true);
        textView.setFocusable(true);
        int iUHRdfFZU = UHRdfFZU(displayMetrics, f);
        textView.setMinimumHeight(iUHRdfFZU);
        textView.setMinHeight(iUHRdfFZU);
        textView.setPadding(UHRdfFZU(displayMetrics, 16.0f), UHRdfFZU(displayMetrics, 8.0f), UHRdfFZU(displayMetrics, 16.0f), UHRdfFZU(displayMetrics, 8.0f));
        textView.setBackground(sJLpDVHI(displayMetrics, VjuiSz15, GNJJJSAf, GNJJJSAf, CGCJaHsiIM, f2));
        return textView;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:4:0x0008, B:6:0x000e, B:8:0x0017, B:10:0x001f, B:12:0x0038, B:14:0x004e, B:16:0x0054, B:18:0x005a, B:20:0x0062, B:22:0x006a, B:24:0x0072, B:26:0x007a), top: B:39:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:6:0x000e A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:4:0x0008, B:6:0x000e, B:8:0x0017, B:10:0x001f, B:12:0x0038, B:14:0x004e, B:16:0x0054, B:18:0x005a, B:20:0x0062, B:22:0x006a, B:24:0x0072, B:26:0x007a), top: B:39:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:4:0x0008, B:6:0x000e, B:8:0x0017, B:10:0x001f, B:12:0x0038, B:14:0x004e, B:16:0x0054, B:18:0x005a, B:20:0x0062, B:22:0x006a, B:24:0x0072, B:26:0x007a), top: B:39:0x0008 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:6:0x000e, please report this as an issue */
    public static final boolean GKq38MfC(Context context) {
        String string;
        String lowerCase;
        if (context == null) {
            try {
                context = ActivityThread.currentApplication();
                if (context != null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("tsuki_settings", 0);
                    string = sharedPreferences != null ? sharedPreferences.getString("language", null) : null;
                    if (string != null) {
                        lowerCase = SupportG6qht2s_f472d8.YlnM712G(string).toString().toLowerCase(Locale.ROOT);
                        SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase, "toLowerCase(...)");
                        if (lowerCase.length() > 0 && !SupportCgcjahsiim_3c7454.oS1pctgTVU("system", "auto", "default", "device").contains(lowerCase)) {
                            return !lowerCase.equals("id") || lowerCase.equals("in") || lowerCase.equals("indonesian") || SupportG6qht2s_f472d8.Zzys6L4(lowerCase, "id-") || SupportG6qht2s_f472d8.Zzys6L4(lowerCase, "id_") || SupportG6qht2s_f472d8.Zzys6L4(lowerCase, "in-") || SupportG6qht2s_f472d8.Zzys6L4(lowerCase, "in_");
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        } else if (context != null) {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("tsuki_settings", 0);
            if (sharedPreferences2 != null) {
            }
            if (string != null) {
                lowerCase = SupportG6qht2s_f472d8.YlnM712G(string).toString().toLowerCase(Locale.ROOT);
                SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() > 0) {
                    if (lowerCase.equals("id")) {
                    }
                }
            }
        }
        String language = Locale.getDefault().getLanguage();
        return SupportG6qht2s_f472d8.G6qHT2S(language, "id") || SupportG6qht2s_f472d8.G6qHT2S(language, "in");
    }

    public static final View GNJJJSAf(Activity activity, DisplayMetrics displayMetrics) {
        View view = new View(activity);
        view.setBackgroundColor(-14013910);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, Math.max(1, UHRdfFZU(displayMetrics, 1.0f))));
        return view;
    }

    public static final void IIZXRTC(TextView textView, DisplayMetrics displayMetrics, int i, int i2) {
        textView.setTextColor(i2);
        textView.setTextSize(2, 10.5f);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setPadding(UHRdfFZU(displayMetrics, 8.0f), UHRdfFZU(displayMetrics, 3.0f), UHRdfFZU(displayMetrics, 8.0f), UHRdfFZU(displayMetrics, 3.0f));
        textView.setBackground(c3kDDFvK3(displayMetrics, i, 0, 99.0f, 0.0f));
    }

    public static final GradientDrawable PQeTSVc(DisplayMetrics displayMetrics, int i, int i2, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        float fApplyDimension = TypedValue.applyDimension(1, f, displayMetrics);
        gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, 0.0f, 0.0f, 0.0f, 0.0f});
        if (i2 != 0) {
            gradientDrawable.setStroke(Math.max(1, UHRdfFZU(displayMetrics, 1.0f)), i2);
        }
        return gradientDrawable;
    }

    public static final int UHRdfFZU(DisplayMetrics displayMetrics, float f) {
        return SupportCgcjahsiim_3c7454.DPcYq08IPM(TypedValue.applyDimension(1, f, displayMetrics));
    }

    public static final StateListDrawable VjuiSz15(int i, int i2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i2);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(i);
        stateListDrawable.addState(new int[]{Suki_e1e1d3.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], gradientDrawable2);
        return stateListDrawable;
    }

    public static final void be1UVu8(TextView textView, DisplayMetrics displayMetrics, boolean z) {
        if (z) {
            textView.setTextColor(UHRdfFZU);
            textView.setTypeface(Typeface.SANS_SERIF, 1);
            textView.setBackground(sJLpDVHI(displayMetrics, VjuiSz15, GNJJJSAf, GNJJJSAf, CGCJaHsiIM, 10.0f));
        } else {
            textView.setTextColor(-855310);
            textView.setTypeface(Typeface.SANS_SERIF, 0);
            textView.setBackground(sJLpDVHI(displayMetrics, -14540254, -14013910, -14013910, -9276814, 10.0f));
        }
    }

    public static final GradientDrawable c3kDDFvK3(DisplayMetrics displayMetrics, int i, int i2, float f, float f2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, f, displayMetrics));
        if (ThemeColorManager.wMfnL4Ss()) {
            if (i == VjuiSz15 && (i2 == 0 || f2 <= 0.0f || ThemeColorManager.DPcYq08IPM(i2))) {
                f2 = 1.0f;
            } else if (i2 == VjuiSz15 && f2 > 0.0f) {
            }
            i2 = -1;
        }
        if (i2 != 0 && f2 > 0.0f) {
            gradientDrawable.setStroke(Math.max(1, UHRdfFZU(displayMetrics, f2)), i2);
        }
        return gradientDrawable;
    }

    public static final float computeTimelineBottomClearanceDp(float f, int i, float f2, String str, boolean z) {
        if (z || str == null || f2 <= 0.0f) {
            return f;
        }
        return Math.min(960.0f, Math.max(f, Math.max(i > 0 ? (i / f2) + 16.0f : 0.0f, Math.max(0.0f, (GKq38MfC > 0 ? GKq38MfC / f2 : 360.0f) - 24.0f))));
    }

    public static final TextView gF9zmS4(Context context, DisplayMetrics displayMetrics, String str, String str2, float f, float f2) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setContentDescription(str2);
        textView.setTextColor(-855310);
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(Typeface.SANS_SERIF, 1);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setClickable(true);
        textView.setFocusable(true);
        int iUHRdfFZU = UHRdfFZU(displayMetrics, f);
        textView.setMinimumHeight(iUHRdfFZU);
        textView.setMinHeight(iUHRdfFZU);
        textView.setPadding(UHRdfFZU(displayMetrics, 14.0f), UHRdfFZU(displayMetrics, 8.0f), UHRdfFZU(displayMetrics, 14.0f), UHRdfFZU(displayMetrics, 8.0f));
        textView.setBackground(sJLpDVHI(displayMetrics, -15461356, -14540254, -14013910, -9276814, f2));
        return textView;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c A[PHI: r7
  0x001c: PHI (r7v4 int) = (r7v2 int), (r7v6 int), (r7v6 int) binds: [B:18:0x0025, B:10:0x0014, B:12:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    public static final StateListDrawable sJLpDVHI(DisplayMetrics displayMetrics, int i, int i2, int i3, int i4, float f) {
        if (ThemeColorManager.wMfnL4Ss()) {
            if (i == VjuiSz15) {
                if (i3 == 0 || ThemeColorManager.DPcYq08IPM(i3)) {
                    i3 = -1;
                }
                if (i4 == 0 || ThemeColorManager.DPcYq08IPM(i4)) {
                    i4 = -1;
                }
            } else {
                if (i3 == VjuiSz15) {
                    i3 = -1;
                }
                if (i4 == VjuiSz15) {
                    i4 = -1;
                }
            }
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        float fApplyDimension = TypedValue.applyDimension(1, f, displayMetrics);
        int iMax = Math.max(1, UHRdfFZU(displayMetrics, 1.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(fApplyDimension);
        if (i4 != 0) {
            gradientDrawable.setStroke(iMax, i4);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i);
        gradientDrawable2.setCornerRadius(fApplyDimension);
        gradientDrawable2.setStroke(Math.max(1, UHRdfFZU(displayMetrics, 1.5f)), ThemeColorManager.iAaOLnv());
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(i);
        gradientDrawable3.setCornerRadius(fApplyDimension);
        if (i3 != 0) {
            gradientDrawable3.setStroke(iMax, i3);
        }
        stateListDrawable.addState(new int[]{Suki_e1e1d3.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[]{Suki_e1e1d3.attr.state_focused}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable3);
        return stateListDrawable;
    }

    public static final void setTimelineViewportHeightPx(int i) {
        if (i > 0) {
            GKq38MfC = i;
        }
    }
}
