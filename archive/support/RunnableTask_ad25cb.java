package support;

import android.Suki_e1e1d3;
import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tsuki.mai.MainActivity;
import com.tsuki.mai.clipboard.TsukiPresetEffectsHelper;
import com.tsuki.mai.effects.loader.SuiteRegistrar;
import com.tsuki.mai.p006ui.ThemeColorManager;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableTask_ad25cb implements Runnable {
    public final /* synthetic */ Object GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ RunnableTask_ad25cb(int i, Object obj) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File fileGNJJJSAf;
        int i;
        switch (this.VjuiSz15) {
            case 0:
                ((RunnableTask_a8c552) this.GNJJJSAf).getClass();
                Log.w("TsukiGateManager", "Auth init note: continuing with offline profile fallback");
                return;
            case 1:
                WeakReference weakReference = TsukiPresetEffectsHelper.VjuiSz15;
                ((TextView) this.GNJJJSAf).setVisibility(8);
                return;
            case 2:
                uZ2p6y15w uz2p6y15w = (uZ2p6y15w) this.GNJJJSAf;
                if (uz2p6y15w.GKq38MfC < 0 || uz2p6y15w.getParent() == null) {
                    return;
                }
                uz2p6y15w.invalidate();
                return;
            case 3:
                MainActivity.GNJJJSAf((File) this.GNJJJSAf);
                return;
            case 4:
                WeakReference weakReference2 = ViewClickListener_7c92b1.VjuiSz15;
                MainActivity mainActivity = (MainActivity) this.GNJJJSAf;
                if (mainActivity.isFinishing() || mainActivity.isDestroyed() || mainActivity.getWindow() == null) {
                    return;
                }
                View viewFindViewById = mainActivity.getWindow().getDecorView().findViewById(Suki_e1e1d3.id.content);
                ViewGroup viewGroup = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
                if (viewGroup == null) {
                    return;
                }
                if (viewGroup.findViewWithTag("TsukiStudioAssistOverlay") != null) {
                    ViewClickListener_7c92b1.c3kDDFvK3();
                    return;
                }
                DisplayMetrics displayMetrics = mainActivity.getResources().getDisplayMetrics();
                FrameLayout frameLayout = new FrameLayout(mainActivity);
                frameLayout.setTag("TsukiStudioAssistOverlay");
                frameLayout.setClickable(false);
                frameLayout.setFocusable(false);
                int iGF9zmS4 = ViewClickListener_7c92b1.gF9zmS4(6, displayMetrics);
                int iGF9zmS5 = ViewClickListener_7c92b1.gF9zmS4(10, displayMetrics);
                int iGF9zmS6 = ViewClickListener_7c92b1.gF9zmS4(6, displayMetrics);
                LinearLayout linearLayout = new LinearLayout(mainActivity);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                linearLayout.setPadding(iGF9zmS5, iGF9zmS4, iGF9zmS5, iGF9zmS4);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(-15987700);
                gradientDrawable.setCornerRadius(ViewClickListener_7c92b1.gF9zmS4(14, displayMetrics));
                gradientDrawable.setStroke(ViewClickListener_7c92b1.gF9zmS4(1, displayMetrics), -14013910);
                linearLayout.setBackground(gradientDrawable);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 49);
                layoutParams.topMargin = ViewClickListener_7c92b1.gF9zmS4(48, displayMetrics);
                linearLayout.setLayoutParams(layoutParams);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(mainActivity);
                textView.setText("JOG");
                textView.setTextColor(ThemeColorManager.iAaOLnv());
                textView.setTextSize(2, 12.0f);
                Typeface typeface = Typeface.SANS_SERIF;
                textView.setTypeface(typeface, 1);
                textView.setPadding(ViewClickListener_7c92b1.gF9zmS4(4, displayMetrics), 0, ViewClickListener_7c92b1.gF9zmS4(8, displayMetrics), 0);
                linearLayout.addView(textView);
                ViewClickListener_7c92b1.CGCJaHsiIM = new WeakReference(textView);
                ViewClickListener_7c92b1.UHRdfFZU(mainActivity, displayMetrics, linearLayout, iGF9zmS6, "-5F", "Step back 5 frames", -5, false);
                ViewClickListener_7c92b1.gF9zmS4 = new WeakReference(ViewClickListener_7c92b1.UHRdfFZU(mainActivity, displayMetrics, linearLayout, iGF9zmS6, "-1F", "Step back 1 frame", -1, true));
                ViewClickListener_7c92b1.UHRdfFZU = new WeakReference(ViewClickListener_7c92b1.UHRdfFZU(mainActivity, displayMetrics, linearLayout, iGF9zmS6, "+1F", "Step forward 1 frame", 1, true));
                ViewClickListener_7c92b1.UHRdfFZU(mainActivity, displayMetrics, linearLayout, iGF9zmS6, "+5F", "Step forward 5 frames", 5, false);
                Button buttonGNJJJSAf = ViewClickListener_7c92b1.GNJJJSAf(mainActivity, displayMetrics, "Exit", "Exit frame-by-frame jog mode", false);
                buttonGNJJJSAf.setLayoutParams(new LinearLayout.LayoutParams(-2, ViewClickListener_7c92b1.gF9zmS4(44, displayMetrics)));
                buttonGNJJJSAf.setOnClickListener(new rXuU0aTj(1));
                linearLayout.addView(buttonGNJJJSAf);
                frameLayout.addView(linearLayout);
                ViewClickListener_7c92b1.GNJJJSAf = new WeakReference(linearLayout);
                LinearLayout linearLayout2 = new LinearLayout(mainActivity);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                linearLayout2.setPadding(iGF9zmS5, iGF9zmS4, iGF9zmS5, iGF9zmS4);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(-15987700);
                gradientDrawable2.setCornerRadius(ViewClickListener_7c92b1.gF9zmS4(14, displayMetrics));
                gradientDrawable2.setStroke(ViewClickListener_7c92b1.gF9zmS4(1, displayMetrics), -14013910);
                linearLayout2.setBackground(gradientDrawable2);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 49);
                layoutParams2.topMargin = ViewClickListener_7c92b1.gF9zmS4(48, displayMetrics);
                linearLayout2.setLayoutParams(layoutParams2);
                linearLayout2.setVisibility(8);
                TextView textView2 = new TextView(mainActivity);
                textView2.setText("1 font selected");
                textView2.setTextColor(-855310);
                textView2.setTextSize(2, 13.0f);
                textView2.setTypeface(typeface, 1);
                textView2.setPadding(ViewClickListener_7c92b1.gF9zmS4(6, displayMetrics), 0, ViewClickListener_7c92b1.gF9zmS4(12, displayMetrics), 0);
                linearLayout2.addView(textView2);
                ViewClickListener_7c92b1.c3kDDFvK3 = new WeakReference(textView2);
                Button buttonGNJJJSAf2 = ViewClickListener_7c92b1.GNJJJSAf(mainActivity, displayMetrics, "Cancel Selection", "Cancel font selection mode", false);
                buttonGNJJJSAf2.setLayoutParams(new LinearLayout.LayoutParams(-2, ViewClickListener_7c92b1.gF9zmS4(44, displayMetrics)));
                buttonGNJJJSAf2.setOnClickListener(new rXuU0aTj(2));
                linearLayout2.addView(buttonGNJJJSAf2);
                frameLayout.addView(linearLayout2);
                ViewClickListener_7c92b1.GKq38MfC = new WeakReference(linearLayout2);
                viewGroup.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                ViewClickListener_7c92b1.c3kDDFvK3();
                return;
            case 5:
                Activity activity = (Activity) this.GNJJJSAf;
                if (activity != null) {
                    SupportCgcjahsiim_8e8a49.GNJJJSAf(activity);
                    return;
                }
                return;
            default:
                Uri uri = (Uri) this.GNJJJSAf;
                if (SupportCgcjahsiim_3f2a06.CGCJaHsiIM != null) {
                    try {
                        SupportCgcjahsiim_3f2a06 mktb6do = SupportCgcjahsiim_3f2a06.VjuiSz15;
                        fileGNJJJSAf = SupportCgcjahsiim_3f2a06.GNJJJSAf(uri);
                        try {
                            StringBuilder sb = new StringBuilder();
                            Support_dbadaf rVOPG4v9fBe1UVu8 = SupportCgcjahsiim_3c7454.be1UVu8(fileGNJJJSAf, SupportCgcjahsiim_3f2a06.UHRdfFZU(), sb);
                            fileGNJJJSAf.delete();
                            if (rVOPG4v9fBe1UVu8 == null) {
                                String string = sb.length() > 0 ? sb.toString() : "Invalid effect suite package (.kfpack missing suite.json or valid shader.glsl).";
                                SupportCgcjahsiim_8e8a49.CGCJaHsiIM(string, true);
                                SupportCgcjahsiim_3f2a06.be1UVu8(string);
                            } else {
                                synchronized (mktb6do) {
                                    try {
                                        ArrayList arrayList = SupportCgcjahsiim_3f2a06.gF9zmS4;
                                        int size = arrayList.size();
                                        int i2 = 0;
                                        int i3 = 0;
                                        while (true) {
                                            if (i3 < size) {
                                                Object obj = arrayList.get(i3);
                                                i3++;
                                                if (SupportCgcjahsiim_3c7454.GNJJJSAf(((Support_dbadaf) obj).UHRdfFZU, rVOPG4v9fBe1UVu8.UHRdfFZU)) {
                                                    i = i2;
                                                } else {
                                                    i2++;
                                                }
                                            } else {
                                                i = -1;
                                            }
                                        }
                                        if (i >= 0) {
                                            ArrayList arrayList2 = SupportCgcjahsiim_3f2a06.gF9zmS4;
                                            SuiteRegistrar.CGCJaHsiIM((Support_dbadaf) arrayList2.get(i));
                                            arrayList2.remove(i);
                                        }
                                        SupportCgcjahsiim_3f2a06.gF9zmS4.add(rVOPG4v9fBe1UVu8);
                                        SuiteRegistrar.GNJJJSAf(rVOPG4v9fBe1UVu8);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                String str = "Installed \"" + rVOPG4v9fBe1UVu8.GKq38MfC + "\" (" + rVOPG4v9fBe1UVu8.gF9zmS4.size() + " effects).";
                                SupportCgcjahsiim_8e8a49.CGCJaHsiIM(str, false);
                                SupportCgcjahsiim_3f2a06.be1UVu8(str);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileGNJJJSAf != null) {
                                File file = fileGNJJJSAf.exists() ? fileGNJJJSAf : null;
                                if (file != null) {
                                    file.delete();
                                }
                            }
                            String str2 = (fileGNJJJSAf == null ? "Failed to read package file: " : "Failed to import suite: ") + th.getMessage();
                            SupportCgcjahsiim_8e8a49.CGCJaHsiIM(str2, true);
                            SupportCgcjahsiim_3f2a06.be1UVu8(str2);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileGNJJJSAf = null;
                    }
                }
                new Handler(Looper.getMainLooper()).post(new ViewClickListener_4eff5e(15));
                return;
        }
    }

    public /* synthetic */ RunnableTask_ad25cb(RunnableTask_a8c552 nbqfupv, Exception exc) {
        this.VjuiSz15 = 0;
        this.GNJJJSAf = nbqfupv;
    }
}
