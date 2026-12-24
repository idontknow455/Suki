package com.tsuki.mai.p006ui;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.widget.Toast;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.CombinedClickableElement;
import androidx.compose.foundation.Support_eee0ac;
import androidx.compose.foundation.layout.Suki_930144;
import androidx.compose.foundation.layout.Suki_32756f;
import com.tsuki.mai.playback.MotionBlurLayerManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import support.Support_117c78;
import support.Support_8603db;
import support.Support_26d7e9;
import support.Support_2ada6a;
import support.Support_3e9484;
import support.Support_f472d8;
import support.Support_e30dd9;
import p000.G5BExk;
import support.Support_eebda2;
import support.Support_76cf8f;
import support.Support_e1f91b;
import support.Support_c1c98c;
import support.Support_db7199;
import support.Support_a5fdc0;
import support.Support_dab2b6;
import support.Support_4f2a9e;
import support.Support_7dc2da;
import support.Support_7adcd8;
import support.Support_d2032f;
import support.Support_428db6;
import support.Support_635ea6;
import support.Support_0b671b;
import support.Support_3c7454;
import support.Support_d69b16;
import support.Support_75f6ef;
import support.Support_010aa6;
import p000.X5eGk7w;
import support.Support_5c7f72;
import support.ViewClickListener_5f63a4;
import support.Support_b6ba80;
import support.Support_98657b;
import support.Support_f970bb;
import support.Support_8cd980;
import support.Support_4297f6;
import support.Support_169a62;
import support.Support_1548f2;
import support.Support_c5689e;
import support.Support_bfc489;
import support.Support_420b48;
import support.ViewClickListener_7c92b1;
import support.Support_5c30af;
import support.Support_de577c;
import support.Support_5b3fe0;
import support.ViewImpl_25becc;
import support.Support_d4c550;
import support.NetworkCallback_011370;
import support.Support_4a4f7d;
import support.Support_ed8c25;
import support.Support_c9af92;
import support.Support_4c702f;
import support.Support_f68b9b;
import support.Support_2b3f58;
import support.Support_606df1;
import support.Support_705905;
import support.ViewClickListener_4eff5e;
import support.Support_c3ca22;
import support.Support_730b25;
import support.Support_85cffe;
import support.Support_bd99de;
import support.Support_91a6fc;
import support.Support_94613f;
import support.Support_8629ba;
import p000.wKxem9x9L;
import support.Support_673af7;
import support.Support_26b5b3;
import support.Support_33ab72;
import support.Support_4e0584;
import p000.wu3fxQOM;
import support.Support_1d9714;

/* JADX INFO: loaded from: classes3.dex */
public final class PickWhipManager {
    public static volatile boolean CGCJaHsiIM;
    public static volatile float G6qHT2S;
    public static volatile float GEi5BTC;
    public static volatile Support_75f6ef GKq38MfC;
    public static volatile int IIZXRTC;
    public static volatile Support_75f6ef PQeTSVc;
    public static volatile boolean Pklcmu2;
    public static volatile String TmbWSdE;
    public static volatile boolean UHRdfFZU;
    public static volatile Support_d2032f UycxZ1sk;
    public static volatile int YlnM712G;
    public static volatile float Zzys6L4;
    public static volatile float b41aE3Xw6x;
    public static volatile Support_75f6ef be1UVu8;
    public static volatile boolean bt1LRXd93;
    public static volatile boolean c3kDDFvK3;
    public static volatile float f7PKgqLlb0;
    public static volatile Support_75f6ef gF9zmS4;
    public static volatile int hwGIq43;
    public static volatile float oNyrbkj3mb;
    public static volatile Support_d2032f oS1pctgTVU;
    public static volatile float rGbTXx59A;
    public static volatile Support_606df1 rebHBOT7M;
    public static volatile Support_75f6ef sJLpDVHI;
    public static volatile Support_75f6ef w0KhwPmH4;
    public static volatile Support_d2032f wMfnL4Ss;
    public static final PickWhipManager VjuiSz15 = new PickWhipManager();
    public static final Handler GNJJJSAf = new Handler(Looper.getMainLooper());
    public static volatile WeakReference iAaOLnv = new WeakReference(null);
    public static volatile WeakReference DPcYq08IPM = new WeakReference(null);
    public static volatile WeakReference KFWzVXZUa = new WeakReference(null);
    public static volatile WeakReference OoSFfuaRsz = new WeakReference(null);
    public static final ConcurrentHashMap RgszFzzQd = new ConcurrentHashMap();
    public static final Support_bfc489 wZxlcMa = new Support_bfc489();
    public static final Support_91a6fc RsPcH7B = new Support_91a6fc();
    public static final Support_8cd980 ZpsnwqfzIQ = new Support_8cd980();
    public static final Support_c3ca22 pxhsHnMlN = new Support_c3ca22();
    public static final Support_33ab72 J0iYPhGf3 = new Support_33ab72();
    public static final Support_010aa6 C2fDXoB = new Support_010aa6();
    public static final Support_2b3f58 fm68OOAe1o = new Support_2b3f58();

    public static final String CGCJaHsiIM(String str, int i) {
        if (str == null) {
            return "";
        }
        String string = Support_f472d8.YlnM712G(str).toString();
        if (string.length() <= i) {
            return string;
        }
        String strSubstring = string.substring(0, Math.max(1, i - 1));
        Support_3c7454.UHRdfFZU(strSubstring, "substring(...)");
        return strSubstring.concat("遯ｶｽｦ");
    }

    public static final boolean DPcYq08IPM() {
        try {
            Support_75f6ef v5wTnZNz1TwXGk = gF9zmS4;
            if (v5wTnZNz1TwXGk == null) {
                v5wTnZNz1TwXGk = Support_c9af92.Nz1TwXGk(Boolean.valueOf(CGCJaHsiIM));
                gF9zmS4 = v5wTnZNz1TwXGk;
            }
            Object value = v5wTnZNz1TwXGk.getValue();
            if (value instanceof Boolean) {
                return ((Boolean) value).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return CGCJaHsiIM;
    }

    public static final void G6qHT2S(boolean z) {
        if (CGCJaHsiIM == z) {
            rGbTXx59A();
            return;
        }
        CGCJaHsiIM = z;
        if (!z) {
            TmbWSdE = null;
            try {
                Support_75f6ef v5wTnZ = w0KhwPmH4;
                if (v5wTnZ != null) {
                    v5wTnZ.setValue(null);
                }
            } catch (Throwable unused) {
            }
        }
        try {
            Support_75f6ef v5wTnZ2 = gF9zmS4;
            if (v5wTnZ2 != null) {
                v5wTnZ2.setValue(Boolean.valueOf(z));
            }
        } catch (Throwable unused2) {
        }
        rGbTXx59A();
    }

    public static final void GEi5BTC(boolean z) {
        if (c3kDDFvK3 == z) {
            return;
        }
        c3kDDFvK3 = z;
        try {
            Support_75f6ef v5wTnZ = sJLpDVHI;
            if (v5wTnZ != null) {
                v5wTnZ.setValue(Boolean.valueOf(z));
            }
        } catch (Throwable unused) {
        }
        w0KhwPmH4();
    }

    public static final String GKq38MfC(String str) {
        String str2;
        Support_4e0584 wrzndvw;
        if (str == null) {
            return "";
        }
        Map mapC3kDDFvK3 = c3kDDFvK3();
        if (mapC3kDDFvK3 != null && (wrzndvw = (Support_4e0584) mapC3kDDFvK3.get(str)) != null && wrzndvw.whjgU.length() > 0) {
            return wrzndvw.whjgU;
        }
        Support_4297f6 cmskgjpj = (Support_4297f6) RgszFzzQd.get(str);
        if (cmskgjpj == null || (str2 = cmskgjpj.GNJJJSAf) == null || str2.length() == 0) {
            return str;
        }
        String str3 = cmskgjpj.GNJJJSAf;
        Support_3c7454.CGCJaHsiIM(str3);
        return str3;
    }

    public static void GNJJJSAf() {
        IIZXRTC++;
        try {
            Support_75f6ef v5wTnZ = be1UVu8;
            if (v5wTnZ != null) {
                v5wTnZ.setValue(Integer.valueOf(IIZXRTC));
            }
        } catch (Throwable unused) {
        }
    }

    public static final float IIZXRTC(float f) {
        if (bt1LRXd93 && Zzys6L4 > GEi5BTC && oNyrbkj3mb < b41aE3Xw6x) {
            float f2 = f7PKgqLlb0 - G6qHT2S;
            if (f2 < f) {
                f = f2;
            }
        }
        return Math.max(0.0f, f);
    }

    public static void KFWzVXZUa(Support_d2032f pKZt48, String str, boolean z, Support_428db6 qSmcwHoKz, int i, boolean z2, boolean z3, Support_7dc2da oeH2scV0n, Support_117c78 a9wpCYS) {
        int i2;
        Support_1d9714 xxxbs8Ul9uLJUM;
        Support_26d7e9 ag92vGOx1 = Support_26d7e9.f6rOkeW;
        Support_1d9714 xxxbs8WhjgU = Support_eee0ac.whjgU(Support_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(Suki_32756f.rj2oTU(ag92vGOx1, 20.0f), 18.0f), qSmcwHoKz), ThemeColorManager.Pklcmu2(-15987700), qSmcwHoKz);
        if (z) {
            i2 = -1;
            xxxbs8Ul9uLJUM = xxxbs8WhjgU.l844Z(new BorderModifierNodeElement(1.0f, new Support_d69b16(ThemeColorManager.Pklcmu2(-1)), qSmcwHoKz));
        } else {
            i2 = -922746881;
            xxxbs8Ul9uLJUM = xxxbs8WhjgU;
        }
        Support_c5689e dlg4iForLabel = Support_c1c98c.forLabel(str);
        if (dlg4iForLabel != null) {
            xxxbs8Ul9uLJUM = androidx.compose.p003ui.layout.Support_eee0ac.ul9uLJUM(xxxbs8Ul9uLJUM, dlg4iForLabel);
        }
        Support_1d9714 xxxbs8L844Z = xxxbs8Ul9uLJUM.l844Z(new CombinedClickableElement(oeH2scV0n, null, null, true));
        Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(Support_dab2b6.wZgCypW, false);
        int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        Support_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
        Support_1d9714 xxxbs8HnbcH = Support_673af7.hnbcH(a9wpCYS, xxxbs8L844Z);
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(Support_5c7f72.whjgU);
        } else {
            a9wpCYS.tbvUv();
        }
        Support_730b25.qLct9R1Ik(a9wpCYS, Support_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
        Support_730b25.qLct9R1Ik(a9wpCYS, Support_5c7f72.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
            Support_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, Support_5c7f72.HFMOOd6dn);
        }
        Support_730b25.qLct9R1Ik(a9wpCYS, Support_5c7f72.ul9uLJUM, xxxbs8HnbcH);
        Support_d4c550.f6rOkeW(pKZt48, str, Suki_32756f.wZgCypW(ag92vGOx1, 12.5f), ThemeColorManager.Pklcmu2(i2), a9wpCYS, 432, 0);
        a9wpCYS.VqSO4Lt(true);
    }

    public static void OoSFfuaRsz(int i, Support_d2032f pKZt48, String str, boolean z, Support_7dc2da oeH2scV0n, Support_117c78 a9wpCYS) {
        Support_bd99de.ADIKda(oeH2scV0n, ThemeColorManager.IIZXRTC(null, z, 48.0f, 4.0f), false, null, null, ViewClickListener_5f63a4.ABtCvv(i, new Support_5c30af(pKZt48, str, 22.0f, z ? ThemeColorManager.getTopBarToggleActiveIconComposeColor() : Support_e30dd9.l844Z), a9wpCYS), a9wpCYS, 1572870, 60);
    }

    public static Support_4297f6 PQeTSVc(String str) {
        ConcurrentHashMap concurrentHashMap = RgszFzzQd;
        Support_4297f6 cmskgjpj = (Support_4297f6) concurrentHashMap.get(str);
        if (cmskgjpj == null) {
            cmskgjpj = new Support_4297f6(str);
            Support_4297f6 cmskgjpj2 = (Support_4297f6) concurrentHashMap.putIfAbsent(str, cmskgjpj);
            if (cmskgjpj2 != null) {
                return cmskgjpj2;
            }
        }
        return cmskgjpj;
    }

    public static final void Pklcmu2(String str) {
        Support_4e0584 wrzndvw;
        Window window;
        View decorView;
        Support_db7199 leA3oG;
        List listUl9uLJUM;
        Support_4f2a9e obpsHWhjgU;
        try {
            Support_4a4f7d ku1ncc8j = (Support_4a4f7d) iAaOLnv.get();
            if (ku1ncc8j == null) {
                return;
            }
            int size = ku1ncc8j.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    wrzndvw = null;
                    break;
                }
                Object obj = ku1ncc8j.get(i);
                wrzndvw = obj instanceof Support_4e0584 ? (Support_4e0584) obj : null;
                if (wrzndvw != null && Support_3c7454.GNJJJSAf(wrzndvw.f6rOkeW, str)) {
                    break;
                }
                i++;
            }
            if (i >= 0 && wrzndvw != null) {
                boolean z = wrzndvw.ETXmI;
                boolean z2 = !z;
                if (z && (leA3oG = (Support_db7199) KFWzVXZUa.get()) != null && (listUl9uLJUM = leA3oG.ul9uLJUM(str)) != null) {
                    for (Object obj2 : listUl9uLJUM) {
                        Support_76cf8f hyAptSK = obj2 instanceof Support_76cf8f ? (Support_76cf8f) obj2 : null;
                        if (hyAptSK != null && (obpsHWhjgU = X5eGk7w.whjgU(hyAptSK.whjgU)) != null && obpsHWhjgU.rGxYDgGQl) {
                            b41aE3Xw6x(ViewClickListener_7c92b1.GKq38MfC(), "Efek pada layer ini memerlukan mode 3D");
                            return;
                        }
                    }
                }
                ku1ncc8j.set(i, Support_4e0584.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, null, null, z2, false, false, null, null, null, null, null, false, null, 2095103));
                GNJJJSAf();
                Activity activityGKq38MfC = ViewClickListener_7c92b1.GKq38MfC();
                if (activityGKq38MfC == null || (window = activityGKq38MfC.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                    return;
                }
                decorView.performHapticFeedback(4);
            }
        } catch (Throwable unused) {
        }
    }

    public static final boolean RgszFzzQd(String str, String str2) {
        Support_606df1 req5nkpx;
        if (str == null || (req5nkpx = rebHBOT7M) == null) {
            return false;
        }
        if (str2 != null && f7PKgqLlb0(str, str2) != 0) {
            return false;
        }
        try {
            TmbWSdE(req5nkpx, str, str2);
            hwGIq43++;
            Support_75f6ef v5wTnZ = PQeTSVc;
            if (v5wTnZ != null) {
                v5wTnZ.setValue(Integer.valueOf(hwGIq43));
            }
            w0KhwPmH4();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void TmbWSdE(Support_606df1 req5nkpx, String str, String str2) {
        G5BExk.OpqCGLpaz(req5nkpx.ETXmI, req5nkpx.yzolvGg, req5nkpx.LyrUgTu, req5nkpx.wZgCypW, req5nkpx.QVd7WzeM, req5nkpx.K9OlLG, req5nkpx.VqSO4Lt, req5nkpx.qLct9R1Ik, req5nkpx.rj2oTU, req5nkpx.rGxYDgGQl, req5nkpx.O6GpiiET, req5nkpx.v1apS, req5nkpx.LjzdkTaiR, req5nkpx.kYyJL6z, req5nkpx.u7AVZt5, req5nkpx.nccOKIk2y, str, str2);
    }

    public static final float UHRdfFZU() {
        Support_de577c i54hsdt = (Support_de577c) OoSFfuaRsz.get();
        if (i54hsdt == null) {
            return 0.0f;
        }
        try {
            return i54hsdt.f6rOkeW.HFMOOd6dn();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static final void UycxZ1sk(String str) {
        if (Support_3c7454.GNJJJSAf(TmbWSdE, str)) {
            return;
        }
        TmbWSdE = str;
        try {
            Support_75f6ef v5wTnZ = w0KhwPmH4;
            if (v5wTnZ != null) {
                v5wTnZ.setValue(str);
            }
        } catch (Throwable unused) {
        }
    }

    public static Support_f68b9b VjuiSz15(float f, float f2, float f3) {
        Support_f68b9b ol8hshfc = new Support_f68b9b();
        for (int i = 0; i < 24; i++) {
            double d = (((double) i) / ((double) 24)) * 3.141592653589793d * 2.0d;
            float fCos = (((float) Math.cos(d)) * f3) + f;
            float fSin = (((float) Math.sin(d)) * f3) + f2;
            if (i == 0) {
                ol8hshfc.AAWjF6fH(fCos, fSin);
            } else {
                ol8hshfc.pCMOplmOO(fCos, fSin);
            }
        }
        ol8hshfc.ezDzCv6();
        return ol8hshfc;
    }

    public static final Support_1d9714 attachBottomOverlayBoundsModifier(Support_1d9714 xxxbs8) {
        return (xxxbs8 == null || (!(DPcYq08IPM() | rebHBOT7M()) && !iAaOLnv())) ? xxxbs8 : androidx.compose.p003ui.layout.Support_eee0ac.ul9uLJUM(xxxbs8, C2fDXoB);
    }

    public static final Support_1d9714 attachRowBoundsModifier(Support_1d9714 xxxbs8, Support_a5fdc0 mnRVUi) {
        if ((!(DPcYq08IPM() | rebHBOT7M()) && !iAaOLnv()) || mnRVUi == null) {
            return xxxbs8;
        }
        String str = mnRVUi.f6rOkeW;
        PQeTSVc(str).GNJJJSAf = mnRVUi.whjgU;
        return androidx.compose.p003ui.layout.Support_eee0ac.ul9uLJUM(xxxbs8, new Support_f970bb(str));
    }

    public static final Support_1d9714 attachTimelineViewportModifier(Support_1d9714 xxxbs8) {
        if (xxxbs8 == null || (!(DPcYq08IPM() | rebHBOT7M()) && !iAaOLnv())) {
            return xxxbs8;
        }
        Support_1d9714 xxxbs8Ul9uLJUM = androidx.compose.p003ui.layout.Support_eee0ac.ul9uLJUM(xxxbs8, J0iYPhGf3);
        Handler handler = ViewImpl_25becc.VjuiSz15;
        return xxxbs8Ul9uLJUM.l844Z(ViewImpl_25becc.GNJJJSAf);
    }

    public static final void b41aE3Xw6x(Activity activity, String str) {
        if (activity == null || str == null || str.length() == 0) {
            return;
        }
        try {
            Toast.makeText(activity.getApplicationContext(), str, 0).show();
        } catch (Throwable unused) {
        }
    }

    public static final Support_d2032f be1UVu8() {
        Support_d2032f pKZt48 = UycxZ1sk;
        if (pKZt48 != null) {
            return pKZt48;
        }
        synchronized (VjuiSz15) {
            Support_d2032f pKZt49 = UycxZ1sk;
            if (pKZt49 != null) {
                return pKZt49;
            }
            Support_1548f2 d5fsfvv1s = new Support_1548f2("Tsuki.MotionBlurCircles", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            Support_d69b16 t6lqm57d = new Support_d69b16(Support_e30dd9.whjgU);
            Support_1548f2.f6rOkeW(d5fsfvv1s, VjuiSz15(7.2f, 16.4f, 4.1f).f6rOkeW, 0, t6lqm57d, 0.36f, null, 0.0f, 1, 1, 4.0f);
            Support_1548f2.f6rOkeW(d5fsfvv1s, VjuiSz15(11.8f, 12.2f, 4.7f).f6rOkeW, 0, t6lqm57d, 0.66f, null, 0.0f, 1, 1, 4.0f);
            Support_1548f2.f6rOkeW(d5fsfvv1s, VjuiSz15(16.4f, 8.0f, 5.2f).f6rOkeW, 0, t6lqm57d, 1.0f, null, 0.0f, 1, 1, 4.0f);
            Support_d2032f pKZt48WhjgU = d5fsfvv1s.whjgU();
            UycxZ1sk = pKZt48WhjgU;
            return pKZt48WhjgU;
        }
    }

    public static final Map c3kDDFvK3() {
        Support_606df1 req5nkpx = rebHBOT7M;
        if (req5nkpx == null) {
            return null;
        }
        try {
            Support_420b48 de0c1i = req5nkpx.QVd7WzeM;
            Object value = de0c1i != null ? de0c1i.getValue() : null;
            if (value instanceof Map) {
                return (Map) value;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static final void captureEffectStore(Object obj) {
        if (obj instanceof Support_db7199) {
            KFWzVXZUa = new WeakReference(obj);
        }
    }

    public static final void captureLayersList(Object obj) {
        if (obj instanceof Support_4a4f7d) {
            iAaOLnv = new WeakReference(obj);
        }
    }

    public static final void captureMotionBlurMap(Object obj) {
        if (obj instanceof Support_5b3fe0) {
            DPcYq08IPM = new WeakReference(obj);
            MotionBlurLayerManager.GKq38MfC(obj);
        }
    }

    public static final Support_1d9714 decorateTopBarParentToggleModifier(Support_1d9714 xxxbs8) {
        return ThemeColorManager.decorateTopBarToggleModifier(xxxbs8, DPcYq08IPM());
    }

    public static final int f7PKgqLlb0(String str, String str2) {
        if (str != null && str2 != null) {
            if (str.equals(str2)) {
                return 1;
            }
            Map mapC3kDDFvK3 = c3kDDFvK3();
            if (mapC3kDDFvK3 == null) {
                return 5;
            }
            Support_4e0584 wrzndvw = (Support_4e0584) mapC3kDDFvK3.get(str);
            Support_4e0584 wrzndvw2 = (Support_4e0584) mapC3kDDFvK3.get(str2);
            if (wrzndvw != null && wrzndvw2 != null) {
                Support_705905 rminpd = wrzndvw2.ezDzCv6;
                if (rminpd == Support_705905.AUDIO || rminpd == Support_705905.CAMERA || rminpd == Support_705905.LIGHT) {
                    return 3;
                }
                if (!Support_3c7454.GNJJJSAf(wrzndvw.AAWjF6fH, wrzndvw2.AAWjF6fH)) {
                    return 4;
                }
                String str3 = wrzndvw2.QVd7WzeM;
                for (int i = 0; str3 != null && i < 64; i++) {
                    if (str3.equals(str)) {
                        return 2;
                    }
                    Support_4e0584 wrzndvw3 = (Support_4e0584) mapC3kDDFvK3.get(str3);
                    str3 = wrzndvw3 != null ? wrzndvw3.QVd7WzeM : null;
                }
                return 0;
            }
        }
        return 5;
    }

    public static final Support_d2032f gF9zmS4() {
        Support_d2032f pKZt48 = wMfnL4Ss;
        if (pKZt48 != null) {
            return pKZt48;
        }
        synchronized (VjuiSz15) {
            Support_d2032f pKZt49 = wMfnL4Ss;
            if (pKZt49 != null) {
                return pKZt49;
            }
            Support_1548f2 d5fsfvv1s = new Support_1548f2("Tsuki.Layer3DCube", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            Support_d69b16 t6lqm57d = new Support_d69b16(Support_e30dd9.whjgU);
            Support_f68b9b ol8hshfc = new Support_f68b9b();
            ol8hshfc.AAWjF6fH(12.0f, 2.5f);
            ol8hshfc.pCMOplmOO(20.5f, 7.25f);
            ol8hshfc.pCMOplmOO(20.5f, 16.75f);
            ol8hshfc.pCMOplmOO(12.0f, 21.5f);
            ol8hshfc.pCMOplmOO(3.5f, 16.75f);
            ol8hshfc.pCMOplmOO(3.5f, 7.25f);
            ol8hshfc.ezDzCv6();
            Support_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, null, 1.0f, t6lqm57d, 1.9f, 1, 1, 4.0f);
            Support_f68b9b ol8hshfc2 = new Support_f68b9b();
            ol8hshfc2.AAWjF6fH(3.5f, 7.25f);
            ol8hshfc2.pCMOplmOO(12.0f, 12.0f);
            ol8hshfc2.pCMOplmOO(20.5f, 7.25f);
            Support_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfc2.f6rOkeW, 0, null, 1.0f, t6lqm57d, 1.8f, 1, 1, 4.0f);
            Support_f68b9b ol8hshfc3 = new Support_f68b9b();
            ol8hshfc3.AAWjF6fH(12.0f, 12.0f);
            ol8hshfc3.pCMOplmOO(12.0f, 21.5f);
            Support_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfc3.f6rOkeW, 0, null, 1.0f, t6lqm57d, 1.8f, 1, 1, 4.0f);
            Support_d2032f pKZt48WhjgU = d5fsfvv1s.whjgU();
            wMfnL4Ss = pKZt48WhjgU;
            return pKZt48WhjgU;
        }
    }

    public static final float getTimelineLeftGutterWidthDp() {
        float f = rebHBOT7M() ? 78.0f : 54.0f;
        if (iAaOLnv()) {
            f += 24.0f;
        }
        return DPcYq08IPM() ? f + 78.0f : f;
    }

    public static final Support_7dc2da getToggleClickAction() {
        return wZxlcMa;
    }

    public static final boolean hwGIq43() {
        if (!Pklcmu2) {
            return false;
        }
        float fMin = rGbTXx59A;
        if (bt1LRXd93 && Zzys6L4 > GEi5BTC && oNyrbkj3mb < b41aE3Xw6x) {
            fMin = Math.min(fMin, f7PKgqLlb0);
        }
        return fMin > G6qHT2S;
    }

    public static final boolean iAaOLnv() {
        try {
            Support_75f6ef v5wTnZNz1TwXGk = sJLpDVHI;
            if (v5wTnZNz1TwXGk == null) {
                v5wTnZNz1TwXGk = Support_c9af92.Nz1TwXGk(Boolean.valueOf(c3kDDFvK3));
                sJLpDVHI = v5wTnZNz1TwXGk;
            }
            Object value = v5wTnZNz1TwXGk.getValue();
            if (value instanceof Boolean) {
                return ((Boolean) value).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return c3kDDFvK3;
    }

    public static final void oS1pctgTVU(float f) {
        Support_de577c i54hsdt = (Support_de577c) OoSFfuaRsz.get();
        if (i54hsdt == null) {
            return;
        }
        try {
            i54hsdt.l844Z(f);
        } catch (Throwable unused) {
        }
    }

    public static void rGbTXx59A() {
        if (CGCJaHsiIM) {
            Handler handler = ViewImpl_25becc.VjuiSz15;
            Support_3c7454.TmbWSdE();
        } else {
            Handler handler2 = ViewImpl_25becc.VjuiSz15;
            Support_eebda2 g5cJYzR = (Support_eebda2) ViewImpl_25becc.CGCJaHsiIM.get();
            if (g5cJYzR != null) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    g5cJYzR.VjuiSz15();
                } else {
                    ViewImpl_25becc.VjuiSz15.post(new ViewClickListener_4eff5e(6));
                }
            }
        }
        GNJJJSAf.post(new ViewClickListener_4eff5e(2));
    }

    public static final boolean rebHBOT7M() {
        try {
            Support_75f6ef v5wTnZNz1TwXGk = GKq38MfC;
            if (v5wTnZNz1TwXGk == null) {
                v5wTnZNz1TwXGk = Support_c9af92.Nz1TwXGk(Boolean.valueOf(UHRdfFZU));
                GKq38MfC = v5wTnZNz1TwXGk;
            }
            Object value = v5wTnZNz1TwXGk.getValue();
            if (value instanceof Boolean) {
                return ((Boolean) value).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return UHRdfFZU;
    }

    public static final void registerParentCallback(Object obj) {
        if (obj instanceof Support_606df1) {
            rebHBOT7M = (Support_606df1) obj;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0150  */
    /* JADX WARN: Code duplicated, block: B:77:0x0158  */
    public static final void renderRowPickWhip(Support_a5fdc0 mnRVUi, Support_117c78 a9wpCYS) {
        String str;
        Support_26d7e9 ag92vGOx1;
        String str2;
        boolean z;
        boolean z2;
        int i;
        float f;
        Support_d2032f pKZt48WhjgU;
        boolean z3;
        boolean zGNJJJSAf;
        boolean z4;
        Map mapC3kDDFvK3;
        Support_4e0584 wrzndvw;
        Support_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.rinpGNjq6(1388411537);
        boolean zRebHBOT7M = rebHBOT7M();
        boolean zIAaOLnv = iAaOLnv();
        boolean zDPcYq08IPM = DPcYq08IPM();
        int i2 = 0;
        if ((!zRebHBOT7M && !zIAaOLnv && !zDPcYq08IPM) || mnRVUi == null) {
            a9wpCYS2.VqSO4Lt(false);
            return;
        }
        boolean z5 = mnRVUi.yzolvGg == Support_705905.GROUP;
        try {
            Support_75f6ef v5wTnZNz1TwXGk = be1UVu8;
            if (v5wTnZNz1TwXGk == null) {
                v5wTnZNz1TwXGk = Support_c9af92.Nz1TwXGk(Integer.valueOf(IIZXRTC));
                be1UVu8 = v5wTnZNz1TwXGk;
            }
            v5wTnZNz1TwXGk.getValue();
        } catch (Throwable unused) {
        }
        if (zDPcYq08IPM) {
            try {
                Support_75f6ef v5wTnZNz1TwXGk2 = PQeTSVc;
                if (v5wTnZNz1TwXGk2 == null) {
                    v5wTnZNz1TwXGk2 = Support_c9af92.Nz1TwXGk(Integer.valueOf(hwGIq43));
                    PQeTSVc = v5wTnZNz1TwXGk2;
                }
                v5wTnZNz1TwXGk2.getValue();
            } catch (Throwable unused2) {
            }
        }
        if (zDPcYq08IPM) {
            try {
                Support_75f6ef v5wTnZNz1TwXGk3 = w0KhwPmH4;
                if (v5wTnZNz1TwXGk3 == null) {
                    v5wTnZNz1TwXGk3 = Support_c9af92.Nz1TwXGk(TmbWSdE);
                    w0KhwPmH4 = v5wTnZNz1TwXGk3;
                }
                Object value = v5wTnZNz1TwXGk3.getValue();
                if (value instanceof String) {
                    str = (String) value;
                } else {
                    str = null;
                }
            } catch (Throwable unused3) {
            }
        } else {
            str = null;
        }
        String str3 = mnRVUi.f6rOkeW;
        Support_26d7e9 ag92vGOx2 = Support_26d7e9.f6rOkeW;
        Support_1d9714 xxxbs8VqSO4Lt = androidx.compose.foundation.layout.Support_eee0ac.VqSO4Lt(ag92vGOx2, z5 ? 58.0f : 39.0f, 0.0f, 0.0f, 0.0f);
        Support_26b5b3 wf0ukyyF6rOkeW = Support_3e9484.f6rOkeW(Support_98657b.AAWjF6fH, Support_dab2b6.O6GpiiET, a9wpCYS2, 48);
        int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        Support_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
        Support_1d9714 xxxbs8HnbcH = Support_673af7.hnbcH(a9wpCYS2, xxxbs8VqSO4Lt);
        Support_4c702f.whjgU.getClass();
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(Support_5c7f72.whjgU);
        } else {
            a9wpCYS2.tbvUv();
        }
        Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
        Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
            Support_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, Support_5c7f72.HFMOOd6dn);
        }
        Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.ul9uLJUM, xxxbs8HnbcH);
        Support_85cffe tjvwlVarWhjgU = Support_ed8c25.whjgU(4.0f);
        ThemeColorManager.VjuiSz15.hwGIq43();
        int i3 = ThemeColorManager.UHRdfFZU;
        boolean zWMfnL4Ss = ThemeColorManager.wMfnL4Ss();
        boolean zKFWzVXZUa = ThemeColorManager.KFWzVXZUa(i3);
        if (zRebHBOT7M) {
            a9wpCYS2.rinpGNjq6(1388411538);
            Support_705905 rminpd = mnRVUi.yzolvGg;
            if (rminpd == Support_705905.AUDIO || rminpd == Support_705905.CAMERA || rminpd == Support_705905.LIGHT || rminpd == Support_705905.MODEL3D || rminpd == Support_705905.ADJUSTMENT || rminpd == Support_705905.GROUP) {
                ag92vGOx1 = ag92vGOx2;
                z4 = false;
                str2 = str3;
                a9wpCYS2.rinpGNjq6(1388412050);
                Support_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 20.0f));
                a9wpCYS2.VqSO4Lt(false);
            } else {
                a9wpCYS2.rinpGNjq6(1388411794);
                try {
                    Support_4a4f7d ku1ncc8j = (Support_4a4f7d) iAaOLnv.get();
                    if (ku1ncc8j != null) {
                        int size = ku1ncc8j.size();
                        while (true) {
                            if (i2 < size) {
                                Object obj = ku1ncc8j.get(i2);
                                Support_4a4f7d ku1ncc8j2 = ku1ncc8j;
                                wrzndvw = obj instanceof Support_4e0584 ? (Support_4e0584) obj : null;
                                if (wrzndvw != null && Support_3c7454.GNJJJSAf(wrzndvw.f6rOkeW, str3)) {
                                }
                                i2++;
                                ku1ncc8j = ku1ncc8j2;
                            } else {
                                mapC3kDDFvK3 = c3kDDFvK3();
                                if (mapC3kDDFvK3 != null) {
                                    wrzndvw = (Support_4e0584) mapC3kDDFvK3.get(str3);
                                } else {
                                    wrzndvw = null;
                                }
                            }
                        }
                    } else {
                        mapC3kDDFvK3 = c3kDDFvK3();
                        if (mapC3kDDFvK3 != null) {
                            wrzndvw = (Support_4e0584) mapC3kDDFvK3.get(str3);
                        } else {
                            wrzndvw = null;
                        }
                    }
                } catch (Throwable unused4) {
                }
                boolean z6 = wrzndvw != null && wrzndvw.ETXmI;
                ag92vGOx1 = ag92vGOx2;
                str2 = str3;
                KFWzVXZUa(gF9zmS4(), "3D", z6, tjvwlVarWhjgU, i3, zWMfnL4Ss, zKFWzVXZUa, new Support_b6ba80(str3), a9wpCYS2);
                z4 = false;
                a9wpCYS2.VqSO4Lt(false);
            }
            if (zIAaOLnv != 0 || zDPcYq08IPM) {
                a9wpCYS2.rinpGNjq6(1388412306);
                Support_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 4.0f));
                a9wpCYS2.VqSO4Lt(z4);
            } else {
                a9wpCYS2.rinpGNjq6(1388412562);
                a9wpCYS2.VqSO4Lt(z4);
            }
            a9wpCYS2.VqSO4Lt(z4);
        } else {
            str = str;
            ag92vGOx1 = ag92vGOx2;
            zIAaOLnv = zIAaOLnv;
            str2 = str3;
            a9wpCYS2.rinpGNjq6(1388411539);
            a9wpCYS2.VqSO4Lt(false);
        }
        if (zIAaOLnv) {
            a9wpCYS2.rinpGNjq6(1388411540);
            Support_705905 rminpd2 = mnRVUi.yzolvGg;
            if (rminpd2 == Support_705905.AUDIO || rminpd2 == Support_705905.CAMERA || rminpd2 == Support_705905.LIGHT || rminpd2 == Support_705905.GROUP) {
                z3 = false;
                a9wpCYS2.rinpGNjq6(1388412052);
                Support_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 20.0f));
                a9wpCYS2.VqSO4Lt(false);
            } else {
                a9wpCYS2.rinpGNjq6(1388411796);
                try {
                    Support_5b3fe0 jal4kp1rj = (Support_5b3fe0) DPcYq08IPM.get();
                    zGNJJJSAf = jal4kp1rj != null ? Support_3c7454.GNJJJSAf(jal4kp1rj.get(str2), Boolean.TRUE) : MotionBlurLayerManager.OoSFfuaRsz(str2);
                } catch (Throwable unused5) {
                }
                KFWzVXZUa(be1UVu8(), "Motion Blur", zGNJJJSAf, tjvwlVarWhjgU, i3, zWMfnL4Ss, zKFWzVXZUa, new Support_7adcd8(str2), a9wpCYS2);
                z3 = false;
                a9wpCYS2.VqSO4Lt(false);
            }
            if (zDPcYq08IPM) {
                a9wpCYS2.rinpGNjq6(1388412308);
                Support_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 4.0f));
                a9wpCYS2.VqSO4Lt(z3);
            } else {
                a9wpCYS2.rinpGNjq6(1388412564);
                a9wpCYS2.VqSO4Lt(z3);
            }
            a9wpCYS2.VqSO4Lt(z3);
        } else {
            tjvwlVarWhjgU = tjvwlVarWhjgU;
            a9wpCYS2.rinpGNjq6(1388411541);
            a9wpCYS2.VqSO4Lt(false);
        }
        if (!zDPcYq08IPM || mnRVUi.yzolvGg == Support_705905.ADJUSTMENT) {
            z = false;
            z2 = true;
            a9wpCYS2.rinpGNjq6(1388411543);
            a9wpCYS2.VqSO4Lt(false);
        } else {
            a9wpCYS2.rinpGNjq6(1388411542);
            String strSJLpDVHI = sJLpDVHI(str2);
            String strGKq38MfC = strSJLpDVHI != null ? GKq38MfC(strSJLpDVHI) : null;
            boolean z7 = strSJLpDVHI == null || strSJLpDVHI.length() == 0;
            boolean zGNJJJSAf2 = Support_3c7454.GNJJJSAf(str2, str);
            Support_1d9714 xxxbs8KYyJL6z = Support_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(Suki_32756f.rj2oTU(ag92vGOx1, 20.0f), 18.0f), tjvwlVarWhjgU);
            int i4 = -15987700;
            if (zGNJJJSAf2) {
                i4 = -14935008;
                f = 1.25f;
                i = -1;
            } else if (z7) {
                i = -922746881;
                f = 0.0f;
            } else {
                f = 1.0f;
                i = -1;
            }
            Support_1d9714 xxxbs8WhjgU = Support_eee0ac.whjgU(xxxbs8KYyJL6z, ThemeColorManager.Pklcmu2(i4), tjvwlVarWhjgU);
            if (f > 0.0f) {
                xxxbs8WhjgU = xxxbs8WhjgU.l844Z(new BorderModifierNodeElement(f, new Support_d69b16(ThemeColorManager.Pklcmu2(-1)), tjvwlVarWhjgU));
            }
            Support_1d9714 xxxbs8Ul9uLJUM = androidx.compose.p003ui.layout.Support_eee0ac.ul9uLJUM(xxxbs8WhjgU, new Support_e1f91b(str2));
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(Support_dab2b6.wZgCypW, false);
            int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            Support_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = Support_673af7.hnbcH(a9wpCYS2, xxxbs8Ul9uLJUM);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(Support_5c7f72.whjgU);
            } else {
                a9wpCYS2.tbvUv();
            }
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.l844Z, sLvc5MhYzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                Support_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, Support_5c7f72.HFMOOd6dn);
            }
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.ul9uLJUM, xxxbs8HnbcH2);
            Support_d2032f pKZt48 = oS1pctgTVU;
            if (pKZt48 == null) {
                synchronized (VjuiSz15) {
                    try {
                        pKZt48WhjgU = oS1pctgTVU;
                        if (pKZt48WhjgU == null) {
                            Support_1548f2 d5fsfvv1s = new Support_1548f2("Tsuki.PickWhipSpiral", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            Support_f68b9b ol8hshfc = new Support_f68b9b();
                            int i5 = 0;
                            while (true) {
                                float f2 = i5 / 56;
                                float f3 = (8.4f * f2) + 0.6f;
                                double d = (13.980087f * f2) - 1.5707964f;
                                float fCos = (((float) Math.cos(d)) * f3) + 12.0f;
                                float fSin = (((float) Math.sin(d)) * f3) + 12.0f;
                                if (i5 == 0) {
                                    ol8hshfc.AAWjF6fH(fCos, fSin);
                                } else {
                                    ol8hshfc.pCMOplmOO(fCos, fSin);
                                }
                                if (i5 == 56) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                            Support_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, null, 1.0f, new Support_d69b16(Support_e30dd9.whjgU), 2.2f, 1, 1, 4.0f);
                            pKZt48WhjgU = d5fsfvv1s.whjgU();
                            oS1pctgTVU = pKZt48WhjgU;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                pKZt48 = pKZt48WhjgU;
            }
            Support_d4c550.f6rOkeW(pKZt48, "Pick Whip", Suki_32756f.wZgCypW(ag92vGOx1, 13.0f), ThemeColorManager.Pklcmu2(i), a9wpCYS2, 432, 0);
            z2 = true;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2 = a9wpCYS2;
            z = false;
            a9wpCYS2.rinpGNjq6(1388411557);
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(false);
        }
        a9wpCYS2.VqSO4Lt(z2);
        a9wpCYS2.VqSO4Lt(z);
    }

    public static final void renderScriptsTopBarButton(Support_117c78 a9wpCYS) {
    }

    public static final void renderTopBarParentIcon(Support_d2032f pKZt48, String str, String str2, Support_117c78 a9wpCYS) {
        a9wpCYS.rinpGNjq6(1388411395);
        Support_673af7.pCMOplmOO("kf_pickwhip_topbar", pxhsHnMlN, a9wpCYS);
        boolean zDPcYq08IPM = DPcYq08IPM();
        long topBarToggleActiveIconComposeColor = zDPcYq08IPM ? ThemeColorManager.getTopBarToggleActiveIconComposeColor() : Support_e30dd9.l844Z;
        Support_26d7e9 ag92vGOx1 = Support_26d7e9.f6rOkeW;
        Support_1d9714 xxxbs8WZgCypW = Suki_32756f.wZgCypW(ag92vGOx1, 24.0f);
        Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(Support_dab2b6.wZgCypW, false);
        int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        Support_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
        Support_1d9714 xxxbs8HnbcH = Support_673af7.hnbcH(a9wpCYS, xxxbs8WZgCypW);
        Support_4c702f.whjgU.getClass();
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(Support_5c7f72.whjgU);
        } else {
            a9wpCYS.tbvUv();
        }
        Support_730b25.qLct9R1Ik(a9wpCYS, Support_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
        Support_730b25.qLct9R1Ik(a9wpCYS, Support_5c7f72.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
            Support_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, Support_5c7f72.HFMOOd6dn);
        }
        Support_730b25.qLct9R1Ik(a9wpCYS, Support_5c7f72.ul9uLJUM, xxxbs8HnbcH);
        Support_d4c550.f6rOkeW(pKZt48, str, null, topBarToggleActiveIconComposeColor, a9wpCYS, 0, 4);
        if (zDPcYq08IPM || str2 == null || str2.length() == 0) {
            a9wpCYS.rinpGNjq6(1388411426);
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.rinpGNjq6(1388411425);
            Support_85cffe tjvwlVarWhjgU = Support_ed8c25.whjgU(4.0f);
            wu3fxQOM.f6rOkeW(Support_eee0ac.whjgU(Support_8603db.kYyJL6z(Suki_930144.f6rOkeW.f6rOkeW(Suki_32756f.wZgCypW(ag92vGOx1, 6.5f), Support_dab2b6.yzolvGg), tjvwlVarWhjgU), ThemeColorManager.Pklcmu2(ThemeColorManager.iAaOLnv()), tjvwlVarWhjgU).l844Z(new BorderModifierNodeElement(1.0f, new Support_d69b16(ThemeColorManager.Pklcmu2(-15987700)), tjvwlVarWhjgU)), a9wpCYS, 0);
            a9wpCYS.VqSO4Lt(false);
        }
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(false);
    }

    public static final void renderUnselectedTopBarParentButton(Support_169a62 clntcv2m, Support_117c78 a9wpCYS) {
        boolean zF6rOkeW;
        Support_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.rinpGNjq6(1388411665);
        try {
            zF6rOkeW = Support_8629ba.f6rOkeW();
        } catch (Throwable unused) {
            zF6rOkeW = false;
        }
        Support_26d7e9 ag92vGOx1 = Support_26d7e9.f6rOkeW;
        int i = 1;
        String str = null;
        if (zF6rOkeW) {
            a9wpCYS2.rinpGNjq6(1388411666);
            Support_bd99de.ADIKda(getToggleClickAction(), decorateTopBarParentToggleModifier(null), false, null, null, ViewClickListener_5f63a4.ABtCvv(1322201433, new wKxem9x9L(clntcv2m, str, i), a9wpCYS2), a9wpCYS, 1572870, 60);
            a9wpCYS2 = a9wpCYS;
            OoSFfuaRsz(1322201441, gF9zmS4(), "Layer 3D", rebHBOT7M(), RsPcH7B, a9wpCYS2);
            OoSFfuaRsz(1322201442, be1UVu8(), "Motion Blur", iAaOLnv(), ZpsnwqfzIQ, a9wpCYS2);
            a9wpCYS2.VqSO4Lt(false);
        } else {
            a9wpCYS2.rinpGNjq6(1388411667);
            Support_1d9714 xxxbs8L844Z = ThemeColorManager.IIZXRTC(null, DPcYq08IPM(), 36.0f, 3.0f).l844Z(new CombinedClickableElement(getToggleClickAction(), null, null, true));
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(Support_dab2b6.wZgCypW, false);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            Support_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = Support_673af7.hnbcH(a9wpCYS2, xxxbs8L844Z);
            Support_4c702f.whjgU.getClass();
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(Support_5c7f72.whjgU);
            } else {
                a9wpCYS2.tbvUv();
            }
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.l844Z, sLvc5MhYzolvGg);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                Support_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, Support_5c7f72.HFMOOd6dn);
            }
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            new wKxem9x9L(clntcv2m, str, i).invoke(a9wpCYS2, 6);
            a9wpCYS2.VqSO4Lt(true);
            Support_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 2.0f));
            boolean zRebHBOT7M = rebHBOT7M();
            long topBarToggleActiveIconComposeColor = zRebHBOT7M ? ThemeColorManager.getTopBarToggleActiveIconComposeColor() : Support_e30dd9.l844Z;
            Support_1d9714 xxxbs8L844Z2 = ThemeColorManager.IIZXRTC(null, zRebHBOT7M, 36.0f, 3.0f).l844Z(new CombinedClickableElement(RsPcH7B, null, null, true));
            Support_2ada6a brWb7vUl9uLJUM2 = wu3fxQOM.ul9uLJUM(Support_dab2b6.wZgCypW, false);
            int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            Support_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = Support_673af7.hnbcH(a9wpCYS2, xxxbs8L844Z2);
            Support_4c702f.whjgU.getClass();
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(Support_5c7f72.whjgU);
            } else {
                a9wpCYS2.tbvUv();
            }
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.UgSSdblux, brWb7vUl9uLJUM2);
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.l844Z, sLvc5MhYzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                Support_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, Support_5c7f72.HFMOOd6dn);
            }
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.ul9uLJUM, xxxbs8HnbcH2);
            Support_d4c550.f6rOkeW(gF9zmS4(), "Layer 3D", Suki_32756f.wZgCypW(ag92vGOx1, 19.0f), topBarToggleActiveIconComposeColor, a9wpCYS2, 432, 0);
            a9wpCYS2.VqSO4Lt(true);
            Support_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 2.0f));
            boolean zIAaOLnv = iAaOLnv();
            long topBarToggleActiveIconComposeColor2 = zIAaOLnv ? ThemeColorManager.getTopBarToggleActiveIconComposeColor() : Support_e30dd9.l844Z;
            Support_1d9714 xxxbs8L844Z3 = ThemeColorManager.IIZXRTC(null, zIAaOLnv, 36.0f, 3.0f).l844Z(new CombinedClickableElement(ZpsnwqfzIQ, null, null, true));
            Support_2ada6a brWb7vUl9uLJUM3 = wu3fxQOM.ul9uLJUM(Support_dab2b6.wZgCypW, false);
            int iHashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            Support_0b671b sLvc5MhYzolvGg3 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH3 = Support_673af7.hnbcH(a9wpCYS2, xxxbs8L844Z3);
            Support_4c702f.whjgU.getClass();
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(Support_5c7f72.whjgU);
            } else {
                a9wpCYS2.tbvUv();
            }
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.UgSSdblux, brWb7vUl9uLJUM3);
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.l844Z, sLvc5MhYzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode3))) {
                Support_94613f.rGxYDgGQl(iHashCode3, a9wpCYS2, iHashCode3, Support_5c7f72.HFMOOd6dn);
            }
            Support_730b25.qLct9R1Ik(a9wpCYS2, Support_5c7f72.ul9uLJUM, xxxbs8HnbcH3);
            Support_d4c550.f6rOkeW(be1UVu8(), "Motion Blur", Suki_32756f.wZgCypW(ag92vGOx1, 19.0f), topBarToggleActiveIconComposeColor2, a9wpCYS2, 432, 0);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(false);
        }
        a9wpCYS2.VqSO4Lt(false);
    }

    public static final String sJLpDVHI(String str) {
        Map mapC3kDDFvK3;
        Support_4e0584 wrzndvw;
        if (str == null || (mapC3kDDFvK3 = c3kDDFvK3()) == null || (wrzndvw = (Support_4e0584) mapC3kDDFvK3.get(str)) == null) {
            return null;
        }
        return wrzndvw.QVd7WzeM;
    }

    public static final Support_1d9714 setupTimelineGutter(Support_1d9714 xxxbs8, Support_de577c i54hsdt, List list, Support_117c78 a9wpCYS) {
        Support_673af7.pCMOplmOO("kf_pickwhip_lifecycle", fm68OOAe1o, a9wpCYS);
        if (i54hsdt != null) {
            OoSFfuaRsz = new WeakReference(i54hsdt);
        }
        if (!(DPcYq08IPM() | rebHBOT7M()) && !iAaOLnv()) {
            return xxxbs8;
        }
        if (list != null) {
            HashSet hashSet = new HashSet(list.size());
            int size = list.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                Object obj = list.get(i2);
                Support_a5fdc0 mnRVUi = obj instanceof Support_a5fdc0 ? (Support_a5fdc0) obj : null;
                if (mnRVUi != null) {
                    String str = mnRVUi.f6rOkeW;
                    hashSet.add(str);
                    PQeTSVc(str).GNJJJSAf = mnRVUi.whjgU;
                }
            }
            ArrayList arrayList = new ArrayList(RgszFzzQd.keySet());
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                String str2 = (String) obj2;
                if (!hashSet.contains(str2)) {
                    RgszFzzQd.remove(str2);
                }
            }
        }
        rGbTXx59A();
        return xxxbs8;
    }

    public static final void w0KhwPmH4() {
        Handler handler = ViewImpl_25becc.VjuiSz15;
        Support_3c7454.TmbWSdE();
    }

    public static final void wMfnL4Ss(boolean z) {
        if (UHRdfFZU == z) {
            return;
        }
        UHRdfFZU = z;
        try {
            Support_75f6ef v5wTnZ = GKq38MfC;
            if (v5wTnZ != null) {
                v5wTnZ.setValue(Boolean.valueOf(z));
            }
        } catch (Throwable unused) {
        }
        w0KhwPmH4();
    }
}
