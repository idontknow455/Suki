package com.tsuki.mai.clipboard;

import android.R;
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
import androidx.compose.foundation.X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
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
import p000.A9wpCYS;
import p000.AXn6vn2N;
import p000.AbstractC0375dw;
import p000.Ag92vGOx1;
import p000.B0lTMJw2;
import p000.BiWD0;
import p000.BkYNKnkbrY;
import p000.BrWb7v;
import p000.C6pBenIi9E;
import p000.CLSlJ9DB;
import p000.CxQgzdqtu0;
import p000.DtCPkAhvHS;
import p000.FLGa5;
import p000.Fwi2yi;
import p000.G5BExk;
import p000.HZG6iE9;
import p000.HyAptSK;
import p000.INj0gv;
import p000.IZaiFaw;
import p000.J2BdU9Gt;
import p000.KugBpY4;
import p000.LeA3oG;
import p000.MxOrvpb7;
import p000.N1fObMQ;
import p000.NVU1I76T;
import p000.NhtWj;
import p000.OMGi4GY;
import p000.OeH2scV0n;
import p000.PKZt48;
import p000.QXMmNJcxw;
import p000.SLvc5Mh;
import p000.SOH0xex;
import p000.SpeIa36AK;
import p000.T4k3rRdcB;
import p000.T6lqm57d;
import p000.UkuYJhI;
import p000.Vc02bE4;
import p000.VflyhM;
import p000.WOEy44YKY;
import p000.XcKdE5p6S;
import p000.YEM40JkT;
import p000.YR5qZM;
import p000.YRGtOdXc;
import p000.YjJqHGCjcE;
import p000.ZSYDwg6;
import p000.aeKBw8qF;
import p000.an1;
import p000.bJR7u2Ab;
import p000.bcOBOeMNL;
import p000.bjmdpD0G;
import p000.bnwYWoiN;
import p000.cJB1w7ykp;
import p000.clnTCv2M;
import p000.d5fsFvv1S;
import p000.dLG4I;
import p000.dVzkvP7Oj;
import p000.de0C1i;
import p000.exqX7Ra;
import p000.ezV7IS3tL;
import p000.g414i4Hq;
import p000.iEnpeIr;
import p000.ib3rYY;
import p000.jAL4kp1Rj;
import p000.kDhNd;
import p000.kpF3wsvz;
import p000.ku1nCC8J;
import p000.kw71SC;
import p000.lIfAVD;
import p000.msyZfDThs;
import p000.nzA5YC;
import p000.oEHRlpc;
import p000.oL8HshFc;
import p000.oppTp4jub;
import p000.pE6DD;
import p000.pfq6gPyJW1;
import p000.qR9uKQjPj;
import p000.rMiNPd;
import p000.rfDOEE8y6;
import p000.s6jImW7A;
import p000.swMCD5Wa;
import p000.t5tKsKVF0;
import p000.tjvwl;
import p000.uJAF4F;
import p000.v0CDyjQf;
import p000.v9PYFr2V;
import p000.vJWZdu;
import p000.wGMl1V;
import p000.wMIEmhTEE;
import p000.wf0ukyY;
import p000.wiscaxPx;
import p000.wrznDVW;
import p000.wu3fxQOM;
import p000.xCKivj;
import p000.xIoW1C;
import p000.xxxBs8;
import p000.yBM7kIcsnv;

/* JADX INFO: loaded from: classes3.dex */
public final class TsukiPresetEffectsHelper {
    public static volatile WeakReference AY4abV8KV;
    public static volatile WeakReference BOGDUI4;
    public static volatile WeakReference C2fDXoB;
    public static volatile WeakReference CRPwd23C;
    public static volatile WeakReference Cr0pSiw;
    public static volatile WeakReference D2Mw5zmM3w;
    public static volatile PKZt48 DPcYq08IPM;
    public static volatile PKZt48 ETuViBV;
    public static volatile WeakReference Eifnlv2n9;
    public static volatile long G6qHT2S;
    public static volatile long GEi5BTC;
    public static volatile long GKq38MfC;
    public static volatile wrznDVW GKxeFnE;
    public static volatile WeakReference GNJJJSAf;
    public static volatile long HZICy9vz;
    public static volatile INj0gv IIZXRTC;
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
    public static volatile vJWZdu be1UVu8;
    public static volatile WeakReference bt1LRXd93;
    public static volatile long c3kDDFvK3;
    public static volatile WeakReference eOEaPtZyqZ;
    public static volatile WeakReference emFvAWc;
    public static volatile long f7PKgqLlb0;
    public static volatile WeakReference fm68OOAe1o;
    public static volatile Object hwGIq43;
    public static volatile PKZt48 i63tJ6yAP;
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
    public static volatile PKZt48 rOUFVIuq;
    public static volatile ArrayList sJLpDVHI;
    public static volatile WeakReference u9pA8XbcEc;
    public static volatile WeakReference uPiHExjl;
    public static volatile WeakReference ukVmpxg;
    public static volatile Object w0KhwPmH4;
    public static volatile boolean wMfnL4Ss;
    public static volatile long wZxlcMa;
    public static volatile WeakReference zGL562u6Vu;
    public static final Map CGCJaHsiIM = Collections.synchronizedMap(new WeakHashMap());
    public static final CxQgzdqtu0 gF9zmS4 = new CxQgzdqtu0();
    public static final AtomicLong UHRdfFZU = new AtomicLong(0);
    public static volatile boolean rebHBOT7M = true;
    public static final Map KFWzVXZUa = Collections.synchronizedMap(new WeakHashMap());
    public static final Map OoSFfuaRsz = Collections.synchronizedMap(new WeakHashMap());
    public static final Handler Zzys6L4 = new Handler(Looper.getMainLooper());
    public static final rfDOEE8y6 RsPcH7B = new rfDOEE8y6(1);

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
                View viewFindViewById = activity.getWindow().findViewById(R.id.content);
                ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
                if (viewGroup == null) {
                    return;
                }
                View viewFindViewWithTag = viewGroup.findViewWithTag("tsuki_kf_pct_badge");
                if (PreviewSyncController.VjuiSz15()) {
                    if (!(YRGtOdXc.UHRdfFZU != null)) {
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
                        rfDOEE8y6 rfdoee8y6 = RsPcH7B;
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

    public static void CGCJaHsiIM(Context context, OMGi4GY oMGi4GY) {
        de0C1i de0c1i;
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
                    clnTCv2M clntcv2m = qXMmNJcxwIAaOLnv.QVd7WzeM;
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

    public static final long DPcYq08IPM(wrznDVW wrzndvw, long j) {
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
                if (i2 >= 0 && i2 < arrayListKFWzVXZUa.size() && (str = ((wrznDVW) arrayListKFWzVXZUa.get(i2)).f6rOkeW) != null && !arrayListOoSFfuaRsz.isEmpty()) {
                    int size = arrayListOoSFfuaRsz.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayListOoSFfuaRsz.get(i3);
                        i3++;
                        if (str.equals(((wrznDVW) obj).f6rOkeW)) {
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

    public static boolean GEi5BTC(wrznDVW wrzndvw) {
        return (wrzndvw != null ? wrzndvw.ezDzCv6 : null) != null && "AUDIO".equalsIgnoreCase(wrzndvw.ezDzCv6.toString());
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e6  */
    public static final void GKq38MfC(Object obj, Object obj2) {
        Object value;
        Object value2;
        String str;
        qR9uKQjPj qr9ukqjpj;
        vJWZdu vjwzdu;
        YR5qZM yR5qZMWhjgU;
        Context contextBt1LRXd93 = bt1LRXd93((Context) wZxlcMa(ZpsnwqfzIQ));
        clnTCv2M clntcv2mPxhsHnMlN = pxhsHnMlN();
        try {
            value = NhtWj.whjgU.getValue();
            try {
                value2 = NhtWj.ezDzCv6.getValue();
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
                if (obj3 instanceof vJWZdu) {
                    vjwzdu = (vJWZdu) obj3;
                } else {
                    vjwzdu = null;
                }
            }
            try {
                yR5qZMWhjgU = NhtWj.whjgU();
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
        vJWZdu vjwzdu2 = be1UVu8;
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
        ku1nCC8J ku1ncc8j = (ku1nCC8J) wZxlcMa(J0iYPhGf3);
        if (ku1ncc8j == null) {
            ku1ncc8j = (ku1nCC8J) wZxlcMa(pxhsHnMlN);
        }
        ku1nCC8J ku1ncc8j2 = ku1ncc8j;
        t5tKsKVF0 t5tkskvf0 = (t5tKsKVF0) wZxlcMa(C2fDXoB);
        BiWD0 biWD0 = (BiWD0) wZxlcMa(fm68OOAe1o);
        N1fObMQ n1fObMQ = (N1fObMQ) wZxlcMa(qjRIv9HEUI);
        LeA3oG leA3oG = (LeA3oG) wZxlcMa(zGL562u6Vu);
        jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) wZxlcMa(u9pA8XbcEc);
        jAL4kp1Rj jal4kp1rj2 = (jAL4kp1Rj) wZxlcMa(jqjrZGi);
        jAL4kp1Rj jal4kp1rj3 = (jAL4kp1Rj) wZxlcMa(Eifnlv2n9);
        jAL4kp1Rj jal4kp1rj4 = (jAL4kp1Rj) wZxlcMa(QPThTOw6sp);
        jAL4kp1Rj jal4kp1rj5 = (jAL4kp1Rj) wZxlcMa(ppBVQ9981p);
        NVU1I76T nvu1i76t = (NVU1I76T) wZxlcMa(O8Gs9kc);
        de0C1i de0c1i = (de0C1i) wZxlcMa(CRPwd23C);
        VflyhM vflyhM = (VflyhM) wZxlcMa(D2Mw5zmM3w);
        de0C1i de0c1i2 = (de0C1i) wZxlcMa(uPiHExjl);
        xIoW1C xiow1c = (xIoW1C) wZxlcMa(ajHII7z);
        de0C1i de0c1i3 = (de0C1i) wZxlcMa(AY4abV8KV);
        jAL4kp1Rj jal4kp1rj6 = (jAL4kp1Rj) wZxlcMa(LhVq89Zz);
        HZG6iE9 hZG6iE9 = (HZG6iE9) wZxlcMa(Cr0pSiw);
        HZG6iE9 hZG6iE10 = (HZG6iE9) wZxlcMa(k6lkVKM);
        if (jal4kp1rj6 == null) {
            jal4kp1rj6 = jal4kp1rj;
        }
        if (jal4kp1rj == null) {
            jal4kp1rj = jal4kp1rj6;
        }
        if (ku1ncc8j2 == null || t5tkskvf0 == null || biWD0 == null || n1fObMQ == null || leA3oG == null || jal4kp1rj == null || jal4kp1rj2 == null || jal4kp1rj3 == null || jal4kp1rj4 == null || jal4kp1rj5 == null || nvu1i76t == null || de0c1i == null || vflyhM == null || de0c1i2 == null || xiow1c == null || de0c1i3 == null || hZG6iE9 == null || hZG6iE10 == null) {
            return;
        }
        uJAF4F ujaf4f = new uJAF4F(ku1ncc8j2, t5tkskvf0, biWD0, n1fObMQ, leA3oG, jal4kp1rj2, jal4kp1rj3, jal4kp1rj4, jal4kp1rj5);
        nzA5YC nza5yc = new nzA5YC(ku1ncc8j2, vflyhM, t5tkskvf0, biWD0, 0);
        Fwi2yi fwi2yi = new Fwi2yi(de0c1i2, ku1ncc8j2, de0c1i, xiow1c, nvu1i76t, RFChZNFOz, jal4kp1rj, hZG6iE9, hZG6iE10, de0c1i3, jal4kp1rj5, t5tkskvf0, biWD0, n1fObMQ, HZICy9vz, 0);
        ku1nCC8J ku1ncc8j3 = ku1ncc8j2;
        int i = 0;
        qR9uKQjPj qr9ukqjpj2 = new qR9uKQjPj(hashSetTmbWSdE2, false, zBe1UVu8);
        long jHFMOOd6dn = nvu1i76t.HFMOOd6dn();
        int size = arrayListOoSFfuaRsz.size();
        int i2 = 0;
        while (i < size) {
            String str2 = ((wrznDVW) arrayListOoSFfuaRsz.get(i)).f6rOkeW;
            if (str2 == null) {
                qr9ukqjpj = qr9ukqjpj2;
            } else {
                qr9ukqjpj = qr9ukqjpj2;
                g414i4Hq g414i4hqEzDzCv6 = lIfAVD.ezDzCv6(ujaf4f, (vJWZdu) arrayList.get(Math.min(i, arrayList.size() - 1)), null, new ArrayList(new BkYNKnkbrY(new String[]{str2})), qr9ukqjpj, jHFMOOd6dn, RFChZNFOz, nza5yc, fwi2yi, gF9zmS4);
                if (g414i4hqEzDzCv6 != null) {
                    ku1nCC8J ku1ncc8j4 = ku1ncc8j3;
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
        List listPQeTSVc = PQeTSVc(NhtWj.whjgU.getValue());
        if (listPQeTSVc.isEmpty()) {
            textView.setText(z ? "Papan klip efek kosong • Pilih layer atau preset lalu salin efeknya" : "Effects clipboard is empty • Copy effects from a layer or preset");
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
            HyAptSK hyAptSK = ((v0CDyjQf) listPQeTSVc.get(i)).f6rOkeW;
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
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) wZxlcMa(BOGDUI4);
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
                        long j3 = obj2 instanceof AXn6vn2N ? ((AXn6vn2N) obj2).AAWjF6fH : Long.MIN_VALUE;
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
        ku1nCC8J ku1ncc8j = (ku1nCC8J) wZxlcMa(J0iYPhGf3);
        if (ku1ncc8j != null) {
            int size = ku1ncc8j.size();
            for (int i = 0; i < size; i++) {
                Object obj = ku1ncc8j.get(i);
                wrznDVW wrzndvw = obj instanceof wrznDVW ? (wrznDVW) obj : null;
                if (wrzndvw != null && (str2 = wrzndvw.f6rOkeW) != null && !GEi5BTC(wrzndvw) && hashSet.add(str2)) {
                    arrayList.add(wrzndvw);
                }
            }
        }
        de0C1i de0c1i = (de0C1i) wZxlcMa(CRPwd23C);
        Object value = de0c1i != null ? de0c1i.getValue() : null;
        Map map = value instanceof Map ? (Map) value : null;
        if (map != null && (collectionValues = map.values()) != null) {
            for (Object obj2 : collectionValues) {
                wrznDVW wrzndvw2 = obj2 instanceof wrznDVW ? (wrznDVW) obj2 : null;
                if (wrzndvw2 != null && (str = wrzndvw2.f6rOkeW) != null && !GEi5BTC(wrzndvw2) && hashSet.add(str)) {
                    arrayList.add(wrzndvw2);
                }
            }
        }
        return arrayList;
    }

    public static final ArrayList OoSFfuaRsz() {
        bcOBOeMNL bcoboemnl;
        de0C1i de0c1i;
        ArrayList arrayList = new ArrayList();
        ku1nCC8J ku1ncc8j = (ku1nCC8J) wZxlcMa(pxhsHnMlN);
        if (ku1ncc8j != null && (bcoboemnl = (bcOBOeMNL) wZxlcMa(ukVmpxg)) != null && (de0c1i = (de0C1i) wZxlcMa(CRPwd23C)) != null) {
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
                    wrznDVW wrzndvw = (wrznDVW) obj;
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
            return ezV7IS3tL.VjuiSz15;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof v0CDyjQf) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static boolean Pklcmu2(INj0gv iNj0gv, Context context, boolean z) {
        Context contextBt1LRXd93 = bt1LRXd93(context);
        if (!RgszFzzQd(iNj0gv) || iNj0gv == null) {
            qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Preset ini tidak memiliki efek" : "This preset has no effects");
            return false;
        }
        QXMmNJcxw qXMmNJcxwIAaOLnv = iAaOLnv();
        if (!z || qXMmNJcxwIAaOLnv == null) {
            if (wZxlcMa(pxhsHnMlN) != null && wZxlcMa(J0iYPhGf3) != null && wZxlcMa(C2fDXoB) != null && wZxlcMa(fm68OOAe1o) != null && wZxlcMa(qjRIv9HEUI) != null && wZxlcMa(zGL562u6Vu) != null && wZxlcMa(O8Gs9kc) != null && wZxlcMa(ukVmpxg) != null && wZxlcMa(CRPwd23C) != null) {
                vJWZdu vjwzdu = iNj0gv.pCMOplmOO;
                Set setSingleton = Collections.singleton(oppTp4jub.LyrUgTu);
                SpeIa36AK.UHRdfFZU(setSingleton, "singleton(...)");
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
        Set setSingleton2 = Collections.singleton(oppTp4jub.LyrUgTu);
        boolean z2 = iNj0gv.ul9uLJUM;
        long j = iNj0gv.l844Z;
        long j2 = iNj0gv.UgSSdblux;
        long j3 = iNj0gv.HFMOOd6dn;
        vJWZdu vjwzdu2 = iNj0gv.pCMOplmOO;
        List list = iNj0gv.ADIKda;
        if (list == null) {
            list = ezV7IS3tL.VjuiSz15;
        }
        qXMmNJcxwIAaOLnv.invoke(new INj0gv(str2, str4, setSingleton2, z2, j, j2, j3, vjwzdu2, list, iNj0gv.AAWjF6fH));
        return true;
    }

    public static final boolean RgszFzzQd(INj0gv iNj0gv) {
        vJWZdu vjwzdu;
        List list;
        return (iNj0gv == null || (vjwzdu = iNj0gv.pCMOplmOO) == null || (list = vjwzdu.l844Z) == null || !(list.isEmpty() ^ true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    public static ArrayList RsPcH7B(Object obj, Object obj2, Object obj3) {
        List listBe1UVu8;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        try {
            if ((obj instanceof ku1nCC8J) && (obj2 instanceof bcOBOeMNL)) {
                listBe1UVu8 = G5BExk.VqSO4Lt((bcOBOeMNL) obj2, (ku1nCC8J) obj);
            } else {
                boolean z = obj2 instanceof bcOBOeMNL;
                ezV7IS3tL ezv7is3tl = ezV7IS3tL.VjuiSz15;
                if (z) {
                    Object value = ((bcOBOeMNL) obj2).getValue();
                    String str = value instanceof String ? (String) value : null;
                    if (str != null) {
                        listBe1UVu8 = YEM40JkT.be1UVu8(str);
                    } else {
                        listBe1UVu8 = ezv7is3tl;
                    }
                } else {
                    listBe1UVu8 = ezv7is3tl;
                }
            }
            if (listBe1UVu8 != null && !listBe1UVu8.isEmpty()) {
                de0C1i de0c1i = obj3 instanceof de0C1i ? (de0C1i) obj3 : null;
                Object value2 = de0c1i != null ? de0c1i.getValue() : null;
                Map map = value2 instanceof Map ? (Map) value2 : null;
                ku1nCC8J ku1ncc8j = (ku1nCC8J) wZxlcMa(J0iYPhGf3);
                for (Object obj4 : listBe1UVu8) {
                    String str2 = obj4 instanceof String ? (String) obj4 : null;
                    if (str2 != null && hashSet.add(str2)) {
                        Object obj5 = map != null ? map.get(str2) : null;
                        wrznDVW wrzndvw = obj5 instanceof wrznDVW ? (wrznDVW) obj5 : null;
                        if (wrzndvw == null && ku1ncc8j != null) {
                            int size = ku1ncc8j.size();
                            for (int i = 0; i < size; i++) {
                                Object obj6 = ku1ncc8j.get(i);
                                wrznDVW wrzndvw2 = obj6 instanceof wrznDVW ? (wrznDVW) obj6 : null;
                                if (wrzndvw2 != null && SpeIa36AK.GNJJJSAf(wrzndvw2.f6rOkeW, str2)) {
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
        oppTp4jub opptp4jub;
        HashSet hashSet = new HashSet();
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            for (Object obj2 : list) {
                if (obj2 instanceof UkuYJhI) {
                    UkuYJhI ukuYJhI = (UkuYJhI) obj2;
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
        ku1nCC8J ku1ncc8j = (ku1nCC8J) wZxlcMa(pxhsHnMlN);
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) wZxlcMa(ukVmpxg);
        de0C1i de0c1i = (de0C1i) wZxlcMa(CRPwd23C);
        BiWD0 biWD0 = (BiWD0) wZxlcMa(fm68OOAe1o);
        N1fObMQ n1fObMQ = (N1fObMQ) wZxlcMa(qjRIv9HEUI);
        LeA3oG leA3oG = (LeA3oG) wZxlcMa(zGL562u6Vu);
        jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) wZxlcMa(u9pA8XbcEc);
        jAL4kp1Rj jal4kp1rj2 = (jAL4kp1Rj) wZxlcMa(jqjrZGi);
        jAL4kp1Rj jal4kp1rj3 = (jAL4kp1Rj) wZxlcMa(Eifnlv2n9);
        jAL4kp1Rj jal4kp1rj4 = (jAL4kp1Rj) wZxlcMa(QPThTOw6sp);
        jAL4kp1Rj jal4kp1rj5 = (jAL4kp1Rj) wZxlcMa(ppBVQ9981p);
        jAL4kp1Rj jal4kp1rj6 = (jAL4kp1Rj) wZxlcMa(eOEaPtZyqZ);
        jAL4kp1Rj jal4kp1rj7 = (jAL4kp1Rj) wZxlcMa(miqxwOzS0);
        t5tKsKVF0 t5tkskvf0 = (t5tKsKVF0) wZxlcMa(C2fDXoB);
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
            wrznDVW wrzndvw = (wrznDVW) arrayListOoSFfuaRsz.get(i2);
            size = size;
            vJWZdu vjwzduCuyukJgsw = G5BExk.cuyukJgsw(biWD0, n1fObMQ, leA3oG, jal4kp1rj, jal4kp1rj2, jal4kp1rj3, jal4kp1rj4, jal4kp1rj5, jal4kp1rj6, jal4kp1rj7, t5tkskvf0, wrzndvw);
            i2++;
            if (vjwzduCuyukJgsw != null) {
                BiWD0 biWD1 = biWD0;
                N1fObMQ n1fObMQ2 = n1fObMQ;
                long j = jZzys6L4;
                KFWzVXZUa.put(vjwzduCuyukJgsw, new long[]{wrzndvw.pCMOplmOO, DPcYq08IPM(wrzndvw, jZzys6L4)});
                arrayList.add(vjwzduCuyukJgsw);
                if (hashSetTmbWSdE.contains(oppTp4jub.LyrUgTu)) {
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
            strHwGIq43 = hwGIq43(obj2, (wrznDVW) arrayListOoSFfuaRsz.get(0));
        }
        be1UVu8 = (vJWZdu) arrayList.get(i);
        PQeTSVc = arrayList;
        TmbWSdE = hashSetTmbWSdE;
        rebHBOT7M = zBe1UVu8;
        c3kDDFvK3 = UHRdfFZU.incrementAndGet();
        if (hashSetTmbWSdE.contains(oppTp4jub.LyrUgTu) && !arrayList2.isEmpty()) {
            try {
                NhtWj.whjgU.setValue(arrayList2);
                sJLpDVHI = null;
                IIZXRTC = null;
            } catch (Throwable unused) {
            }
        }
        try {
            hwGIq43 = NhtWj.ezDzCv6.getValue();
            w0KhwPmH4 = NhtWj.whjgU.getValue();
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
        Object value = NhtWj.whjgU.getValue();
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
    public static long[] YlnM712G(INj0gv iNj0gv, vJWZdu vjwzdu) {
        wrznDVW wrzndvw;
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

    public static long[] ZpsnwqfzIQ(vJWZdu vjwzdu, long j) {
        if (vjwzdu == null) {
            return null;
        }
        Map map = KFWzVXZUa;
        long[] jArr = (long[]) map.get(vjwzdu);
        if (jArr != null && jArr.length >= 2 && jArr[1] > jArr[0]) {
            return jArr;
        }
        wrznDVW wrzndvw = vjwzdu.f6rOkeW;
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
            wrznDVW wrzndvw = (wrznDVW) obj;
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
        double dCGCJaHsiIM = YEM40JkT.CGCJaHsiIM(((j - j2) * 100.0d) / j4, 0.0d, 100.0d) * 10.0d;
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
        if (SpeIa36AK.GNJJJSAf(Looper.myLooper(), Looper.getMainLooper())) {
            C2fDXoB(string);
        } else {
            Zzys6L4.post(new cJB1w7ykp(string, 0));
        }
    }

    public static boolean be1UVu8(Object obj, boolean z) {
        de0C1i de0c1i = obj instanceof de0C1i ? (de0C1i) obj : null;
        Object value = de0c1i != null ? de0c1i.getValue() : null;
        Boolean bool = value instanceof Boolean ? (Boolean) value : null;
        return bool != null ? bool.booleanValue() : z;
    }

    public static final void beginEffectClipMapping(String str, Object obj, long j) {
        if (SpeIa36AK.GNJJJSAf(str, "__preset__")) {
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
        wrznDVW wrzndvwRebHBOT7M = rebHBOT7M(str);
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
        if (jArr == null && (obj instanceof v0CDyjQf)) {
            v0CDyjQf v0cdyjqf = (v0CDyjQf) obj;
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
        vJWZdu vjwzdu = obj instanceof vJWZdu ? (vJWZdu) obj : null;
        wrznDVW wrzndvw = obj2 instanceof wrznDVW ? (wrznDVW) obj2 : null;
        if (vjwzdu == null || wrzndvw == null) {
            wMfnL4Ss = false;
            return;
        }
        if (SpeIa36AK.GNJJJSAf(wrzndvw.f6rOkeW, "__preset__")) {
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
        if (obj instanceof ku1nCC8J) {
            pxhsHnMlN = zGL562u6Vu(pxhsHnMlN, obj);
        }
        if (obj2 instanceof bcOBOeMNL) {
            ukVmpxg = zGL562u6Vu(ukVmpxg, obj2);
        }
        if (obj3 instanceof de0C1i) {
            CRPwd23C = zGL562u6Vu(CRPwd23C, obj3);
        }
    }

    public static final void bindEffectEditorLayer(Object obj, long j) {
        if (obj instanceof wrznDVW) {
            YlnM712G = zGL562u6Vu(YlnM712G, obj);
        }
        if (1 > j || j >= 4611686018427387903L) {
            return;
        }
        wZxlcMa = j;
    }

    public static final void bindPresetMenu(Object obj, Object obj2) {
        if (obj == null || !(obj2 instanceof INj0gv)) {
            return;
        }
        CGCJaHsiIM.put(obj, obj2);
    }

    public static final void bindSheetCoreA(Context context, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        if (context != null) {
            ZpsnwqfzIQ = zGL562u6Vu(ZpsnwqfzIQ, context);
            GNJJJSAf = zGL562u6Vu(GNJJJSAf, context);
        }
        if (obj instanceof ku1nCC8J) {
            pxhsHnMlN = zGL562u6Vu(pxhsHnMlN, obj);
        }
        if (obj2 instanceof t5tKsKVF0) {
            C2fDXoB = zGL562u6Vu(C2fDXoB, obj2);
        }
        if (obj3 instanceof BiWD0) {
            fm68OOAe1o = zGL562u6Vu(fm68OOAe1o, obj3);
        }
        if (obj4 instanceof N1fObMQ) {
            qjRIv9HEUI = zGL562u6Vu(qjRIv9HEUI, obj4);
        }
        if (obj5 instanceof LeA3oG) {
            zGL562u6Vu = zGL562u6Vu(zGL562u6Vu, obj5);
        }
        if (obj6 instanceof jAL4kp1Rj) {
            u9pA8XbcEc = zGL562u6Vu(u9pA8XbcEc, obj6);
        }
        if (obj7 instanceof jAL4kp1Rj) {
            jqjrZGi = zGL562u6Vu(jqjrZGi, obj7);
        }
        if (obj8 instanceof jAL4kp1Rj) {
            Eifnlv2n9 = zGL562u6Vu(Eifnlv2n9, obj8);
        }
        if (obj9 instanceof jAL4kp1Rj) {
            QPThTOw6sp = zGL562u6Vu(QPThTOw6sp, obj9);
        }
        if (obj10 instanceof jAL4kp1Rj) {
            ppBVQ9981p = zGL562u6Vu(ppBVQ9981p, obj10);
        }
    }

    public static final void bindSheetCoreB(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        if (obj instanceof jAL4kp1Rj) {
            eOEaPtZyqZ = zGL562u6Vu(eOEaPtZyqZ, obj);
        }
        if (obj2 instanceof jAL4kp1Rj) {
            miqxwOzS0 = zGL562u6Vu(miqxwOzS0, obj2);
        }
        if (obj3 instanceof NVU1I76T) {
            O8Gs9kc = zGL562u6Vu(O8Gs9kc, obj3);
        }
        if (obj5 instanceof clnTCv2M) {
            emFvAWc = zGL562u6Vu(emFvAWc, obj5);
        }
        if (obj6 instanceof bcOBOeMNL) {
            BOGDUI4 = zGL562u6Vu(BOGDUI4, obj6);
        }
        if (obj7 instanceof bcOBOeMNL) {
            ukVmpxg = zGL562u6Vu(ukVmpxg, obj7);
        }
        if (obj8 instanceof de0C1i) {
            CRPwd23C = zGL562u6Vu(CRPwd23C, obj8);
        }
    }

    public static final void bindSheetMtLayers(Object obj) {
        if (obj instanceof ku1nCC8J) {
            J0iYPhGf3 = zGL562u6Vu(J0iYPhGf3, obj);
        }
    }

    public static final void bindSheetPasteExtras(long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, long j2) {
        RFChZNFOz = j;
        HZICy9vz = j2;
        if (obj instanceof VflyhM) {
            D2Mw5zmM3w = zGL562u6Vu(D2Mw5zmM3w, obj);
        }
        if (obj2 instanceof de0C1i) {
            uPiHExjl = zGL562u6Vu(uPiHExjl, obj2);
        }
        if (obj3 instanceof xIoW1C) {
            ajHII7z = zGL562u6Vu(ajHII7z, obj3);
        }
        if (obj4 instanceof de0C1i) {
            AY4abV8KV = zGL562u6Vu(AY4abV8KV, obj4);
        }
        if (obj5 instanceof jAL4kp1Rj) {
            LhVq89Zz = zGL562u6Vu(LhVq89Zz, obj5);
        }
        if (obj6 instanceof HZG6iE9) {
            Cr0pSiw = zGL562u6Vu(Cr0pSiw, obj6);
        }
        if (obj7 instanceof HZG6iE9) {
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
        bcOBOeMNL bcoboemnl;
        String str;
        wrznDVW wrzndvw;
        String str2;
        ku1nCC8J ku1ncc8j = (ku1nCC8J) wZxlcMa(pxhsHnMlN);
        if (ku1ncc8j == null || (bcoboemnl = (bcOBOeMNL) wZxlcMa(ukVmpxg)) == null) {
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
            String str3 = ((wrznDVW) obj).f6rOkeW;
            if (str3 != null && !arrayList.contains(str3)) {
                arrayList.add(str3);
            }
        }
        if (i != 0) {
            int i3 = i - 1;
            if (i3 < 0 || i3 >= arrayListKFWzVXZUa.size() || (str = ((wrznDVW) arrayListKFWzVXZUa.get(i3)).f6rOkeW) == null) {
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
                String str4 = ((wrznDVW) obj2).f6rOkeW;
                if (str4 != null) {
                    arrayList.add(str4);
                }
            }
        } else {
            String str5 = (String) B0lTMJw2.UycxZ1sk(arrayList);
            if (str5 == null) {
                str5 = ((wrznDVW) arrayListKFWzVXZUa.get(0)).f6rOkeW;
            }
            arrayList.clear();
            if (str5 != null) {
                arrayList.add(str5);
            }
        }
        if (arrayList.isEmpty() && (wrzndvw = (wrznDVW) B0lTMJw2.UycxZ1sk(arrayListKFWzVXZUa)) != null && (str2 = wrzndvw.f6rOkeW) != null) {
            arrayList.add(str2);
        }
        try {
            ku1ncc8j.clear();
            if (arrayList.size() > 1) {
                YEM40JkT.VjuiSz15(ku1ncc8j).addAll(arrayList);
            }
            bcoboemnl.setValue(arrayList.get(0));
        } catch (Throwable unused) {
        }
    }

    public static final OeH2scV0n createMenuCopyEffectsAction(Object obj) {
        return new KugBpY4(obj);
    }

    public static final OeH2scV0n createMenuPasteEffectsAction(Object obj) {
        return new bJR7u2Ab(obj);
    }

    public static final dLG4I createSheetAnimatedToggle(Object obj) {
        return new C6pBenIi9E(obj);
    }

    public static final void endLayerKeyframeMapping() {
        oS1pctgTVU = null;
        wMfnL4Ss = false;
        b41aE3Xw6x = false;
    }

    public static boolean f7PKgqLlb0(vJWZdu vjwzdu, YR5qZM yR5qZM, Set set, boolean z, Context context, clnTCv2M clntcv2m) {
        String strMtIxntIl;
        int i;
        String str;
        String str2;
        wrznDVW wrzndvw;
        String str3;
        if ((vjwzdu != null || yR5qZM != null) && !set.isEmpty()) {
            ku1nCC8J ku1ncc8j = (ku1nCC8J) wZxlcMa(pxhsHnMlN);
            ku1nCC8J ku1ncc8j2 = (ku1nCC8J) wZxlcMa(J0iYPhGf3);
            ku1nCC8J ku1ncc8j3 = ku1ncc8j2 == null ? ku1ncc8j : ku1ncc8j2;
            t5tKsKVF0 t5tkskvf0 = (t5tKsKVF0) wZxlcMa(C2fDXoB);
            BiWD0 biWD0 = (BiWD0) wZxlcMa(fm68OOAe1o);
            N1fObMQ n1fObMQ = (N1fObMQ) wZxlcMa(qjRIv9HEUI);
            LeA3oG leA3oG = (LeA3oG) wZxlcMa(zGL562u6Vu);
            jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) wZxlcMa(u9pA8XbcEc);
            jAL4kp1Rj jal4kp1rj2 = (jAL4kp1Rj) wZxlcMa(jqjrZGi);
            jAL4kp1Rj jal4kp1rj3 = (jAL4kp1Rj) wZxlcMa(Eifnlv2n9);
            jAL4kp1Rj jal4kp1rj4 = (jAL4kp1Rj) wZxlcMa(QPThTOw6sp);
            jAL4kp1Rj jal4kp1rj5 = (jAL4kp1Rj) wZxlcMa(ppBVQ9981p);
            NVU1I76T nvu1i76t = (NVU1I76T) wZxlcMa(O8Gs9kc);
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) wZxlcMa(ukVmpxg);
            de0C1i de0c1i = (de0C1i) wZxlcMa(CRPwd23C);
            VflyhM vflyhM = (VflyhM) wZxlcMa(D2Mw5zmM3w);
            de0C1i de0c1i2 = (de0C1i) wZxlcMa(uPiHExjl);
            xIoW1C xiow1c = (xIoW1C) wZxlcMa(ajHII7z);
            de0C1i de0c1i3 = (de0C1i) wZxlcMa(AY4abV8KV);
            jAL4kp1Rj jal4kp1rj6 = (jAL4kp1Rj) wZxlcMa(LhVq89Zz);
            HZG6iE9 hZG6iE9 = (HZG6iE9) wZxlcMa(Cr0pSiw);
            HZG6iE9 hZG6iE10 = (HZG6iE9) wZxlcMa(k6lkVKM);
            if (jal4kp1rj6 == null) {
                jal4kp1rj6 = jal4kp1rj;
            }
            jAL4kp1Rj jal4kp1rj7 = jal4kp1rj == null ? jal4kp1rj6 : jal4kp1rj;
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
                            if (lIfAVD.yzolvGg((oppTp4jub) it.next(), vjwzdu, yR5qZM, arrayListV0e67C, leA3oG) != null && (i2 = i2 + 1) < 0) {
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
                        wrznDVW wrzndvw2 = obj instanceof wrznDVW ? (wrznDVW) obj : null;
                        if (wrzndvw2 != null && (str3 = wrzndvw2.f6rOkeW) != null) {
                            arrayList.add(str3);
                            map.put(str3, wrzndvw2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ku1nCC8J ku1ncc8j4 = ku1ncc8j3;
                        g414i4Hq g414i4hqEzDzCv6 = lIfAVD.ezDzCv6(new uJAF4F(ku1ncc8j3, t5tkskvf0, biWD0, n1fObMQ, leA3oG, jal4kp1rj2, jal4kp1rj3, jal4kp1rj4, jal4kp1rj5), vjwzdu, yR5qZM, arrayList, new qR9uKQjPj(set, false, z), nvu1i76t.HFMOOd6dn(), RFChZNFOz, new nzA5YC(ku1ncc8j3, vflyhM, t5tkskvf0, biWD0, 0), new Fwi2yi(de0c1i2, ku1ncc8j4, de0c1i, xiow1c, nvu1i76t, RFChZNFOz, jal4kp1rj7, hZG6iE9, hZG6iE10, de0c1i3, jal4kp1rj5, t5tkskvf0, biWD0, n1fObMQ, HZICy9vz, 0), gF9zmS4);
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
                                String strUl9uLJUM = (str4 == null || (wrzndvw = (wrznDVW) map.get(str4)) == null) ? null : pE6DD.ul9uLJUM(wrzndvw);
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
        INj0gv iNj0gv;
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
            textView2.setText("✕");
            textView2.setTextColor(-7303024);
            textView2.setTextSize(15.0f);
            textView2.setGravity(17);
            textView2.setBackground(TsukiUiKit.VjuiSz15(-15461356, -14540254));
            textView2.setOnClickListener(new J2BdU9Gt(dialog, 2));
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
            OMGi4GY oMGi4GY = new OMGi4GY(textView3, zGKq38MfC, textViewCGCJaHsiIM, 0);
            oMGi4GY.run();
            textViewGF9zmS4.setOnClickListener(new YjJqHGCjcE(1, contextBt1LRXd93, oMGi4GY));
            textViewCGCJaHsiIM.setOnClickListener(new YjJqHGCjcE(2, contextBt1LRXd93, dialog));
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
                WOEy44YKY wOEy44YKY = oEHRlpc.ezDzCv6;
                Object value = wOEy44YKY != null ? wOEy44YKY.getValue() : null;
                List list2 = value instanceof List ? (List) value : null;
                if (list2 != null) {
                    for (Object obj : list2) {
                        if ((obj instanceof INj0gv) && RgszFzzQd((INj0gv) obj)) {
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
                    INj0gv iNj0gv2 = (INj0gv) arrayList.get(i);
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
                    vJWZdu vjwzdu = iNj0gv2.pCMOplmOO;
                    int size2 = (vjwzdu == null || (list = vjwzdu.l844Z) == null) ? 0 : list.size();
                    StringBuilder sb = new StringBuilder();
                    sb.append(size2);
                    sb.append(z ? " efek" : " fx");
                    List list3 = iNj0gv2.ADIKda;
                    if (list3 == null || list3.isEmpty()) {
                        iNj0gv = iNj0gv2;
                    } else {
                        sb.append(" • ");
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
                    INj0gv iNj0gv3 = iNj0gv;
                    int i5 = iUHRdfFZU6;
                    TextView textViewGF9zmS5 = TsukiUiKit.gF9zmS4(contextBt1LRXd93, displayMetrics, z ? "Salin" : "Copy", "Copy", 34.0f, 8.0f);
                    textViewGF9zmS5.setTextSize(2, 12.0f);
                    textViewGF9zmS5.setMinimumWidth(iUHRdfFZU8);
                    textViewGF9zmS5.setMinWidth(iUHRdfFZU8);
                    textViewGF9zmS5.setPadding(iUHRdfFZU7, 0, iUHRdfFZU7, 0);
                    textViewGF9zmS5.setOnClickListener(new pfq6gPyJW1(iNj0gv3, contextBt1LRXd93, oMGi4GY, 0));
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams6.rightMargin = TsukiUiKit.UHRdfFZU(displayMetrics, 6.0f);
                    linearLayout6.addView(textViewGF9zmS5, layoutParams6);
                    TextView textViewCGCJaHsiIM2 = TsukiUiKit.CGCJaHsiIM(contextBt1LRXd93, displayMetrics, z ? "Tempel" : "Paste", "Paste", 34.0f, 8.0f);
                    textViewCGCJaHsiIM2.setTextSize(2, 12.0f);
                    textViewCGCJaHsiIM2.setMinimumWidth(iUHRdfFZU8);
                    textViewCGCJaHsiIM2.setMinWidth(iUHRdfFZU8);
                    textViewCGCJaHsiIM2.setPadding(iUHRdfFZU7, 0, iUHRdfFZU7, 0);
                    textViewCGCJaHsiIM2.setOnClickListener(new pfq6gPyJW1(iNj0gv3, contextBt1LRXd93, dialog, 1));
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
                layoutParams8.height = SpeIa36AK.DPcYq08IPM(displayMetrics.heightPixels * (z2 ? 0.36f : 0.42f));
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
        if (obj instanceof bcOBOeMNL) {
            try {
                ((bcOBOeMNL) obj).setValue(Boolean.FALSE);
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
        clnTCv2M clntcv2m = obj4 instanceof clnTCv2M ? (clnTCv2M) obj4 : null;
        try {
            ArrayList arrayListRsPcH7B = RsPcH7B(obj, obj2, obj3);
            if (!arrayListRsPcH7B.isEmpty()) {
                if (!arrayListRsPcH7B.isEmpty()) {
                    int size = arrayListRsPcH7B.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayListRsPcH7B.get(i);
                        i++;
                        if (!GEi5BTC((wrznDVW) obj5)) {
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
            String str = ((wrznDVW) obj).f6rOkeW;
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
        return RgszFzzQd((INj0gv) CGCJaHsiIM.get(obj));
    }

    public static String hwGIq43(Object obj, wrznDVW wrzndvw) {
        de0C1i de0c1i = obj instanceof de0C1i ? (de0C1i) obj : null;
        Object value = de0c1i != null ? de0c1i.getValue() : null;
        String str = value instanceof String ? (String) value : null;
        if (str != null && !DtCPkAhvHS.rGbTXx59A(str)) {
            return DtCPkAhvHS.YlnM712G(str).toString();
        }
        String strUl9uLJUM = wrzndvw != null ? pE6DD.ul9uLJUM(wrzndvw) : null;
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
        boolean z = obj instanceof oppTp4jub;
        if (z && (obj2 instanceof vJWZdu) && dVzkvP7Oj.whjgU((oppTp4jub) obj, (vJWZdu) obj2)) {
            return true;
        }
        oppTp4jub opptp4jub = z ? (oppTp4jub) obj : null;
        if (opptp4jub == null) {
            return false;
        }
        ArrayList arrayListOoSFfuaRsz = OoSFfuaRsz();
        LeA3oG leA3oG = (LeA3oG) wZxlcMa(zGL562u6Vu);
        int size = arrayListOoSFfuaRsz.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListOoSFfuaRsz.get(i);
            i++;
            wrznDVW wrzndvw = (wrznDVW) obj3;
            String str = wrzndvw.f6rOkeW;
            if (str != null && !GEi5BTC(wrzndvw) && lIfAVD.f6rOkeW(opptp4jub, wrzndvw)) {
                if (opptp4jub == oppTp4jub.LyrUgTu) {
                    if (leA3oG != null && (listUl9uLJUM = leA3oG.ul9uLJUM(str)) != null && (!listUl9uLJUM.isEmpty())) {
                        return true;
                    }
                    try {
                        if (!PQeTSVc(NhtWj.whjgU.getValue()).isEmpty()) {
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                } else if (opptp4jub == oppTp4jub.K9OlLG) {
                    List list2 = wrzndvw.wZgCypW;
                    if (list2 != null && !list2.isEmpty()) {
                        return true;
                    }
                } else if (opptp4jub == oppTp4jub.VqSO4Lt) {
                    ib3rYY ib3ryy = wrzndvw.K9OlLG;
                    if (ib3ryy != null && (list = ib3ryy.pCMOplmOO) != null && (!list.isEmpty())) {
                        return true;
                    }
                } else {
                    if (opptp4jub != oppTp4jub.qLct9R1Ik) {
                        return true;
                    }
                    rMiNPd rminpd = wrzndvw.ezDzCv6;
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
                return SpeIa36AK.KFWzVXZUa(YEM40JkT.CGCJaHsiIM((j - rGbTXx59A) / j3, 0.0d, 1.0d) * j4) + f7PKgqLlb0;
            }
        }
        return j + j2;
    }

    public static final long mapKeyframeTimestamp(long j, long j2) {
        if (wMfnL4Ss) {
            long j3 = RgszFzzQd - UycxZ1sk;
            long j4 = G6qHT2S - GEi5BTC;
            if (j3 > 0 && j4 > 0) {
                return SpeIa36AK.KFWzVXZUa(YEM40JkT.CGCJaHsiIM((j - UycxZ1sk) / j3, 0.0d, 1.0d) * j4) + GEi5BTC;
            }
        }
        return j + j2;
    }

    public static final void notifySheetClosed() {
        iAaOLnv = false;
    }

    public static void oNyrbkj3mb(xxxBs8 xxxbs8, PKZt48 pKZt48, long j, String str, long j2, OeH2scV0n oeH2scV0n, A9wpCYS a9wpCYS) {
        a9wpCYS.rinpGNjq6(1383689776);
        tjvwl tjvwlVarWhjgU = kw71SC.whjgU(10.0f);
        xxxBs8 xxxbs8HFMOOd6dn = X5PRUel.HFMOOd6dn(X5PRUel.whjgU(AbstractC0375dw.kYyJL6z(K1RHrz.pCMOplmOO(xxxbs8, 46.0f), tjvwlVarWhjgU), j, tjvwlVarWhjgU), true, str, new wiscaxPx(0), oeH2scV0n, 8);
        BrWb7v brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(MxOrvpb7.wZgCypW, false);
        int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SLvc5Mh sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
        xxxBs8 xxxbs8HnbcH = wMIEmhTEE.hnbcH(a9wpCYS, xxxbs8HFMOOd6dn);
        msyZfDThs.whjgU.getClass();
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(aeKBw8qF.whjgU);
        } else {
            a9wpCYS.tbvUv();
        }
        s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, brWb7vUl9uLJUM);
        s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS.w1oFEcp8 || !kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
            v9PYFr2V.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, aeKBw8qF.HFMOOd6dn);
        }
        s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, xxxbs8HnbcH);
        kDhNd.f6rOkeW(pKZt48, str, K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, 20.0f), j2, a9wpCYS, 384, 0);
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(false);
    }

    public static final long oS1pctgTVU(int i, boolean z) {
        if (!z) {
            return XcKdE5p6S.qLct9R1Ik;
        }
        if (i != 1) {
            return i != 2 ? an1.ezDzCv6(4280427042L) : XcKdE5p6S.LjzdkTaiR;
        }
        return an1.ezDzCv6(4280100927L);
    }

    public static final void onEffectClipCreated(Object obj, String str, long j) {
        wrznDVW wrzndvwRebHBOT7M;
        if ((obj instanceof v0CDyjQf) && (wrzndvwRebHBOT7M = rebHBOT7M(str)) != null) {
            long j2 = wrzndvwRebHBOT7M.pCMOplmOO;
            long jDPcYq08IPM = DPcYq08IPM(wrzndvwRebHBOT7M, RFChZNFOz);
            if (jDPcYq08IPM > j2) {
                OoSFfuaRsz.put(obj, new long[]{j2, jDPcYq08IPM});
            }
        }
    }

    public static final void onEffectKeyframeDragged(long j) {
        long jZzys6L4 = Zzys6L4(wZxlcMa > 0 ? wZxlcMa : RFChZNFOz);
        wrznDVW wrzndvw = (wrznDVW) wZxlcMa(YlnM712G);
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
        wrznDVW wrzndvw2 = (wrznDVW) arrayListOoSFfuaRsz.get(0);
        b41aE3Xw6x(j, wrzndvw2.pCMOplmOO, DPcYq08IPM(wrzndvw2, jZzys6L4));
    }

    public static final void onKeyframeDraggedRange(long j, Object obj) {
        if (obj instanceof wGMl1V) {
            wGMl1V wgml1v = (wGMl1V) obj;
            b41aE3Xw6x(j, wgml1v.ADIKda, wgml1v.AAWjF6fH);
        }
    }

    public static final void onPresetApplyStart(Object obj, Object obj2, boolean z) {
        if (z) {
            oS1pctgTVU = YlnM712G(obj instanceof INj0gv ? (INj0gv) obj : null, obj2 instanceof vJWZdu ? (vJWZdu) obj2 : null);
        } else {
            oS1pctgTVU = null;
            wMfnL4Ss = false;
        }
    }

    public static clnTCv2M pxhsHnMlN() {
        clnTCv2M clntcv2m = (clnTCv2M) wZxlcMa(emFvAWc);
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
            exqX7Ra.whjgU(contextBt1LRXd93, str, false);
        } catch (Throwable unused) {
        }
    }

    public static boolean rGbTXx59A(List list, Context context) {
        LeA3oG leA3oG;
        BiWD0 biWD0;
        N1fObMQ n1fObMQ;
        clnTCv2M clntcv2mPxhsHnMlN;
        ArrayList arrayListV0e67C;
        String str;
        String strMtIxntIl;
        de0C1i de0c1i;
        int i = 0;
        if (!list.isEmpty()) {
            QXMmNJcxw qXMmNJcxwIAaOLnv = iAaOLnv();
            if (qXMmNJcxwIAaOLnv == null || (leA3oG = qXMmNJcxwIAaOLnv.rGxYDgGQl) == null) {
                leA3oG = (LeA3oG) wZxlcMa(zGL562u6Vu);
            }
            LeA3oG leA3oG2 = leA3oG;
            if (qXMmNJcxwIAaOLnv == null || (biWD0 = qXMmNJcxwIAaOLnv.qLct9R1Ik) == null) {
                biWD0 = (BiWD0) wZxlcMa(fm68OOAe1o);
            }
            BiWD0 biWD1 = biWD0;
            if (qXMmNJcxwIAaOLnv == null || (n1fObMQ = qXMmNJcxwIAaOLnv.rj2oTU) == null) {
                n1fObMQ = (N1fObMQ) wZxlcMa(qjRIv9HEUI);
            }
            N1fObMQ n1fObMQ2 = n1fObMQ;
            if (qXMmNJcxwIAaOLnv == null || (clntcv2mPxhsHnMlN = qXMmNJcxwIAaOLnv.QVd7WzeM) == null) {
                clntcv2mPxhsHnMlN = pxhsHnMlN();
            }
            if (leA3oG2 != null && biWD1 != null && n1fObMQ2 != null) {
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                Object value = (qXMmNJcxwIAaOLnv == null || (de0c1i = qXMmNJcxwIAaOLnv.wZgCypW) == null) ? null : de0c1i.getValue();
                Map map2 = value instanceof Map ? (Map) value : null;
                if (qXMmNJcxwIAaOLnv == null || map2 == null) {
                    ku1nCC8J ku1ncc8j = (ku1nCC8J) wZxlcMa(pxhsHnMlN);
                    bcOBOeMNL bcoboemnl = (bcOBOeMNL) wZxlcMa(ukVmpxg);
                    de0C1i de0c1i2 = (de0C1i) wZxlcMa(CRPwd23C);
                    if (ku1ncc8j != null && bcoboemnl != null && de0c1i2 != null && (arrayListV0e67C = G5BExk.v0e67C(ku1ncc8j, bcoboemnl, de0c1i2)) != null) {
                        int size = arrayListV0e67C.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayListV0e67C.get(i2);
                            i2++;
                            wrznDVW wrzndvw = obj instanceof wrznDVW ? (wrznDVW) obj : null;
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
                                wrznDVW wrzndvw2 = obj3 instanceof wrznDVW ? (wrznDVW) obj3 : null;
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
                    wrznDVW wrzndvw3 = (wrznDVW) map.get(str2);
                    long j = wrzndvw3 != null ? wrzndvw3.pCMOplmOO : 0L;
                    List listUl9uLJUM = leA3oG2.ul9uLJUM(str2);
                    int size3 = listUl9uLJUM != null ? listUl9uLJUM.size() : i;
                    int size4 = list.size();
                    int i5 = i;
                    while (i5 < size4) {
                        v0CDyjQf v0cdyjqf = (v0CDyjQf) list.get(i5);
                        int i6 = i5;
                        Vc02bE4.NypfFTf(str2, v0cdyjqf, size3 + i6, leA3oG2, biWD1, n1fObMQ2, j - v0cdyjqf.ul9uLJUM, gF9zmS4);
                        i5 = i6 + 1;
                        size4 = size4;
                        i = i;
                        size2 = size2;
                    }
                    i3 = i4;
                }
                if (qXMmNJcxwIAaOLnv != null) {
                    try {
                        bcOBOeMNL bcoboemnl2 = qXMmNJcxwIAaOLnv.ADIKda;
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

    public static wrznDVW rebHBOT7M(String str) {
        if (str != null) {
            de0C1i de0c1i = (de0C1i) wZxlcMa(CRPwd23C);
            Object value = de0c1i != null ? de0c1i.getValue() : null;
            Map map = value instanceof Map ? (Map) value : null;
            Object obj = map != null ? map.get(str) : null;
            wrznDVW wrzndvw = obj instanceof wrznDVW ? (wrznDVW) obj : null;
            if (wrzndvw != null) {
                return wrzndvw;
            }
            ku1nCC8J ku1ncc8j = (ku1nCC8J) wZxlcMa(J0iYPhGf3);
            if (ku1ncc8j != null) {
                int size = ku1ncc8j.size();
                for (int i = 0; i < size; i++) {
                    Object obj2 = ku1ncc8j.get(i);
                    wrznDVW wrzndvw2 = obj2 instanceof wrznDVW ? (wrznDVW) obj2 : null;
                    if (wrzndvw2 != null && str.equals(wrzndvw2.f6rOkeW)) {
                        return wrzndvw2;
                    }
                }
            }
        }
        return null;
    }

    public static final vJWZdu recordAndNormalizePresetSnapshot(vJWZdu vjwzdu, wrznDVW wrzndvw) {
        if (vjwzdu != null && vjwzdu.f6rOkeW != null && wrzndvw != null) {
            try {
                long jDPcYq08IPM = DPcYq08IPM(wrzndvw, Zzys6L4(RFChZNFOz)) - wrzndvw.pCMOplmOO;
                if (jDPcYq08IPM > 0) {
                    wrznDVW wrzndvw2 = vjwzdu.f6rOkeW;
                    long j = wrzndvw2.pCMOplmOO;
                    long j2 = j + jDPcYq08IPM;
                    vJWZdu vjwzduF6rOkeW = wrzndvw2.ADIKda != j2 ? vJWZdu.f6rOkeW(vjwzdu, wrznDVW.whjgU(wrzndvw2, null, null, null, null, null, null, j, j2, null, null, false, false, false, null, null, null, null, null, false, null, 33554047), null, null, null, 4094) : vjwzdu;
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

    public static final void renderPresetTabHeaderEffectsChip(A9wpCYS a9wpCYS) {
        a9wpCYS.rinpGNjq6(1383689792);
        Object objQVd7WzeM = a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
        Context context = objQVd7WzeM instanceof Context ? (Context) objQVd7WzeM : null;
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        xxxBs8 xxxbs8KYyJL6z = AbstractC0375dw.kYyJL6z(K1RHrz.pCMOplmOO(ag92vGOx1, 32.0f), kw71SC.whjgU(16.0f));
        byte b = 0;
        wiscaxPx wiscaxpx = new wiscaxPx(0);
        if (context != null) {
            GNJJJSAf = new WeakReference(context);
        }
        xxxBs8 xxxbs8K9OlLG = androidx.compose.foundation.layout.X5PRUel.K9OlLG(X5PRUel.HFMOOd6dn(xxxbs8KYyJL6z, true, null, wiscaxpx, new bjmdpD0G(context), 10), 10.0f, 0.0f, 2);
        wf0ukyY wf0ukyyF6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new bnwYWoiN(3, b)), MxOrvpb7.O6GpiiET, a9wpCYS, 54);
        int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SLvc5Mh sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
        xxxBs8 xxxbs8HnbcH = wMIEmhTEE.hnbcH(a9wpCYS, xxxbs8K9OlLG);
        msyZfDThs.whjgU.getClass();
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(aeKBw8qF.whjgU);
        } else {
            a9wpCYS.tbvUv();
        }
        s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, wf0ukyyF6rOkeW);
        s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS.w1oFEcp8 || !kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
            v9PYFr2V.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, aeKBw8qF.HFMOOd6dn);
        }
        s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, xxxbs8HnbcH);
        xxxBs8 xxxbs8WZgCypW = K1RHrz.wZgCypW(ag92vGOx1, 14.0f);
        PKZt48 pKZt48WhjgU = rOUFVIuq;
        if (pKZt48WhjgU == null) {
            d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("TsukiEffects", 24.0f, 24.0f, 24.0f, 24.0f, FLGa5.HFMOOd6dn, 5, false, 96);
            T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.l844Z);
            oL8HshFc ol8hshfc = new oL8HshFc();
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
            d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
            pKZt48WhjgU = d5fsfvv1s.whjgU();
            rOUFVIuq = pKZt48WhjgU;
        }
        kDhNd.f6rOkeW(pKZt48WhjgU, null, xxxbs8WZgCypW, XcKdE5p6S.nxY6Wnl, a9wpCYS, 432, 0);
        SOH0xex.whjgU(TsukiUiKit.GKq38MfC(null) ? "Efek" : "Effects", null, XcKdE5p6S.nxY6Wnl, swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 1597824, 3072, 253866);
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(false);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0088  */
    public static final void renderSheetActionButtonsRow(xxxBs8 xxxbs8, Object obj, Object obj2, Object obj3, Object obj4, boolean z, A9wpCYS a9wpCYS) {
        boolean z2;
        float f;
        float f2;
        float f3;
        a9wpCYS.rinpGNjq6(1383689777);
        xxxBs8 xxxbs8UgSSdblux = K1RHrz.UgSSdblux(xxxbs8, 1.0f);
        wf0ukyY wf0ukyyF6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new bnwYWoiN(3, (byte) 0)), MxOrvpb7.O6GpiiET, a9wpCYS, 54);
        int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SLvc5Mh sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
        xxxBs8 xxxbs8HnbcH = wMIEmhTEE.hnbcH(a9wpCYS, xxxbs8UgSSdblux);
        msyZfDThs.whjgU.getClass();
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(aeKBw8qF.whjgU);
        } else {
            a9wpCYS.tbvUv();
        }
        s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, wf0ukyyF6rOkeW);
        s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS.w1oFEcp8 || !kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
            v9PYFr2V.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, aeKBw8qF.HFMOOd6dn);
        }
        s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, xxxbs8HnbcH);
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
        boolean z3 = !TmbWSdE(obj2).isEmpty();
        if (be1UVu8 != null) {
            z2 = true;
        } else {
            try {
                if (PQeTSVc(NhtWj.whjgU.getValue()).isEmpty()) {
                    try {
                        Object value = NhtWj.ezDzCv6.getValue();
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
        PKZt48 pKZt48WhjgU = ETuViBV;
        if (pKZt48WhjgU != null) {
            f = 19.0f;
        } else {
            d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("TsukiCopy", 24.0f, 24.0f, 24.0f, 24.0f, FLGa5.HFMOOd6dn, 5, false, 96);
            T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.l844Z);
            oL8HshFc ol8hshfc = new oL8HshFc();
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
            d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
            pKZt48WhjgU = d5fsfvv1s.whjgU();
            ETuViBV = pKZt48WhjgU;
        }
        float f4 = f;
        oNyrbkj3mb(layoutWeightElement, pKZt48WhjgU, oS1pctgTVU(0, z3), UycxZ1sk(0), wMfnL4Ss(0, z3), new iEnpeIr(obj2, obj3, obj4), a9wpCYS);
        PKZt48 pKZt48WhjgU2 = i63tJ6yAP;
        if (pKZt48WhjgU2 != null) {
            f2 = 7.0f;
            f3 = 17.0f;
        } else {
            d5fsFvv1S d5fsfvv1s2 = new d5fsFvv1S("TsukiPaste", 24.0f, 24.0f, 24.0f, 24.0f, FLGa5.HFMOOd6dn, 5, false, 96);
            T6lqm57d t6lqm57d2 = new T6lqm57d(FLGa5.l844Z);
            oL8HshFc ol8hshfc2 = new oL8HshFc();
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
            d5fsFvv1S.f6rOkeW(d5fsfvv1s2, ol8hshfc2.f6rOkeW, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
            pKZt48WhjgU2 = d5fsfvv1s2.whjgU();
            i63tJ6yAP = pKZt48WhjgU2;
        }
        float f5 = f3;
        oNyrbkj3mb(layoutWeightElement, pKZt48WhjgU2, oS1pctgTVU(1, z2), UycxZ1sk(1), wMfnL4Ss(1, z2), new T4k3rRdcB(obj2, obj4), a9wpCYS);
        PKZt48 pKZt48WhjgU3 = DPcYq08IPM;
        if (pKZt48WhjgU3 == null) {
            d5fsFvv1S d5fsfvv1s3 = new d5fsFvv1S("Filled.Save", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            T6lqm57d t6lqm57d3 = new T6lqm57d(FLGa5.whjgU);
            oL8HshFc ol8hshfc3 = new oL8HshFc();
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
            d5fsFvv1S.f6rOkeW(d5fsfvv1s3, ol8hshfc3.f6rOkeW, 0, t6lqm57d3, 1.0f, null, 1.0f, 0, 2, 1.0f);
            pKZt48WhjgU3 = d5fsfvv1s3.whjgU();
            DPcYq08IPM = pKZt48WhjgU3;
        }
        oNyrbkj3mb(layoutWeightElement, pKZt48WhjgU3, oS1pctgTVU(2, z), UycxZ1sk(2), wMfnL4Ss(2, z), new yBM7kIcsnv(obj2, z, obj, obj3, obj4), a9wpCYS);
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(false);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01c8  */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x01c8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [A9wpCYS] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r14v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public static final void renderSheetLayerPickerStrip(A9wpCYS a9wpCYS) {
        String string;
        String strUl9uLJUM;
        A9wpCYS a9wpCYS2 = a9wpCYS;
        ArrayList arrayListKFWzVXZUa = KFWzVXZUa();
        OoSFfuaRsz();
        int size = arrayListKFWzVXZUa.size();
        int i = 1;
        int iMax = size <= 1 ? Math.max(1, size) : size + 1;
        if (iMax <= 0) {
            return;
        }
        a9wpCYS2.rinpGNjq6(1383689744);
        Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
        xxxBs8 xxxbs8QLct9R1Ik = androidx.compose.foundation.layout.X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 14.0f, 0.0f, 14.0f, 8.0f, 2);
        ?? r8 = 0;
        wf0ukyY wf0ukyyF6rOkeW = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new bnwYWoiN(3, false ? 1 : 0)), MxOrvpb7.O6GpiiET, a9wpCYS2, 54);
        int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SLvc5Mh sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
        xxxBs8 xxxbs8HnbcH = wMIEmhTEE.hnbcH(a9wpCYS2, xxxbs8QLct9R1Ik);
        msyZfDThs.whjgU.getClass();
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(aeKBw8qF.whjgU);
        } else {
            a9wpCYS2.tbvUv();
        }
        s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, wf0ukyyF6rOkeW);
        s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, sLvc5MhYzolvGg);
        if (a9wpCYS2.w1oFEcp8 || !kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
            v9PYFr2V.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, aeKBw8qF.HFMOOd6dn);
        }
        s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, xxxbs8HnbcH);
        int iMin = Math.min(iMax, 5);
        int i2 = 0;
        ?? r0 = a9wpCYS2;
        while (i2 < iMin) {
            r0.rinpGNjq6(1383689760);
            tjvwl tjvwlVarWhjgU = kw71SC.whjgU(8.0f);
            xxxBs8 xxxbs8QVd7WzeM = androidx.compose.foundation.layout.X5PRUel.QVd7WzeM(X5PRUel.HFMOOd6dn(X5PRUel.whjgU(AbstractC0375dw.kYyJL6z(ag92vGOx1, tjvwlVarWhjgU), an1.ezDzCv6(G6qHT2S(i2) ? 4280432739L : 4280493356L), tjvwlVarWhjgU), true, null, new wiscaxPx(r8), new IZaiFaw(i2), 10), 10.0f, 5.0f);
            BrWb7v brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(MxOrvpb7.wZgCypW, r8);
            int iHashCode2 = Long.hashCode(r0.UhKhm3qDn);
            SLvc5Mh sLvc5MhYzolvGg2 = r0.yzolvGg();
            xxxBs8 xxxbs8HnbcH2 = wMIEmhTEE.hnbcH(r0, xxxbs8QVd7WzeM);
            r0.WfEYtijf();
            if (r0.w1oFEcp8) {
                r0.ETXmI(aeKBw8qF.whjgU);
            } else {
                r0.tbvUv();
            }
            s6jImW7A.qLct9R1Ik(r0, aeKBw8qF.UgSSdblux, brWb7vUl9uLJUM);
            s6jImW7A.qLct9R1Ik(r0, aeKBw8qF.l844Z, sLvc5MhYzolvGg2);
            if (r0.w1oFEcp8 || !kpF3wsvz.efpUr(r0.NypfFTf(), Integer.valueOf(iHashCode2))) {
                v9PYFr2V.rGxYDgGQl(iHashCode2, r0, iHashCode2, aeKBw8qF.HFMOOd6dn);
            }
            s6jImW7A.qLct9R1Ik(r0, aeKBw8qF.ul9uLJUM, xxxbs8HnbcH2);
            ArrayList arrayListKFWzVXZUa2 = KFWzVXZUa();
            ArrayList arrayListOoSFfuaRsz = OoSFfuaRsz();
            boolean zGKq38MfC = TsukiUiKit.GKq38MfC(null);
            if (arrayListKFWzVXZUa2.size() <= i) {
                wrznDVW wrzndvw = (wrznDVW) B0lTMJw2.UycxZ1sk(arrayListKFWzVXZUa2);
                strUl9uLJUM = wrzndvw != null ? pE6DD.ul9uLJUM(wrzndvw) : null;
                if (arrayListKFWzVXZUa2.isEmpty()) {
                    string = "✓ Layer";
                } else {
                    StringBuilder sb = new StringBuilder("✓ ");
                    if (strUl9uLJUM == null || strUl9uLJUM.length() == 0) {
                        strUl9uLJUM = "Layer 1";
                    }
                    sb.append(strUl9uLJUM);
                    string = sb.toString();
                }
            } else if (i2 == 0) {
                String str = arrayListOoSFfuaRsz.size() < arrayListKFWzVXZUa2.size() ? "" : "✓ ";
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
                    String strUl9uLJUM2 = pE6DD.ul9uLJUM((wrznDVW) arrayListKFWzVXZUa2.get(i3));
                    if (strUl9uLJUM2 == null) {
                        strUl9uLJUM = "Layer " + i2;
                    } else {
                        strUl9uLJUM = strUl9uLJUM2.length() > 0 ? strUl9uLJUM2 : null;
                        if (strUl9uLJUM == null) {
                            strUl9uLJUM = "Layer " + i2;
                        }
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(G6qHT2S(i2) ? "✓ " : "");
                    sb3.append(strUl9uLJUM);
                    string = sb3.toString();
                }
            }
            SOH0xex.whjgU(string, null, an1.ezDzCv6(G6qHT2S(i2) ? 4288332543L : 4288586928L), swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 1597824, 3120, 251818);
            A9wpCYS a9wpCYS3 = a9wpCYS;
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

    public static final wrznDVW resolveSheetPrimaryLayer(Object obj, Object obj2, Object obj3) {
        wrznDVW wrzndvw = GKxeFnE;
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
                wrznDVW wrzndvw2 = (wrznDVW) obj4;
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
    public static final void sJLpDVHI(INj0gv iNj0gv, Context context) {
        String str;
        long[] jArrYlnM712G;
        char c = 0;
        Context contextBt1LRXd93 = bt1LRXd93(context);
        if (!RgszFzzQd(iNj0gv) || iNj0gv == null) {
            qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Preset ini tidak memiliki efek" : "This preset has no effects");
            return;
        }
        ArrayList arrayListW0KhwPmH4 = w0KhwPmH4(iNj0gv.pCMOplmOO);
        vJWZdu vjwzdu = iNj0gv.pCMOplmOO;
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
                map.put((v0CDyjQf) obj, jArr);
                c = c2;
            }
        }
        if (arrayListW0KhwPmH4.isEmpty()) {
            qjRIv9HEUI(contextBt1LRXd93, TsukiUiKit.GKq38MfC(null) ? "Preset ini tidak memiliki efek" : "This preset has no effects");
            return;
        }
        NhtWj.whjgU.setValue(arrayListW0KhwPmH4);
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

    public static ArrayList w0KhwPmH4(vJWZdu vjwzdu) {
        ArrayList arrayList = new ArrayList();
        List list = vjwzdu != null ? vjwzdu.l844Z : null;
        if (vjwzdu != null && list != null && !list.isEmpty()) {
            wrznDVW wrzndvw = vjwzdu.f6rOkeW;
            long j = wrzndvw != null ? wrzndvw.pCMOplmOO : 0L;
            long[] jArrZpsnwqfzIQ = ZpsnwqfzIQ(vjwzdu, Zzys6L4(RFChZNFOz));
            Map map = vjwzdu.ezDzCv6;
            Map map2 = vjwzdu.ul9uLJUM;
            for (Object obj : list) {
                HyAptSK hyAptSK = obj instanceof HyAptSK ? (HyAptSK) obj : null;
                if (hyAptSK != null) {
                    String str = "fx:" + hyAptSK.f6rOkeW + ':';
                    HashMap map3 = new HashMap();
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            if (key instanceof String) {
                                String str2 = (String) key;
                                if (DtCPkAhvHS.Zzys6L4(str2, str) && (value instanceof List)) {
                                    String strSubstring = str2.substring(str.length());
                                    SpeIa36AK.UHRdfFZU(strSubstring, "substring(...)");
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
                                if (DtCPkAhvHS.Zzys6L4(str3, str)) {
                                    String strSubstring2 = str3.substring(str.length());
                                    SpeIa36AK.UHRdfFZU(strSubstring2, "substring(...)");
                                    map4.put(strSubstring2, value2);
                                }
                            }
                        }
                    }
                    v0CDyjQf v0cdyjqf = new v0CDyjQf(hyAptSK, map3, map4, j);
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
            return XcKdE5p6S.vnhhF08tq;
        }
        if (i != 1) {
            return i != 2 ? an1.ezDzCv6(4294111986L) : XcKdE5p6S.nccOKIk2y;
        }
        return an1.ezDzCv6(4287344895L);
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
