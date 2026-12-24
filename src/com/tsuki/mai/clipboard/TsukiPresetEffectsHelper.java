package com.tsuki.mai.clipboard;

import android.Suki_e1e1d3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.compose.foundation.SupportEzdzcv6_eee0ac;
import androidx.compose.foundation.layout.Suki_32756f;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p003ui.platform.AndroidCompositionLocals_androidKt;
import com.tsuki.mai.p006ui.ThemeColorManager;
import com.tsuki.mai.p006ui.TsukiUiKit;
import com.tsuki.mai.playback.PreRenderCacheManager;
import com.tsuki.mai.playback.PreviewSyncController;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import support.SupportUhkhm3qdn_117c78;
import support.SupportF6rokew_8c6358;
import support.SupportA05t2pmh_8603db;
import support.SupportF6rokew_26d7e9;
import support.SupportUycxz1sk_15cba0;
import support.SupportAdikda_d2de93;
import support.SupportAdd_c6fc16;
import support.Support_2ada6a;
import support.SupportInvoke_518cb4;
import support.SupportF6rokew_3e9484;
import support.SupportF6rokew_935fe5;
import support.SupportG6qht2s_f472d8;
import support.SupportAawjf6fh_e30dd9;
import p000.Fwi2yi;
import p000.G5BExk;
import support.Support_340a26;
import support.SupportWhjgu_76cf8f;
import support.SupportF6rokew_505513;
import support.SupportF6rokew_237a7c;
import support.ViewClickListener_931471;
import support.SupportF6rokew_60be12;
import support.SupportAawjf6fh_db7199;
import support.SupportA05t2pmh_dab2b6;
import support.SupportUgssdblux_10fd20;
import support.SupportAawjf6fh_19f52c;
import support.SupportEzdzcv6_111419;
import support.RunnableTask_ccb206;
import support.Support_7dc2da;
import support.SupportEquals_d2032f;
import p000.QXMmNJcxw;
import support.SupportUgssdblux_0b671b;
import support.SupportEzdzcv6_65f9f5;
import support.SupportCgcjahsiim_3c7454;
import support.SupportF6rokew_be8ec6;
import support.SupportEquals_d69b16;
import support.SupportEquals_b3eff7;
import support.SupportA05t2pmh_fdcd92;
import support.SupportF6rokew_c7bf0d;
import support.SupportF6rokew_9139f4;
import support.SupportAawjf6fh_53f22f;
import support.SupportCgcjahsiim_c76828;
import support.SupportEquals_998ea3;
import support.ViewClickListener_c7dba1;
import support.ViewClickListener_88017e;
import support.SupportEquals_1a8804;
import support.SupportF6rokew_5c7f72;
import support.SupportA05t2pmh_da8547;
import support.SupportF6rokew_970abe;
import support.Support_d4d68a;
import support.SupportF6rokew_61f164;
import support.SupportInvoke_e5e3ca;
import support.RunnableTask_c50f04;
import support.Support_169a62;
import support.SupportF6rokew_1548f2;
import support.Support_c5689e;
import support.SupportEzdzcv6_ef9b68;
import support.Support_420b48;
import support.SupportF6rokew_333122;
import support.SupportAddall_1be32d;
import support.SupportEquals_180cb1;
import support.SupportF6rokew_e9acf6;
import support.SupportF6rokew_b7d4f2;
import support.SupportF6rokew_5b3fe0;
import support.SupportF6rokew_d4c550;
import support.NetworkCallback_011370;
import support.SupportEtxmi_4a4f7d;
import support.SupportEzdzcv6_ed8c25;
import p000.lIfAVD;
import support.Support_4c702f;
import p000.nzA5YC;
import support.SupportUgssdblux_6d2964;
import support.SupportAawjf6fh_f68b9b;
import support.SupportValueof_900921;
import support.SupportAawjf6fh_417ed0;
import support.ViewClickListener_2b635c;
import support.SupportF6rokew_f52a58;
import support.SupportValueof_705905;
import support.ViewClickListener_4eff5e;
import support.SupportAawjf6fh_730b25;
import support.SupportBecsufue_41d3a8;
import support.SupportHfmood6dn_ed52b0;
import support.SupportWhjgu_85cffe;
import support.SupportEtxmi_ab47e1;
import support.SupportEquals_64d4a4;
import support.SupportAawjf6fh_94613f;
import support.SupportF6rokew_086466;
import support.SupportEtxmi_e99cb3;
import support.SupportA05t2pmh_673af7;
import support.SupportAawjf6fh_26b5b3;
import support.SupportEquals_01a2ce;
import support.SupportWhjgu_4e0584;
import p000.wu3fxQOM;
import support.SupportQvd7wzem_713fd1;
import support.SupportEquals_867610;
import support.Support_1d9714;
import support.SupportF6rokew_605d67;

/* JADX INFO: loaded from: classes3.dex */
public final class TsukiPresetEffectsHelper {
    public static volatile WeakReference AY4abV8KV;
    public static volatile WeakReference BOGDUI4;
    public static volatile WeakReference C2fDXoB;
    public static volatile WeakReference CRPwd23C;
    public static volatile WeakReference Cr0pSiw;
    public static volatile WeakReference D2Mw5zmM3w;
    public static volatile SupportEquals_d2032f DPcYq08IPM;
    public static volatile SupportEquals_d2032f ETuViBV;
    public static volatile WeakReference Eifnlv2n9;
    public static volatile long G6qHT2S;
    public static volatile long GEi5BTC;
    public static volatile long GKq38MfC;
    public static volatile SupportWhjgu_4e0584 GKxeFnE;
    public static volatile WeakReference GNJJJSAf;
    public static volatile long HZICy9vz;
    public static volatile SupportF6rokew_505513 IIZXRTC;
    public static volatile WeakReference J0iYPhGf3;
    public static volatile WeakReference LhVq89Zz;
    public static volatile WeakReference O8Gs9kc;
    public static volatile ArrayList PQeTSVc;
    public static volatile long Pklcmu2;
    public static volatile WeakReference QPThTOw6sp;
    public static volatile long RFChZNFOz;
    public static volatile long RgszFzzQd;
    public static volatile HashSet TmbWSdE;
    public static volatile long UycxZ1sk;
    public static volatile WeakReference VjuiSz15;
    public static volatile WeakReference YlnM712G;
    public static volatile WeakReference ZpsnwqfzIQ;
    public static volatile WeakReference ajHII7z;
    public static volatile boolean b41aE3Xw6x;
    public static volatile SupportF6rokew_086466 be1UVu8;
    public static volatile WeakReference bt1LRXd93;
    public static volatile long c3kDDFvK3;
    public static volatile WeakReference eOEaPtZyqZ;
    public static volatile WeakReference emFvAWc;
    public static volatile long f7PKgqLlb0;
    public static volatile WeakReference fm68OOAe1o;
    public static volatile Object hwGIq43;
    public static volatile SupportEquals_d2032f i63tJ6yAP;
    public static volatile boolean iAaOLnv;
    public static volatile WeakReference jqjrZGi;
    public static volatile WeakReference k6lkVKM;
    public static volatile WeakReference miqxwOzS0;
    public static volatile long oNyrbkj3mb;
    public static volatile long[] oS1pctgTVU;
    public static volatile WeakReference ppBVQ9981p;
    public static volatile WeakReference pxhsHnMlN;
    public static volatile WeakReference qjRIv9HEUI;
    public static volatile long rGbTXx59A;
    public static volatile SupportEquals_d2032f rOUFVIuq;
    public static volatile ArrayList sJLpDVHI;
    public static volatile WeakReference u9pA8XbcEc;
    public static volatile WeakReference uPiHExjl;
    public static volatile WeakReference ukVmpxg;
    public static volatile Object w0KhwPmH4;
    public static volatile boolean wMfnL4Ss;
    public static volatile long wZxlcMa;
    public static volatile WeakReference zGL562u6Vu;
    public static final Map CGCJaHsiIM = Collections.synchronizedMap(new WeakHashMap());
    public static final SupportF6rokew_935fe5 gF9zmS4 = new SupportF6rokew_935fe5();
    public static final AtomicLong UHRdfFZU = new AtomicLong(0);
    public static volatile boolean rebHBOT7M = true;
    public static final Map KFWzVXZUa = Collections.synchronizedMap(new WeakHashMap());
    public static final Map OoSFfuaRsz = Collections.synchronizedMap(new WeakHashMap());
    public static final Handler Zzys6L4 = new Handler(Looper.getMainLooper());
    public static final ViewClickListener_4eff5e RsPcH7B = new ViewClickListener_4eff5e(1);

    public static void C2fDXoB(String str) {
        Activity activity;
        try {
            Context contextBt1LRXd93 = bt1LRXd93((Context) wZxlcMa(ZpsnwqfzIQ));
            while (true) {
                if (!(contextBt1LRXd93 instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (contextBt1LRXd93 instanceof Activity) {
                        activity = (Activity) contextBt1LRXd93;
                        break;
                    }
                    contextBt1LRXd93 = ((ContextWrapper) contextBt1LRXd93).getBaseContext();
                }
            }
            if (activity != null && !activity.isFinishing() && activity.getWindow() != null) {
                View viewFindViewById = activity.getWindow().findViewById(Suki_e1e1d3.id.content);
                ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
                if (viewGroup == null) {
                    return;
                }
                View viewFindViewWithTag = viewGroup.findViewWithTag("tsuki_kf_pct_badge");
                if (PreviewSyncController.VjuiSz15()) {
                    if (!(ViewClickListener_c7dba1.UHRdfFZU != null)) {
                        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
                        TextView textView = viewFindViewWithTag instanceof TextView ? (TextView) viewFindViewWithTag : null;
                        if (textView == null) {
                            textView = new TextView(activity);
                            textView.setTag("tsuki_kf_pct_badge");
                            textView.setClickable(false);
                            textView.setFocusable(false);
                            textView.setTextColor(-1);
                            textView.setTextSize(2, 13.0f);
                            textView.setTypeface(Typeface.DEFAULT_BOLD);
                            textView.setGravity(17);
                            textView.setBackground(null);
                            textView.setShadowLayer(3.5f, 0.0f, 1.0f, -872415232);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 49);
                            layoutParams.topMargin = Math.max(TsukiUiKit.UHRdfFZU(displayMetrics, 56.0f), (int) (displayMetrics.heightPixels * 0.38f));
                            viewGroup.addView(textView, layoutParams);
                        }
                        textView.setBackground(null);
                        bt1LRXd93 = new WeakReference(textView);
                        textView.animate().cancel();
                        textView.setText(str);
                        textView.setAlpha(1.0f);
                        textView.setVisibility(0);
                        textView.bringToFront();
                        Handler handler = Zzys6L4;
                        ViewClickListener_4eff5e rfdoee8y6 = RsPcH7B;
                        handler.removeCallbacks(rfdoee8y6);
                        handler.postDelayed(rfdoee8y6, 750L);
                        return;
                    }
                }
                if (viewFindViewWithTag != null) {
                    viewFindViewWithTag.animate().cancel();
                    viewFindViewWithTag.setVisibility(8);
                }
                Zzys6L4.removeCallbacks(RsPcH7B);
            }
        } catch (Throwable unused) {
        }
    }

    public static void CGCJaHsiIM(Context context, RunnableTask_ccb206 oMGi4GY) {
        Support_420b48 de0c1i;
        String strMtIxntIl;
        String str;
        List list;
        List listUl9uLJUM;
        Context contextBt1LRXd93 = bt1LRXd93(context);
        QXMmNJcxw qXMmNJcxwIAaOLnv = iAaOLnv();
        if (qXMmNJcxwIAaOLnv != null && (de0c1i = qXMmNJcxwIAaOLnv.wZgCypW) != null && qXMmNJcxwIAaOLnv.rGxYDgGQl != null) {
            Object value = de0c1i.getValue();
            Map map = value instanceof Map ? (Map) value : null;
            if (map != null) {
                List listVqSO4Lt = G5BExk.VqSO4Lt(qXMmNJcxwIAaOLnv.LyrUgTu, qXMmNJcxwIAaOLnv.yzolvGg);
                if (listVqSO4Lt == null || listVqSO4Lt.isEmpty()) {
                    Support_169a62 clntcv2m = qXMmNJcxwIAaOLnv.QVd7WzeM;
                    if (clntcv2m == null || (strMtIxntIl = clntcv2m.MtIxntIl()) == null) {
                        strMtIxntIl = TsukiUiKit.GKq38MfC(null) ? "Tidak ada layer dipilih" : "No layer selected";
                    }
                    qjRIv9HEUI(contextBt1LRXd93, strMtIxntIl);
                } else {
                    Iterator it = listVqSO4Lt.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = null;
                            list = null;
                            break;
                        }
                        Object next = it.next();
                        String str2 = next instanceof String ? (String) next : null;
                        if (str2 != null && map.containsKey(str2) && (listUl9uLJUM = qXMmNJcxwIAaOLnv.rGxYDgGQl.ul9uLJUM(str2)) != null && !listUl9uLJUM.isEmpty()) {
                            list = listUl9uLJUM;
                            str = str2;
                            break;
                        }
                    }
                    if (str == null || list == null || list.isEmpty()) {
                        qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Layer terpilih tidak memiliki efek" : "Selected layer has no effects");
                    } else {
                        sJLpDVHI = null;
                        IIZXRTC = null;
                        G5BExk.IexGxNR(qXMmNJcxwIAaOLnv.QVd7WzeM, contextBt1LRXd93, qXMmNJcxwIAaOLnv.wZgCypW, qXMmNJcxwIAaOLnv.qLct9R1Ik, qXMmNJcxwIAaOLnv.rj2oTU, str, list);
                        list.size();
                    }
                }
            }
        }
        oMGi4GY.run();
    }

    public static final long DPcYq08IPM(SupportWhjgu_4e0584 wrzndvw, long j) {
        long jZzys6L4 = Zzys6L4(j);
        long jEzDzCv6 = wrzndvw.ezDzCv6(jZzys6L4);
        long j2 = wrzndvw.pCMOplmOO;
        if (jEzDzCv6 > j2 && jEzDzCv6 < 4611686018427387903L) {
            return jEzDzCv6;
        }
        long j3 = wrzndvw.ADIKda;
        return (j3 <= j2 || j3 >= 4611686018427387903L) ? Math.max(j2 + 1000, jZzys6L4) : j3;
    }

    public static final boolean G6qHT2S(int i) {
        String str;
        ArrayList arrayListKFWzVXZUa = KFWzVXZUa();
        ArrayList arrayListOoSFfuaRsz = OoSFfuaRsz();
        if (arrayListKFWzVXZUa.size() > 1) {
            if (i != 0) {
                int i2 = i - 1;
                if (i2 >= 0 && i2 < arrayListKFWzVXZUa.size() && (str = ((SupportWhjgu_4e0584) arrayListKFWzVXZUa.get(i2)).f6rOkeW) != null && !arrayListOoSFfuaRsz.isEmpty()) {
                    int size = arrayListOoSFfuaRsz.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayListOoSFfuaRsz.get(i3);
                        i3++;
                        if (str.equals(((SupportWhjgu_4e0584) obj).f6rOkeW)) {
                        }
                    }
                }
                return false;
            }
            if (arrayListKFWzVXZUa.isEmpty() || arrayListOoSFfuaRsz.size() < arrayListKFWzVXZUa.size()) {
                return false;
            }
        }
        return true;
    }

    public static boolean GEi5BTC(SupportWhjgu_4e0584 wrzndvw) {
        return (wrzndvw != null ? wrzndvw.ezDzCv6 : null) != null && "AUDIO".equalsIgnoreCase(wrzndvw.ezDzCv6.toString());
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e6  */
    public static final void GKq38MfC(Object obj, Object obj2) {
        Object value;
        Object value2;
        String str;
        SupportF6rokew_f52a58 qr9ukqjpj;
        SupportF6rokew_086466 vjwzdu;
        SupportEquals_998ea3 yR5qZMWhjgU;
        Context contextBt1LRXd93 = bt1LRXd93((Context) wZxlcMa(ZpsnwqfzIQ));
        Support_169a62 clntcv2mPxhsHnMlN = pxhsHnMlN();
        try {
            value = SupportEzdzcv6_111419.whjgU.getValue();
            try {
                value2 = SupportEzdzcv6_111419.ezDzCv6.getValue();
            } catch (Throwable unused) {
                value2 = null;
            }
        } catch (Throwable unused2) {
            value = null;
        }
        if (value != null && value == sJLpDVHI && IIZXRTC != null && GKq38MfC >= c3kDDFvK3) {
            if (Pklcmu2(IIZXRTC, contextBt1LRXd93, iAaOLnv ? be1UVu8(obj2, true) : true)) {
                IIZXRTC();
                return;
            }
            return;
        }
        if (value != null && value != w0KhwPmH4) {
            List listPQeTSVc = PQeTSVc(value);
            if (!listPQeTSVc.isEmpty()) {
                if (rGbTXx59A(listPQeTSVc, contextBt1LRXd93)) {
                    IIZXRTC();
                    return;
                }
                return;
            }
        }
        if ((value2 instanceof List) && !((Collection) value2).isEmpty() && (value2 != hwGIq43 || be1UVu8 == null)) {
            ArrayList arrayListAAWjF6fH = lIfAVD.AAWjF6fH((List) value2);
            if (arrayListAAWjF6fH == null || arrayListAAWjF6fH.isEmpty()) {
                vjwzdu = null;
            } else {
                Object obj3 = arrayListAAWjF6fH.get(arrayListAAWjF6fH.size() - 1);
                if (obj3 instanceof SupportF6rokew_086466) {
                    vjwzdu = (SupportF6rokew_086466) obj3;
                } else {
                    vjwzdu = null;
                }
            }
            try {
                yR5qZMWhjgU = SupportEzdzcv6_111419.whjgU();
            } catch (Throwable unused3) {
                yR5qZMWhjgU = null;
            }
            if (vjwzdu != null || yR5qZMWhjgU != null) {
                HashSet hashSetTmbWSdE = TmbWSdE(obj);
                if (hashSetTmbWSdE.isEmpty()) {
                    qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Pilih minimal 1 properti untuk ditempel" : "Select at least 1 property to paste");
                    return;
                } else {
                    if (f7PKgqLlb0(vjwzdu, yR5qZMWhjgU, hashSetTmbWSdE, be1UVu8(obj2, true), contextBt1LRXd93, clntcv2mPxhsHnMlN)) {
                        IIZXRTC();
                        return;
                    }
                    return;
                }
            }
        }
        Object obj4 = value;
        SupportF6rokew_086466 vjwzdu2 = be1UVu8;
        if (vjwzdu2 == null) {
            List listPQeTSVc2 = PQeTSVc(obj4);
            if (listPQeTSVc2.isEmpty()) {
                qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Belum ada properti atau efek yang disalin" : "Nothing copied in clipboard yet");
                return;
            } else {
                if (rGbTXx59A(listPQeTSVc2, contextBt1LRXd93)) {
                    IIZXRTC();
                    return;
                }
                return;
            }
        }
        HashSet hashSetTmbWSdE2 = TmbWSdE;
        if (hashSetTmbWSdE2 == null) {
            hashSetTmbWSdE2 = TmbWSdE(obj);
        } else {
            if (hashSetTmbWSdE2.isEmpty()) {
                hashSetTmbWSdE2 = null;
            }
            if (hashSetTmbWSdE2 == null) {
                hashSetTmbWSdE2 = TmbWSdE(obj);
            }
        }
        if (hashSetTmbWSdE2.isEmpty()) {
            qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Pilih minimal 1 properti terlebih dahulu" : "Select at least 1 property first");
            return;
        }
        boolean zBe1UVu8 = iAaOLnv ? be1UVu8(obj2, rebHBOT7M) : rebHBOT7M;
        ArrayList arrayList = PQeTSVc;
        ArrayList arrayListOoSFfuaRsz = OoSFfuaRsz();
        if (arrayList == null || arrayList.size() <= 1 || arrayListOoSFfuaRsz.size() <= 1) {
            if (f7PKgqLlb0(vjwzdu2, null, hashSetTmbWSdE2, zBe1UVu8, contextBt1LRXd93, clntcv2mPxhsHnMlN)) {
                IIZXRTC();
                return;
            }
            return;
        }
        if (arrayList.isEmpty() || arrayListOoSFfuaRsz.isEmpty()) {
            return;
        }
        SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) wZxlcMa(J0iYPhGf3);
        if (ku1ncc8j == null) {
            ku1ncc8j = (SupportEtxmi_4a4f7d) wZxlcMa(pxhsHnMlN);
        }
        SupportEtxmi_4a4f7d ku1ncc8j2 = ku1ncc8j;
        SupportHfmood6dn_ed52b0 t5tkskvf0 = (SupportHfmood6dn_ed52b0) wZxlcMa(C2fDXoB);
        SupportAdikda_d2de93 biWD0 = (SupportAdikda_d2de93) wZxlcMa(fm68OOAe1o);
        SupportUgssdblux_10fd20 n1fObMQ = (SupportUgssdblux_10fd20) wZxlcMa(qjRIv9HEUI);
        SupportAawjf6fh_db7199 leA3oG = (SupportAawjf6fh_db7199) wZxlcMa(zGL562u6Vu);
        SupportF6rokew_5b3fe0 jal4kp1rj = (SupportF6rokew_5b3fe0) wZxlcMa(u9pA8XbcEc);
        SupportF6rokew_5b3fe0 jal4kp1rj2 = (SupportF6rokew_5b3fe0) wZxlcMa(jqjrZGi);
        SupportF6rokew_5b3fe0 jal4kp1rj3 = (SupportF6rokew_5b3fe0) wZxlcMa(Eifnlv2n9);
        SupportF6rokew_5b3fe0 jal4kp1rj4 = (SupportF6rokew_5b3fe0) wZxlcMa(QPThTOw6sp);
        SupportF6rokew_5b3fe0 jal4kp1rj5 = (SupportF6rokew_5b3fe0) wZxlcMa(ppBVQ9981p);
        SupportAawjf6fh_19f52c nvu1i76t = (SupportAawjf6fh_19f52c) wZxlcMa(O8Gs9kc);
        Support_420b48 de0c1i = (Support_420b48) wZxlcMa(CRPwd23C);
        SupportF6rokew_c7bf0d vflyhM = (SupportF6rokew_c7bf0d) wZxlcMa(D2Mw5zmM3w);
        Support_420b48 de0c1i2 = (Support_420b48) wZxlcMa(uPiHExjl);
        SupportEquals_867610 xiow1c = (SupportEquals_867610) wZxlcMa(ajHII7z);
        Support_420b48 de0c1i3 = (Support_420b48) wZxlcMa(AY4abV8KV);
        SupportF6rokew_5b3fe0 jal4kp1rj6 = (SupportF6rokew_5b3fe0) wZxlcMa(LhVq89Zz);
        Support_340a26 hZG6iE9 = (Support_340a26) wZxlcMa(Cr0pSiw);
        Support_340a26 hZG6iE10 = (Support_340a26) wZxlcMa(k6lkVKM);
        if (jal4kp1rj6 == null) {
            jal4kp1rj6 = jal4kp1rj;
        }
        if (jal4kp1rj == null) {
            jal4kp1rj = jal4kp1rj6;
        }
        if (ku1ncc8j2 == null || t5tkskvf0 == null || biWD0 == null || n1fObMQ == null || leA3oG == null || jal4kp1rj == null || jal4kp1rj2 == null || jal4kp1rj3 == null || jal4kp1rj4 == null || jal4kp1rj5 == null || nvu1i76t == null || de0c1i == null || vflyhM == null || de0c1i2 == null || xiow1c == null || de0c1i3 == null || hZG6iE9 == null || hZG6iE10 == null) {
            return;
        }
        SupportEtxmi_ab47e1 ujaf4f = new SupportEtxmi_ab47e1(ku1ncc8j2, t5tkskvf0, biWD0, n1fObMQ, leA3oG, jal4kp1rj2, jal4kp1rj3, jal4kp1rj4, jal4kp1rj5);
        nzA5YC nza5yc = new nzA5YC(ku1ncc8j2, vflyhM, t5tkskvf0, biWD0, 0);
        Fwi2yi fwi2yi = new Fwi2yi(de0c1i2, ku1ncc8j2, de0c1i, xiow1c, nvu1i76t, RFChZNFOz, jal4kp1rj, hZG6iE9, hZG6iE10, de0c1i3, jal4kp1rj5, t5tkskvf0, biWD0, n1fObMQ, HZICy9vz, 0);
        SupportEtxmi_4a4f7d ku1ncc8j3 = ku1ncc8j2;
        int i = 0;
        SupportF6rokew_f52a58 qr9ukqjpj2 = new SupportF6rokew_f52a58(hashSetTmbWSdE2, false, zBe1UVu8);
        long jHFMOOd6dn = nvu1i76t.HFMOOd6dn();
        int size = arrayListOoSFfuaRsz.size();
        int i2 = 0;
        while (i < size) {
            String str2 = ((SupportWhjgu_4e0584) arrayListOoSFfuaRsz.get(i)).f6rOkeW;
            if (str2 == null) {
                qr9ukqjpj = qr9ukqjpj2;
            } else {
                qr9ukqjpj = qr9ukqjpj2;
                SupportEquals_180cb1 g414i4hqEzDzCv6 = lIfAVD.ezDzCv6(ujaf4f, (SupportF6rokew_086466) arrayList.get(Math.min(i, arrayList.size() - 1)), null, new ArrayList(new SupportAdd_c6fc16(new String[]{str2})), qr9ukqjpj, jHFMOOd6dn, RFChZNFOz, nza5yc, fwi2yi, gF9zmS4);
                if (g414i4hqEzDzCv6 != null) {
                    SupportEtxmi_4a4f7d ku1ncc8j4 = ku1ncc8j3;
                    G5BExk.qLct9R1Ik(ku1ncc8j4, biWD0, RFChZNFOz, g414i4hqEzDzCv6.whjgU, g414i4hqEzDzCv6.ezDzCv6);
                    ku1ncc8j3 = ku1ncc8j4;
                    ArrayList arrayList2 = g414i4hqEzDzCv6.f6rOkeW;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        i2++;
                    }
                }
            }
            i++;
            qr9ukqjpj2 = qr9ukqjpj;
        }
        PreRenderCacheManager.GNJJJSAf();
        if (i2 == 0) {
            return;
        }
        if (TsukiUiKit.GKq38MfC(null)) {
            str = "Ditempel " + hashSetTmbWSdE2.size() + " properti ke " + i2 + " layer";
        } else {
            str = "Pasted " + hashSetTmbWSdE2.size() + " property(s) to " + i2 + " layer(s)";
        }
        qjRIv9HEUI(contextBt1LRXd93, str);
        IIZXRTC();
    }

    public static void GNJJJSAf(TextView textView, boolean z, TextView textView2) {
        String str;
        List listPQeTSVc = PQeTSVc(SupportEzdzcv6_111419.whjgU.getValue());
        if (listPQeTSVc.isEmpty()) {
            textView.setText(z ? "Papan klip efek kosong 窶｢ Pilih layer atau preset lalu salin efeknya" : "Effects clipboard is empty 窶｢ Copy effects from a layer or preset");
            textView.setTextColor(-7303024);
            textView2.setAlpha(0.42f);
            return;
        }
        StringBuilder sb = new StringBuilder();
        int iMin = Math.min(listPQeTSVc.size(), 3);
        for (int i = 0; i < iMin; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            SupportWhjgu_76cf8f hyAptSK = ((SupportEquals_64d4a4) listPQeTSVc.get(i)).f6rOkeW;
            if (hyAptSK == null || (str = hyAptSK.whjgU) == null) {
                str = "Effect";
            }
            sb.append(str);
        }
        if (listPQeTSVc.size() > 3) {
            sb.append(" +");
            sb.append(listPQeTSVc.size() - 3);
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z ? "Siap ditempel: " : "Ready to paste: ");
        sb2.append(listPQeTSVc.size());
        sb2.append(z ? " efek" : " effect(s)");
        sb2.append(" (");
        sb2.append(string);
        sb2.append(')');
        textView.setText(sb2.toString());
        textView.setTextColor(ThemeColorManager.iAaOLnv());
        textView2.setAlpha(1.0f);
    }

    public static void IIZXRTC() {
        try {
            Support_d4d68a bcoboemnl = (Support_d4d68a) wZxlcMa(BOGDUI4);
            if (bcoboemnl != null) {
                bcoboemnl.setValue(Boolean.FALSE);
            }
        } catch (Throwable unused) {
        }
        iAaOLnv = false;
    }

    public static long[] J0iYPhGf3(Map map) {
        if (map != null && !map.isEmpty()) {
            long j = Long.MAX_VALUE;
            long j2 = Long.MIN_VALUE;
            for (Object obj : map.values()) {
                List list = obj instanceof List ? (List) obj : null;
                if (list != null) {
                    for (Object obj2 : list) {
                        long j3 = obj2 instanceof SupportF6rokew_8c6358 ? ((SupportF6rokew_8c6358) obj2).AAWjF6fH : Long.MIN_VALUE;
                        if (j3 != Long.MIN_VALUE) {
                            if (j3 < j) {
                                j = j3;
                            }
                            if (j3 > j2) {
                                j2 = j3;
                            }
                        }
                    }
                }
            }
            if (j <= j2) {
                return new long[]{j, j2};
            }
        }
        return null;
    }

    public static final ArrayList KFWzVXZUa() {
        Collection collectionValues;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) wZxlcMa(J0iYPhGf3);
        if (ku1ncc8j != null) {
            int size = ku1ncc8j.size();
            for (int i = 0; i < size; i++) {
                Object obj = ku1ncc8j.get(i);
                SupportWhjgu_4e0584 wrzndvw = obj instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj : null;
                if (wrzndvw != null && (str2 = wrzndvw.f6rOkeW) != null && !GEi5BTC(wrzndvw) && hashSet.add(str2)) {
                    arrayList.add(wrzndvw);
                }
            }
        }
        Support_420b48 de0c1i = (Support_420b48) wZxlcMa(CRPwd23C);
        Object value = de0c1i != null ? de0c1i.getValue() : null;
        Map map = value instanceof Map ? (Map) value : null;
        if (map != null && (collectionValues = map.values()) != null) {
            for (Object obj2 : collectionValues) {
                SupportWhjgu_4e0584 wrzndvw2 = obj2 instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj2 : null;
                if (wrzndvw2 != null && (str = wrzndvw2.f6rOkeW) != null && !GEi5BTC(wrzndvw2) && hashSet.add(str)) {
                    arrayList.add(wrzndvw2);
                }
            }
        }
        return arrayList;
    }

    public static final ArrayList OoSFfuaRsz() {
        Support_d4d68a bcoboemnl;
        Support_420b48 de0c1i;
        ArrayList arrayList = new ArrayList();
        SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) wZxlcMa(pxhsHnMlN);
        if (ku1ncc8j != null && (bcoboemnl = (Support_d4d68a) wZxlcMa(ukVmpxg)) != null && (de0c1i = (Support_420b48) wZxlcMa(CRPwd23C)) != null) {
            try {
                ku1ncc8j.size();
                bcoboemnl.getValue();
                ArrayList arrayListRsPcH7B = RsPcH7B(ku1ncc8j, bcoboemnl, de0c1i);
                HashSet hashSet = new HashSet();
                int size = arrayListRsPcH7B.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListRsPcH7B.get(i);
                    i++;
                    SupportWhjgu_4e0584 wrzndvw = (SupportWhjgu_4e0584) obj;
                    String str = wrzndvw.f6rOkeW;
                    if (str != null && !GEi5BTC(wrzndvw) && hashSet.add(str)) {
                        arrayList.add(wrzndvw);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }

    public static List PQeTSVc(Object obj) {
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return SupportAddall_1be32d.VjuiSz15;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof SupportEquals_64d4a4) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static boolean Pklcmu2(SupportF6rokew_505513 iNj0gv, Context context, boolean z) {
        Context contextBt1LRXd93 = bt1LRXd93(context);
        if (!RgszFzzQd(iNj0gv) || iNj0gv == null) {
            qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Preset ini tidak memiliki efek" : "This preset has no effects");
            return false;
        }
        QXMmNJcxw qXMmNJcxwIAaOLnv = iAaOLnv();
        if (!z || qXMmNJcxwIAaOLnv == null) {
            if (wZxlcMa(pxhsHnMlN) != null && wZxlcMa(J0iYPhGf3) != null && wZxlcMa(C2fDXoB) != null && wZxlcMa(fm68OOAe1o) != null && wZxlcMa(qjRIv9HEUI) != null && wZxlcMa(zGL562u6Vu) != null && wZxlcMa(O8Gs9kc) != null && wZxlcMa(ukVmpxg) != null && wZxlcMa(CRPwd23C) != null) {
                SupportF6rokew_086466 vjwzdu = iNj0gv.pCMOplmOO;
                Set setSingleton = Collections.singleton(SupportValueof_900921.LyrUgTu);
                SupportCgcjahsiim_3c7454.UHRdfFZU(setSingleton, "singleton(...)");
                return f7PKgqLlb0(vjwzdu, null, setSingleton, z, contextBt1LRXd93, pxhsHnMlN());
            }
            if (qXMmNJcxwIAaOLnv == null) {
                qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Buka editor untuk menempel efek" : "Open the editor to paste effects");
                return false;
            }
        }
        String str = iNj0gv.f6rOkeW;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        String str3 = iNj0gv.whjgU;
        if (str3 == null) {
            str3 = "Effects";
        }
        String str4 = str3;
        Set setSingleton2 = Collections.singleton(SupportValueof_900921.LyrUgTu);
        boolean z2 = iNj0gv.ul9uLJUM;
        long j = iNj0gv.l844Z;
        long j2 = iNj0gv.UgSSdblux;
        long j3 = iNj0gv.HFMOOd6dn;
        SupportF6rokew_086466 vjwzdu2 = iNj0gv.pCMOplmOO;
        List list = iNj0gv.ADIKda;
        if (list == null) {
            list = SupportAddall_1be32d.VjuiSz15;
        }
        qXMmNJcxwIAaOLnv.invoke(new SupportF6rokew_505513(str2, str4, setSingleton2, z2, j, j2, j3, vjwzdu2, list, iNj0gv.AAWjF6fH));
        return true;
    }

    public static final boolean RgszFzzQd(SupportF6rokew_505513 iNj0gv) {
        SupportF6rokew_086466 vjwzdu;
        List list;
        return (iNj0gv == null || (vjwzdu = iNj0gv.pCMOplmOO) == null || (list = vjwzdu.l844Z) == null || !(list.isEmpty() ^ true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    public static ArrayList RsPcH7B(Object obj, Object obj2, Object obj3) {
        List listBe1UVu8;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        try {
            if ((obj instanceof SupportEtxmi_4a4f7d) && (obj2 instanceof Support_d4d68a)) {
                listBe1UVu8 = G5BExk.VqSO4Lt((Support_d4d68a) obj2, (SupportEtxmi_4a4f7d) obj);
            } else {
                boolean z = obj2 instanceof Support_d4d68a;
                SupportAddall_1be32d ezv7is3tl = SupportAddall_1be32d.VjuiSz15;
                if (z) {
                    Object value = ((Support_d4d68a) obj2).getValue();
                    String str = value instanceof String ? (String) value : null;
                    if (str != null) {
                        listBe1UVu8 = SupportCgcjahsiim_c76828.be1UVu8(str);
                    } else {
                        listBe1UVu8 = ezv7is3tl;
                    }
                } else {
                    listBe1UVu8 = ezv7is3tl;
                }
            }
            if (listBe1UVu8 != null && !listBe1UVu8.isEmpty()) {
                Support_420b48 de0c1i = obj3 instanceof Support_420b48 ? (Support_420b48) obj3 : null;
                Object value2 = de0c1i != null ? de0c1i.getValue() : null;
                Map map = value2 instanceof Map ? (Map) value2 : null;
                SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) wZxlcMa(J0iYPhGf3);
                for (Object obj4 : listBe1UVu8) {
                    String str2 = obj4 instanceof String ? (String) obj4 : null;
                    if (str2 != null && hashSet.add(str2)) {
                        Object obj5 = map != null ? map.get(str2) : null;
                        SupportWhjgu_4e0584 wrzndvw = obj5 instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj5 : null;
                        if (wrzndvw == null && ku1ncc8j != null) {
                            int size = ku1ncc8j.size();
                            for (int i = 0; i < size; i++) {
                                Object obj6 = ku1ncc8j.get(i);
                                SupportWhjgu_4e0584 wrzndvw2 = obj6 instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj6 : null;
                                if (wrzndvw2 != null && SupportCgcjahsiim_3c7454.GNJJJSAf(wrzndvw2.f6rOkeW, str2)) {
                                    wrzndvw = wrzndvw2;
                                    break;
                                }
                            }
                        }
                        if (wrzndvw != null) {
                            arrayList.add(wrzndvw);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public static HashSet TmbWSdE(Object obj) {
        SupportValueof_900921 opptp4jub;
        HashSet hashSet = new HashSet();
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            for (Object obj2 : list) {
                if (obj2 instanceof SupportEquals_b3eff7) {
                    SupportEquals_b3eff7 ukuYJhI = (SupportEquals_b3eff7) obj2;
                    if (ukuYJhI.f6rOkeW() && (opptp4jub = ukuYJhI.f6rOkeW) != null) {
                        hashSet.add(opptp4jub);
                    }
                }
            }
        }
        return hashSet;
    }

    public static final void UHRdfFZU(Object obj, Object obj2, Object obj3) {
        int i;
        String strHwGIq43;
        String str;
        String str2;
        Context contextBt1LRXd93 = bt1LRXd93((Context) wZxlcMa(ZpsnwqfzIQ));
        HashSet hashSetTmbWSdE = TmbWSdE(obj);
        if (hashSetTmbWSdE.isEmpty()) {
            qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Pilih minimal 1 properti terlebih dahulu" : "Select at least 1 property first");
            return;
        }
        SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) wZxlcMa(pxhsHnMlN);
        Support_d4d68a bcoboemnl = (Support_d4d68a) wZxlcMa(ukVmpxg);
        Support_420b48 de0c1i = (Support_420b48) wZxlcMa(CRPwd23C);
        SupportAdikda_d2de93 biWD0 = (SupportAdikda_d2de93) wZxlcMa(fm68OOAe1o);
        SupportUgssdblux_10fd20 n1fObMQ = (SupportUgssdblux_10fd20) wZxlcMa(qjRIv9HEUI);
        SupportAawjf6fh_db7199 leA3oG = (SupportAawjf6fh_db7199) wZxlcMa(zGL562u6Vu);
        SupportF6rokew_5b3fe0 jal4kp1rj = (SupportF6rokew_5b3fe0) wZxlcMa(u9pA8XbcEc);
        SupportF6rokew_5b3fe0 jal4kp1rj2 = (SupportF6rokew_5b3fe0) wZxlcMa(jqjrZGi);
        SupportF6rokew_5b3fe0 jal4kp1rj3 = (SupportF6rokew_5b3fe0) wZxlcMa(Eifnlv2n9);
        SupportF6rokew_5b3fe0 jal4kp1rj4 = (SupportF6rokew_5b3fe0) wZxlcMa(QPThTOw6sp);
        SupportF6rokew_5b3fe0 jal4kp1rj5 = (SupportF6rokew_5b3fe0) wZxlcMa(ppBVQ9981p);
        SupportF6rokew_5b3fe0 jal4kp1rj6 = (SupportF6rokew_5b3fe0) wZxlcMa(eOEaPtZyqZ);
        SupportF6rokew_5b3fe0 jal4kp1rj7 = (SupportF6rokew_5b3fe0) wZxlcMa(miqxwOzS0);
        SupportHfmood6dn_ed52b0 t5tkskvf0 = (SupportHfmood6dn_ed52b0) wZxlcMa(C2fDXoB);
        if (ku1ncc8j == null || bcoboemnl == null || de0c1i == null || biWD0 == null || n1fObMQ == null || leA3oG == null || t5tkskvf0 == null || jal4kp1rj == null || jal4kp1rj2 == null || jal4kp1rj3 == null || jal4kp1rj4 == null || jal4kp1rj5 == null || jal4kp1rj6 == null || jal4kp1rj7 == null) {
            return;
        }
        ArrayList arrayListOoSFfuaRsz = OoSFfuaRsz();
        if (arrayListOoSFfuaRsz.isEmpty()) {
            IIZXRTC();
            return;
        }
        long jZzys6L4 = Zzys6L4(RFChZNFOz);
        ArrayList arrayList = new ArrayList(arrayListOoSFfuaRsz.size());
        ArrayList arrayList2 = new ArrayList();
        int size = arrayListOoSFfuaRsz.size();
        int i2 = 0;
        while (i2 < size) {
            SupportWhjgu_4e0584 wrzndvw = (SupportWhjgu_4e0584) arrayListOoSFfuaRsz.get(i2);
            size = size;
            SupportF6rokew_086466 vjwzduCuyukJgsw = G5BExk.cuyukJgsw(biWD0, n1fObMQ, leA3oG, jal4kp1rj, jal4kp1rj2, jal4kp1rj3, jal4kp1rj4, jal4kp1rj5, jal4kp1rj6, jal4kp1rj7, t5tkskvf0, wrzndvw);
            i2++;
            if (vjwzduCuyukJgsw != null) {
                SupportAdikda_d2de93 biWD1 = biWD0;
                SupportUgssdblux_10fd20 n1fObMQ2 = n1fObMQ;
                long j = jZzys6L4;
                KFWzVXZUa.put(vjwzduCuyukJgsw, new long[]{wrzndvw.pCMOplmOO, DPcYq08IPM(wrzndvw, jZzys6L4)});
                arrayList.add(vjwzduCuyukJgsw);
                if (hashSetTmbWSdE.contains(SupportValueof_900921.LyrUgTu)) {
                    arrayList2.addAll(w0KhwPmH4(vjwzduCuyukJgsw));
                }
                biWD0 = biWD1;
                n1fObMQ = n1fObMQ2;
                jZzys6L4 = j;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zBe1UVu8 = be1UVu8(obj3, true);
        if (arrayList.size() > 1) {
            strHwGIq43 = arrayList.size() + " layer";
            i = 0;
        } else {
            i = 0;
            strHwGIq43 = hwGIq43(obj2, (SupportWhjgu_4e0584) arrayListOoSFfuaRsz.get(0));
        }
        be1UVu8 = (SupportF6rokew_086466) arrayList.get(i);
        PQeTSVc = arrayList;
        TmbWSdE = hashSetTmbWSdE;
        rebHBOT7M = zBe1UVu8;
        c3kDDFvK3 = UHRdfFZU.incrementAndGet();
        if (hashSetTmbWSdE.contains(SupportValueof_900921.LyrUgTu) && !arrayList2.isEmpty()) {
            try {
                SupportEzdzcv6_111419.whjgU.setValue(arrayList2);
                sJLpDVHI = null;
                IIZXRTC = null;
            } catch (Throwable unused) {
            }
        }
        try {
            hwGIq43 = SupportEzdzcv6_111419.ezDzCv6.getValue();
            w0KhwPmH4 = SupportEzdzcv6_111419.whjgU.getValue();
        } catch (Throwable unused2) {
        }
        IIZXRTC();
        int size2 = hashSetTmbWSdE.size();
        if (arrayList.size() > 1) {
            if (TsukiUiKit.GKq38MfC(null)) {
                str2 = "Disalin " + size2 + " properti dari " + arrayList.size() + " layer";
            } else {
                str2 = "Copied " + size2 + " property(s) from " + arrayList.size() + " layers";
            }
            qjRIv9HEUI(contextBt1LRXd93, str2);
            return;
        }
        if (TsukiUiKit.GKq38MfC(null)) {
            str = "Disalin " + size2 + " properti dari \"" + strHwGIq43 + '\"';
        } else {
            str = "Copied " + size2 + " property(s) from \"" + strHwGIq43 + '\"';
        }
        qjRIv9HEUI(contextBt1LRXd93, str);
    }

    public static final String UycxZ1sk(int i) {
        boolean zGKq38MfC = TsukiUiKit.GKq38MfC(null);
        if (i == 0) {
            return zGKq38MfC ? "Salin properti" : "Copy properties";
        }
        if (i != 1) {
            return zGKq38MfC ? "Simpan preset" : "Save preset";
        }
        return zGKq38MfC ? "Tempel properti" : "Paste properties";
    }

    public static void VjuiSz15(Context context, Dialog dialog) {
        boolean zRGbTXx59A;
        Context contextBt1LRXd93 = bt1LRXd93(context);
        Object value = SupportEzdzcv6_111419.whjgU.getValue();
        if (value == null || value != sJLpDVHI || IIZXRTC == null) {
            List listPQeTSVc = PQeTSVc(value);
            if (listPQeTSVc.isEmpty()) {
                qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Belum ada efek yang disalin" : "No copied effects in clipboard");
                zRGbTXx59A = false;
            } else {
                zRGbTXx59A = rGbTXx59A(listPQeTSVc, contextBt1LRXd93);
            }
        } else {
            zRGbTXx59A = Pklcmu2(IIZXRTC, contextBt1LRXd93, true);
        }
        if (zRGbTXx59A) {
            dialog.dismiss();
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    public static long[] YlnM712G(SupportF6rokew_505513 iNj0gv, SupportF6rokew_086466 vjwzdu) {
        SupportWhjgu_4e0584 wrzndvw;
        long jZzys6L4;
        if (vjwzdu == null || (wrzndvw = vjwzdu.f6rOkeW) == null) {
            return null;
        }
        long[] jArr = (long[]) KFWzVXZUa.get(vjwzdu);
        if (jArr != null && jArr.length >= 2 && jArr[1] > jArr[0]) {
            return jArr;
        }
        long j = wrzndvw.pCMOplmOO;
        long j2 = wrzndvw.ADIKda;
        long[] jArrJ0iYPhGf3 = J0iYPhGf3(vjwzdu.ezDzCv6);
        if (j2 > j && j2 < 4611686018427387903L && (jArrJ0iYPhGf3 == null || (jArrJ0iYPhGf3[0] >= j && jArrJ0iYPhGf3[1] <= j2))) {
            return new long[]{j, j2};
        }
        if (jArrJ0iYPhGf3 != null) {
            long jMin = Math.min(j, jArrJ0iYPhGf3[0]);
            long jMax = Math.max(iNj0gv != null ? iNj0gv.UgSSdblux : 0L, jArrJ0iYPhGf3[1] - jMin);
            if (jMax <= 0) {
                jMax = Zzys6L4(RFChZNFOz);
            }
            return new long[]{jMin, jMax + jMin};
        }
        if (iNj0gv != null) {
            jZzys6L4 = iNj0gv.UgSSdblux;
            if (jZzys6L4 <= 0) {
                jZzys6L4 = Zzys6L4(RFChZNFOz);
            }
        } else {
            jZzys6L4 = Zzys6L4(RFChZNFOz);
        }
        return new long[]{j, jZzys6L4 + j};
    }

    public static long[] ZpsnwqfzIQ(SupportF6rokew_086466 vjwzdu, long j) {
        if (vjwzdu == null) {
            return null;
        }
        Map map = KFWzVXZUa;
        long[] jArr = (long[]) map.get(vjwzdu);
        if (jArr != null && jArr.length >= 2 && jArr[1] > jArr[0]) {
            return jArr;
        }
        SupportWhjgu_4e0584 wrzndvw = vjwzdu.f6rOkeW;
        if (wrzndvw == null) {
            return null;
        }
        long j2 = wrzndvw.pCMOplmOO;
        long jDPcYq08IPM = DPcYq08IPM(wrzndvw, j);
        long[] jArrJ0iYPhGf3 = J0iYPhGf3(vjwzdu.ezDzCv6);
        if (jArrJ0iYPhGf3 != null) {
            long j3 = jArrJ0iYPhGf3[0];
            if (j3 < j2) {
                j2 = j3;
            }
            long j4 = jArrJ0iYPhGf3[1];
            if (j4 > jDPcYq08IPM) {
                jDPcYq08IPM = j4;
            }
        }
        if (jDPcYq08IPM <= j2) {
            return null;
        }
        long[] jArr2 = {j2, jDPcYq08IPM};
        map.put(vjwzdu, jArr2);
        return jArr2;
    }

    public static final long Zzys6L4(long j) {
        if (1 <= j && j < 4611686018427387903L) {
            return j;
        }
        long j2 = RFChZNFOz;
        if (1 <= j2 && j2 < 4611686018427387903L) {
            return RFChZNFOz;
        }
        ArrayList arrayListKFWzVXZUa = KFWzVXZUa();
        int size = arrayListKFWzVXZUa.size();
        int i = 0;
        long j3 = 0;
        while (i < size) {
            Object obj = arrayListKFWzVXZUa.get(i);
            i++;
            SupportWhjgu_4e0584 wrzndvw = (SupportWhjgu_4e0584) obj;
            long j4 = wrzndvw.ADIKda;
            if (j4 > j3) {
                j3 = j4;
            }
            long j5 = wrzndvw.pCMOplmOO;
            if (j5 > j3) {
                j3 = j5;
            }
        }
        if (j3 > 0) {
            return j3;
        }
        return 5000L;
    }

    public static final void b41aE3Xw6x(long j, long j2, long j3) {
        int iRound;
        String string;
        long j4 = j3 - j2;
        if (j4 <= 0) {
            return;
        }
        double dCGCJaHsiIM = SupportCgcjahsiim_c76828.CGCJaHsiIM(((j - j2) * 100.0d) / j4, 0.0d, 100.0d) * 10.0d;
        if (Double.isNaN(dCGCJaHsiIM)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (dCGCJaHsiIM > 2.147483647E9d) {
            iRound = Integer.MAX_VALUE;
        } else {
            iRound = dCGCJaHsiIM < -2.147483648E9d ? Integer.MIN_VALUE : (int) Math.round(dCGCJaHsiIM);
        }
        int i = iRound % 10;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(iRound / 10);
            sb.append('%');
            string = sb.toString();
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iRound / 10);
            sb2.append('.');
            sb2.append(i);
            sb2.append('%');
            string = sb2.toString();
        }
        if (SupportCgcjahsiim_3c7454.GNJJJSAf(Looper.myLooper(), Looper.getMainLooper())) {
            C2fDXoB(string);
        } else {
            Zzys6L4.post(new RunnableTask_c50f04(string, 0));
        }
    }

    public static boolean be1UVu8(Object obj, boolean z) {
        Support_420b48 de0c1i = obj instanceof Support_420b48 ? (Support_420b48) obj : null;
        Object value = de0c1i != null ? de0c1i.getValue() : null;
        Boolean bool = value instanceof Boolean ? (Boolean) value : null;
        return bool != null ? bool.booleanValue() : z;
    }

    public static final void beginEffectClipMapping(String str, Object obj, long j) {
        if (SupportCgcjahsiim_3c7454.GNJJJSAf(str, "__preset__")) {
            b41aE3Xw6x = false;
            return;
        }
        if (wMfnL4Ss) {
            rGbTXx59A = UycxZ1sk;
            Pklcmu2 = RgszFzzQd;
            f7PKgqLlb0 = GEi5BTC;
            oNyrbkj3mb = G6qHT2S;
            b41aE3Xw6x = true;
            return;
        }
        SupportWhjgu_4e0584 wrzndvwRebHBOT7M = rebHBOT7M(str);
        if (wrzndvwRebHBOT7M == null) {
            b41aE3Xw6x = false;
            return;
        }
        long j2 = wrzndvwRebHBOT7M.pCMOplmOO;
        long jDPcYq08IPM = DPcYq08IPM(wrzndvwRebHBOT7M, Zzys6L4(RFChZNFOz));
        if (jDPcYq08IPM <= j2) {
            b41aE3Xw6x = false;
            return;
        }
        long[] jArr = obj != null ? (long[]) OoSFfuaRsz.get(obj) : null;
        if (jArr == null && (obj instanceof SupportEquals_64d4a4)) {
            SupportEquals_64d4a4 v0cdyjqf = (SupportEquals_64d4a4) obj;
            long[] jArrJ0iYPhGf3 = J0iYPhGf3(v0cdyjqf.whjgU);
            if (jArrJ0iYPhGf3 != null) {
                long jMin = Math.min(v0cdyjqf.ul9uLJUM, jArrJ0iYPhGf3[0]);
                jArr = new long[]{jMin, Math.max(1000 + jMin, jArrJ0iYPhGf3[1])};
            }
        }
        if (jArr != null && jArr.length >= 2) {
            long j3 = jArr[1];
            long j4 = jArr[0];
            if (j3 > j4) {
                rGbTXx59A = j4;
                Pklcmu2 = jArr[1];
                f7PKgqLlb0 = j2;
                oNyrbkj3mb = jDPcYq08IPM;
                b41aE3Xw6x = true;
                return;
            }
        }
        b41aE3Xw6x = false;
    }

    public static final void beginLayerKeyframeMapping(Object obj, Object obj2, long j) {
        SupportF6rokew_086466 vjwzdu = obj instanceof SupportF6rokew_086466 ? (SupportF6rokew_086466) obj : null;
        SupportWhjgu_4e0584 wrzndvw = obj2 instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj2 : null;
        if (vjwzdu == null || wrzndvw == null) {
            wMfnL4Ss = false;
            return;
        }
        if (SupportCgcjahsiim_3c7454.GNJJJSAf(wrzndvw.f6rOkeW, "__preset__")) {
            wMfnL4Ss = false;
            b41aE3Xw6x = false;
            return;
        }
        long jZzys6L4 = Zzys6L4(j);
        long j2 = wrzndvw.pCMOplmOO;
        long jDPcYq08IPM = DPcYq08IPM(wrzndvw, jZzys6L4);
        long[] jArrZpsnwqfzIQ = oS1pctgTVU;
        if (jArrZpsnwqfzIQ == null) {
            jArrZpsnwqfzIQ = ZpsnwqfzIQ(vjwzdu, jZzys6L4);
        }
        if (jArrZpsnwqfzIQ != null && jArrZpsnwqfzIQ.length >= 2) {
            long j3 = jArrZpsnwqfzIQ[1];
            long j4 = jArrZpsnwqfzIQ[0];
            if (j3 > j4 && jDPcYq08IPM > j2) {
                UycxZ1sk = j4;
                RgszFzzQd = jArrZpsnwqfzIQ[1];
                GEi5BTC = j2;
                G6qHT2S = jDPcYq08IPM;
                wMfnL4Ss = true;
                return;
            }
        }
        wMfnL4Ss = false;
    }

    public static final void bindEditorLiveRefs(Context context, Object obj, Object obj2, Object obj3) {
        if (context != null) {
            ZpsnwqfzIQ = zGL562u6Vu(ZpsnwqfzIQ, context);
            GNJJJSAf = new WeakReference(context);
        }
        if (obj instanceof SupportEtxmi_4a4f7d) {
            pxhsHnMlN = zGL562u6Vu(pxhsHnMlN, obj);
        }
        if (obj2 instanceof Support_d4d68a) {
            ukVmpxg = zGL562u6Vu(ukVmpxg, obj2);
        }
        if (obj3 instanceof Support_420b48) {
            CRPwd23C = zGL562u6Vu(CRPwd23C, obj3);
        }
    }

    public static final void bindEffectEditorLayer(Object obj, long j) {
        if (obj instanceof SupportWhjgu_4e0584) {
            YlnM712G = zGL562u6Vu(YlnM712G, obj);
        }
        if (1 > j || j >= 4611686018427387903L) {
            return;
        }
        wZxlcMa = j;
    }

    public static final void bindPresetMenu(Object obj, Object obj2) {
        if (obj == null || !(obj2 instanceof SupportF6rokew_505513)) {
            return;
        }
        CGCJaHsiIM.put(obj, obj2);
    }

    public static final void bindSheetCoreA(Context context, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        if (context != null) {
            ZpsnwqfzIQ = zGL562u6Vu(ZpsnwqfzIQ, context);
            GNJJJSAf = zGL562u6Vu(GNJJJSAf, context);
        }
        if (obj instanceof SupportEtxmi_4a4f7d) {
            pxhsHnMlN = zGL562u6Vu(pxhsHnMlN, obj);
        }
        if (obj2 instanceof SupportHfmood6dn_ed52b0) {
            C2fDXoB = zGL562u6Vu(C2fDXoB, obj2);
        }
        if (obj3 instanceof SupportAdikda_d2de93) {
            fm68OOAe1o = zGL562u6Vu(fm68OOAe1o, obj3);
        }
        if (obj4 instanceof SupportUgssdblux_10fd20) {
            qjRIv9HEUI = zGL562u6Vu(qjRIv9HEUI, obj4);
        }
        if (obj5 instanceof SupportAawjf6fh_db7199) {
            zGL562u6Vu = zGL562u6Vu(zGL562u6Vu, obj5);
        }
        if (obj6 instanceof SupportF6rokew_5b3fe0) {
            u9pA8XbcEc = zGL562u6Vu(u9pA8XbcEc, obj6);
        }
        if (obj7 instanceof SupportF6rokew_5b3fe0) {
            jqjrZGi = zGL562u6Vu(jqjrZGi, obj7);
        }
        if (obj8 instanceof SupportF6rokew_5b3fe0) {
            Eifnlv2n9 = zGL562u6Vu(Eifnlv2n9, obj8);
        }
        if (obj9 instanceof SupportF6rokew_5b3fe0) {
            QPThTOw6sp = zGL562u6Vu(QPThTOw6sp, obj9);
        }
        if (obj10 instanceof SupportF6rokew_5b3fe0) {
            ppBVQ9981p = zGL562u6Vu(ppBVQ9981p, obj10);
        }
    }

    public static final void bindSheetCoreB(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        if (obj instanceof SupportF6rokew_5b3fe0) {
            eOEaPtZyqZ = zGL562u6Vu(eOEaPtZyqZ, obj);
        }
        if (obj2 instanceof SupportF6rokew_5b3fe0) {
            miqxwOzS0 = zGL562u6Vu(miqxwOzS0, obj2);
        }
        if (obj3 instanceof SupportAawjf6fh_19f52c) {
            O8Gs9kc = zGL562u6Vu(O8Gs9kc, obj3);
        }
        if (obj5 instanceof Support_169a62) {
            emFvAWc = zGL562u6Vu(emFvAWc, obj5);
        }
        if (obj6 instanceof Support_d4d68a) {
            BOGDUI4 = zGL562u6Vu(BOGDUI4, obj6);
        }
        if (obj7 instanceof Support_d4d68a) {
            ukVmpxg = zGL562u6Vu(ukVmpxg, obj7);
        }
        if (obj8 instanceof Support_420b48) {
            CRPwd23C = zGL562u6Vu(CRPwd23C, obj8);
        }
    }

    public static final void bindSheetMtLayers(Object obj) {
        if (obj instanceof SupportEtxmi_4a4f7d) {
            J0iYPhGf3 = zGL562u6Vu(J0iYPhGf3, obj);
        }
    }

    public static final void bindSheetPasteExtras(long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, long j2) {
        RFChZNFOz = j;
        HZICy9vz = j2;
        if (obj instanceof SupportF6rokew_c7bf0d) {
            D2Mw5zmM3w = zGL562u6Vu(D2Mw5zmM3w, obj);
        }
        if (obj2 instanceof Support_420b48) {
            uPiHExjl = zGL562u6Vu(uPiHExjl, obj2);
        }
        if (obj3 instanceof SupportEquals_867610) {
            ajHII7z = zGL562u6Vu(ajHII7z, obj3);
        }
        if (obj4 instanceof Support_420b48) {
            AY4abV8KV = zGL562u6Vu(AY4abV8KV, obj4);
        }
        if (obj5 instanceof SupportF6rokew_5b3fe0) {
            LhVq89Zz = zGL562u6Vu(LhVq89Zz, obj5);
        }
        if (obj6 instanceof Support_340a26) {
            Cr0pSiw = zGL562u6Vu(Cr0pSiw, obj6);
        }
        if (obj7 instanceof Support_340a26) {
            k6lkVKM = zGL562u6Vu(k6lkVKM, obj7);
        }
    }

    public static Context bt1LRXd93(Context context) {
        if (context != null) {
            GNJJJSAf = new WeakReference(context);
            return context;
        }
        QXMmNJcxw qXMmNJcxwIAaOLnv = iAaOLnv();
        Context context2 = qXMmNJcxwIAaOLnv != null ? qXMmNJcxwIAaOLnv.AAWjF6fH : null;
        if (context2 != null) {
            GNJJJSAf = new WeakReference(context2);
            return context2;
        }
        WeakReference weakReference = GNJJJSAf;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    public static final void c3kDDFvK3(int i) {
        Support_d4d68a bcoboemnl;
        String str;
        SupportWhjgu_4e0584 wrzndvw;
        String str2;
        SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) wZxlcMa(pxhsHnMlN);
        if (ku1ncc8j == null || (bcoboemnl = (Support_d4d68a) wZxlcMa(ukVmpxg)) == null) {
            return;
        }
        ArrayList arrayListKFWzVXZUa = KFWzVXZUa();
        if (arrayListKFWzVXZUa.size() <= 1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListOoSFfuaRsz = OoSFfuaRsz();
        int size = arrayListOoSFfuaRsz.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListOoSFfuaRsz.get(i2);
            i2++;
            String str3 = ((SupportWhjgu_4e0584) obj).f6rOkeW;
            if (str3 != null && !arrayList.contains(str3)) {
                arrayList.add(str3);
            }
        }
        if (i != 0) {
            int i3 = i - 1;
            if (i3 < 0 || i3 >= arrayListKFWzVXZUa.size() || (str = ((SupportWhjgu_4e0584) arrayListKFWzVXZUa.get(i3)).f6rOkeW) == null) {
                return;
            }
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            } else {
                if (arrayList.size() <= 1) {
                    qjRIv9HEUI(bt1LRXd93((Context) wZxlcMa(ZpsnwqfzIQ)), TsukiUiKit.GKq38MfC(null) ? "Minimal 1 layer harus dipilih" : "At least 1 layer must be selected");
                    return;
                }
                arrayList.remove(str);
            }
        } else if (arrayList.size() < arrayListKFWzVXZUa.size()) {
            arrayList.clear();
            int size2 = arrayListKFWzVXZUa.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayListKFWzVXZUa.get(i4);
                i4++;
                String str4 = ((SupportWhjgu_4e0584) obj2).f6rOkeW;
                if (str4 != null) {
                    arrayList.add(str4);
                }
            }
        } else {
            String str5 = (String) SupportUycxz1sk_15cba0.UycxZ1sk(arrayList);
            if (str5 == null) {
                str5 = ((SupportWhjgu_4e0584) arrayListKFWzVXZUa.get(0)).f6rOkeW;
            }
            arrayList.clear();
            if (str5 != null) {
                arrayList.add(str5);
            }
        }
        if (arrayList.isEmpty() && (wrzndvw = (SupportWhjgu_4e0584) SupportUycxz1sk_15cba0.UycxZ1sk(arrayListKFWzVXZUa)) != null && (str2 = wrzndvw.f6rOkeW) != null) {
            arrayList.add(str2);
        }
        try {
            ku1ncc8j.clear();
            if (arrayList.size() > 1) {
                SupportCgcjahsiim_c76828.VjuiSz15(ku1ncc8j).addAll(arrayList);
            }
            bcoboemnl.setValue(arrayList.get(0));
        } catch (Throwable unused) {
        }
    }

    public static final Support_7dc2da createMenuCopyEffectsAction(Object obj) {
        return new SupportF6rokew_60be12(obj);
    }

    public static final Support_7dc2da createMenuPasteEffectsAction(Object obj) {
        return new SupportF6rokew_970abe(obj);
    }

    public static final Support_c5689e createSheetAnimatedToggle(Object obj) {
        return new SupportInvoke_518cb4(obj);
    }

    public static final void endLayerKeyframeMapping() {
        oS1pctgTVU = null;
        wMfnL4Ss = false;
        b41aE3Xw6x = false;
    }

    public static boolean f7PKgqLlb0(SupportF6rokew_086466 vjwzdu, SupportEquals_998ea3 yR5qZM, Set set, boolean z, Context context, Support_169a62 clntcv2m) {
        String strMtIxntIl;
        int i;
        String str;
        String str2;
        SupportWhjgu_4e0584 wrzndvw;
        String str3;
        if ((vjwzdu != null || yR5qZM != null) && !set.isEmpty()) {
            SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) wZxlcMa(pxhsHnMlN);
            SupportEtxmi_4a4f7d ku1ncc8j2 = (SupportEtxmi_4a4f7d) wZxlcMa(J0iYPhGf3);
            SupportEtxmi_4a4f7d ku1ncc8j3 = ku1ncc8j2 == null ? ku1ncc8j : ku1ncc8j2;
            SupportHfmood6dn_ed52b0 t5tkskvf0 = (SupportHfmood6dn_ed52b0) wZxlcMa(C2fDXoB);
            SupportAdikda_d2de93 biWD0 = (SupportAdikda_d2de93) wZxlcMa(fm68OOAe1o);
            SupportUgssdblux_10fd20 n1fObMQ = (SupportUgssdblux_10fd20) wZxlcMa(qjRIv9HEUI);
            SupportAawjf6fh_db7199 leA3oG = (SupportAawjf6fh_db7199) wZxlcMa(zGL562u6Vu);
            SupportF6rokew_5b3fe0 jal4kp1rj = (SupportF6rokew_5b3fe0) wZxlcMa(u9pA8XbcEc);
            SupportF6rokew_5b3fe0 jal4kp1rj2 = (SupportF6rokew_5b3fe0) wZxlcMa(jqjrZGi);
            SupportF6rokew_5b3fe0 jal4kp1rj3 = (SupportF6rokew_5b3fe0) wZxlcMa(Eifnlv2n9);
            SupportF6rokew_5b3fe0 jal4kp1rj4 = (SupportF6rokew_5b3fe0) wZxlcMa(QPThTOw6sp);
            SupportF6rokew_5b3fe0 jal4kp1rj5 = (SupportF6rokew_5b3fe0) wZxlcMa(ppBVQ9981p);
            SupportAawjf6fh_19f52c nvu1i76t = (SupportAawjf6fh_19f52c) wZxlcMa(O8Gs9kc);
            Support_d4d68a bcoboemnl = (Support_d4d68a) wZxlcMa(ukVmpxg);
            Support_420b48 de0c1i = (Support_420b48) wZxlcMa(CRPwd23C);
            SupportF6rokew_c7bf0d vflyhM = (SupportF6rokew_c7bf0d) wZxlcMa(D2Mw5zmM3w);
            Support_420b48 de0c1i2 = (Support_420b48) wZxlcMa(uPiHExjl);
            SupportEquals_867610 xiow1c = (SupportEquals_867610) wZxlcMa(ajHII7z);
            Support_420b48 de0c1i3 = (Support_420b48) wZxlcMa(AY4abV8KV);
            SupportF6rokew_5b3fe0 jal4kp1rj6 = (SupportF6rokew_5b3fe0) wZxlcMa(LhVq89Zz);
            Support_340a26 hZG6iE9 = (Support_340a26) wZxlcMa(Cr0pSiw);
            Support_340a26 hZG6iE10 = (Support_340a26) wZxlcMa(k6lkVKM);
            if (jal4kp1rj6 == null) {
                jal4kp1rj6 = jal4kp1rj;
            }
            SupportF6rokew_5b3fe0 jal4kp1rj7 = jal4kp1rj == null ? jal4kp1rj6 : jal4kp1rj;
            if (ku1ncc8j != null && ku1ncc8j3 != null && t5tkskvf0 != null && biWD0 != null && n1fObMQ != null && leA3oG != null && jal4kp1rj7 != null && jal4kp1rj2 != null && jal4kp1rj3 != null && jal4kp1rj4 != null && jal4kp1rj5 != null && nvu1i76t != null && bcoboemnl != null && de0c1i != null && vflyhM != null && de0c1i2 != null && xiow1c != null && de0c1i3 != null && hZG6iE9 != null && hZG6iE10 != null) {
                ArrayList arrayListV0e67C = G5BExk.v0e67C(ku1ncc8j, bcoboemnl, de0c1i);
                if (arrayListV0e67C == null || arrayListV0e67C.isEmpty()) {
                    if (clntcv2m == null || (strMtIxntIl = clntcv2m.MtIxntIl()) == null) {
                        strMtIxntIl = TsukiUiKit.GKq38MfC(null) ? "Tidak ada layer dipilih" : "No layer selected";
                    }
                    qjRIv9HEUI(context, strMtIxntIl);
                } else {
                    if (set.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it = set.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            if (lIfAVD.yzolvGg((SupportValueof_900921) it.next(), vjwzdu, yR5qZM, arrayListV0e67C, leA3oG) != null && (i2 = i2 + 1) < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                        }
                        i = i2;
                    }
                    ArrayList arrayList = new ArrayList(arrayListV0e67C.size());
                    HashMap map = new HashMap();
                    int size = arrayListV0e67C.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayListV0e67C.get(i3);
                        i3++;
                        SupportWhjgu_4e0584 wrzndvw2 = obj instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj : null;
                        if (wrzndvw2 != null && (str3 = wrzndvw2.f6rOkeW) != null) {
                            arrayList.add(str3);
                            map.put(str3, wrzndvw2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        SupportEtxmi_4a4f7d ku1ncc8j4 = ku1ncc8j3;
                        SupportEquals_180cb1 g414i4hqEzDzCv6 = lIfAVD.ezDzCv6(new SupportEtxmi_ab47e1(ku1ncc8j3, t5tkskvf0, biWD0, n1fObMQ, leA3oG, jal4kp1rj2, jal4kp1rj3, jal4kp1rj4, jal4kp1rj5), vjwzdu, yR5qZM, arrayList, new SupportF6rokew_f52a58(set, false, z), nvu1i76t.HFMOOd6dn(), RFChZNFOz, new nzA5YC(ku1ncc8j3, vflyhM, t5tkskvf0, biWD0, 0), new Fwi2yi(de0c1i2, ku1ncc8j4, de0c1i, xiow1c, nvu1i76t, RFChZNFOz, jal4kp1rj7, hZG6iE9, hZG6iE10, de0c1i3, jal4kp1rj5, t5tkskvf0, biWD0, n1fObMQ, HZICy9vz, 0), gF9zmS4);
                        if (g414i4hqEzDzCv6 != null) {
                            G5BExk.qLct9R1Ik(ku1ncc8j4, biWD0, RFChZNFOz, g414i4hqEzDzCv6.whjgU, g414i4hqEzDzCv6.ezDzCv6);
                            PreRenderCacheManager.GNJJJSAf();
                            ArrayList arrayList2 = g414i4hqEzDzCv6.f6rOkeW;
                            if (arrayList2 == null || arrayList2.isEmpty()) {
                                qjRIv9HEUI(context, TsukiUiKit.GKq38MfC(null) ? "Properti yang disalin tidak cocok dengan layer ini" : "Copied properties are not compatible with this layer");
                                return false;
                            }
                            int size2 = g414i4hqEzDzCv6.f6rOkeW.size();
                            if (size2 == 1) {
                                Object obj2 = g414i4hqEzDzCv6.f6rOkeW.get(0);
                                String str4 = obj2 instanceof String ? (String) obj2 : null;
                                String strUl9uLJUM = (str4 == null || (wrzndvw = (SupportWhjgu_4e0584) map.get(str4)) == null) ? null : SupportAawjf6fh_417ed0.ul9uLJUM(wrzndvw);
                                if (strUl9uLJUM == null || strUl9uLJUM.length() == 0) {
                                    str = "1 layer";
                                } else {
                                    str = "\"" + strUl9uLJUM + '\"';
                                }
                            } else {
                                str = size2 + " layer";
                            }
                            int iMax = Math.max(1, set.size() - i);
                            if (TsukiUiKit.GKq38MfC(null)) {
                                str2 = "Ditempel " + iMax + " properti ke " + str;
                            } else {
                                str2 = "Pasted " + iMax + " property(s) to " + str;
                            }
                            qjRIv9HEUI(context, str2);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x02ac  */
    public static final void fm68OOAe1o(Context context) {
        SupportF6rokew_505513 iNj0gv;
        List list;
        Context contextBt1LRXd93 = bt1LRXd93(context);
        if (contextBt1LRXd93 == null) {
            return;
        }
        try {
            DisplayMetrics displayMetrics = contextBt1LRXd93.getResources().getDisplayMetrics();
            boolean zGKq38MfC = TsukiUiKit.GKq38MfC(null);
            Dialog dialog = new Dialog(contextBt1LRXd93);
            dialog.requestWindowFeature(1);
            int iUHRdfFZU = TsukiUiKit.UHRdfFZU(displayMetrics, 16.0f);
            LinearLayout linearLayout = new LinearLayout(contextBt1LRXd93);
            linearLayout.setOrientation(1);
            linearLayout.setBackground(TsukiUiKit.c3kDDFvK3(displayMetrics, -15987700, -14013910, 16.0f, 1.0f));
            linearLayout.setPadding(iUHRdfFZU, iUHRdfFZU, iUHRdfFZU, iUHRdfFZU);
            LinearLayout linearLayout2 = new LinearLayout(contextBt1LRXd93);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            TextView textView = new TextView(contextBt1LRXd93);
            textView.setText(zGKq38MfC ? "Salin & Tempel Efek" : "Copy & Paste Effects");
            textView.setTextColor(-1);
            textView.setTextSize(16.0f);
            Typeface typeface = Typeface.SANS_SERIF;
            textView.setTypeface(typeface, 1);
            linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
            int iUHRdfFZU2 = TsukiUiKit.UHRdfFZU(displayMetrics, 32.0f);
            TextView textView2 = new TextView(contextBt1LRXd93);
            textView2.setText("笨");
            textView2.setTextColor(-7303024);
            textView2.setTextSize(15.0f);
            textView2.setGravity(17);
            textView2.setBackground(TsukiUiKit.VjuiSz15(-15461356, -14540254));
            textView2.setOnClickListener(new ViewClickListener_931471(dialog, 2));
            linearLayout2.addView(textView2, new LinearLayout.LayoutParams(iUHRdfFZU2, iUHRdfFZU2));
            linearLayout.addView(linearLayout2);
            int iUHRdfFZU3 = TsukiUiKit.UHRdfFZU(displayMetrics, 12.0f);
            LinearLayout linearLayout3 = new LinearLayout(contextBt1LRXd93);
            linearLayout3.setOrientation(1);
            linearLayout3.setBackground(TsukiUiKit.c3kDDFvK3(displayMetrics, -15461356, -14013910, 12.0f, 1.0f));
            linearLayout3.setPadding(iUHRdfFZU3, iUHRdfFZU3, iUHRdfFZU3, iUHRdfFZU3);
            TextView textView3 = new TextView(contextBt1LRXd93);
            textView3.setTextSize(12.0f);
            textView3.setLineSpacing(TypedValue.applyDimension(1, 2.0f, displayMetrics), 1.0f);
            linearLayout3.addView(textView3);
            LinearLayout linearLayout4 = new LinearLayout(contextBt1LRXd93);
            linearLayout4.setOrientation(0);
            int iUHRdfFZU4 = TsukiUiKit.UHRdfFZU(displayMetrics, 10.0f);
            int iUHRdfFZU5 = TsukiUiKit.UHRdfFZU(displayMetrics, 6.0f);
            TextView textViewGF9zmS4 = TsukiUiKit.gF9zmS4(contextBt1LRXd93, displayMetrics, zGKq38MfC ? "Salin dari Layer" : "Copy from Layer", zGKq38MfC ? "Salin Efek Layer Aktif" : "Copy Selected Layer Effects", 38.0f, 10.0f);
            textViewGF9zmS4.setTextSize(2, 12.5f);
            textViewGF9zmS4.setPadding(iUHRdfFZU4, iUHRdfFZU5, iUHRdfFZU4, iUHRdfFZU5);
            TextView textViewCGCJaHsiIM = TsukiUiKit.CGCJaHsiIM(contextBt1LRXd93, displayMetrics, zGKq38MfC ? "Tempel ke Layer" : "Paste to Layer", zGKq38MfC ? "Tempel Efek ke Layer" : "Paste Effects to Layer", 38.0f, 10.0f);
            textViewCGCJaHsiIM.setTextSize(2, 12.5f);
            textViewCGCJaHsiIM.setPadding(iUHRdfFZU4, iUHRdfFZU5, iUHRdfFZU4, iUHRdfFZU5);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.rightMargin = TsukiUiKit.UHRdfFZU(displayMetrics, 8.0f);
            linearLayout4.addView(textViewGF9zmS4, layoutParams);
            linearLayout4.addView(textViewCGCJaHsiIM, new LinearLayout.LayoutParams(0, -2, 1.0f));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            float f = 10.0f;
            layoutParams2.topMargin = TsukiUiKit.UHRdfFZU(displayMetrics, 10.0f);
            linearLayout3.addView(linearLayout4, layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.topMargin = TsukiUiKit.UHRdfFZU(displayMetrics, 12.0f);
            linearLayout.addView(linearLayout3, layoutParams3);
            RunnableTask_ccb206 oMGi4GY = new RunnableTask_ccb206(textView3, zGKq38MfC, textViewCGCJaHsiIM, 0);
            oMGi4GY.run();
            textViewGF9zmS4.setOnClickListener(new ViewClickListener_88017e(1, contextBt1LRXd93, oMGi4GY));
            textViewCGCJaHsiIM.setOnClickListener(new ViewClickListener_88017e(2, contextBt1LRXd93, dialog));
            TextView textView4 = new TextView(contextBt1LRXd93);
            textView4.setText(zGKq38MfC ? "Efek dari Preset Tersimpan" : "Effects from Saved Presets");
            textView4.setTextColor(-7303024);
            textView4.setTextSize(12.0f);
            textView4.setTypeface(typeface, 1);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.topMargin = TsukiUiKit.UHRdfFZU(displayMetrics, 14.0f);
            layoutParams4.bottomMargin = TsukiUiKit.UHRdfFZU(displayMetrics, 6.0f);
            linearLayout.addView(textView4, layoutParams4);
            ArrayList arrayList = new ArrayList();
            try {
                SupportF6rokew_9139f4 wOEy44YKY = SupportUgssdblux_6d2964.ezDzCv6;
                Object value = wOEy44YKY != null ? wOEy44YKY.getValue() : null;
                List list2 = value instanceof List ? (List) value : null;
                if (list2 != null) {
                    for (Object obj : list2) {
                        if ((obj instanceof SupportF6rokew_505513) && RgszFzzQd((SupportF6rokew_505513) obj)) {
                            arrayList.add(obj);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            ScrollView scrollView = new ScrollView(contextBt1LRXd93);
            LinearLayout linearLayout5 = new LinearLayout(contextBt1LRXd93);
            linearLayout5.setOrientation(1);
            if (arrayList.isEmpty()) {
                TextView textView5 = new TextView(contextBt1LRXd93);
                textView5.setText(zGKq38MfC ? "Belum ada preset yang berisi efek" : "No saved presets contain effects yet");
                textView5.setTextColor(-9276814);
                textView5.setTextSize(12.5f);
                textView5.setPadding(0, TsukiUiKit.UHRdfFZU(displayMetrics, 8.0f), 0, TsukiUiKit.UHRdfFZU(displayMetrics, 8.0f));
                linearLayout5.addView(textView5);
            } else {
                int iUHRdfFZU6 = TsukiUiKit.UHRdfFZU(displayMetrics, 10.0f);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    SupportF6rokew_505513 iNj0gv2 = (SupportF6rokew_505513) arrayList.get(i);
                    LinearLayout linearLayout6 = new LinearLayout(contextBt1LRXd93);
                    linearLayout6.setOrientation(0);
                    linearLayout6.setGravity(16);
                    boolean z = zGKq38MfC;
                    ArrayList arrayList2 = arrayList;
                    int i3 = size;
                    linearLayout6.setBackground(TsukiUiKit.c3kDDFvK3(displayMetrics, -15461356, -14013910, f, 1.0f));
                    linearLayout6.setPadding(iUHRdfFZU6, iUHRdfFZU6, iUHRdfFZU6, iUHRdfFZU6);
                    LinearLayout linearLayout7 = new LinearLayout(contextBt1LRXd93);
                    linearLayout7.setOrientation(1);
                    TextView textView6 = new TextView(contextBt1LRXd93);
                    String str = iNj0gv2.whjgU;
                    if (str == null) {
                        str = "Preset";
                    } else {
                        if (str.length() <= 0) {
                            str = null;
                        }
                        if (str == null) {
                            str = "Preset";
                        }
                    }
                    textView6.setText(str);
                    textView6.setTextColor(-855310);
                    textView6.setTextSize(13.5f);
                    textView6.setTypeface(Typeface.SANS_SERIF, 1);
                    textView6.setSingleLine(true);
                    textView6.setEllipsize(TextUtils.TruncateAt.END);
                    linearLayout7.addView(textView6);
                    SupportF6rokew_086466 vjwzdu = iNj0gv2.pCMOplmOO;
                    int size2 = (vjwzdu == null || (list = vjwzdu.l844Z) == null) ? 0 : list.size();
                    StringBuilder sb = new StringBuilder();
                    sb.append(size2);
                    sb.append(z ? " efek" : " fx");
                    List list3 = iNj0gv2.ADIKda;
                    if (list3 == null || list3.isEmpty()) {
                        iNj0gv = iNj0gv2;
                    } else {
                        sb.append(" 窶｢ ");
                        int iMin = Math.min(list3.size(), 2);
                        int i4 = 0;
                        while (i4 < iMin) {
                            if (i4 > 0) {
                                sb.append(", ");
                            }
                            sb.append(list3.get(i4));
                            i4++;
                            iNj0gv2 = iNj0gv2;
                        }
                        iNj0gv = iNj0gv2;
                        if (list3.size() > 2) {
                            sb.append(" +");
                            sb.append(list3.size() - 2);
                        }
                    }
                    String string = sb.toString();
                    TextView textView7 = new TextView(contextBt1LRXd93);
                    textView7.setText(string);
                    textView7.setTextColor(-7303024);
                    textView7.setTextSize(11.5f);
                    textView7.setSingleLine(true);
                    textView7.setEllipsize(TextUtils.TruncateAt.END);
                    linearLayout7.addView(textView7);
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams5.rightMargin = TsukiUiKit.UHRdfFZU(displayMetrics, 8.0f);
                    linearLayout6.addView(linearLayout7, layoutParams5);
                    int iUHRdfFZU7 = TsukiUiKit.UHRdfFZU(displayMetrics, 12.0f);
                    int iUHRdfFZU8 = TsukiUiKit.UHRdfFZU(displayMetrics, 56.0f);
                    SupportF6rokew_505513 iNj0gv3 = iNj0gv;
                    int i5 = iUHRdfFZU6;
                    TextView textViewGF9zmS5 = TsukiUiKit.gF9zmS4(contextBt1LRXd93, displayMetrics, z ? "Salin" : "Copy", "Copy", 34.0f, 8.0f);
                    textViewGF9zmS5.setTextSize(2, 12.0f);
                    textViewGF9zmS5.setMinimumWidth(iUHRdfFZU8);
                    textViewGF9zmS5.setMinWidth(iUHRdfFZU8);
                    textViewGF9zmS5.setPadding(iUHRdfFZU7, 0, iUHRdfFZU7, 0);
                    textViewGF9zmS5.setOnClickListener(new ViewClickListener_2b635c(iNj0gv3, contextBt1LRXd93, oMGi4GY, 0));
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams6.rightMargin = TsukiUiKit.UHRdfFZU(displayMetrics, 6.0f);
                    linearLayout6.addView(textViewGF9zmS5, layoutParams6);
                    TextView textViewCGCJaHsiIM2 = TsukiUiKit.CGCJaHsiIM(contextBt1LRXd93, displayMetrics, z ? "Tempel" : "Paste", "Paste", 34.0f, 8.0f);
                    textViewCGCJaHsiIM2.setTextSize(2, 12.0f);
                    textViewCGCJaHsiIM2.setMinimumWidth(iUHRdfFZU8);
                    textViewCGCJaHsiIM2.setMinWidth(iUHRdfFZU8);
                    textViewCGCJaHsiIM2.setPadding(iUHRdfFZU7, 0, iUHRdfFZU7, 0);
                    textViewCGCJaHsiIM2.setOnClickListener(new ViewClickListener_2b635c(iNj0gv3, contextBt1LRXd93, dialog, 1));
                    linearLayout6.addView(textViewCGCJaHsiIM2, new LinearLayout.LayoutParams(-2, -2));
                    LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams7.bottomMargin = TsukiUiKit.UHRdfFZU(displayMetrics, 8.0f);
                    linearLayout5.addView(linearLayout6, layoutParams7);
                    i = i2;
                    zGKq38MfC = z;
                    arrayList = arrayList2;
                    size = i3;
                    f = 10.0f;
                    iUHRdfFZU6 = i5;
                }
            }
            ArrayList arrayList3 = arrayList;
            scrollView.addView(linearLayout5);
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
            boolean z2 = displayMetrics.heightPixels < displayMetrics.widthPixels;
            if (arrayList3.size() > (z2 ? 2 : 4)) {
                layoutParams8.height = SupportCgcjahsiim_3c7454.DPcYq08IPM(displayMetrics.heightPixels * (z2 ? 0.36f : 0.42f));
            }
            linearLayout.addView(scrollView, layoutParams8);
            dialog.setContentView(linearLayout);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = Math.min(TsukiUiKit.UHRdfFZU(displayMetrics, 380.0f), (int) (displayMetrics.widthPixels * 0.92f));
                window.setAttributes(attributes);
            }
            dialog.show();
        } catch (Throwable unused2) {
        }
    }

    public static final void gF9zmS4(Object obj) {
        if (obj instanceof Support_d4d68a) {
            try {
                ((Support_d4d68a) obj).setValue(Boolean.FALSE);
            } catch (Throwable unused) {
            }
        }
    }

    public static final String getMenuCopyEffectsLabel() {
        return TsukiUiKit.GKq38MfC(null) ? "Salin efek" : "Copy effects";
    }

    public static final String getMenuPasteEffectsLabel() {
        return TsukiUiKit.GKq38MfC(null) ? "Tempel efek" : "Paste effects";
    }

    public static final String getPresetMenuDisabledReason(Object obj, Object obj2, Object obj3, Object obj4) {
        String strR1vdR7EM7;
        String strHGdTRFb;
        Support_169a62 clntcv2m = obj4 instanceof Support_169a62 ? (Support_169a62) obj4 : null;
        try {
            ArrayList arrayListRsPcH7B = RsPcH7B(obj, obj2, obj3);
            if (!arrayListRsPcH7B.isEmpty()) {
                if (!arrayListRsPcH7B.isEmpty()) {
                    int size = arrayListRsPcH7B.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayListRsPcH7B.get(i);
                        i++;
                        if (!GEi5BTC((SupportWhjgu_4e0584) obj5)) {
                            return null;
                        }
                    }
                }
                return (clntcv2m == null || (strHGdTRFb = clntcv2m.hGdTRFb()) == null) ? "Audio" : strHGdTRFb;
            }
        } catch (Throwable unused) {
        }
        return (clntcv2m == null || (strR1vdR7EM7 = clntcv2m.R1vdR7EM7()) == null) ? "Select a layer" : strR1vdR7EM7;
    }

    public static final int getSheetSelectionHash() {
        ArrayList arrayListOoSFfuaRsz = OoSFfuaRsz();
        int size = arrayListOoSFfuaRsz.size();
        int size2 = arrayListOoSFfuaRsz.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayListOoSFfuaRsz.get(i);
            i++;
            String str = ((SupportWhjgu_4e0584) obj).f6rOkeW;
            if (str != null) {
                size = (size * 31) + str.hashCode();
            }
        }
        return size;
    }

    public static final boolean hasEffectsForMenuKey(Object obj) {
        if (obj == null) {
            return false;
        }
        return RgszFzzQd((SupportF6rokew_505513) CGCJaHsiIM.get(obj));
    }

    public static String hwGIq43(Object obj, SupportWhjgu_4e0584 wrzndvw) {
        Support_420b48 de0c1i = obj instanceof Support_420b48 ? (Support_420b48) obj : null;
        Object value = de0c1i != null ? de0c1i.getValue() : null;
        String str = value instanceof String ? (String) value : null;
        if (str != null && !SupportG6qht2s_f472d8.rGbTXx59A(str)) {
            return SupportG6qht2s_f472d8.YlnM712G(str).toString();
        }
        String strUl9uLJUM = wrzndvw != null ? SupportAawjf6fh_417ed0.ul9uLJUM(wrzndvw) : null;
        return (strUl9uLJUM == null || strUl9uLJUM.length() == 0) ? "Layer" : strUl9uLJUM;
    }

    public static QXMmNJcxw iAaOLnv() {
        WeakReference weakReference = VjuiSz15;
        if (weakReference != null) {
            return (QXMmNJcxw) weakReference.get();
        }
        return null;
    }

    public static final boolean isNoOpKeyframeShift(long j) {
        if (j != 0) {
            return false;
        }
        if (wMfnL4Ss) {
            return UycxZ1sk == GEi5BTC && RgszFzzQd == G6qHT2S;
        }
        return true;
    }

    public static final boolean isPropAvailableForSheetOrNydd6(Object obj, Object obj2) {
        List list;
        List listUl9uLJUM;
        boolean z = obj instanceof SupportValueof_900921;
        if (z && (obj2 instanceof SupportF6rokew_086466) && SupportEzdzcv6_ef9b68.whjgU((SupportValueof_900921) obj, (SupportF6rokew_086466) obj2)) {
            return true;
        }
        SupportValueof_900921 opptp4jub = z ? (SupportValueof_900921) obj : null;
        if (opptp4jub == null) {
            return false;
        }
        ArrayList arrayListOoSFfuaRsz = OoSFfuaRsz();
        SupportAawjf6fh_db7199 leA3oG = (SupportAawjf6fh_db7199) wZxlcMa(zGL562u6Vu);
        int size = arrayListOoSFfuaRsz.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListOoSFfuaRsz.get(i);
            i++;
            SupportWhjgu_4e0584 wrzndvw = (SupportWhjgu_4e0584) obj3;
            String str = wrzndvw.f6rOkeW;
            if (str != null && !GEi5BTC(wrzndvw) && lIfAVD.f6rOkeW(opptp4jub, wrzndvw)) {
                if (opptp4jub == SupportValueof_900921.LyrUgTu) {
                    if (leA3oG != null && (listUl9uLJUM = leA3oG.ul9uLJUM(str)) != null && (!listUl9uLJUM.isEmpty())) {
                        return true;
                    }
                    try {
                        if (!PQeTSVc(SupportEzdzcv6_111419.whjgU.getValue()).isEmpty()) {
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                } else if (opptp4jub == SupportValueof_900921.K9OlLG) {
                    List list2 = wrzndvw.wZgCypW;
                    if (list2 != null && !list2.isEmpty()) {
                        return true;
                    }
                } else if (opptp4jub == SupportValueof_900921.VqSO4Lt) {
                    SupportF6rokew_b7d4f2 ib3ryy = wrzndvw.K9OlLG;
                    if (ib3ryy != null && (list = ib3ryy.pCMOplmOO) != null && (!list.isEmpty())) {
                        return true;
                    }
                } else {
                    if (opptp4jub != SupportValueof_900921.qLct9R1Ik) {
                        return true;
                    }
                    SupportValueof_705905 rminpd = wrzndvw.ezDzCv6;
                    if ("TEXT".equalsIgnoreCase(rminpd != null ? rminpd.toString() : null)) {
                        return true;
                    }
                }
                HashSet hashSet = TmbWSdE;
                if (hashSet != null && hashSet.contains(opptp4jub)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final long mapEffectKeyframeTimestamp(long j, long j2) {
        if (b41aE3Xw6x) {
            long j3 = Pklcmu2 - rGbTXx59A;
            long j4 = oNyrbkj3mb - f7PKgqLlb0;
            if (j3 > 0 && j4 > 0) {
                return SupportCgcjahsiim_3c7454.KFWzVXZUa(SupportCgcjahsiim_c76828.CGCJaHsiIM((j - rGbTXx59A) / j3, 0.0d, 1.0d) * j4) + f7PKgqLlb0;
            }
        }
        return j + j2;
    }

    public static final long mapKeyframeTimestamp(long j, long j2) {
        if (wMfnL4Ss) {
            long j3 = RgszFzzQd - UycxZ1sk;
            long j4 = G6qHT2S - GEi5BTC;
            if (j3 > 0 && j4 > 0) {
                return SupportCgcjahsiim_3c7454.KFWzVXZUa(SupportCgcjahsiim_c76828.CGCJaHsiIM((j - UycxZ1sk) / j3, 0.0d, 1.0d) * j4) + GEi5BTC;
            }
        }
        return j + j2;
    }

    public static final void notifySheetClosed() {
        iAaOLnv = false;
    }

    public static void oNyrbkj3mb(Support_1d9714 xxxbs8, SupportEquals_d2032f pKZt48, long j, String str, long j2, Support_7dc2da oeH2scV0n, SupportUhkhm3qdn_117c78 a9wpCYS) {
        a9wpCYS.rinpGNjq6(1383689776);
        SupportWhjgu_85cffe tjvwlVarWhjgU = SupportEzdzcv6_ed8c25.whjgU(10.0f);
        Support_1d9714 xxxbs8HFMOOd6dn = SupportEzdzcv6_eee0ac.HFMOOd6dn(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(xxxbs8, 46.0f), tjvwlVarWhjgU), j, tjvwlVarWhjgU), true, str, new SupportEquals_01a2ce(0), oeH2scV0n, 8);
        Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
        int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8HFMOOd6dn);
        Support_4c702f.whjgU.getClass();
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(SupportF6rokew_5c7f72.whjgU);
        } else {
            a9wpCYS.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, SupportF6rokew_5c7f72.HFMOOd6dn);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
        SupportF6rokew_d4c550.f6rOkeW(pKZt48, str, Suki_32756f.wZgCypW(SupportF6rokew_26d7e9.f6rOkeW, 20.0f), j2, a9wpCYS, 384, 0);
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(false);
    }

    public static final long oS1pctgTVU(int i, boolean z) {
        if (!z) {
            return SupportAawjf6fh_53f22f.qLct9R1Ik;
        }
        if (i != 1) {
            return i != 2 ? SupportA05t2pmh_da8547.ezDzCv6(4280427042L) : SupportAawjf6fh_53f22f.LjzdkTaiR;
        }
        return SupportA05t2pmh_da8547.ezDzCv6(4280100927L);
    }

    public static final void onEffectClipCreated(Object obj, String str, long j) {
        SupportWhjgu_4e0584 wrzndvwRebHBOT7M;
        if ((obj instanceof SupportEquals_64d4a4) && (wrzndvwRebHBOT7M = rebHBOT7M(str)) != null) {
            long j2 = wrzndvwRebHBOT7M.pCMOplmOO;
            long jDPcYq08IPM = DPcYq08IPM(wrzndvwRebHBOT7M, RFChZNFOz);
            if (jDPcYq08IPM > j2) {
                OoSFfuaRsz.put(obj, new long[]{j2, jDPcYq08IPM});
            }
        }
    }

    public static final void onEffectKeyframeDragged(long j) {
        long jZzys6L4 = Zzys6L4(wZxlcMa > 0 ? wZxlcMa : RFChZNFOz);
        SupportWhjgu_4e0584 wrzndvw = (SupportWhjgu_4e0584) wZxlcMa(YlnM712G);
        if (wrzndvw != null) {
            long j2 = wrzndvw.pCMOplmOO;
            long jDPcYq08IPM = DPcYq08IPM(wrzndvw, jZzys6L4);
            if (jDPcYq08IPM > j2) {
                b41aE3Xw6x(j, j2, jDPcYq08IPM);
                return;
            }
        }
        ArrayList arrayListOoSFfuaRsz = OoSFfuaRsz();
        if (arrayListOoSFfuaRsz.isEmpty()) {
            return;
        }
        SupportWhjgu_4e0584 wrzndvw2 = (SupportWhjgu_4e0584) arrayListOoSFfuaRsz.get(0);
        b41aE3Xw6x(j, wrzndvw2.pCMOplmOO, DPcYq08IPM(wrzndvw2, jZzys6L4));
    }

    public static final void onKeyframeDraggedRange(long j, Object obj) {
        if (obj instanceof SupportEtxmi_e99cb3) {
            SupportEtxmi_e99cb3 wgml1v = (SupportEtxmi_e99cb3) obj;
            b41aE3Xw6x(j, wgml1v.ADIKda, wgml1v.AAWjF6fH);
        }
    }

    public static final void onPresetApplyStart(Object obj, Object obj2, boolean z) {
        if (z) {
            oS1pctgTVU = YlnM712G(obj instanceof SupportF6rokew_505513 ? (SupportF6rokew_505513) obj : null, obj2 instanceof SupportF6rokew_086466 ? (SupportF6rokew_086466) obj2 : null);
        } else {
            oS1pctgTVU = null;
            wMfnL4Ss = false;
        }
    }

    public static Support_169a62 pxhsHnMlN() {
        Support_169a62 clntcv2m = (Support_169a62) wZxlcMa(emFvAWc);
        if (clntcv2m != null) {
            return clntcv2m;
        }
        QXMmNJcxw qXMmNJcxwIAaOLnv = iAaOLnv();
        if (qXMmNJcxwIAaOLnv != null) {
            return qXMmNJcxwIAaOLnv.QVd7WzeM;
        }
        return null;
    }

    public static void qjRIv9HEUI(Context context, String str) {
        Context contextBt1LRXd93 = bt1LRXd93(context);
        if (contextBt1LRXd93 == null || str == null || str.length() == 0) {
            return;
        }
        try {
            SupportF6rokew_333122.whjgU(contextBt1LRXd93, str, false);
        } catch (Throwable unused) {
        }
    }

    public static boolean rGbTXx59A(List list, Context context) {
        SupportAawjf6fh_db7199 leA3oG;
        SupportAdikda_d2de93 biWD0;
        SupportUgssdblux_10fd20 n1fObMQ;
        Support_169a62 clntcv2mPxhsHnMlN;
        ArrayList arrayListV0e67C;
        String str;
        String strMtIxntIl;
        Support_420b48 de0c1i;
        int i = 0;
        if (!list.isEmpty()) {
            QXMmNJcxw qXMmNJcxwIAaOLnv = iAaOLnv();
            if (qXMmNJcxwIAaOLnv == null || (leA3oG = qXMmNJcxwIAaOLnv.rGxYDgGQl) == null) {
                leA3oG = (SupportAawjf6fh_db7199) wZxlcMa(zGL562u6Vu);
            }
            SupportAawjf6fh_db7199 leA3oG2 = leA3oG;
            if (qXMmNJcxwIAaOLnv == null || (biWD0 = qXMmNJcxwIAaOLnv.qLct9R1Ik) == null) {
                biWD0 = (SupportAdikda_d2de93) wZxlcMa(fm68OOAe1o);
            }
            SupportAdikda_d2de93 biWD1 = biWD0;
            if (qXMmNJcxwIAaOLnv == null || (n1fObMQ = qXMmNJcxwIAaOLnv.rj2oTU) == null) {
                n1fObMQ = (SupportUgssdblux_10fd20) wZxlcMa(qjRIv9HEUI);
            }
            SupportUgssdblux_10fd20 n1fObMQ2 = n1fObMQ;
            if (qXMmNJcxwIAaOLnv == null || (clntcv2mPxhsHnMlN = qXMmNJcxwIAaOLnv.QVd7WzeM) == null) {
                clntcv2mPxhsHnMlN = pxhsHnMlN();
            }
            if (leA3oG2 != null && biWD1 != null && n1fObMQ2 != null) {
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                Object value = (qXMmNJcxwIAaOLnv == null || (de0c1i = qXMmNJcxwIAaOLnv.wZgCypW) == null) ? null : de0c1i.getValue();
                Map map2 = value instanceof Map ? (Map) value : null;
                if (qXMmNJcxwIAaOLnv == null || map2 == null) {
                    SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) wZxlcMa(pxhsHnMlN);
                    Support_d4d68a bcoboemnl = (Support_d4d68a) wZxlcMa(ukVmpxg);
                    Support_420b48 de0c1i2 = (Support_420b48) wZxlcMa(CRPwd23C);
                    if (ku1ncc8j != null && bcoboemnl != null && de0c1i2 != null && (arrayListV0e67C = G5BExk.v0e67C(ku1ncc8j, bcoboemnl, de0c1i2)) != null) {
                        int size = arrayListV0e67C.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayListV0e67C.get(i2);
                            i2++;
                            SupportWhjgu_4e0584 wrzndvw = obj instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj : null;
                            if (wrzndvw != null && (str = wrzndvw.f6rOkeW) != null) {
                                arrayList.add(str);
                                map.put(str, wrzndvw);
                            }
                        }
                    }
                } else {
                    List listVqSO4Lt = G5BExk.VqSO4Lt(qXMmNJcxwIAaOLnv.LyrUgTu, qXMmNJcxwIAaOLnv.yzolvGg);
                    if (listVqSO4Lt != null) {
                        for (Object obj2 : listVqSO4Lt) {
                            if ((obj2 instanceof String) && map2.containsKey(obj2)) {
                                arrayList.add(obj2);
                                Object obj3 = map2.get(obj2);
                                SupportWhjgu_4e0584 wrzndvw2 = obj3 instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj3 : null;
                                if (wrzndvw2 != null) {
                                    map.put(obj2, wrzndvw2);
                                }
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    if (clntcv2mPxhsHnMlN == null || (strMtIxntIl = clntcv2mPxhsHnMlN.MtIxntIl()) == null) {
                        strMtIxntIl = TsukiUiKit.GKq38MfC(null) ? "Tidak ada layer dipilih" : "No layer selected";
                    }
                    qjRIv9HEUI(context, strMtIxntIl);
                    return false;
                }
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    int i4 = i3 + 1;
                    String str2 = (String) arrayList.get(i3);
                    SupportWhjgu_4e0584 wrzndvw3 = (SupportWhjgu_4e0584) map.get(str2);
                    long j = wrzndvw3 != null ? wrzndvw3.pCMOplmOO : 0L;
                    List listUl9uLJUM = leA3oG2.ul9uLJUM(str2);
                    int size3 = listUl9uLJUM != null ? listUl9uLJUM.size() : i;
                    int size4 = list.size();
                    int i5 = i;
                    while (i5 < size4) {
                        SupportEquals_64d4a4 v0cdyjqf = (SupportEquals_64d4a4) list.get(i5);
                        int i6 = i5;
                        SupportA05t2pmh_fdcd92.NypfFTf(str2, v0cdyjqf, size3 + i6, leA3oG2, biWD1, n1fObMQ2, j - v0cdyjqf.ul9uLJUM, gF9zmS4);
                        i5 = i6 + 1;
                        size4 = size4;
                        i = i;
                        size2 = size2;
                    }
                    i3 = i4;
                }
                if (qXMmNJcxwIAaOLnv != null) {
                    try {
                        Support_d4d68a bcoboemnl2 = qXMmNJcxwIAaOLnv.ADIKda;
                        if (bcoboemnl2 != null) {
                            bcoboemnl2.setValue(Boolean.FALSE);
                        }
                    } catch (Throwable unused) {
                    }
                }
                PreRenderCacheManager.GNJJJSAf();
                qjRIv9HEUI(context, TsukiUiKit.GKq38MfC(null) ? "Ditempel " + list.size() + " efek ke " + arrayList.size() + " layer" : "Pasted " + list.size() + " effect(s) to " + arrayList.size() + " layer(s)");
                return true;
            }
        }
        return false;
    }

    public static SupportWhjgu_4e0584 rebHBOT7M(String str) {
        if (str != null) {
            Support_420b48 de0c1i = (Support_420b48) wZxlcMa(CRPwd23C);
            Object value = de0c1i != null ? de0c1i.getValue() : null;
            Map map = value instanceof Map ? (Map) value : null;
            Object obj = map != null ? map.get(str) : null;
            SupportWhjgu_4e0584 wrzndvw = obj instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj : null;
            if (wrzndvw != null) {
                return wrzndvw;
            }
            SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) wZxlcMa(J0iYPhGf3);
            if (ku1ncc8j != null) {
                int size = ku1ncc8j.size();
                for (int i = 0; i < size; i++) {
                    Object obj2 = ku1ncc8j.get(i);
                    SupportWhjgu_4e0584 wrzndvw2 = obj2 instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj2 : null;
                    if (wrzndvw2 != null && str.equals(wrzndvw2.f6rOkeW)) {
                        return wrzndvw2;
                    }
                }
            }
        }
        return null;
    }

    public static final SupportF6rokew_086466 recordAndNormalizePresetSnapshot(SupportF6rokew_086466 vjwzdu, SupportWhjgu_4e0584 wrzndvw) {
        if (vjwzdu != null && vjwzdu.f6rOkeW != null && wrzndvw != null) {
            try {
                long jDPcYq08IPM = DPcYq08IPM(wrzndvw, Zzys6L4(RFChZNFOz)) - wrzndvw.pCMOplmOO;
                if (jDPcYq08IPM > 0) {
                    SupportWhjgu_4e0584 wrzndvw2 = vjwzdu.f6rOkeW;
                    long j = wrzndvw2.pCMOplmOO;
                    long j2 = j + jDPcYq08IPM;
                    SupportF6rokew_086466 vjwzduF6rOkeW = wrzndvw2.ADIKda != j2 ? SupportF6rokew_086466.f6rOkeW(vjwzdu, SupportWhjgu_4e0584.whjgU(wrzndvw2, null, null, null, null, null, null, j, j2, null, null, false, false, false, null, null, null, null, null, false, null, 33554047), null, null, null, 4094) : vjwzdu;
                    KFWzVXZUa.put(vjwzduF6rOkeW, new long[]{j, j2});
                    return vjwzduF6rOkeW;
                }
            } catch (Throwable unused) {
            }
        }
        return vjwzdu;
    }

    public static final void registerPresetCallbacks(Object obj, Object obj2) {
        if (obj instanceof QXMmNJcxw) {
            VjuiSz15 = new WeakReference(obj);
            Context context = ((QXMmNJcxw) obj).AAWjF6fH;
            if (context != null) {
                GNJJJSAf = new WeakReference(context);
            }
        }
        if (obj2 != null) {
            new WeakReference(obj2);
        }
    }

    public static final void renderPresetTabHeaderEffectsChip(SupportUhkhm3qdn_117c78 a9wpCYS) {
        a9wpCYS.rinpGNjq6(1383689792);
        Object objQVd7WzeM = a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
        Context context = objQVd7WzeM instanceof Context ? (Context) objQVd7WzeM : null;
        SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
        Support_1d9714 xxxbs8KYyJL6z = SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(ag92vGOx1, 32.0f), SupportEzdzcv6_ed8c25.whjgU(16.0f));
        byte b = 0;
        SupportEquals_01a2ce wiscaxpx = new SupportEquals_01a2ce(0);
        if (context != null) {
            GNJJJSAf = new WeakReference(context);
        }
        Support_1d9714 xxxbs8K9OlLG = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(SupportEzdzcv6_eee0ac.HFMOOd6dn(xxxbs8KYyJL6z, true, null, wiscaxpx, new SupportF6rokew_61f164(context), 10), 10.0f, 0.0f, 2);
        SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(4.0f, true, new SupportInvoke_e5e3ca(3, b)), SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS, 54);
        int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8K9OlLG);
        Support_4c702f.whjgU.getClass();
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(SupportF6rokew_5c7f72.whjgU);
        } else {
            a9wpCYS.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, SupportF6rokew_5c7f72.HFMOOd6dn);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
        Support_1d9714 xxxbs8WZgCypW = Suki_32756f.wZgCypW(ag92vGOx1, 14.0f);
        SupportEquals_d2032f pKZt48WhjgU = rOUFVIuq;
        if (pKZt48WhjgU == null) {
            SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2("TsukiEffects", 24.0f, 24.0f, 24.0f, 24.0f, SupportAawjf6fh_e30dd9.HFMOOd6dn, 5, false, 96);
            SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.l844Z);
            SupportAawjf6fh_f68b9b ol8hshfc = new SupportAawjf6fh_f68b9b();
            ol8hshfc.AAWjF6fH(10.0f, 2.0f);
            ol8hshfc.pCMOplmOO(12.2f, 8.8f);
            ol8hshfc.pCMOplmOO(19.0f, 11.0f);
            ol8hshfc.pCMOplmOO(12.2f, 13.2f);
            ol8hshfc.pCMOplmOO(10.0f, 20.0f);
            ol8hshfc.pCMOplmOO(7.8f, 13.2f);
            ol8hshfc.pCMOplmOO(1.0f, 11.0f);
            ol8hshfc.pCMOplmOO(7.8f, 8.8f);
            ol8hshfc.ezDzCv6();
            ol8hshfc.AAWjF6fH(18.5f, 2.0f);
            ol8hshfc.pCMOplmOO(19.35f, 4.65f);
            ol8hshfc.pCMOplmOO(22.0f, 5.5f);
            ol8hshfc.pCMOplmOO(19.35f, 6.35f);
            ol8hshfc.pCMOplmOO(18.5f, 9.0f);
            ol8hshfc.pCMOplmOO(17.65f, 6.35f);
            ol8hshfc.pCMOplmOO(15.0f, 5.5f);
            ol8hshfc.pCMOplmOO(17.65f, 4.65f);
            ol8hshfc.ezDzCv6();
            ol8hshfc.AAWjF6fH(18.0f, 14.5f);
            ol8hshfc.pCMOplmOO(18.65f, 16.35f);
            ol8hshfc.pCMOplmOO(20.5f, 17.0f);
            ol8hshfc.pCMOplmOO(18.65f, 17.65f);
            ol8hshfc.pCMOplmOO(18.0f, 19.5f);
            ol8hshfc.pCMOplmOO(17.35f, 17.65f);
            ol8hshfc.pCMOplmOO(15.5f, 17.0f);
            ol8hshfc.pCMOplmOO(17.35f, 16.35f);
            ol8hshfc.ezDzCv6();
            SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
            pKZt48WhjgU = d5fsfvv1s.whjgU();
            rOUFVIuq = pKZt48WhjgU;
        }
        SupportF6rokew_d4c550.f6rOkeW(pKZt48WhjgU, null, xxxbs8WZgCypW, SupportAawjf6fh_53f22f.nxY6Wnl, a9wpCYS, 432, 0);
        SupportEzdzcv6_65f9f5.whjgU(TsukiUiKit.GKq38MfC(null) ? "Efek" : "Effects", null, SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(12), null, SupportEquals_1a8804.LyrUgTu, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 1597824, 3072, 253866);
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(false);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0088  */
    public static final void renderSheetActionButtonsRow(Support_1d9714 xxxbs8, Object obj, Object obj2, Object obj3, Object obj4, boolean z, SupportUhkhm3qdn_117c78 a9wpCYS) {
        boolean z2;
        float f;
        float f2;
        float f3;
        a9wpCYS.rinpGNjq6(1383689777);
        Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(xxxbs8, 1.0f);
        SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(8.0f, true, new SupportInvoke_e5e3ca(3, (byte) 0)), SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS, 54);
        int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8UgSSdblux);
        Support_4c702f.whjgU.getClass();
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(SupportF6rokew_5c7f72.whjgU);
        } else {
            a9wpCYS.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, SupportF6rokew_5c7f72.HFMOOd6dn);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
        boolean z3 = !TmbWSdE(obj2).isEmpty();
        if (be1UVu8 != null) {
            z2 = true;
        } else {
            try {
                if (PQeTSVc(SupportEzdzcv6_111419.whjgU.getValue()).isEmpty()) {
                    try {
                        Object value = SupportEzdzcv6_111419.ezDzCv6.getValue();
                        if (!(value instanceof List) || ((Collection) value).isEmpty()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    } catch (Throwable unused) {
                    }
                } else {
                    z2 = true;
                }
            } catch (Throwable unused2) {
            }
        }
        SupportEquals_d2032f pKZt48WhjgU = ETuViBV;
        if (pKZt48WhjgU != null) {
            f = 19.0f;
        } else {
            SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2("TsukiCopy", 24.0f, 24.0f, 24.0f, 24.0f, SupportAawjf6fh_e30dd9.HFMOOd6dn, 5, false, 96);
            SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.l844Z);
            SupportAawjf6fh_f68b9b ol8hshfc = new SupportAawjf6fh_f68b9b();
            ol8hshfc.AAWjF6fH(16.0f, 1.0f);
            ol8hshfc.pCMOplmOO(4.0f, 1.0f);
            ol8hshfc.l844Z(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
            ol8hshfc.pCMOplmOO(2.0f, 17.0f);
            ol8hshfc.pCMOplmOO(4.0f, 17.0f);
            ol8hshfc.pCMOplmOO(4.0f, 3.0f);
            ol8hshfc.pCMOplmOO(16.0f, 3.0f);
            ol8hshfc.pCMOplmOO(16.0f, 1.0f);
            ol8hshfc.ezDzCv6();
            ol8hshfc.AAWjF6fH(19.0f, 5.0f);
            ol8hshfc.pCMOplmOO(8.0f, 5.0f);
            ol8hshfc.l844Z(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
            ol8hshfc.pCMOplmOO(6.0f, 21.0f);
            ol8hshfc.l844Z(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            ol8hshfc.pCMOplmOO(19.0f, 23.0f);
            ol8hshfc.l844Z(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            ol8hshfc.pCMOplmOO(21.0f, 7.0f);
            ol8hshfc.l844Z(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            ol8hshfc.ezDzCv6();
            f = 19.0f;
            ol8hshfc.AAWjF6fH(19.0f, 21.0f);
            ol8hshfc.pCMOplmOO(8.0f, 21.0f);
            ol8hshfc.pCMOplmOO(8.0f, 7.0f);
            ol8hshfc.pCMOplmOO(19.0f, 7.0f);
            ol8hshfc.pCMOplmOO(19.0f, 21.0f);
            ol8hshfc.ezDzCv6();
            SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
            pKZt48WhjgU = d5fsfvv1s.whjgU();
            ETuViBV = pKZt48WhjgU;
        }
        float f4 = f;
        oNyrbkj3mb(layoutWeightElement, pKZt48WhjgU, oS1pctgTVU(0, z3), UycxZ1sk(0), wMfnL4Ss(0, z3), new SupportF6rokew_e9acf6(obj2, obj3, obj4), a9wpCYS);
        SupportEquals_d2032f pKZt48WhjgU2 = i63tJ6yAP;
        if (pKZt48WhjgU2 != null) {
            f2 = 7.0f;
            f3 = 17.0f;
        } else {
            SupportF6rokew_1548f2 d5fsfvv1s2 = new SupportF6rokew_1548f2("TsukiPaste", 24.0f, 24.0f, 24.0f, 24.0f, SupportAawjf6fh_e30dd9.HFMOOd6dn, 5, false, 96);
            SupportEquals_d69b16 t6lqm57d2 = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.l844Z);
            SupportAawjf6fh_f68b9b ol8hshfc2 = new SupportAawjf6fh_f68b9b();
            ol8hshfc2.AAWjF6fH(f4, 2.0f);
            ol8hshfc2.pCMOplmOO(14.82f, 2.0f);
            ol8hshfc2.l844Z(-0.42f, -1.16f, -1.52f, -2.0f, -2.82f, -2.0f);
            ol8hshfc2.l844Z(-1.3f, 0.0f, -2.4f, 0.84f, -2.82f, 2.0f);
            ol8hshfc2.pCMOplmOO(5.0f, 2.0f);
            ol8hshfc2.l844Z(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
            ol8hshfc2.pCMOplmOO(3.0f, 20.0f);
            ol8hshfc2.l844Z(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            ol8hshfc2.pCMOplmOO(f4, 22.0f);
            ol8hshfc2.l844Z(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            ol8hshfc2.pCMOplmOO(21.0f, 4.0f);
            ol8hshfc2.l844Z(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            ol8hshfc2.ezDzCv6();
            ol8hshfc2.AAWjF6fH(12.0f, 2.0f);
            ol8hshfc2.l844Z(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
            ol8hshfc2.l844Z(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
            ol8hshfc2.l844Z(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
            ol8hshfc2.l844Z(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
            ol8hshfc2.ezDzCv6();
            ol8hshfc2.AAWjF6fH(f4, 20.0f);
            ol8hshfc2.pCMOplmOO(5.0f, 20.0f);
            ol8hshfc2.pCMOplmOO(5.0f, 4.0f);
            f2 = 7.0f;
            ol8hshfc2.pCMOplmOO(7.0f, 4.0f);
            ol8hshfc2.pCMOplmOO(7.0f, 7.0f);
            f3 = 17.0f;
            ol8hshfc2.pCMOplmOO(17.0f, 7.0f);
            ol8hshfc2.pCMOplmOO(17.0f, 4.0f);
            ol8hshfc2.pCMOplmOO(f4, 4.0f);
            ol8hshfc2.pCMOplmOO(f4, 20.0f);
            ol8hshfc2.ezDzCv6();
            SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s2, ol8hshfc2.f6rOkeW, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
            pKZt48WhjgU2 = d5fsfvv1s2.whjgU();
            i63tJ6yAP = pKZt48WhjgU2;
        }
        float f5 = f3;
        oNyrbkj3mb(layoutWeightElement, pKZt48WhjgU2, oS1pctgTVU(1, z2), UycxZ1sk(1), wMfnL4Ss(1, z2), new SupportF6rokew_be8ec6(obj2, obj4), a9wpCYS);
        SupportEquals_d2032f pKZt48WhjgU3 = DPcYq08IPM;
        if (pKZt48WhjgU3 == null) {
            SupportF6rokew_1548f2 d5fsfvv1s3 = new SupportF6rokew_1548f2("Filled.Save", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            SupportEquals_d69b16 t6lqm57d3 = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.whjgU);
            SupportAawjf6fh_f68b9b ol8hshfc3 = new SupportAawjf6fh_f68b9b();
            ol8hshfc3.AAWjF6fH(f5, 3.0f);
            ol8hshfc3.pCMOplmOO(5.0f, 3.0f);
            ol8hshfc3.l844Z(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
            ol8hshfc3.pCMOplmOO(3.0f, f4);
            ol8hshfc3.l844Z(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            ol8hshfc3.pCMOplmOO(f4, 21.0f);
            ol8hshfc3.l844Z(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            ol8hshfc3.pCMOplmOO(21.0f, f2);
            ol8hshfc3.pCMOplmOO(f5, 3.0f);
            ol8hshfc3.ezDzCv6();
            ol8hshfc3.AAWjF6fH(12.0f, f4);
            ol8hshfc3.l844Z(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
            ol8hshfc3.l844Z(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
            ol8hshfc3.l844Z(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
            ol8hshfc3.l844Z(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
            ol8hshfc3.ezDzCv6();
            ol8hshfc3.AAWjF6fH(15.0f, 9.0f);
            ol8hshfc3.pCMOplmOO(5.0f, 9.0f);
            ol8hshfc3.pCMOplmOO(5.0f, 5.0f);
            ol8hshfc3.pCMOplmOO(15.0f, 5.0f);
            ol8hshfc3.ezDzCv6();
            SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s3, ol8hshfc3.f6rOkeW, 0, t6lqm57d3, 1.0f, null, 1.0f, 0, 2, 1.0f);
            pKZt48WhjgU3 = d5fsfvv1s3.whjgU();
            DPcYq08IPM = pKZt48WhjgU3;
        }
        oNyrbkj3mb(layoutWeightElement, pKZt48WhjgU3, oS1pctgTVU(2, z), UycxZ1sk(2), wMfnL4Ss(2, z), new SupportF6rokew_605d67(obj2, z, obj, obj3, obj4), a9wpCYS);
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(false);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01c8  */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x01c8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [SupportUhkhm3qdn_117c78] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r14v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public static final void renderSheetLayerPickerStrip(SupportUhkhm3qdn_117c78 a9wpCYS) {
        String string;
        String strUl9uLJUM;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        ArrayList arrayListKFWzVXZUa = KFWzVXZUa();
        OoSFfuaRsz();
        int size = arrayListKFWzVXZUa.size();
        int i = 1;
        int iMax = size <= 1 ? Math.max(1, size) : size + 1;
        if (iMax <= 0) {
            return;
        }
        a9wpCYS2.rinpGNjq6(1383689744);
        SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
        Support_1d9714 xxxbs8QLct9R1Ik = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.qLct9R1Ik(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 14.0f, 0.0f, 14.0f, 8.0f, 2);
        ?? r8 = 0;
        SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(6.0f, true, new SupportInvoke_e5e3ca(3, false ? 1 : 0)), SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 54);
        int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8QLct9R1Ik);
        Support_4c702f.whjgU.getClass();
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(SupportF6rokew_5c7f72.whjgU);
        } else {
            a9wpCYS2.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, SupportF6rokew_5c7f72.HFMOOd6dn);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
        int iMin = Math.min(iMax, 5);
        int i2 = 0;
        ?? r0 = a9wpCYS2;
        while (i2 < iMin) {
            r0.rinpGNjq6(1383689760);
            SupportWhjgu_85cffe tjvwlVarWhjgU = SupportEzdzcv6_ed8c25.whjgU(8.0f);
            Support_1d9714 xxxbs8QVd7WzeM = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.QVd7WzeM(SupportEzdzcv6_eee0ac.HFMOOd6dn(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(ag92vGOx1, tjvwlVarWhjgU), SupportA05t2pmh_da8547.ezDzCv6(G6qHT2S(i2) ? 4280432739L : 4280493356L), tjvwlVarWhjgU), true, null, new SupportEquals_01a2ce(r8), new SupportF6rokew_237a7c(i2), 10), 10.0f, 5.0f);
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, r8);
            int iHashCode2 = Long.hashCode(r0.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = r0.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(r0, xxxbs8QVd7WzeM);
            r0.WfEYtijf();
            if (r0.w1oFEcp8) {
                r0.ETXmI(SupportF6rokew_5c7f72.whjgU);
            } else {
                r0.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(r0, SupportF6rokew_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
            SupportAawjf6fh_730b25.qLct9R1Ik(r0, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg2);
            if (r0.w1oFEcp8 || !NetworkCallback_011370.efpUr(r0.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, r0, iHashCode2, SupportF6rokew_5c7f72.HFMOOd6dn);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(r0, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH2);
            ArrayList arrayListKFWzVXZUa2 = KFWzVXZUa();
            ArrayList arrayListOoSFfuaRsz = OoSFfuaRsz();
            boolean zGKq38MfC = TsukiUiKit.GKq38MfC(null);
            if (arrayListKFWzVXZUa2.size() <= i) {
                SupportWhjgu_4e0584 wrzndvw = (SupportWhjgu_4e0584) SupportUycxz1sk_15cba0.UycxZ1sk(arrayListKFWzVXZUa2);
                strUl9uLJUM = wrzndvw != null ? SupportAawjf6fh_417ed0.ul9uLJUM(wrzndvw) : null;
                if (arrayListKFWzVXZUa2.isEmpty()) {
                    string = "笨 Layer";
                } else {
                    StringBuilder sb = new StringBuilder("笨 ");
                    if (strUl9uLJUM == null || strUl9uLJUM.length() == 0) {
                        strUl9uLJUM = "Layer 1";
                    }
                    sb.append(strUl9uLJUM);
                    string = sb.toString();
                }
            } else if (i2 == 0) {
                String str = arrayListOoSFfuaRsz.size() < arrayListKFWzVXZUa2.size() ? "" : "笨 ";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(zGKq38MfC ? "Semua (" : "All (");
                sb2.append(arrayListOoSFfuaRsz.size());
                sb2.append('/');
                sb2.append(arrayListKFWzVXZUa2.size());
                sb2.append(')');
                string = sb2.toString();
            } else {
                int i3 = i2 - 1;
                if (i3 < 0 || i3 >= arrayListKFWzVXZUa2.size()) {
                    string = "";
                } else {
                    String strUl9uLJUM2 = SupportAawjf6fh_417ed0.ul9uLJUM((SupportWhjgu_4e0584) arrayListKFWzVXZUa2.get(i3));
                    if (strUl9uLJUM2 == null) {
                        strUl9uLJUM = "Layer " + i2;
                    } else {
                        strUl9uLJUM = strUl9uLJUM2.length() > 0 ? strUl9uLJUM2 : null;
                        if (strUl9uLJUM == null) {
                            strUl9uLJUM = "Layer " + i2;
                        }
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(G6qHT2S(i2) ? "笨 " : "");
                    sb3.append(strUl9uLJUM);
                    string = sb3.toString();
                }
            }
            SupportEzdzcv6_65f9f5.whjgU(string, null, SupportA05t2pmh_da8547.ezDzCv6(G6qHT2S(i2) ? 4288332543L : 4288586928L), SupportBecsufue_41d3a8.kYyJL6z(11), null, SupportEquals_1a8804.LyrUgTu, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 1597824, 3120, 251818);
            SupportUhkhm3qdn_117c78 a9wpCYS3 = a9wpCYS;
            a9wpCYS3.VqSO4Lt(true);
            a9wpCYS3.VqSO4Lt(false);
            i2++;
            i = 1;
            r8 = 0;
            iMin = iMin;
            ag92vGOx1 = ag92vGOx1;
            r0 = a9wpCYS3;
        }
        r0.VqSO4Lt(i);
        r0.VqSO4Lt(r8);
    }

    public static final SupportWhjgu_4e0584 resolveSheetPrimaryLayer(Object obj, Object obj2, Object obj3) {
        SupportWhjgu_4e0584 wrzndvw = GKxeFnE;
        if (wrzndvw != null) {
            return wrzndvw;
        }
        try {
            ArrayList arrayListRsPcH7B = RsPcH7B(obj, obj2, obj3);
            int size = arrayListRsPcH7B.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayListRsPcH7B.get(i);
                i++;
                SupportWhjgu_4e0584 wrzndvw2 = (SupportWhjgu_4e0584) obj4;
                if (!GEi5BTC(wrzndvw2)) {
                    return wrzndvw2;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    public static final void sJLpDVHI(SupportF6rokew_505513 iNj0gv, Context context) {
        String str;
        long[] jArrYlnM712G;
        char c = 0;
        Context contextBt1LRXd93 = bt1LRXd93(context);
        if (!RgszFzzQd(iNj0gv) || iNj0gv == null) {
            qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Preset ini tidak memiliki efek" : "This preset has no effects");
            return;
        }
        ArrayList arrayListW0KhwPmH4 = w0KhwPmH4(iNj0gv.pCMOplmOO);
        SupportF6rokew_086466 vjwzdu = iNj0gv.pCMOplmOO;
        if ((vjwzdu != null ? vjwzdu.f6rOkeW : null) != null && (jArrYlnM712G = YlnM712G(iNj0gv, vjwzdu)) != null) {
            int size = arrayListW0KhwPmH4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListW0KhwPmH4.get(i);
                i++;
                Map map = OoSFfuaRsz;
                long j = jArrYlnM712G[c];
                long j2 = jArrYlnM712G[1];
                char c2 = c;
                long[] jArr = new long[2];
                jArr[c2] = j;
                jArr[1] = j2;
                map.put((SupportEquals_64d4a4) obj, jArr);
                c = c2;
            }
        }
        if (arrayListW0KhwPmH4.isEmpty()) {
            qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Preset ini tidak memiliki efek" : "This preset has no effects");
            return;
        }
        SupportEzdzcv6_111419.whjgU.setValue(arrayListW0KhwPmH4);
        sJLpDVHI = arrayListW0KhwPmH4;
        IIZXRTC = iNj0gv;
        GKq38MfC = UHRdfFZU.incrementAndGet();
        String str2 = iNj0gv.whjgU;
        if (str2 == null) {
            str2 = "Preset";
        } else {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "Preset";
            }
        }
        if (TsukiUiKit.GKq38MfC(null)) {
            str = "Disalin " + arrayListW0KhwPmH4.size() + " efek dari \"" + str2 + '\"';
        } else {
            str = "Copied " + arrayListW0KhwPmH4.size() + " effect(s) from \"" + str2 + '\"';
        }
        qjRIv9HEUI(contextBt1LRXd93, str);
    }

    public static ArrayList w0KhwPmH4(SupportF6rokew_086466 vjwzdu) {
        ArrayList arrayList = new ArrayList();
        List list = vjwzdu != null ? vjwzdu.l844Z : null;
        if (vjwzdu != null && list != null && !list.isEmpty()) {
            SupportWhjgu_4e0584 wrzndvw = vjwzdu.f6rOkeW;
            long j = wrzndvw != null ? wrzndvw.pCMOplmOO : 0L;
            long[] jArrZpsnwqfzIQ = ZpsnwqfzIQ(vjwzdu, Zzys6L4(RFChZNFOz));
            Map map = vjwzdu.ezDzCv6;
            Map map2 = vjwzdu.ul9uLJUM;
            for (Object obj : list) {
                SupportWhjgu_76cf8f hyAptSK = obj instanceof SupportWhjgu_76cf8f ? (SupportWhjgu_76cf8f) obj : null;
                if (hyAptSK != null) {
                    String str = "fx:" + hyAptSK.f6rOkeW + ':';
                    HashMap map3 = new HashMap();
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            if (key instanceof String) {
                                String str2 = (String) key;
                                if (SupportG6qht2s_f472d8.Zzys6L4(str2, str) && (value instanceof List)) {
                                    String strSubstring = str2.substring(str.length());
                                    SupportCgcjahsiim_3c7454.UHRdfFZU(strSubstring, "substring(...)");
                                    map3.put(strSubstring, new ArrayList((Collection) value));
                                }
                            }
                        }
                    }
                    HashMap map4 = new HashMap();
                    if (map2 != null) {
                        for (Map.Entry entry2 : map2.entrySet()) {
                            Object key2 = entry2.getKey();
                            Object value2 = entry2.getValue();
                            if ((key2 instanceof String) && value2 != null) {
                                String str3 = (String) key2;
                                if (SupportG6qht2s_f472d8.Zzys6L4(str3, str)) {
                                    String strSubstring2 = str3.substring(str.length());
                                    SupportCgcjahsiim_3c7454.UHRdfFZU(strSubstring2, "substring(...)");
                                    map4.put(strSubstring2, value2);
                                }
                            }
                        }
                    }
                    SupportEquals_64d4a4 v0cdyjqf = new SupportEquals_64d4a4(hyAptSK, map3, map4, j);
                    if (jArrZpsnwqfzIQ != null) {
                        OoSFfuaRsz.put(v0cdyjqf, new long[]{jArrZpsnwqfzIQ[0], jArrZpsnwqfzIQ[1]});
                    }
                    arrayList.add(v0cdyjqf);
                }
            }
        }
        return arrayList;
    }

    public static final long wMfnL4Ss(int i, boolean z) {
        if (!z) {
            return SupportAawjf6fh_53f22f.vnhhF08tq;
        }
        if (i != 1) {
            return i != 2 ? SupportA05t2pmh_da8547.ezDzCv6(4294111986L) : SupportAawjf6fh_53f22f.nccOKIk2y;
        }
        return SupportA05t2pmh_da8547.ezDzCv6(4287344895L);
    }

    public static Object wZxlcMa(WeakReference weakReference) {
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static WeakReference zGL562u6Vu(WeakReference weakReference, Object obj) {
        if (obj == null) {
            return weakReference;
        }
        return (weakReference == null || weakReference.get() != obj) ? new WeakReference(obj) : weakReference;
    }
}
