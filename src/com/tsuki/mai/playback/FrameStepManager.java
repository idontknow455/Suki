package com.tsuki.mai.playback;

import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Vibrator;
import androidx.compose.foundation.CombinedClickableElement;
import androidx.compose.foundation.SupportEzdzcv6_eee0ac;
import androidx.compose.foundation.iPX7E8r;
import com.tsuki.mai.p006ui.ThemeColorManager;
import java.lang.ref.WeakReference;
import support.SupportF6rokew_26d7e9;
import support.SupportF6rokew_adeb1a;
import support.RunnableTask_80b643;
import support.SupportAawjf6fh_19f52c;
import support.Support_7dc2da;
import support.SupportUgssdblux_75f6ef;
import support.SupportF6rokew_c0dfc0;
import support.ViewClickListener_7c92b1;
import support.SupportF6rokew_2e472b;
import support.SupportEquals_50908e;
import support.SupportAdikda_b88db5;
import support.Support_90958a;
import support.SupportF6rokew_ffc0ca;
import support.SupportA05t2pmh_c9af92;
import support.ViewClickListener_4eff5e;
import support.SupportEquals_01a2ce;
import support.Support_1d9714;

/* JADX INFO: loaded from: classes3.dex */
public final class FrameStepManager {
    public static Context CGCJaHsiIM;
    public static Object GNJJJSAf;
    public static boolean VjuiSz15;
    public static SupportUgssdblux_75f6ef gF9zmS4;
    private static long sLastClickTime;

    public static final SupportAawjf6fh_19f52c CGCJaHsiIM() {
        Object obj = GNJJJSAf;
        if (obj instanceof SupportAawjf6fh_19f52c) {
            return (SupportAawjf6fh_19f52c) obj;
        }
        return null;
    }

    public static final void GKq38MfC() {
        try {
            boolean z = VjuiSz15;
            VjuiSz15 = !z;
            SupportUgssdblux_75f6ef v5wTnZNz1TwXGk = gF9zmS4;
            if (v5wTnZNz1TwXGk == null) {
                v5wTnZNz1TwXGk = SupportA05t2pmh_c9af92.Nz1TwXGk(0);
                gF9zmS4 = v5wTnZNz1TwXGk;
            }
            if (v5wTnZNz1TwXGk != null) {
                v5wTnZNz1TwXGk.setValue(!z ? 1 : 0);
            }
            Context contextGNJJJSAf = GNJJJSAf();
            if (contextGNJJJSAf != null) {
                c3kDDFvK3(contextGNJJJSAf, 35L);
                new Handler(Looper.getMainLooper()).post(new RunnableTask_80b643(contextGNJJJSAf, !z ? "Frame-Step Jog Mode: ON" : "Frame-Step Jog Mode: OFF", 0));
            }
            ViewClickListener_7c92b1.sJLpDVHI.post(new ViewClickListener_4eff5e(8));
        } catch (Throwable unused) {
        }
    }

    public static Context GNJJJSAf() {
        Context context = CGCJaHsiIM;
        if (context != null) {
            return context;
        }
        try {
            Context context2 = SupportF6rokew_c0dfc0.f6rOkeW;
            if (context2 != null) {
                CGCJaHsiIM = context2;
                return context2;
            }
        } catch (Throwable unused) {
        }
        try {
            Application applicationCurrentApplication = ActivityThread.currentApplication();
            if (applicationCurrentApplication == null) {
                return null;
            }
            CGCJaHsiIM = applicationCurrentApplication;
            return applicationCurrentApplication;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static final void UHRdfFZU(int i) {
        try {
            Object obj = GNJJJSAf;
            SupportAawjf6fh_19f52c nvu1i76t = obj instanceof SupportAawjf6fh_19f52c ? (SupportAawjf6fh_19f52c) obj : null;
            if (nvu1i76t == null) {
                return;
            }
            if (nvu1i76t.pCMOplmOO()) {
                nvu1i76t.AAWjF6fH();
            }
            int iUgSSdblux = nvu1i76t.UgSSdblux() + i;
            if (iUgSSdblux < 0) {
                iUgSSdblux = 0;
            } else {
                int i2 = nvu1i76t.ETXmI;
                if (i2 > 0 && iUgSSdblux > i2) {
                    iUgSSdblux = i2;
                }
            }
            nvu1i76t.yzolvGg(iUgSSdblux);
        } catch (Throwable unused) {
        }
    }

    public static final long VjuiSz15() {
        SupportAawjf6fh_19f52c nvu1i76tCGCJaHsiIM = CGCJaHsiIM();
        if (nvu1i76tCGCJaHsiIM == null) {
            return -1L;
        }
        try {
            return nvu1i76tCGCJaHsiIM.HFMOOd6dn();
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public static final Support_1d9714 attachClickModifier(Support_1d9714 xxxbs8, SupportF6rokew_2e472b fz3a4Var, SupportEquals_50908e huwkqa0kd, boolean z, SupportEquals_01a2ce wiscaxpx, Support_7dc2da oeH2scV0n, int i) {
        try {
            if (oeH2scV0n instanceof SupportF6rokew_adeb1a) {
                SupportAdikda_b88db5 j7erpf = ((SupportF6rokew_adeb1a) oeH2scV0n).nccOKIk2y;
                captureShutterState(j7erpf);
                MotionBlurLayerManager.captureShutterState(j7erpf);
            } else {
                if (oeH2scV0n instanceof SkipButtonClick) {
                    ((SkipButtonClick) oeH2scV0n).normalEnabled = z;
                    Support_1d9714 xxxbs8F6rOkeW = xxxbs8 == null ? SupportF6rokew_26d7e9.f6rOkeW : xxxbs8;
                    if (fz3a4Var != null && huwkqa0kd != null) {
                        xxxbs8F6rOkeW = iPX7E8r.f6rOkeW(xxxbs8F6rOkeW, fz3a4Var, huwkqa0kd);
                    }
                    return xxxbs8F6rOkeW.l844Z(new CombinedClickableElement(oeH2scV0n, SkipButtonLongPress.INSTANCE, fz3a4Var, true));
                }
                if ((oeH2scV0n instanceof Support_90958a) && ((Support_90958a) oeH2scV0n).ADIKda == 17) {
                    new WeakReference(oeH2scV0n);
                    MotionBlurLayerManager.UHRdfFZU((Support_90958a) oeH2scV0n);
                    Support_1d9714 xxxbs8F6rOkeW2 = xxxbs8 == null ? SupportF6rokew_26d7e9.f6rOkeW : xxxbs8;
                    if (fz3a4Var != null && huwkqa0kd != null) {
                        xxxbs8F6rOkeW2 = iPX7E8r.f6rOkeW(xxxbs8F6rOkeW2, fz3a4Var, huwkqa0kd);
                    }
                    return xxxbs8F6rOkeW2.l844Z(new CombinedClickableElement(oeH2scV0n, SupportF6rokew_ffc0ca.VjuiSz15, fz3a4Var, true));
                }
            }
        } catch (Throwable unused) {
        }
        return SupportEzdzcv6_eee0ac.UgSSdblux(xxxbs8, fz3a4Var, huwkqa0kd, z, wiscaxpx, oeH2scV0n, i);
    }

    public static final Support_1d9714 attachSimpleClickModifier(Support_1d9714 xxxbs8, boolean z, String str, SupportEquals_01a2ce wiscaxpx, Support_7dc2da oeH2scV0n, int i) {
        try {
            if (oeH2scV0n instanceof SkipButtonClick) {
                ((SkipButtonClick) oeH2scV0n).normalEnabled = z;
                return (xxxbs8 == null ? SupportF6rokew_26d7e9.f6rOkeW : xxxbs8).l844Z(new CombinedClickableElement(oeH2scV0n, SkipButtonLongPress.INSTANCE, null, true));
            }
            if (oeH2scV0n instanceof SupportF6rokew_adeb1a) {
                SupportAdikda_b88db5 j7erpf = ((SupportF6rokew_adeb1a) oeH2scV0n).nccOKIk2y;
                captureShutterState(j7erpf);
                MotionBlurLayerManager.captureShutterState(j7erpf);
            }
            return SupportEzdzcv6_eee0ac.HFMOOd6dn(xxxbs8, z, str, wiscaxpx, oeH2scV0n, i);
        } catch (Throwable unused) {
        }
    }

    public static void c3kDDFvK3(Context context, long j) {
        try {
            Object systemService = context.getSystemService("vibrator");
            Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            if (vibrator != null) {
                vibrator.vibrate(j);
            }
        } catch (Throwable unused) {
        }
    }

    public static final void captureShutterState(SupportAdikda_b88db5 j7erpf) {
        if (j7erpf != null) {
            new WeakReference(j7erpf);
        }
    }

    public static final void gF9zmS4() {
        if (VjuiSz15) {
            VjuiSz15 = false;
            try {
                SupportUgssdblux_75f6ef v5wTnZ = gF9zmS4;
                if (v5wTnZ != null) {
                    v5wTnZ.setValue(0);
                }
            } catch (Throwable unused) {
            }
            ViewClickListener_7c92b1.sJLpDVHI.post(new ViewClickListener_4eff5e(8));
        }
    }

    public static long getButtonTint(long j) {
        observeFrameStepMode();
        return VjuiSz15 ? ThemeColorManager.getTopBarToggleActiveIconComposeColor() : j;
    }

    public static final void observeFrameStepMode() {
        try {
            SupportUgssdblux_75f6ef v5wTnZNz1TwXGk = gF9zmS4;
            if (v5wTnZNz1TwXGk == null) {
                v5wTnZNz1TwXGk = SupportA05t2pmh_c9af92.Nz1TwXGk(0);
                gF9zmS4 = v5wTnZNz1TwXGk;
            }
            if (v5wTnZNz1TwXGk != null) {
                v5wTnZNz1TwXGk.getValue();
            }
        } catch (Throwable unused) {
        }
    }

    public static void onButtonClick(boolean z, SkipButtonClick skipButtonClick) {
        Support_7dc2da oeH2scV0n;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - sLastClickTime < 30) {
            return;
        }
        sLastClickTime = jUptimeMillis;
        if (VjuiSz15) {
            UHRdfFZU(z ? 1 : -1);
            Context contextGNJJJSAf = GNJJJSAf();
            if (contextGNJJJSAf != null) {
                c3kDDFvK3(contextGNJJJSAf, 10L);
                return;
            }
            return;
        }
        if (skipButtonClick == null || !skipButtonClick.normalEnabled || (oeH2scV0n = skipButtonClick.normalAction) == null) {
            return;
        }
        oeH2scV0n.f6rOkeW();
    }

    public static final void setPlaybackController(Object obj) {
        GNJJJSAf = obj;
        PlaybackScrubHelper.setPlaybackController(obj);
    }
}
