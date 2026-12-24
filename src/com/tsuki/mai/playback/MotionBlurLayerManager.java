package com.tsuki.mai.playback;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import support.RunnableTask_1abf78;
import support.SupportF6rokew_45c9ae;
import support.SupportG6qht2s_f472d8;
import p000.G5BExk;
import support.SupportAawjf6fh_b1c1dc;
import p000.JSgGb7;
import support.SupportUycxz1sk_15df10;
import support.SupportAddall_f52505;
import support.Support_4cf088;
import support.Support_7dc2da;
import support.SupportF6rokew_96768f;
import support.SupportCgcjahsiim_3c7454;
import support.SupportCgcjahsiim_c76828;
import support.SupportEtxmi_6b479a;
import support.Support_d4d68a;
import support.Support_e72be8;
import support.SupportGnjjjsaf_92e0c0;
import support.Support_420b48;
import support.SupportAawjf6fh_8b5e3d;
import support.SupportEquals_25b4e8;
import support.SupportAdikda_b88db5;
import support.SupportF6rokew_5b3fe0;
import support.SupportEtxmi_4a4f7d;
import support.Support_90958a;
import support.SupportAbtcvv_8e65ad;
import support.SupportF6rokew_1b93b2;
import support.ViewImpl_80df23;
import support.SupportEquals_a5ebd1;
import support.SupportCgcjahsiim_623f71;
import support.SupportA05t2pmh_a7e81a;
import support.SupportWhjgu_4e0584;
import support.SupportAawjf6fh_d3f392;
import support.SupportEquals_80e020;
import support.SupportClear_ffa0ef;

/* JADX INFO: loaded from: classes3.dex */
public final class MotionBlurLayerManager {
    public static WeakReference CGCJaHsiIM = null;
    public static WeakReference GNJJJSAf = null;
    public static WeakReference VjuiSz15 = null;
    public static volatile float gF9zmS4 = 180.0f;
    public static volatile SupportGnjjjsaf_92e0c0 sJLpDVHI;
    private static volatile int sLayerShutterHashCache;
    private static volatile boolean sLayerShutterHashValid;
    private static volatile int sLayerShutterHashVersion;
    public static final ConcurrentHashMap UHRdfFZU = new ConcurrentHashMap();
    public static final Object GKq38MfC = new Object();
    public static final WeakHashMap c3kDDFvK3 = new WeakHashMap();

    public static final boolean CGCJaHsiIM() {
        SupportAawjf6fh_d3f392 xuhrwx0hg;
        Support_90958a l9nrq9;
        ArrayList arrayListDPcYq08IPM = DPcYq08IPM();
        if (!arrayListDPcYq08IPM.isEmpty()) {
            try {
                WeakReference weakReference = GNJJJSAf;
                Set set = null;
                Object obj = (weakReference == null || (l9nrq9 = (Support_90958a) weakReference.get()) == null) ? null : l9nrq9.yzolvGg;
                SupportF6rokew_5b3fe0 jal4kp1rj = obj instanceof SupportF6rokew_5b3fe0 ? (SupportF6rokew_5b3fe0) obj : null;
                if (jal4kp1rj != null) {
                    if (arrayListDPcYq08IPM.isEmpty()) {
                        return true;
                    }
                    int size = arrayListDPcYq08IPM.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayListDPcYq08IPM.get(i);
                        i++;
                        if (!SupportCgcjahsiim_3c7454.GNJJJSAf(jal4kp1rj.get((String) obj2), Boolean.TRUE)) {
                        }
                    }
                    return true;
                }
                ViewImpl_80df23 qcmlacwnVjuiSz15 = PreRenderCacheManager.VjuiSz15();
                if (qcmlacwnVjuiSz15 != null && (xuhrwx0hg = qcmlacwnVjuiSz15.ezDzCv6) != null) {
                    set = xuhrwx0hg.VqSO4Lt;
                }
                if (set != null) {
                    if (arrayListDPcYq08IPM.isEmpty()) {
                        return true;
                    }
                    int size2 = arrayListDPcYq08IPM.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayListDPcYq08IPM.get(i2);
                        i2++;
                        if (!set.contains((String) obj3)) {
                        }
                    }
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static final ArrayList DPcYq08IPM() {
        Support_90958a l9nrq9;
        List listVqSO4Lt;
        ArrayList arrayList = new ArrayList();
        try {
            WeakReference weakReference = GNJJJSAf;
            if (weakReference != null && (l9nrq9 = (Support_90958a) weakReference.get()) != null) {
                Object obj = l9nrq9.QVd7WzeM;
                Support_d4d68a bcoboemnl = obj instanceof Support_d4d68a ? (Support_d4d68a) obj : null;
                if (bcoboemnl != null) {
                    Object obj2 = l9nrq9.AAWjF6fH;
                    SupportEtxmi_4a4f7d ku1ncc8j = obj2 instanceof SupportEtxmi_4a4f7d ? (SupportEtxmi_4a4f7d) obj2 : null;
                    if (ku1ncc8j != null && (listVqSO4Lt = G5BExk.VqSO4Lt(bcoboemnl, ku1ncc8j)) != null) {
                        for (Object obj3 : listVqSO4Lt) {
                            if ((obj3 instanceof String) && ((CharSequence) obj3).length() > 0 && !arrayList.contains(obj3)) {
                                arrayList.add(obj3);
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public static float G6qHT2S(Object obj, Support_4cf088 ndaDDcD) {
        SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43;
        float f = ndaDDcD != null ? ndaDDcD.GNJJJSAf : 0.0f;
        return (f > 0.0f || (xuhrwx0hgHwGIq43 = hwGIq43(obj)) == null) ? f : c3kDDFvK3(xuhrwx0hgHwGIq43.qLct9R1Ik);
    }

    public static final void GEi5BTC() {
        SupportAawjf6fh_d3f392 xuhrwx0hg;
        if (UHRdfFZU.isEmpty()) {
            try {
                ViewImpl_80df23 qcmlacwnVjuiSz15 = PreRenderCacheManager.VjuiSz15();
                if (qcmlacwnVjuiSz15 != null && (xuhrwx0hg = qcmlacwnVjuiSz15.ezDzCv6) != null) {
                    xuhrwx0hg.qLct9R1Ik = iAaOLnv();
                }
            } catch (Throwable unused) {
            }
            PreRenderCacheManager.GNJJJSAf();
            return;
        }
        try {
            ViewImpl_80df23 qcmlacwnVjuiSz16 = PreRenderCacheManager.VjuiSz15();
            SupportAawjf6fh_d3f392 xuhrwx0hg2 = qcmlacwnVjuiSz16 != null ? qcmlacwnVjuiSz16.ezDzCv6 : null;
            if (qcmlacwnVjuiSz16 != null && xuhrwx0hg2 != null) {
                float fIAaOLnv = iAaOLnv();
                Set setPQeTSVc = PQeTSVc(xuhrwx0hg2.K9OlLG, be1UVu8(xuhrwx0hg2.VqSO4Lt));
                float fIIZXRTC = IIZXRTC(setPQeTSVc, fIAaOLnv);
                xuhrwx0hg2.qLct9R1Ik = fIIZXRTC;
                Support_4cf088 ndaDDcDTmbWSdE = TmbWSdE(qcmlacwnVjuiSz16);
                bt1LRXd93(qcmlacwnVjuiSz16, fIAaOLnv, fIIZXRTC, ndaDDcDTmbWSdE != null ? ndaDDcDTmbWSdE.CGCJaHsiIM : xuhrwx0hg2.rinpGNjq6, setPQeTSVc);
                Support_7dc2da oeH2scV0n = qcmlacwnVjuiSz16.whjgU;
                if (oeH2scV0n != null) {
                    oeH2scV0n.f6rOkeW();
                }
            }
        } catch (Throwable unused2) {
        }
        PreRenderCacheManager.GNJJJSAf();
    }

    public static final void GKq38MfC(Object obj) {
        if (obj instanceof SupportF6rokew_5b3fe0) {
            CGCJaHsiIM = new WeakReference(obj);
        }
    }

    public static void GNJJJSAf(ArrayList arrayList, boolean z) {
        Support_90958a l9nrq9;
        if (arrayList.isEmpty()) {
            return;
        }
        int i = 0;
        try {
            WeakReference weakReference = GNJJJSAf;
            Object obj = (weakReference == null || (l9nrq9 = (Support_90958a) weakReference.get()) == null) ? null : l9nrq9.yzolvGg;
            Map map = (obj instanceof Map) && !(obj instanceof Support_e72be8) ? (Map) obj : null;
            if (map != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    map.put((String) obj2, Boolean.valueOf(z));
                }
            }
        } catch (Throwable unused) {
        }
        try {
            ViewImpl_80df23 qcmlacwnVjuiSz15 = PreRenderCacheManager.VjuiSz15();
            SupportAawjf6fh_d3f392 xuhrwx0hg = qcmlacwnVjuiSz15 != null ? qcmlacwnVjuiSz15.ezDzCv6 : null;
            if (xuhrwx0hg != null) {
                HashSet hashSet = new HashSet(be1UVu8(xuhrwx0hg.VqSO4Lt));
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    String str = (String) obj3;
                    if (str.length() != 0) {
                        if (z) {
                            hashSet.add(str);
                        } else {
                            hashSet.remove(str);
                        }
                    }
                }
                xuhrwx0hg.VqSO4Lt = hashSet;
            }
        } catch (Throwable unused2) {
        }
    }

    public static float IIZXRTC(Set set, float f) {
        float fC3kDDFvK3 = c3kDDFvK3(f);
        if (set == null || set.isEmpty()) {
            return fC3kDDFvK3;
        }
        Iterator it = set.iterator();
        float f2 = 0.0f;
        while (it.hasNext()) {
            String str = (String) it.next();
            Float f3 = (str == null || str.length() == 0) ? null : (Float) UHRdfFZU.get(str);
            float fFloatValue = f3 != null ? f3.floatValue() : c3kDDFvK3(fC3kDDFvK3);
            if (fFloatValue > f2) {
                f2 = fFloatValue;
            }
        }
        return f2;
    }

    public static boolean KFWzVXZUa(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
    }

    public static final boolean OoSFfuaRsz(String str) {
        SupportAawjf6fh_d3f392 xuhrwx0hg;
        Support_90958a l9nrq9;
        if (str == null) {
            return false;
        }
        Set set = null;
        try {
            WeakReference weakReference = CGCJaHsiIM;
            SupportF6rokew_5b3fe0 jal4kp1rj = weakReference != null ? (SupportF6rokew_5b3fe0) weakReference.get() : null;
            if (jal4kp1rj != null) {
                return SupportCgcjahsiim_3c7454.GNJJJSAf(jal4kp1rj.get(str), Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
        try {
            WeakReference weakReference2 = GNJJJSAf;
            Object obj = (weakReference2 == null || (l9nrq9 = (Support_90958a) weakReference2.get()) == null) ? null : l9nrq9.yzolvGg;
            SupportF6rokew_5b3fe0 jal4kp1rj2 = obj instanceof SupportF6rokew_5b3fe0 ? (SupportF6rokew_5b3fe0) obj : null;
            if (jal4kp1rj2 != null) {
                return SupportCgcjahsiim_3c7454.GNJJJSAf(jal4kp1rj2.get(str), Boolean.TRUE);
            }
        } catch (Throwable unused2) {
        }
        try {
            ViewImpl_80df23 qcmlacwnVjuiSz15 = PreRenderCacheManager.VjuiSz15();
            if (qcmlacwnVjuiSz15 != null && (xuhrwx0hg = qcmlacwnVjuiSz15.ezDzCv6) != null) {
                set = xuhrwx0hg.VqSO4Lt;
            }
            if (set != null) {
                return set.contains(str);
            }
            return false;
        } catch (Throwable unused3) {
            return false;
        }
    }

    public static Set PQeTSVc(List list, Set set) {
        if (set.isEmpty()) {
            return SupportAddall_f52505.VjuiSz15;
        }
        if (list != null && !list.isEmpty()) {
            try {
                Set setJFnKp = SupportA05t2pmh_a7e81a.jFnKp(list, set);
                if (setJFnKp != null && !setJFnKp.isEmpty()) {
                    return be1UVu8(setJFnKp);
                }
            } catch (Throwable unused) {
            }
        }
        return set;
    }

    public static float Pklcmu2(float f, float f2, float f3, float f4) {
        if (!KFWzVXZUa(f) || !KFWzVXZUa(f2) || !KFWzVXZUa(f3)) {
            return 0.0f;
        }
        float f5 = (((f2 - f3) * f4) - ((f - f3) * f4)) * 0.5f;
        if (KFWzVXZUa(f5)) {
            return f5;
        }
        return 0.0f;
    }

    public static void RgszFzzQd(Object obj, long j, long j2, Map map) {
        SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43 = hwGIq43(obj);
        Object obj2 = xuhrwx0hgHwGIq43 == null ? obj : xuhrwx0hgHwGIq43;
        if (obj2 == null) {
            return;
        }
        Support_4cf088 ndaDDcDTmbWSdE = TmbWSdE(obj2);
        if (ndaDDcDTmbWSdE != null) {
            ndaDDcDTmbWSdE.CGCJaHsiIM = j;
            ndaDDcDTmbWSdE.UHRdfFZU = true;
            if (j2 > 0) {
                ndaDDcDTmbWSdE.GKq38MfC = j2;
            }
            if (map != null) {
                ndaDDcDTmbWSdE.c3kDDFvK3 = map;
                return;
            }
            return;
        }
        Support_4cf088 ndaDDcDBt1LRXd93 = bt1LRXd93(obj2, 0.0f, 0.0f, j, null);
        if (ndaDDcDBt1LRXd93 != null) {
            if (j2 > 0) {
                ndaDDcDBt1LRXd93.GKq38MfC = j2;
            }
            if (map != null) {
                ndaDDcDBt1LRXd93.c3kDDFvK3 = map;
            }
        }
    }

    public static Support_4cf088 TmbWSdE(Object obj) {
        Support_4cf088 ndaDDcD;
        SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43 = hwGIq43(obj);
        if (xuhrwx0hgHwGIq43 != null) {
            obj = xuhrwx0hgHwGIq43;
        }
        if (obj == null) {
            return null;
        }
        SupportGnjjjsaf_92e0c0 dha60aas = sJLpDVHI;
        if (dha60aas != null && dha60aas.VjuiSz15 == obj) {
            return (Support_4cf088) dha60aas.GNJJJSAf;
        }
        synchronized (GKq38MfC) {
            ndaDDcD = (Support_4cf088) c3kDDFvK3.get(obj);
            if (ndaDDcD != null) {
                sJLpDVHI = new SupportGnjjjsaf_92e0c0(obj, ndaDDcD);
            }
        }
        return ndaDDcD;
    }

    public static final void UHRdfFZU(Support_90958a l9nrq9) {
        if (l9nrq9 == null || l9nrq9.ADIKda != 17) {
            return;
        }
        GNJJJSAf = new WeakReference(l9nrq9);
    }

    public static boolean UycxZ1sk(SupportF6rokew_1b93b2 m9fuur, SupportF6rokew_1b93b2 m9fuur2) {
        if (!KFWzVXZUa(m9fuur.f6rOkeW) || !KFWzVXZUa(m9fuur.whjgU) || !KFWzVXZUa(m9fuur.ADIKda) || !KFWzVXZUa(m9fuur.ezDzCv6) || !KFWzVXZUa(m9fuur.ul9uLJUM) || !KFWzVXZUa(m9fuur.AAWjF6fH) || !KFWzVXZUa(m9fuur.QVd7WzeM) || !KFWzVXZUa(m9fuur.l844Z) || !KFWzVXZUa(m9fuur2.f6rOkeW) || !KFWzVXZUa(m9fuur2.whjgU) || !KFWzVXZUa(m9fuur2.ADIKda) || !KFWzVXZUa(m9fuur2.ezDzCv6) || !KFWzVXZUa(m9fuur2.ul9uLJUM) || !KFWzVXZUa(m9fuur2.AAWjF6fH) || !KFWzVXZUa(m9fuur2.QVd7WzeM) || !KFWzVXZUa(m9fuur2.l844Z)) {
            return true;
        }
        float f = m9fuur.ezDzCv6;
        float f2 = m9fuur2.ezDzCv6;
        if (f * f2 <= 0.0f && (f != 0.0f || f2 != 0.0f)) {
            return true;
        }
        float f3 = m9fuur.ul9uLJUM;
        float f4 = m9fuur2.ul9uLJUM;
        if ((f3 * f4 <= 0.0f && (f3 != 0.0f || f4 != 0.0f)) || Math.abs(m9fuur2.AAWjF6fH - m9fuur.AAWjF6fH) > 165.0f || Math.abs(m9fuur2.QVd7WzeM - m9fuur.QVd7WzeM) > 165.0f || Math.abs(m9fuur2.l844Z - m9fuur.l844Z) > 165.0f) {
            return true;
        }
        if (Math.abs(m9fuur.QVd7WzeM) > 75.0f || Math.abs(m9fuur2.QVd7WzeM) > 75.0f) {
            return (m9fuur.AAWjF6fH == m9fuur2.AAWjF6fH && m9fuur.QVd7WzeM == m9fuur2.QVd7WzeM && m9fuur.l844Z == m9fuur2.l844Z) ? false : true;
        }
        return false;
    }

    public static boolean VjuiSz15(String str, Float f) {
        if (str == null || str.length() == 0) {
            return false;
        }
        ConcurrentHashMap concurrentHashMap = UHRdfFZU;
        if (f == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, Float.valueOf(c3kDDFvK3(f.floatValue())));
        }
        invalidateLayerShutterHash();
        return true;
    }

    public static final void Zzys6L4(float f) {
        SupportAdikda_b88db5 j7erpf;
        float fC3kDDFvK3 = c3kDDFvK3(f);
        gF9zmS4 = fC3kDDFvK3;
        try {
            WeakReference weakReference = VjuiSz15;
            if (weakReference != null && (j7erpf = (SupportAdikda_b88db5) weakReference.get()) != null) {
                j7erpf.ADIKda(fC3kDDFvK3);
            }
        } catch (Throwable unused) {
        }
        GEi5BTC();
    }

    public static float b41aE3Xw6x(Object obj, Support_4cf088 ndaDDcD) {
        if (ndaDDcD != null && (ndaDDcD.VjuiSz15 > 0.0f || ndaDDcD.GNJJJSAf > 0.0f)) {
            return ndaDDcD.VjuiSz15;
        }
        SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43 = hwGIq43(obj);
        return xuhrwx0hgHwGIq43 != null ? c3kDDFvK3(xuhrwx0hgHwGIq43.qLct9R1Ik) : iAaOLnv();
    }

    public static Set be1UVu8(Set set) {
        if (set == null || set.isEmpty()) {
            return SupportAddall_f52505.VjuiSz15;
        }
        HashSet hashSet = new HashSet(set.size());
        for (Object obj : set) {
            if (obj instanceof String) {
                hashSet.add(obj);
            }
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001e A[PHI: r2
  0x001e: PHI (r2v6 long) = (r2v1 long), (r2v7 long) binds: [B:18:0x0026, B:14:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0020 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    public static final float beginPreviewFrameShutter(Object obj, float f, Set set, long j) {
        Map map;
        long j2;
        long j3;
        SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43 = hwGIq43(obj);
        if (xuhrwx0hgHwGIq43 != null && (map = xuhrwx0hgHwGIq43.bZnQgG) != null) {
            map = map;
        } else if (xuhrwx0hgHwGIq43 != null) {
            Map map2 = xuhrwx0hgHwGIq43.CaRhJh1;
            map = map2;
        } else {
            map = null;
        }
        if (xuhrwx0hgHwGIq43 != null) {
            j3 = xuhrwx0hgHwGIq43.Kw4VCW3;
            if (j3 > 0) {
                j2 = j3;
            } else {
                if (xuhrwx0hgHwGIq43 != null) {
                    j3 = xuhrwx0hgHwGIq43.oi1me3gJ;
                    if (j3 > 0) {
                        j2 = j3;
                    }
                }
                j2 = 0;
            }
        } else {
            if (xuhrwx0hgHwGIq43 != null) {
                j3 = xuhrwx0hgHwGIq43.oi1me3gJ;
                if (j3 > 0) {
                    j2 = j3;
                }
            }
            j2 = 0;
        }
        if (UHRdfFZU.isEmpty()) {
            RgszFzzQd(obj, j, j2, map);
            return f;
        }
        float fC3kDDFvK3 = c3kDDFvK3(f);
        Set setBe1UVu8 = be1UVu8(set);
        if (setBe1UVu8.isEmpty()) {
            Support_4cf088 ndaDDcDBt1LRXd93 = bt1LRXd93(obj, fC3kDDFvK3, fC3kDDFvK3, j, setBe1UVu8);
            if (ndaDDcDBt1LRXd93 != null) {
                ndaDDcDBt1LRXd93.c3kDDFvK3 = map;
                if (j2 > 0) {
                    ndaDDcDBt1LRXd93.GKq38MfC = j2;
                }
            }
            return fC3kDDFvK3;
        }
        Set setPQeTSVc = PQeTSVc(xuhrwx0hgHwGIq43 != null ? xuhrwx0hgHwGIq43.K9OlLG : null, setBe1UVu8);
        float fIIZXRTC = IIZXRTC(setPQeTSVc, fC3kDDFvK3);
        Support_4cf088 ndaDDcDBt1LRXd94 = bt1LRXd93(obj, fC3kDDFvK3, fIIZXRTC, j, setPQeTSVc);
        if (ndaDDcDBt1LRXd94 != null) {
            ndaDDcDBt1LRXd94.c3kDDFvK3 = map;
            if (j2 > 0) {
                ndaDDcDBt1LRXd94.GKq38MfC = j2;
            }
        }
        return fIIZXRTC;
    }

    public static Support_4cf088 bt1LRXd93(Object obj, float f, float f2, long j, Set set) {
        Support_4cf088 ndaDDcD;
        SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43 = hwGIq43(obj);
        if (xuhrwx0hgHwGIq43 != null) {
            obj = xuhrwx0hgHwGIq43;
        }
        if (obj == null) {
            return null;
        }
        synchronized (GKq38MfC) {
            try {
                WeakHashMap weakHashMap = c3kDDFvK3;
                ndaDDcD = (Support_4cf088) weakHashMap.get(obj);
                if (ndaDDcD == null) {
                    ndaDDcD = new Support_4cf088();
                    ndaDDcD.VjuiSz15 = f;
                    ndaDDcD.GNJJJSAf = f2;
                    ndaDDcD.CGCJaHsiIM = j;
                    ndaDDcD.gF9zmS4 = set;
                    ndaDDcD.UHRdfFZU = true;
                    ndaDDcD.PQeTSVc = 1.0f;
                    ndaDDcD.TmbWSdE = Long.MIN_VALUE;
                    weakHashMap.put(obj, ndaDDcD);
                } else {
                    ndaDDcD.VjuiSz15 = f;
                    ndaDDcD.GNJJJSAf = f2;
                    ndaDDcD.CGCJaHsiIM = j;
                    ndaDDcD.UHRdfFZU = true;
                    if (set != null) {
                        ndaDDcD.gF9zmS4 = set;
                    }
                    ndaDDcD.IIZXRTC = null;
                    ndaDDcD.be1UVu8 = 0.0f;
                    ndaDDcD.PQeTSVc = 1.0f;
                    ndaDDcD.hwGIq43 = null;
                    ndaDDcD.w0KhwPmH4 = null;
                    ndaDDcD.rebHBOT7M = null;
                }
                sJLpDVHI = new SupportGnjjjsaf_92e0c0(obj, ndaDDcD);
            } catch (Throwable th) {
                throw th;
            }
        }
        return ndaDDcD;
    }

    public static final float c3kDDFvK3(float f) {
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            return 180.0f;
        }
        return SupportCgcjahsiim_c76828.gF9zmS4(f, 0.0f, 720.0f);
    }

    public static final void captureShutterState(SupportAdikda_b88db5 j7erpf) {
        if (j7erpf != null) {
            VjuiSz15 = new WeakReference(j7erpf);
            try {
                gF9zmS4 = c3kDDFvK3(j7erpf.HFMOOd6dn());
            } catch (Throwable unused) {
            }
        }
    }

    public static float f7PKgqLlb0(float f, float f2, float f3) {
        if (KFWzVXZUa(f) && KFWzVXZUa(f2) && KFWzVXZUa(f3)) {
            float f4 = f - ((f2 - f) * f3);
            if (KFWzVXZUa(f4)) {
                return f4;
            }
        }
        return f;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0126 A[Catch: all -> 0x0187, TryCatch #1 {all -> 0x0187, blocks: (B:78:0x00c8, B:98:0x011a, B:99:0x011e, B:101:0x0126, B:103:0x012c, B:106:0x0133, B:108:0x0142, B:112:0x0153, B:111:0x014e, B:113:0x0156, B:115:0x015c, B:118:0x0163, B:120:0x0172, B:124:0x0183, B:123:0x017e), top: B:264:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x012c A[Catch: all -> 0x0187, TryCatch #1 {all -> 0x0187, blocks: (B:78:0x00c8, B:98:0x011a, B:99:0x011e, B:101:0x0126, B:103:0x012c, B:106:0x0133, B:108:0x0142, B:112:0x0153, B:111:0x014e, B:113:0x0156, B:115:0x015c, B:118:0x0163, B:120:0x0172, B:124:0x0183, B:123:0x017e), top: B:264:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x012f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0133 A[Catch: all -> 0x0187, TryCatch #1 {all -> 0x0187, blocks: (B:78:0x00c8, B:98:0x011a, B:99:0x011e, B:101:0x0126, B:103:0x012c, B:106:0x0133, B:108:0x0142, B:112:0x0153, B:111:0x014e, B:113:0x0156, B:115:0x015c, B:118:0x0163, B:120:0x0172, B:124:0x0183, B:123:0x017e), top: B:264:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0140  */
    /* JADX WARN: Code duplicated, block: B:110:0x014c  */
    /* JADX WARN: Code duplicated, block: B:111:0x014e A[Catch: all -> 0x0187, TryCatch #1 {all -> 0x0187, blocks: (B:78:0x00c8, B:98:0x011a, B:99:0x011e, B:101:0x0126, B:103:0x012c, B:106:0x0133, B:108:0x0142, B:112:0x0153, B:111:0x014e, B:113:0x0156, B:115:0x015c, B:118:0x0163, B:120:0x0172, B:124:0x0183, B:123:0x017e), top: B:264:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0156 A[Catch: all -> 0x0187, TryCatch #1 {all -> 0x0187, blocks: (B:78:0x00c8, B:98:0x011a, B:99:0x011e, B:101:0x0126, B:103:0x012c, B:106:0x0133, B:108:0x0142, B:112:0x0153, B:111:0x014e, B:113:0x0156, B:115:0x015c, B:118:0x0163, B:120:0x0172, B:124:0x0183, B:123:0x017e), top: B:264:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x015c A[Catch: all -> 0x0187, TryCatch #1 {all -> 0x0187, blocks: (B:78:0x00c8, B:98:0x011a, B:99:0x011e, B:101:0x0126, B:103:0x012c, B:106:0x0133, B:108:0x0142, B:112:0x0153, B:111:0x014e, B:113:0x0156, B:115:0x015c, B:118:0x0163, B:120:0x0172, B:124:0x0183, B:123:0x017e), top: B:264:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x015f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0163 A[Catch: all -> 0x0187, TryCatch #1 {all -> 0x0187, blocks: (B:78:0x00c8, B:98:0x011a, B:99:0x011e, B:101:0x0126, B:103:0x012c, B:106:0x0133, B:108:0x0142, B:112:0x0153, B:111:0x014e, B:113:0x0156, B:115:0x015c, B:118:0x0163, B:120:0x0172, B:124:0x0183, B:123:0x017e), top: B:264:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0170  */
    /* JADX WARN: Code duplicated, block: B:122:0x017c  */
    /* JADX WARN: Code duplicated, block: B:123:0x017e A[Catch: all -> 0x0187, TryCatch #1 {all -> 0x0187, blocks: (B:78:0x00c8, B:98:0x011a, B:99:0x011e, B:101:0x0126, B:103:0x012c, B:106:0x0133, B:108:0x0142, B:112:0x0153, B:111:0x014e, B:113:0x0156, B:115:0x015c, B:118:0x0163, B:120:0x0172, B:124:0x0183, B:123:0x017e), top: B:264:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0082 A[Catch: all -> 0x00fd, TryCatch #2 {all -> 0x00fd, blocks: (B:40:0x0069, B:42:0x006f, B:44:0x0073, B:48:0x007d, B:57:0x0096, B:65:0x00a5, B:67:0x00ad, B:80:0x00e2, B:82:0x00e8, B:85:0x00ef, B:87:0x00f5, B:89:0x00fb, B:70:0x00b4, B:73:0x00bb, B:59:0x009a, B:61:0x009e, B:50:0x0082, B:55:0x008d), top: B:265:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x008d A[Catch: all -> 0x00fd, TryCatch #2 {all -> 0x00fd, blocks: (B:40:0x0069, B:42:0x006f, B:44:0x0073, B:48:0x007d, B:57:0x0096, B:65:0x00a5, B:67:0x00ad, B:80:0x00e2, B:82:0x00e8, B:85:0x00ef, B:87:0x00f5, B:89:0x00fb, B:70:0x00b4, B:73:0x00bb, B:59:0x009a, B:61:0x009e, B:50:0x0082, B:55:0x008d), top: B:265:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef A[Catch: all -> 0x00fd, TryCatch #2 {all -> 0x00fd, blocks: (B:40:0x0069, B:42:0x006f, B:44:0x0073, B:48:0x007d, B:57:0x0096, B:65:0x00a5, B:67:0x00ad, B:80:0x00e2, B:82:0x00e8, B:85:0x00ef, B:87:0x00f5, B:89:0x00fb, B:70:0x00b4, B:73:0x00bb, B:59:0x009a, B:61:0x009e, B:50:0x0082, B:55:0x008d), top: B:265:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5 A[Catch: all -> 0x00fd, TryCatch #2 {all -> 0x00fd, blocks: (B:40:0x0069, B:42:0x006f, B:44:0x0073, B:48:0x007d, B:57:0x0096, B:65:0x00a5, B:67:0x00ad, B:80:0x00e2, B:82:0x00e8, B:85:0x00ef, B:87:0x00f5, B:89:0x00fb, B:70:0x00b4, B:73:0x00bb, B:59:0x009a, B:61:0x009e, B:50:0x0082, B:55:0x008d), top: B:265:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:98:0x011a A[Catch: all -> 0x0187, TRY_ENTER, TryCatch #1 {all -> 0x0187, blocks: (B:78:0x00c8, B:98:0x011a, B:99:0x011e, B:101:0x0126, B:103:0x012c, B:106:0x0133, B:108:0x0142, B:112:0x0153, B:111:0x014e, B:113:0x0156, B:115:0x015c, B:118:0x0163, B:120:0x0172, B:124:0x0183, B:123:0x017e), top: B:264:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x011e A[Catch: all -> 0x0187, TryCatch #1 {all -> 0x0187, blocks: (B:78:0x00c8, B:98:0x011a, B:99:0x011e, B:101:0x0126, B:103:0x012c, B:106:0x0133, B:108:0x0142, B:112:0x0153, B:111:0x014e, B:113:0x0156, B:115:0x015c, B:118:0x0163, B:120:0x0172, B:124:0x0183, B:123:0x017e), top: B:264:0x00c8 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Map filterAndScaleVelocityMap(Object obj, Map map, Map map2, List list) {
        List list2;
        Support_4cf088 ndaDDcDTmbWSdE;
        SupportEquals_80e020 yluyeVar;
        SupportEquals_80e020 yluyeVar2;
        long j;
        Map map3;
        long j2;
        long j3;
        String strW0KhwPmH4;
        String strW0KhwPmH5;
        Map map4;
        SupportEquals_25b4e8 ixineUl9uLJUM;
        float fGF9zmS4;
        SupportEquals_25b4e8 ixineWMfnL4Ss;
        SupportEquals_80e020 yluyeVar3;
        float fGF9zmS5;
        SupportEquals_25b4e8 ixineWMfnL4Ss2;
        SupportEquals_80e020 yluyeVar4;
        SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43 = hwGIq43(obj);
        SupportClear_ffa0ef zcdoofbafa = SupportClear_ffa0ef.VjuiSz15;
        Float f = null;
        if (xuhrwx0hgHwGIq43 == null || (yluyeVar = xuhrwx0hgHwGIq43.rGxYDgGQl) == null || (yluyeVar2 = xuhrwx0hgHwGIq43.O6GpiiET) == null || list == null || list.isEmpty()) {
            list2 = list;
        } else {
            Object obj2 = yluyeVar.ADIKda;
            SupportEquals_25b4e8 ixine = obj2 instanceof SupportEquals_25b4e8 ? (SupportEquals_25b4e8) obj2 : null;
            if (ixine == null) {
                list2 = list;
            } else {
                Object obj3 = yluyeVar.AAWjF6fH;
                SupportEquals_25b4e8 ixine2 = obj3 instanceof SupportEquals_25b4e8 ? (SupportEquals_25b4e8) obj3 : null;
                if (ixine2 == null) {
                    list2 = list;
                } else {
                    Object obj4 = yluyeVar2.ADIKda;
                    Number number = obj4 instanceof Number ? (Number) obj4 : null;
                    if (number != null) {
                        long jLongValue = number.longValue();
                        Object obj5 = yluyeVar2.AAWjF6fH;
                        Number number2 = obj5 instanceof Number ? (Number) obj5 : null;
                        if (number2 != null) {
                            long jLongValue2 = number2.longValue();
                            if (jLongValue2 <= jLongValue) {
                                list2 = list;
                            } else {
                                try {
                                    Support_4cf088 ndaDDcDTmbWSdE2 = TmbWSdE(obj);
                                    if (ndaDDcDTmbWSdE2 == null || !ndaDDcDTmbWSdE2.UHRdfFZU) {
                                        j = xuhrwx0hgHwGIq43.rinpGNjq6;
                                        if (jLongValue <= j || j > jLongValue2) {
                                            j = (jLongValue + jLongValue2) / 2;
                                        }
                                    } else {
                                        long j4 = ndaDDcDTmbWSdE2.CGCJaHsiIM;
                                        if (jLongValue > j4 || j4 > jLongValue2) {
                                            j = xuhrwx0hgHwGIq43.rinpGNjq6;
                                            if (jLongValue <= j) {
                                                j = (jLongValue + jLongValue2) / 2;
                                            } else {
                                                j = (jLongValue + jLongValue2) / 2;
                                            }
                                        } else {
                                            j = ndaDDcDTmbWSdE2.CGCJaHsiIM;
                                        }
                                    }
                                    long j5 = j;
                                    if ((ndaDDcDTmbWSdE2 == null || (map3 = ndaDDcDTmbWSdE2.c3kDDFvK3) == null) && (map3 = xuhrwx0hgHwGIq43.bZnQgG) == null && (map3 = xuhrwx0hgHwGIq43.CaRhJh1) == null) {
                                        map3 = zcdoofbafa;
                                    }
                                    try {
                                        if (ndaDDcDTmbWSdE2 != null) {
                                            j2 = 0;
                                            if (ndaDDcDTmbWSdE2.GKq38MfC > 0) {
                                                j3 = ndaDDcDTmbWSdE2.GKq38MfC;
                                            }
                                            list2 = list;
                                            strW0KhwPmH4 = w0KhwPmH4(list2, map3, jLongValue, j3);
                                            strW0KhwPmH5 = w0KhwPmH4(list, map3, j5, j3);
                                            String strW0KhwPmH6 = w0KhwPmH4(list, map3, jLongValue2, j3);
                                            if (SupportCgcjahsiim_3c7454.GNJJJSAf(strW0KhwPmH4, strW0KhwPmH5) || !SupportCgcjahsiim_3c7454.GNJJJSAf(strW0KhwPmH6, strW0KhwPmH5)) {
                                                if (!SupportCgcjahsiim_3c7454.GNJJJSAf(strW0KhwPmH4, strW0KhwPmH5) || SupportCgcjahsiim_3c7454.GNJJJSAf(strW0KhwPmH6, strW0KhwPmH5)) {
                                                    if (map2 == null) {
                                                        map4 = zcdoofbafa;
                                                    } else {
                                                        map4 = map2;
                                                    }
                                                    try {
                                                        ixineUl9uLJUM = xuhrwx0hgHwGIq43.ul9uLJUM(list, map4, j5, j3, map3);
                                                        list2 = list;
                                                        if (ixineUl9uLJUM == null) {
                                                            xuhrwx0hgHwGIq43.rGxYDgGQl = null;
                                                        } else if (SupportCgcjahsiim_3c7454.GNJJJSAf(strW0KhwPmH4, strW0KhwPmH5)) {
                                                            if (ixineUl9uLJUM.equals(ixine)) {
                                                                xuhrwx0hgHwGIq43.rGxYDgGQl = null;
                                                            } else {
                                                                if (j5 > jLongValue) {
                                                                    fGF9zmS4 = SupportCgcjahsiim_c76828.gF9zmS4((jLongValue2 - j5) / (j5 - jLongValue), 0.0f, 2.0f);
                                                                } else {
                                                                    fGF9zmS4 = 1.0f;
                                                                }
                                                                ixineWMfnL4Ss = wMfnL4Ss(ixineUl9uLJUM, ixine, fGF9zmS4);
                                                                if (ixine.equals(ixineWMfnL4Ss)) {
                                                                    yluyeVar3 = null;
                                                                } else {
                                                                    yluyeVar3 = new SupportEquals_80e020(ixine, ixineWMfnL4Ss);
                                                                }
                                                                xuhrwx0hgHwGIq43.rGxYDgGQl = yluyeVar3;
                                                            }
                                                        } else if (ixineUl9uLJUM.equals(ixine2)) {
                                                            xuhrwx0hgHwGIq43.rGxYDgGQl = null;
                                                        } else {
                                                            if (jLongValue2 > j5) {
                                                                fGF9zmS5 = SupportCgcjahsiim_c76828.gF9zmS4((j5 - jLongValue) / (jLongValue2 - j5), 0.0f, 2.0f);
                                                            } else {
                                                                fGF9zmS5 = 1.0f;
                                                            }
                                                            ixineWMfnL4Ss2 = wMfnL4Ss(ixineUl9uLJUM, ixine2, fGF9zmS5);
                                                            if (ixineWMfnL4Ss2.equals(ixine2)) {
                                                                yluyeVar4 = null;
                                                            } else {
                                                                yluyeVar4 = new SupportEquals_80e020(ixineWMfnL4Ss2, ixine2);
                                                            }
                                                            xuhrwx0hgHwGIq43.rGxYDgGQl = yluyeVar4;
                                                        }
                                                    } catch (Throwable unused) {
                                                        list2 = list;
                                                    }
                                                } else {
                                                    xuhrwx0hgHwGIq43.rGxYDgGQl = null;
                                                }
                                            }
                                            list2 = list;
                                        } else {
                                            j2 = 0;
                                        }
                                        strW0KhwPmH4 = w0KhwPmH4(list2, map3, jLongValue, j3);
                                        strW0KhwPmH5 = w0KhwPmH4(list, map3, j5, j3);
                                        String strW0KhwPmH7 = w0KhwPmH4(list, map3, jLongValue2, j3);
                                        if (SupportCgcjahsiim_3c7454.GNJJJSAf(strW0KhwPmH4, strW0KhwPmH5)) {
                                            if (SupportCgcjahsiim_3c7454.GNJJJSAf(strW0KhwPmH4, strW0KhwPmH5)) {
                                            }
                                            if (map2 == null) {
                                                map4 = zcdoofbafa;
                                            } else {
                                                map4 = map2;
                                            }
                                            ixineUl9uLJUM = xuhrwx0hgHwGIq43.ul9uLJUM(list, map4, j5, j3, map3);
                                            list2 = list;
                                            if (ixineUl9uLJUM == null) {
                                                xuhrwx0hgHwGIq43.rGxYDgGQl = null;
                                            } else if (SupportCgcjahsiim_3c7454.GNJJJSAf(strW0KhwPmH4, strW0KhwPmH5)) {
                                                if (ixineUl9uLJUM.equals(ixine2)) {
                                                    xuhrwx0hgHwGIq43.rGxYDgGQl = null;
                                                } else {
                                                    if (jLongValue2 > j5) {
                                                        fGF9zmS5 = SupportCgcjahsiim_c76828.gF9zmS4((j5 - jLongValue) / (jLongValue2 - j5), 0.0f, 2.0f);
                                                    } else {
                                                        fGF9zmS5 = 1.0f;
                                                    }
                                                    ixineWMfnL4Ss2 = wMfnL4Ss(ixineUl9uLJUM, ixine2, fGF9zmS5);
                                                    if (ixineWMfnL4Ss2.equals(ixine2)) {
                                                        yluyeVar4 = null;
                                                    } else {
                                                        yluyeVar4 = new SupportEquals_80e020(ixineWMfnL4Ss2, ixine2);
                                                    }
                                                    xuhrwx0hgHwGIq43.rGxYDgGQl = yluyeVar4;
                                                }
                                            } else if (ixineUl9uLJUM.equals(ixine)) {
                                                xuhrwx0hgHwGIq43.rGxYDgGQl = null;
                                            } else {
                                                if (j5 > jLongValue) {
                                                    fGF9zmS4 = SupportCgcjahsiim_c76828.gF9zmS4((jLongValue2 - j5) / (j5 - jLongValue), 0.0f, 2.0f);
                                                } else {
                                                    fGF9zmS4 = 1.0f;
                                                }
                                                ixineWMfnL4Ss = wMfnL4Ss(ixineUl9uLJUM, ixine, fGF9zmS4);
                                                if (ixine.equals(ixineWMfnL4Ss)) {
                                                    yluyeVar3 = null;
                                                } else {
                                                    yluyeVar3 = new SupportEquals_80e020(ixine, ixineWMfnL4Ss);
                                                }
                                                xuhrwx0hgHwGIq43.rGxYDgGQl = yluyeVar3;
                                            }
                                        } else {
                                            if (SupportCgcjahsiim_3c7454.GNJJJSAf(strW0KhwPmH4, strW0KhwPmH5)) {
                                            }
                                            if (map2 == null) {
                                                map4 = zcdoofbafa;
                                            } else {
                                                map4 = map2;
                                            }
                                            ixineUl9uLJUM = xuhrwx0hgHwGIq43.ul9uLJUM(list, map4, j5, j3, map3);
                                            list2 = list;
                                            if (ixineUl9uLJUM == null) {
                                                xuhrwx0hgHwGIq43.rGxYDgGQl = null;
                                            } else if (SupportCgcjahsiim_3c7454.GNJJJSAf(strW0KhwPmH4, strW0KhwPmH5)) {
                                                if (ixineUl9uLJUM.equals(ixine2)) {
                                                    xuhrwx0hgHwGIq43.rGxYDgGQl = null;
                                                } else {
                                                    if (jLongValue2 > j5) {
                                                        fGF9zmS5 = SupportCgcjahsiim_c76828.gF9zmS4((j5 - jLongValue) / (jLongValue2 - j5), 0.0f, 2.0f);
                                                    } else {
                                                        fGF9zmS5 = 1.0f;
                                                    }
                                                    ixineWMfnL4Ss2 = wMfnL4Ss(ixineUl9uLJUM, ixine2, fGF9zmS5);
                                                    if (ixineWMfnL4Ss2.equals(ixine2)) {
                                                        yluyeVar4 = null;
                                                    } else {
                                                        yluyeVar4 = new SupportEquals_80e020(ixineWMfnL4Ss2, ixine2);
                                                    }
                                                    xuhrwx0hgHwGIq43.rGxYDgGQl = yluyeVar4;
                                                }
                                            } else if (ixineUl9uLJUM.equals(ixine)) {
                                                xuhrwx0hgHwGIq43.rGxYDgGQl = null;
                                            } else {
                                                if (j5 > jLongValue) {
                                                    fGF9zmS4 = SupportCgcjahsiim_c76828.gF9zmS4((jLongValue2 - j5) / (j5 - jLongValue), 0.0f, 2.0f);
                                                } else {
                                                    fGF9zmS4 = 1.0f;
                                                }
                                                ixineWMfnL4Ss = wMfnL4Ss(ixineUl9uLJUM, ixine, fGF9zmS4);
                                                if (ixine.equals(ixineWMfnL4Ss)) {
                                                    yluyeVar3 = null;
                                                } else {
                                                    yluyeVar3 = new SupportEquals_80e020(ixine, ixineWMfnL4Ss);
                                                }
                                                xuhrwx0hgHwGIq43.rGxYDgGQl = yluyeVar3;
                                            }
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                    j3 = xuhrwx0hgHwGIq43.oi1me3gJ;
                                    if (j3 <= j2) {
                                        j3 = xuhrwx0hgHwGIq43.Kw4VCW3;
                                        if (j3 <= j2) {
                                            j3 = Long.MAX_VALUE;
                                        }
                                    }
                                    list2 = list;
                                } catch (Throwable unused3) {
                                }
                            }
                        } else {
                            list2 = list;
                        }
                    } else {
                        list2 = list;
                    }
                }
            }
        }
        SupportAddall_f52505 my7Calf = SupportAddall_f52505.VjuiSz15;
        if (map == null || map.isEmpty()) {
            if (!UHRdfFZU.isEmpty() && (ndaDDcDTmbWSdE = TmbWSdE(obj)) != null) {
                ndaDDcDTmbWSdE.sJLpDVHI = my7Calf;
            }
            return map;
        }
        if (UHRdfFZU.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                SupportEquals_80e020 yluyeVar5 = value instanceof SupportEquals_80e020 ? (SupportEquals_80e020) value : null;
                if (yluyeVar5 != null) {
                    Object obj6 = yluyeVar5.ADIKda;
                    SupportF6rokew_1b93b2 m9fuur = obj6 instanceof SupportF6rokew_1b93b2 ? (SupportF6rokew_1b93b2) obj6 : null;
                    if (m9fuur == null) {
                        continue;
                    } else {
                        Object obj7 = yluyeVar5.AAWjF6fH;
                        SupportF6rokew_1b93b2 m9fuur2 = obj7 instanceof SupportF6rokew_1b93b2 ? (SupportF6rokew_1b93b2) obj7 : null;
                        if (m9fuur2 != null && UycxZ1sk(m9fuur, m9fuur2)) {
                            Map mapRGbTXx59A = rGbTXx59A(obj, TmbWSdE(obj), map2, list2);
                            LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
                            for (Map.Entry entry : map.entrySet()) {
                                Object key = entry.getKey();
                                Object value2 = entry.getValue();
                                if ((key instanceof String) && (value2 instanceof SupportEquals_80e020)) {
                                    SupportEquals_80e020 yluyeVar6 = (SupportEquals_80e020) value2;
                                    Object obj8 = yluyeVar6.ADIKda;
                                    SupportF6rokew_1b93b2 m9fuur3 = obj8 instanceof SupportF6rokew_1b93b2 ? (SupportF6rokew_1b93b2) obj8 : null;
                                    Object obj9 = yluyeVar6.AAWjF6fH;
                                    SupportF6rokew_1b93b2 m9fuur4 = obj9 instanceof SupportF6rokew_1b93b2 ? (SupportF6rokew_1b93b2) obj9 : null;
                                    if (m9fuur3 == null || m9fuur4 == null || !UycxZ1sk(m9fuur3, m9fuur4)) {
                                        linkedHashMap.put(key, value2);
                                    } else {
                                        Object obj10 = mapRGbTXx59A != null ? mapRGbTXx59A.get(key) : null;
                                        SupportF6rokew_1b93b2 m9fuurWZgCypW = obj10 instanceof SupportF6rokew_1b93b2 ? (SupportF6rokew_1b93b2) obj10 : null;
                                        if (m9fuurWZgCypW == null) {
                                            m9fuurWZgCypW = SupportAawjf6fh_8b5e3d.wZgCypW(m9fuur3, m9fuur4, 0.5f);
                                        }
                                        linkedHashMap.put(key, gF9zmS4(m9fuur3, m9fuur4, m9fuurWZgCypW, 1.0f));
                                    }
                                } else {
                                    linkedHashMap.put(key, value2);
                                }
                            }
                            return linkedHashMap;
                        }
                    }
                }
            }
            return map;
        }
        Support_4cf088 ndaDDcDTmbWSdE3 = TmbWSdE(obj);
        float fG6qHT2S = G6qHT2S(obj, ndaDDcDTmbWSdE3);
        float fB41aE3Xw6x = b41aE3Xw6x(obj, ndaDDcDTmbWSdE3);
        if (fG6qHT2S <= 0.0f) {
            if (ndaDDcDTmbWSdE3 != null) {
                ndaDDcDTmbWSdE3.sJLpDVHI = my7Calf;
            }
            return zcdoofbafa;
        }
        Map mapRGbTXx59A2 = rGbTXx59A(obj, ndaDDcDTmbWSdE3, map2, list2);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map.size());
        HashSet hashSet = new HashSet(map.size());
        for (Map.Entry entry2 : map.entrySet()) {
            Object key2 = entry2.getKey();
            Object value3 = entry2.getValue();
            if ((key2 instanceof String) && (value3 instanceof SupportEquals_80e020)) {
                String str = (String) key2;
                Float f2 = (str == null || str.length() == 0) ? f : (Float) UHRdfFZU.get(str);
                float fFloatValue = f2 != null ? f2.floatValue() : c3kDDFvK3(fB41aE3Xw6x);
                if (fFloatValue > 0.0f) {
                    hashSet.add(key2);
                    SupportEquals_80e020 yluyeVar7 = (SupportEquals_80e020) value3;
                    Object obj11 = yluyeVar7.ADIKda;
                    SupportF6rokew_1b93b2 m9fuur5 = obj11 instanceof SupportF6rokew_1b93b2 ? (SupportF6rokew_1b93b2) obj11 : f;
                    Object obj12 = yluyeVar7.AAWjF6fH;
                    SupportF6rokew_1b93b2 m9fuur6 = obj12 instanceof SupportF6rokew_1b93b2 ? (SupportF6rokew_1b93b2) obj12 : f;
                    if (m9fuur5 == 0 || m9fuur6 == 0) {
                        linkedHashMap2.put(key2, value3);
                        f = null;
                    } else {
                        float fGF9zmS6 = Math.abs(fFloatValue - fG6qHT2S) < 0.01f ? 1.0f : SupportCgcjahsiim_c76828.gF9zmS4(fFloatValue / fG6qHT2S, 0.0f, 1.0f);
                        if (fGF9zmS6 < 0.999f || UycxZ1sk(m9fuur5, m9fuur6)) {
                            Object obj13 = mapRGbTXx59A2 != null ? mapRGbTXx59A2.get(key2) : f;
                            SupportF6rokew_1b93b2 m9fuurWZgCypW2 = obj13 instanceof SupportF6rokew_1b93b2 ? (SupportF6rokew_1b93b2) obj13 : null;
                            if (m9fuurWZgCypW2 == null) {
                                m9fuurWZgCypW2 = SupportAawjf6fh_8b5e3d.wZgCypW(m9fuur5, m9fuur6, 0.5f);
                            }
                            linkedHashMap2.put(key2, gF9zmS4(m9fuur5, m9fuur6, m9fuurWZgCypW2, fGF9zmS6));
                            f = null;
                        } else {
                            linkedHashMap2.put(key2, value3);
                        }
                    }
                }
            } else {
                linkedHashMap2.put(key2, value3);
                f = null;
            }
        }
        if (ndaDDcDTmbWSdE3 != null) {
            ndaDDcDTmbWSdE3.sJLpDVHI = hashSet;
        }
        return linkedHashMap2;
    }

    public static SupportEquals_80e020 gF9zmS4(SupportF6rokew_1b93b2 m9fuur, SupportF6rokew_1b93b2 m9fuur2, SupportF6rokew_1b93b2 m9fuur3, float f) {
        float f2;
        float[] fArr;
        float fPklcmu2 = Pklcmu2(m9fuur.f6rOkeW, m9fuur2.f6rOkeW, m9fuur3.f6rOkeW, f);
        float fPklcmu3 = Pklcmu2(m9fuur.whjgU, m9fuur2.whjgU, m9fuur3.whjgU, f);
        float fPklcmu4 = Pklcmu2(m9fuur.ADIKda, m9fuur2.ADIKda, m9fuur3.ADIKda, f);
        float fSJLpDVHI = sJLpDVHI(Pklcmu2(m9fuur.ezDzCv6, m9fuur2.ezDzCv6, m9fuur3.ezDzCv6, f), m9fuur3.ezDzCv6);
        float fSJLpDVHI2 = sJLpDVHI(Pklcmu2(m9fuur.ul9uLJUM, m9fuur2.ul9uLJUM, m9fuur3.ul9uLJUM, f), m9fuur3.ul9uLJUM);
        float f3 = m9fuur.AAWjF6fH;
        float f4 = m9fuur.QVd7WzeM;
        float f5 = m9fuur.l844Z;
        float f6 = m9fuur2.AAWjF6fH;
        float f7 = m9fuur2.QVd7WzeM;
        float f8 = m9fuur2.l844Z;
        float f9 = m9fuur3.AAWjF6fH;
        float f10 = m9fuur3.QVd7WzeM;
        float f11 = m9fuur3.l844Z;
        if (!SupportCgcjahsiim_c76828.IIZXRTC(f9)) {
            f9 = 0.0f;
        }
        if (!SupportCgcjahsiim_c76828.IIZXRTC(f10)) {
            f10 = 0.0f;
        }
        if (!SupportCgcjahsiim_c76828.IIZXRTC(f11)) {
            f11 = 0.0f;
        }
        if (SupportCgcjahsiim_c76828.IIZXRTC(f3) && SupportCgcjahsiim_c76828.IIZXRTC(f4) && SupportCgcjahsiim_c76828.IIZXRTC(f5) && SupportCgcjahsiim_c76828.IIZXRTC(f6) && SupportCgcjahsiim_c76828.IIZXRTC(f7) && SupportCgcjahsiim_c76828.IIZXRTC(f8) && SupportCgcjahsiim_c76828.IIZXRTC(f) && f > 0.0f) {
            f2 = fPklcmu4;
            if (f3 == 0.0f && f4 == 0.0f && f6 == 0.0f && f7 == 0.0f && f9 == 0.0f && f10 == 0.0f) {
                double d = f;
                double d2 = ((((((((double) (f8 - f11)) % 360.0d) + 540.0d) % 360.0d) - 180.0d) * d) - (((((((double) (f5 - f11)) % 360.0d) + 540.0d) % 360.0d) - 180.0d) * d)) * 0.5d;
                double d3 = 85.0f;
                double d4 = -d3;
                if (d2 < d4) {
                    d2 = d4;
                } else if (d2 > d3) {
                    d2 = d3;
                }
                double d5 = f11;
                fArr = new float[]{0.0f, 0.0f, (float) (d5 - d2), 0.0f, 0.0f, (float) (d5 + d2)};
            } else {
                double d6 = f9;
                double d7 = f10;
                double d8 = f11;
                double[] dArrSJLpDVHI = SupportCgcjahsiim_c76828.sJLpDVHI(d6, d7, d8);
                double[] dArrSJLpDVHI2 = SupportCgcjahsiim_c76828.sJLpDVHI(f3, f4, f5);
                double[] dArrSJLpDVHI3 = SupportCgcjahsiim_c76828.sJLpDVHI(f6, f7, f8);
                double[] dArr = {dArrSJLpDVHI[0], -dArrSJLpDVHI[1], -dArrSJLpDVHI[2], -dArrSJLpDVHI[3]};
                double[] dArrRebHBOT7M = SupportCgcjahsiim_c76828.rebHBOT7M(SupportCgcjahsiim_c76828.iAaOLnv(dArr, dArrSJLpDVHI2));
                double[] dArrRebHBOT7M2 = SupportCgcjahsiim_c76828.rebHBOT7M(SupportCgcjahsiim_c76828.iAaOLnv(dArr, dArrSJLpDVHI3));
                double d9 = ((double) f) * 0.5d;
                double d10 = (dArrRebHBOT7M2[0] - dArrRebHBOT7M[0]) * d9;
                double d11 = (dArrRebHBOT7M2[1] - dArrRebHBOT7M[1]) * d9;
                double d12 = (dArrRebHBOT7M2[2] - dArrRebHBOT7M[2]) * d9;
                double radians = Math.toRadians(85.0f);
                double dSqrt = Math.sqrt((d12 * d12) + (d11 * d11) + (d10 * d10));
                if (dSqrt > radians && dSqrt > 1.0E-12d) {
                    double d13 = radians / dSqrt;
                    d10 *= d13;
                    d11 *= d13;
                    d12 *= d13;
                }
                double[] dArrIAaOLnv = SupportCgcjahsiim_c76828.iAaOLnv(dArrSJLpDVHI, SupportCgcjahsiim_c76828.TmbWSdE(-d10, -d11, -d12));
                double[] dArrIAaOLnv2 = SupportCgcjahsiim_c76828.iAaOLnv(dArrSJLpDVHI, SupportCgcjahsiim_c76828.TmbWSdE(d10, d11, d12));
                float[] fArrPQeTSVc = SupportCgcjahsiim_c76828.PQeTSVc(SupportCgcjahsiim_c76828.DPcYq08IPM(dArrIAaOLnv), d6, d7, d8);
                float[] fArrPQeTSVc2 = SupportCgcjahsiim_c76828.PQeTSVc(SupportCgcjahsiim_c76828.DPcYq08IPM(dArrIAaOLnv2), d6, d7, d8);
                fArr = new float[]{fArrPQeTSVc[0], fArrPQeTSVc[1], fArrPQeTSVc[2], fArrPQeTSVc2[0], fArrPQeTSVc2[1], fArrPQeTSVc2[2]};
            }
        } else {
            f2 = fPklcmu4;
            fArr = new float[]{f9, f10, f11, f9, f10, f11};
        }
        float f12 = KFWzVXZUa(m9fuur3.UgSSdblux) ? m9fuur3.UgSSdblux : 1.0f;
        float f13 = KFWzVXZUa(m9fuur3.HFMOOd6dn) ? m9fuur3.HFMOOd6dn : 0.0f;
        float f14 = KFWzVXZUa(m9fuur3.pCMOplmOO) ? m9fuur3.pCMOplmOO : 0.0f;
        return new SupportEquals_80e020(new SupportF6rokew_1b93b2(m9fuur3.f6rOkeW - fPklcmu2, m9fuur3.whjgU - fPklcmu3, m9fuur3.ezDzCv6 - fSJLpDVHI, m9fuur3.ul9uLJUM - fSJLpDVHI2, fArr[2], f12, f13, f14, m9fuur3.ADIKda - f2, fArr[0], fArr[1]), new SupportF6rokew_1b93b2(m9fuur3.f6rOkeW + fPklcmu2, m9fuur3.whjgU + fPklcmu3, m9fuur3.ezDzCv6 + fSJLpDVHI, m9fuur3.ul9uLJUM + fSJLpDVHI2, fArr[5], f12, f13, f14, m9fuur3.ADIKda + f2, fArr[3], fArr[4]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [SupportAddall_f52505] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.HashSet] */
    public static final float getEffectiveMaxShutter(SupportF6rokew_45c9ae cIEeezFy) {
        ?? hashSet;
        if (cIEeezFy == null) {
            return 0.0f;
        }
        if (UHRdfFZU.isEmpty()) {
            return cIEeezFy.rj2oTU;
        }
        float fC3kDDFvK3 = c3kDDFvK3(cIEeezFy.rj2oTU);
        Map map = cIEeezFy.qLct9R1Ik;
        if (map == null || map.isEmpty()) {
            hashSet = SupportAddall_f52505.VjuiSz15;
        } else {
            hashSet = new HashSet(map.size());
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (SupportCgcjahsiim_3c7454.GNJJJSAf(entry.getValue(), Boolean.TRUE) && (key instanceof String)) {
                    hashSet.add(key);
                }
            }
        }
        return hashSet.isEmpty() ? fC3kDDFvK3 : IIZXRTC(PQeTSVc(cIEeezFy.f6rOkeW, hashSet), fC3kDDFvK3);
    }

    public static final int getLayerShutterConfigHash() {
        if (sLayerShutterHashValid) {
            return sLayerShutterHashCache;
        }
        int i = sLayerShutterHashVersion;
        ConcurrentHashMap concurrentHashMap = UHRdfFZU;
        if (concurrentHashMap.isEmpty()) {
            if (sLayerShutterHashVersion == i) {
                sLayerShutterHashCache = 0;
                sLayerShutterHashValid = true;
            }
            return 0;
        }
        int iFloatToIntBits = 1;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str = (String) entry.getKey();
            float fFloatValue = ((Number) entry.getValue()).floatValue();
            iFloatToIntBits = Float.floatToIntBits(fFloatValue) ^ (str.hashCode() + (iFloatToIntBits * 31));
        }
        if (sLayerShutterHashVersion == i) {
            sLayerShutterHashCache = iFloatToIntBits;
            sLayerShutterHashValid = true;
        }
        return iFloatToIntBits;
    }

    public static final float getLayerShutterForRenderer(Object obj, String str) {
        ConcurrentHashMap concurrentHashMap = UHRdfFZU;
        if (concurrentHashMap.isEmpty()) {
            SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43 = hwGIq43(obj);
            return xuhrwx0hgHwGIq43 != null ? xuhrwx0hgHwGIq43.qLct9R1Ik : G6qHT2S(obj, TmbWSdE(obj));
        }
        if (str == null || oS1pctgTVU(obj, str)) {
            Support_4cf088 ndaDDcDTmbWSdE = TmbWSdE(obj);
            if (G6qHT2S(obj, ndaDDcDTmbWSdE) > 0.0f) {
                float fB41aE3Xw6x = b41aE3Xw6x(obj, ndaDDcDTmbWSdE);
                Float f = (str == null || str.length() == 0) ? null : (Float) concurrentHashMap.get(str);
                return f != null ? f.floatValue() : c3kDDFvK3(fB41aE3Xw6x);
            }
        }
        return 0.0f;
    }

    public static SupportAawjf6fh_d3f392 hwGIq43(Object obj) {
        if (obj instanceof SupportAawjf6fh_d3f392) {
            return (SupportAawjf6fh_d3f392) obj;
        }
        if (obj instanceof ViewImpl_80df23) {
            return ((ViewImpl_80df23) obj).ezDzCv6;
        }
        if (obj instanceof SupportEtxmi_6b479a) {
            return ((SupportEtxmi_6b479a) obj).whjgU;
        }
        if (obj instanceof JSgGb7) {
            return ((JSgGb7) obj).ezDzCv6;
        }
        if (obj instanceof SupportAbtcvv_8e65ad) {
            return ((SupportAbtcvv_8e65ad) obj).ezDzCv6;
        }
        return null;
    }

    public static final float iAaOLnv() {
        try {
            WeakReference weakReference = VjuiSz15;
            SupportAdikda_b88db5 j7erpf = weakReference != null ? (SupportAdikda_b88db5) weakReference.get() : null;
            if (j7erpf != null) {
                float fC3kDDFvK3 = c3kDDFvK3(j7erpf.HFMOOd6dn());
                gF9zmS4 = fC3kDDFvK3;
                return fC3kDDFvK3;
            }
        } catch (Throwable unused) {
        }
        return gF9zmS4;
    }

    private static void invalidateLayerShutterHash() {
        sLayerShutterHashVersion++;
        sLayerShutterHashValid = false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    public static final void loadLayerShuttersFromProjectJson(SupportAawjf6fh_b1c1dc gs0LuPN) {
        LinkedHashMap linkedHashMap;
        float fFloatValue;
        ConcurrentHashMap concurrentHashMap = UHRdfFZU;
        concurrentHashMap.clear();
        invalidateLayerShutterHash();
        if (gs0LuPN != null) {
            try {
                SupportAawjf6fh_b1c1dc gs0LuPNWZgCypW = gs0LuPN.wZgCypW("layerShutterAngles");
                if (gs0LuPNWZgCypW != null && (linkedHashMap = gs0LuPNWZgCypW.f6rOkeW) != null) {
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (key instanceof String) {
                            if (value instanceof Number) {
                                fFloatValue = ((Number) value).floatValue();
                            } else if (value instanceof String) {
                                String str = (String) value;
                                SupportCgcjahsiim_3c7454.GKq38MfC(str, "<this>");
                                Float fValueOf = null;
                                try {
                                    if (SupportUycxz1sk_15df10.UycxZ1sk(str)) {
                                        fValueOf = Float.valueOf(Float.parseFloat(str));
                                    }
                                } catch (NumberFormatException unused) {
                                }
                                if (fValueOf != null) {
                                    fFloatValue = fValueOf.floatValue();
                                } else {
                                    fFloatValue = -1.0f;
                                }
                            } else {
                                fFloatValue = -1.0f;
                            }
                            if (fFloatValue >= 0.0f) {
                                concurrentHashMap.put(key, Float.valueOf(c3kDDFvK3(fFloatValue)));
                            }
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        invalidateLayerShutterHash();
    }

    public static float oNyrbkj3mb(float f, float f2, float f3) {
        float f4;
        if (KFWzVXZUa(f) && KFWzVXZUa(f2) && KFWzVXZUa(f3)) {
            float f5 = f2 - f;
            if (KFWzVXZUa(f5)) {
                f4 = f5 % 360.0f;
                if (f4 > 180.0f) {
                    f4 -= 360.0f;
                }
                if (f4 < -180.0f) {
                    f4 += 360.0f;
                }
            } else {
                f4 = 0.0f;
            }
            float fGF9zmS4 = f - (SupportCgcjahsiim_c76828.gF9zmS4(f4, -85.0f, 85.0f) * f3);
            if (KFWzVXZUa(fGF9zmS4)) {
                return fGF9zmS4;
            }
        }
        return f;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:18:0x0027  */
    /* JADX WARN: Code duplicated, block: B:23:0x0032  */
    /* JADX WARN: Code duplicated, block: B:25:0x0036  */
    /* JADX WARN: Code duplicated, block: B:28:0x003d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0041  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003a, code lost:
    
        if (r4.contains(r5) != false) goto L27;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Set] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean oS1pctgTVU(Object obj, String str) {
        boolean z;
        Support_4cf088 ndaDDcDTmbWSdE;
        ?? r3;
        Set set;
        SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43 = hwGIq43(obj);
        boolean z2 = true;
        if (xuhrwx0hgHwGIq43 == null) {
            z = false;
            ndaDDcDTmbWSdE = TmbWSdE(obj);
            if (ndaDDcDTmbWSdE == null) {
                z2 = z;
            } else {
                r3 = ndaDDcDTmbWSdE.sJLpDVHI;
                if (r3 != 0 || !r3.contains(str)) {
                    set = ndaDDcDTmbWSdE.gF9zmS4;
                    if (set == null) {
                        z2 = z;
                    }
                }
            }
            if (z2) {
                return false;
            }
            return OoSFfuaRsz(str);
        }
        Map map = xuhrwx0hgHwGIq43.rj2oTU;
        if (map == null || !map.containsKey(str)) {
            Set set2 = xuhrwx0hgHwGIq43.VqSO4Lt;
            if (set2 == null) {
                z = false;
            } else if (!set2.contains(str)) {
                z = true;
            }
            ndaDDcDTmbWSdE = TmbWSdE(obj);
            if (ndaDDcDTmbWSdE == null) {
                z2 = z;
            } else {
                r3 = ndaDDcDTmbWSdE.sJLpDVHI;
                if (r3 != 0) {
                    set = ndaDDcDTmbWSdE.gF9zmS4;
                    if (set == null) {
                        z2 = z;
                    }
                } else {
                    set = ndaDDcDTmbWSdE.gF9zmS4;
                    if (set == null) {
                        z2 = z;
                    }
                }
            }
            if (z2) {
                return false;
            }
            return OoSFfuaRsz(str);
        }
        return true;
    }

    public static Map rGbTXx59A(Object obj, Support_4cf088 ndaDDcD, Map map, List list) {
        JSgGb7 jSgGb7NccOKIk2y;
        Map map2;
        Map map3 = null;
        if (map != null && !map.isEmpty() && list != null && !list.isEmpty()) {
            if (ndaDDcD != null && ndaDDcD.hwGIq43 == map && ndaDDcD.w0KhwPmH4 == list && ndaDDcD.TmbWSdE == ndaDDcD.CGCJaHsiIM) {
                return ndaDDcD.rebHBOT7M;
            }
            try {
                if (SupportA05t2pmh_a7e81a.ADIKda(list)) {
                    if (obj instanceof ViewImpl_80df23) {
                        jSgGb7NccOKIk2y = ((ViewImpl_80df23) obj).JDp16;
                    } else if (obj instanceof SupportEtxmi_6b479a) {
                        jSgGb7NccOKIk2y = ((SupportEtxmi_6b479a) obj).nccOKIk2y();
                    } else {
                        jSgGb7NccOKIk2y = obj instanceof JSgGb7 ? (JSgGb7) obj : null;
                    }
                    if (jSgGb7NccOKIk2y != null) {
                        RunnableTask_1abf78 c1164xmJe7HgT = SupportA05t2pmh_a7e81a.Je7HgT(list, map, jSgGb7NccOKIk2y.DVehOvVpO(list, map, SupportClear_ffa0ef.VjuiSz15));
                        if ((c1164xmJe7HgT != null ? c1164xmJe7HgT.QVd7WzeM : null) instanceof Map) {
                            Object obj2 = c1164xmJe7HgT.QVd7WzeM;
                            SupportCgcjahsiim_3c7454.gF9zmS4(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                            map2 = (Map) obj2;
                        } else {
                            if ((c1164xmJe7HgT != null ? c1164xmJe7HgT.AAWjF6fH : null) instanceof Map) {
                                Object obj3 = c1164xmJe7HgT.AAWjF6fH;
                                SupportCgcjahsiim_3c7454.gF9zmS4(obj3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                                map2 = (Map) obj3;
                            }
                        }
                        map3 = map2;
                    }
                } else {
                    map3 = map;
                }
            } catch (Throwable unused) {
            }
            if (ndaDDcD != null) {
                ndaDDcD.hwGIq43 = map;
                ndaDDcD.w0KhwPmH4 = list;
                ndaDDcD.TmbWSdE = ndaDDcD.CGCJaHsiIM;
                ndaDDcD.rebHBOT7M = map3;
            }
        }
        return map3;
    }

    public static final String rebHBOT7M(String str) {
        String str2;
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            WeakReference weakReference = GNJJJSAf;
            String string = null;
            Support_90958a l9nrq9 = weakReference != null ? (Support_90958a) weakReference.get() : null;
            Object obj = l9nrq9 != null ? l9nrq9.ETXmI : null;
            Support_420b48 de0c1i = obj instanceof Support_420b48 ? (Support_420b48) obj : null;
            Object value = de0c1i != null ? de0c1i.getValue() : null;
            if (value instanceof Map) {
                Object obj2 = ((Map) value).get(str);
                SupportWhjgu_4e0584 wrzndvw = obj2 instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj2 : null;
                if (wrzndvw != null && (str2 = wrzndvw.whjgU) != null) {
                    string = SupportG6qht2s_f472d8.YlnM712G(str2).toString();
                }
                return (string == null || string.length() == 0) ? str : string;
            }
            if (value instanceof List) {
                for (Object obj3 : (List) value) {
                    SupportWhjgu_4e0584 wrzndvw2 = obj3 instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj3 : null;
                    if (wrzndvw2 != null && SupportCgcjahsiim_3c7454.GNJJJSAf(str, wrzndvw2.f6rOkeW)) {
                        String str3 = wrzndvw2.whjgU;
                        string = str3 != null ? SupportG6qht2s_f472d8.YlnM712G(str3).toString() : null;
                        if (string == null || string.length() == 0) {
                            break;
                        }
                        return string;
                    }
                }
            }
            return str;
        } catch (Throwable unused) {
        }
    }

    public static float sJLpDVHI(float f, float f2) {
        if (!KFWzVXZUa(f) || !KFWzVXZUa(f2)) {
            return 0.0f;
        }
        float fAbs = Math.abs(f2);
        if (fAbs < 1.0E-4f) {
            return 0.0f;
        }
        float f3 = fAbs * 0.45f;
        return SupportCgcjahsiim_c76828.gF9zmS4(f, -f3, f3);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f  */
    public static final List scaleMotionBlurSamples(Object obj, String str, List list, long j, long j2) {
        long j3;
        ConcurrentHashMap concurrentHashMap = UHRdfFZU;
        if (!concurrentHashMap.isEmpty() && list != null && !list.isEmpty() && j2 > j) {
            Support_4cf088 ndaDDcDTmbWSdE = TmbWSdE(obj);
            if (ndaDDcDTmbWSdE != null) {
                long j4 = ndaDDcDTmbWSdE.CGCJaHsiIM;
                if (j > j4 || j4 > j2) {
                    j3 = (j + j2) / 2;
                } else {
                    j3 = ndaDDcDTmbWSdE.CGCJaHsiIM;
                }
            } else {
                j3 = (j + j2) / 2;
            }
            if (str != null && !oS1pctgTVU(obj, str)) {
                if (ndaDDcDTmbWSdE != null) {
                    ndaDDcDTmbWSdE.IIZXRTC = str;
                    ndaDDcDTmbWSdE.be1UVu8 = 0.5f;
                    ndaDDcDTmbWSdE.PQeTSVc = 0.0f;
                }
                return SupportCgcjahsiim_c76828.be1UVu8(new SupportEquals_a5ebd1(j3, 0.5f));
            }
            float fG6qHT2S = G6qHT2S(obj, ndaDDcDTmbWSdE);
            float fB41aE3Xw6x = b41aE3Xw6x(obj, ndaDDcDTmbWSdE);
            if (str != null) {
                Float f = str.length() == 0 ? null : (Float) concurrentHashMap.get(str);
                fB41aE3Xw6x = f != null ? f.floatValue() : c3kDDFvK3(fB41aE3Xw6x);
            }
            if (fB41aE3Xw6x <= 0.0f) {
                if (ndaDDcDTmbWSdE != null) {
                    ndaDDcDTmbWSdE.IIZXRTC = str;
                    ndaDDcDTmbWSdE.be1UVu8 = 0.5f;
                    ndaDDcDTmbWSdE.PQeTSVc = 0.0f;
                }
                return SupportCgcjahsiim_c76828.be1UVu8(new SupportEquals_a5ebd1(j3, 0.5f));
            }
            float f2 = 1.0f;
            if (fG6qHT2S > 0.0f && Math.abs(fB41aE3Xw6x - fG6qHT2S) >= 0.01f) {
                float fGF9zmS4 = SupportCgcjahsiim_c76828.gF9zmS4(fB41aE3Xw6x / fG6qHT2S, 0.0f, 1.0f);
                double d = j2 - j;
                float fGF9zmS5 = SupportCgcjahsiim_c76828.gF9zmS4((float) ((j3 - j) / d), 0.0f, 1.0f);
                float f3 = fGF9zmS4 * 0.5f;
                float fMax = fGF9zmS5 - f3;
                float fMin = fGF9zmS5 + f3;
                if (fMax < 0.0f) {
                    fMin = Math.min(1.0f, fMin - fMax);
                    fMax = 0.0f;
                }
                if (fMin > 1.0f) {
                    fMax = Math.max(0.0f, fMax - (fMin - 1.0f));
                    fMin = 1.0f;
                }
                float fMax2 = Math.max(0.0f, fMin - fMax);
                if (ndaDDcDTmbWSdE != null) {
                    ndaDDcDTmbWSdE.IIZXRTC = str;
                    ndaDDcDTmbWSdE.be1UVu8 = fMax;
                    ndaDDcDTmbWSdE.PQeTSVc = fMax2;
                }
                ArrayList arrayList = new ArrayList(list.size());
                for (Object obj2 : list) {
                    SupportEquals_a5ebd1 s7imt48h = obj2 instanceof SupportEquals_a5ebd1 ? (SupportEquals_a5ebd1) obj2 : null;
                    if (s7imt48h != null) {
                        float fGF9zmS6 = SupportCgcjahsiim_c76828.gF9zmS4((SupportCgcjahsiim_c76828.gF9zmS4(s7imt48h.whjgU, 0.0f, f2) * fMax2) + fMax, 0.0f, f2);
                        arrayList.add(new SupportEquals_a5ebd1(Math.max(0L, SupportCgcjahsiim_3c7454.KFWzVXZUa((((double) fGF9zmS6) * d) + j)), fGF9zmS6));
                        f2 = 1.0f;
                    }
                }
                return arrayList;
            }
            if (ndaDDcDTmbWSdE != null) {
                ndaDDcDTmbWSdE.IIZXRTC = str;
                ndaDDcDTmbWSdE.be1UVu8 = 0.0f;
                ndaDDcDTmbWSdE.PQeTSVc = 1.0f;
            }
        }
        return list;
    }

    public static final float unscaleSampleFrac(Object obj, SupportWhjgu_4e0584 wrzndvw, float f) {
        Support_4cf088 ndaDDcDTmbWSdE;
        if (!UHRdfFZU.isEmpty() && (ndaDDcDTmbWSdE = TmbWSdE(obj)) != null) {
            String str = wrzndvw != null ? wrzndvw.f6rOkeW : null;
            if (str != null && str.equals(ndaDDcDTmbWSdE.IIZXRTC)) {
                float f2 = ndaDDcDTmbWSdE.PQeTSVc;
                if (f2 <= 1.0E-5f) {
                    return 0.5f;
                }
                if (f2 < 0.999f || ndaDDcDTmbWSdE.be1UVu8 > 1.0E-5f) {
                    return SupportCgcjahsiim_c76828.gF9zmS4((f - ndaDDcDTmbWSdE.be1UVu8) / f2, 0.0f, 1.0f);
                }
            }
        }
        return f;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[PHI: r3
  0x0021: PHI (r3v3 long) = (r3v1 long), (r3v5 long) binds: [B:20:0x002b, B:16:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0025 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0027  */
    public static final void updateFrameCenterMs(Object obj, long j) {
        Map map;
        long j2;
        long j3;
        if (obj == null) {
            return;
        }
        SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43 = hwGIq43(obj);
        if (xuhrwx0hgHwGIq43 == null || (map = xuhrwx0hgHwGIq43.bZnQgG) == null) {
            map = xuhrwx0hgHwGIq43 != null ? xuhrwx0hgHwGIq43.CaRhJh1 : null;
        }
        Map map2 = map;
        if (xuhrwx0hgHwGIq43 != null) {
            j3 = xuhrwx0hgHwGIq43.oi1me3gJ;
            if (j3 > 0) {
                j2 = j3;
            } else {
                if (xuhrwx0hgHwGIq43 != null) {
                    j3 = xuhrwx0hgHwGIq43.Kw4VCW3;
                    if (j3 > 0) {
                        j2 = j3;
                    }
                }
                j2 = 0;
            }
        } else {
            if (xuhrwx0hgHwGIq43 != null) {
                j3 = xuhrwx0hgHwGIq43.Kw4VCW3;
                if (j3 > 0) {
                    j2 = j3;
                }
            }
            j2 = 0;
        }
        RgszFzzQd(obj, j, j2, map2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0026 A[PHI: r10
  0x0026: PHI (r10v3 long) = (r10v0 long), (r10v1 long), (r10v2 long) binds: [B:19:0x0024, B:27:0x0039, B:23:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0033 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0035  */
    public static final void updateFrameTiming(Object obj, long j, long j2, Map map) {
        Map map2;
        long j3;
        if (obj != null && SupportCgcjahsiim_623f71.VjuiSz15()) {
            SupportAawjf6fh_d3f392 xuhrwx0hgHwGIq43 = hwGIq43(obj);
            if (map == null) {
                map = null;
                Map map3 = xuhrwx0hgHwGIq43 != null ? xuhrwx0hgHwGIq43.bZnQgG : null;
                if (map3 == null) {
                    if (xuhrwx0hgHwGIq43 != null) {
                        map = xuhrwx0hgHwGIq43.CaRhJh1;
                    }
                    map2 = map;
                } else {
                    map2 = map3;
                }
            } else {
                map2 = map;
            }
            if (j2 > 0) {
                j3 = j2;
            } else if (xuhrwx0hgHwGIq43 != null) {
                j2 = xuhrwx0hgHwGIq43.oi1me3gJ;
                if (j2 > 0) {
                    j3 = j2;
                } else {
                    if (xuhrwx0hgHwGIq43 != null) {
                        j2 = xuhrwx0hgHwGIq43.Kw4VCW3;
                        if (j2 > 0) {
                            j3 = j2;
                        }
                    }
                    j3 = 0;
                }
            } else {
                if (xuhrwx0hgHwGIq43 != null) {
                    j2 = xuhrwx0hgHwGIq43.Kw4VCW3;
                    if (j2 > 0) {
                        j3 = j2;
                    }
                }
                j3 = 0;
            }
            RgszFzzQd(obj, j, j3, map2);
        }
    }

    public static String w0KhwPmH4(List list, Map map, long j, long j2) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            Object next = it.next();
            SupportWhjgu_4e0584 wrzndvw = next instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) next : null;
            if (wrzndvw != null && (wrzndvw.ul9uLJUM instanceof SupportF6rokew_96768f)) {
                String str = wrzndvw.f6rOkeW;
                if (!SupportCgcjahsiim_3c7454.GNJJJSAf(map.get(str), Boolean.FALSE) && wrzndvw.K9OlLG(j, j2)) {
                    return str;
                }
            }
        }
    }

    public static SupportEquals_25b4e8 wMfnL4Ss(SupportEquals_25b4e8 ixine, SupportEquals_25b4e8 ixine2, float f) {
        if (ixine.equals(ixine2) || f <= 1.0E-4f) {
            return ixine;
        }
        float fF7PKgqLlb0 = f7PKgqLlb0(ixine.f6rOkeW, ixine2.f6rOkeW, f);
        float fF7PKgqLlb1 = f7PKgqLlb0(ixine.whjgU, ixine2.whjgU, f);
        float fF7PKgqLlb2 = f7PKgqLlb0(ixine.ezDzCv6, ixine2.ezDzCv6, f);
        float fONyrbkj3mb = oNyrbkj3mb(ixine.ul9uLJUM, ixine2.ul9uLJUM, f);
        float fONyrbkj3mb2 = oNyrbkj3mb(ixine.l844Z, ixine2.l844Z, f);
        float fONyrbkj3mb3 = oNyrbkj3mb(ixine.UgSSdblux, ixine2.UgSSdblux, f);
        float fF7PKgqLlb3 = f7PKgqLlb0(ixine.HFMOOd6dn, ixine2.HFMOOd6dn, f);
        return new SupportEquals_25b4e8(fF7PKgqLlb0, fF7PKgqLlb1, fF7PKgqLlb2, fONyrbkj3mb, fONyrbkj3mb2, fONyrbkj3mb3, fF7PKgqLlb3 < 0.01f ? 0.01f : fF7PKgqLlb3, ixine.pCMOplmOO);
    }

    public static final void writeLayerShuttersToProjectJson(SupportAawjf6fh_b1c1dc gs0LuPN) {
        if (gs0LuPN != null) {
            ConcurrentHashMap concurrentHashMap = UHRdfFZU;
            if (concurrentHashMap.isEmpty()) {
                return;
            }
            try {
                SupportAawjf6fh_b1c1dc gs0LuPN2 = new SupportAawjf6fh_b1c1dc();
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    gs0LuPN2.LjzdkTaiR((String) entry.getKey(), c3kDDFvK3(((Number) entry.getValue()).floatValue()));
                }
                if (gs0LuPN2.f6rOkeW.isEmpty()) {
                    return;
                }
                gs0LuPN.v1apS(gs0LuPN2, "layerShutterAngles");
            } catch (Throwable unused) {
            }
        }
    }
}
