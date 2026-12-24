package support;

import android.graphics.Matrix;
import com.tsuki.mai.playback.PreviewSyncController;
import com.tsuki.mai.scripts.KfTransformOverlayHelper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SupportInvoke_f2e3f3 implements Support_c5689e {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ SupportEquals_867610 ADIKda;
    public final /* synthetic */ List BeCsUfuE;
    public final /* synthetic */ Support_c5689e DeqBrqJkz;
    public final /* synthetic */ NCJVZmqK ETXmI;
    public final /* synthetic */ Map HyZdy;
    public final /* synthetic */ SupportEquals_25b4e8 IexGxNR;
    public final /* synthetic */ SupportF6rokew_5b3fe0 JDp16;
    public final /* synthetic */ boolean K9OlLG;
    public final /* synthetic */ RBMrQ LjzdkTaiR;
    public final /* synthetic */ String LyrUgTu;
    public final /* synthetic */ Map Nz1TwXGk;
    public final /* synthetic */ SupportEquals_25b4e8 O6GpiiET;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ List VqSO4Lt;
    public final /* synthetic */ umLoksz YjE2wtb2;
    public final /* synthetic */ IPZeZUvD1 efpUr;
    public final /* synthetic */ Map j8bBm6Bc;
    public final /* synthetic */ boolean jFnKp;
    public final /* synthetic */ long kYyJL6z;
    public final /* synthetic */ Set lfEweIeJ;
    public final /* synthetic */ LinkedHashMap nccOKIk2y;
    public final /* synthetic */ RIs4oPKOG nxY6Wnl;
    public final /* synthetic */ String qLct9R1Ik;
    public final /* synthetic */ boolean rDKpR1;
    public final /* synthetic */ List rGxYDgGQl;
    public final /* synthetic */ Set rj2oTU;
    public final /* synthetic */ long u7AVZt5;
    public final /* synthetic */ SupportEquals_25b4e8 v1apS;
    public final /* synthetic */ Set vnhhF08tq;
    public final /* synthetic */ SupportF6rokew_c7bf0d wDcZsq;
    public final /* synthetic */ NMJWMwF wG8XtF;
    public final /* synthetic */ boolean wZgCypW;
    public final /* synthetic */ LdKEsM yzolvGg;

    public /* synthetic */ SupportInvoke_f2e3f3(SupportEquals_867610 xiow1c, long j, float f, NCJVZmqK nCJVZmqK, LdKEsM ldKEsM, String str, boolean z, boolean z2, List list, String str2, Set set, List list2, SupportEquals_25b4e8 ixine, SupportEquals_25b4e8 ixine2, RBMrQ rBMrQ, long j2, long j3, LinkedHashMap linkedHashMap, IPZeZUvD1 iPZeZUvD1, NMJWMwF nMJWMwF, umLoksz umloksz, SupportF6rokew_c7bf0d vflyhM, SupportF6rokew_5b3fe0 jal4kp1rj, boolean z3, Set set2, Map map, Map map2, SupportEquals_25b4e8 ixine3, List list3, boolean z4, Map map3, Support_c5689e dlg4i, RIs4oPKOG rIs4oPKOG, Set set3) {
        this.ADIKda = xiow1c;
        this.AAWjF6fH = j;
        this.QVd7WzeM = f;
        this.ETXmI = nCJVZmqK;
        this.yzolvGg = ldKEsM;
        this.LyrUgTu = str;
        this.wZgCypW = z;
        this.K9OlLG = z2;
        this.VqSO4Lt = list;
        this.qLct9R1Ik = str2;
        this.rj2oTU = set;
        this.rGxYDgGQl = list2;
        this.O6GpiiET = ixine;
        this.v1apS = ixine2;
        this.LjzdkTaiR = rBMrQ;
        this.kYyJL6z = j2;
        this.u7AVZt5 = j3;
        this.nccOKIk2y = linkedHashMap;
        this.efpUr = iPZeZUvD1;
        this.wG8XtF = nMJWMwF;
        this.YjE2wtb2 = umloksz;
        this.wDcZsq = vflyhM;
        this.JDp16 = jal4kp1rj;
        this.rDKpR1 = z3;
        this.lfEweIeJ = set2;
        this.j8bBm6Bc = map;
        this.Nz1TwXGk = map2;
        this.IexGxNR = ixine3;
        this.BeCsUfuE = list3;
        this.jFnKp = z4;
        this.HyZdy = map3;
        this.DeqBrqJkz = dlg4i;
        this.nxY6Wnl = rIs4oPKOG;
        this.vnhhF08tq = set3;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0377  */
    /* JADX WARN: Code duplicated, block: B:107:0x039c A[Catch: all -> 0x03a6, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x03a6, blocks: (B:104:0x038c, B:107:0x039c), top: B:123:0x038c }] */
    /* JADX WARN: Code duplicated, block: B:112:0x03af  */
    /* JADX WARN: Code duplicated, block: B:45:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:48:0x0219  */
    /* JADX WARN: Code duplicated, block: B:51:0x0240  */
    /* JADX WARN: Code duplicated, block: B:54:0x025b A[Catch: all -> 0x01e4, TRY_ENTER, TryCatch #1 {all -> 0x01e4, blocks: (B:36:0x0191, B:49:0x0230, B:54:0x025b, B:55:0x025f, B:57:0x0265, B:59:0x0273, B:61:0x027f, B:66:0x02e2, B:71:0x02ef, B:74:0x02ff, B:75:0x0303, B:77:0x0309, B:81:0x031b, B:83:0x031f, B:88:0x0334, B:90:0x034c, B:94:0x0362, B:98:0x036c, B:102:0x0379), top: B:121:0x0191 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0265 A[Catch: all -> 0x01e4, TryCatch #1 {all -> 0x01e4, blocks: (B:36:0x0191, B:49:0x0230, B:54:0x025b, B:55:0x025f, B:57:0x0265, B:59:0x0273, B:61:0x027f, B:66:0x02e2, B:71:0x02ef, B:74:0x02ff, B:75:0x0303, B:77:0x0309, B:81:0x031b, B:83:0x031f, B:88:0x0334, B:90:0x034c, B:94:0x0362, B:98:0x036c, B:102:0x0379), top: B:121:0x0191 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0273 A[Catch: all -> 0x01e4, TryCatch #1 {all -> 0x01e4, blocks: (B:36:0x0191, B:49:0x0230, B:54:0x025b, B:55:0x025f, B:57:0x0265, B:59:0x0273, B:61:0x027f, B:66:0x02e2, B:71:0x02ef, B:74:0x02ff, B:75:0x0303, B:77:0x0309, B:81:0x031b, B:83:0x031f, B:88:0x0334, B:90:0x034c, B:94:0x0362, B:98:0x036c, B:102:0x0379), top: B:121:0x0191 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x02e2 A[Catch: all -> 0x01e4, TryCatch #1 {all -> 0x01e4, blocks: (B:36:0x0191, B:49:0x0230, B:54:0x025b, B:55:0x025f, B:57:0x0265, B:59:0x0273, B:61:0x027f, B:66:0x02e2, B:71:0x02ef, B:74:0x02ff, B:75:0x0303, B:77:0x0309, B:81:0x031b, B:83:0x031f, B:88:0x0334, B:90:0x034c, B:94:0x0362, B:98:0x036c, B:102:0x0379), top: B:121:0x0191 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:69:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x02ef A[Catch: all -> 0x01e4, TryCatch #1 {all -> 0x01e4, blocks: (B:36:0x0191, B:49:0x0230, B:54:0x025b, B:55:0x025f, B:57:0x0265, B:59:0x0273, B:61:0x027f, B:66:0x02e2, B:71:0x02ef, B:74:0x02ff, B:75:0x0303, B:77:0x0309, B:81:0x031b, B:83:0x031f, B:88:0x0334, B:90:0x034c, B:94:0x0362, B:98:0x036c, B:102:0x0379), top: B:121:0x0191 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x035c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0360 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    @Override // support.Support_c5689e
    public final Object invoke(Object obj) throws Throwable {
        long j;
        NMJWMwF nMJWMwF;
        Object next;
        un0 un0Var;
        long j2;
        ?? r13;
        boolean z;
        SupportF6rokew_5b3fe0 jal4kp1rj;
        Map map;
        Map map2;
        SupportEquals_25b4e8 ixine;
        List listFilterSelectedNullLayers;
        boolean z2;
        Map map3;
        SupportF6rokew_5b3fe0 jal4kp1rj2;
        Map map4;
        Map map5;
        SupportEquals_25b4e8 ixine2;
        List list;
        boolean z3;
        Map map6;
        long j3;
        Support_9a0988 gH189hEdB;
        boolean z4;
        Set set;
        RIs4oPKOG rIs4oPKOG;
        float f;
        SupportEquals_25b4e8 ixine3;
        float fJYycKj;
        RBMrQ rBMrQ;
        List list2;
        boolean z5;
        Object next2;
        float f2;
        long j4;
        RIs4oPKOG rIs4oPKOG2;
        SupportF6rokew_5b3fe0 jal4kp1rj3;
        Map map7;
        KfTransformOverlayHelper.syncGlOverlayFromCompose(this);
        long j5 = this.AAWjF6fH;
        float f3 = this.QVd7WzeM;
        NCJVZmqK nCJVZmqK = this.ETXmI;
        LdKEsM ldKEsM = this.yzolvGg;
        SupportEquals_25b4e8 ixine4 = this.v1apS;
        IPZeZUvD1 iPZeZUvD1 = this.efpUr;
        NMJWMwF nMJWMwF2 = this.wG8XtF;
        umLoksz umloksz = this.YjE2wtb2;
        SupportF6rokew_c7bf0d vflyhM = this.wDcZsq;
        boolean z6 = this.rDKpR1;
        Set set2 = this.lfEweIeJ;
        Support_c5689e dlg4i = this.DeqBrqJkz;
        Set set3 = this.vnhhF08tq;
        Support_9a0988 gH189hEdB2 = (Support_9a0988) obj;
        gH189hEdB2.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 / 2.0f)) & 4294967295L);
        SupportEquals_867610 xiow1c = this.ADIKda;
        float f4 = xiow1c.f6rOkeW;
        float f5 = xiow1c.whjgU;
        float fMin = Math.min(fIntBitsToFloat / f4, fIntBitsToFloat2 / f5);
        un0 un0VarKrCyMP = gH189hEdB2.krCyMP();
        long jKYyJL6z = un0VarKrCyMP.kYyJL6z();
        un0VarKrCyMP.rGxYDgGQl().HFMOOd6dn();
        try {
            UCRH6ME ucrh6me = (UCRH6ME) un0VarKrCyMP.AAWjF6fH;
            try {
                NMJWMwF nMJWMwF3 = nMJWMwF2;
                ucrh6me.wG8XtF(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) + Float.intBitsToFloat((int) (j5 >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) + Float.intBitsToFloat((int) (j5 & 4294967295L)));
                float f6 = f3 * fMin;
                ucrh6me.u7AVZt5(f6, f6, 0L);
                SupportA05t2pmh_da8547.efpUr(gH189hEdB2, nCJVZmqK, ldKEsM, f6);
                String str = this.LyrUgTu;
                List list3 = this.VqSO4Lt;
                long j6 = this.kYyJL6z;
                List<SupportWhjgu_4e0584> list4 = list3;
                long j7 = this.u7AVZt5;
                float f7 = f6;
                LinkedHashMap linkedHashMap = this.nccOKIk2y;
                if (str == null) {
                    un0Var = un0VarKrCyMP;
                    j2 = j6;
                    r13 = set3;
                    z = this.wZgCypW;
                    jal4kp1rj = this.JDp16;
                    map = this.j8bBm6Bc;
                    map2 = this.Nz1TwXGk;
                    ixine = this.IexGxNR;
                    listFilterSelectedNullLayers = PreviewSyncController.filterSelectedNullLayers(this.BeCsUfuE, r13);
                    z2 = this.jFnKp;
                    map3 = this.HyZdy;
                    if (z) {
                        z3 = z2;
                        j3 = j2;
                        gH189hEdB = gH189hEdB2;
                        map5 = map2;
                        NetworkCallback_011370.pCMOplmOO(gH189hEdB, list4, jal4kp1rj, j3, j7, z6, set2, map, map5, linkedHashMap, xiow1c, ixine, listFilterSelectedNullLayers, z3, map3, f7, true);
                        map4 = map;
                        ixine2 = ixine;
                        list = listFilterSelectedNullLayers;
                        map6 = map3;
                        list4 = list4;
                        jal4kp1rj2 = jal4kp1rj;
                    } else {
                        jal4kp1rj2 = jal4kp1rj;
                        map4 = map;
                        map5 = map2;
                        ixine2 = ixine;
                        list = listFilterSelectedNullLayers;
                        z3 = z2;
                        map6 = map3;
                        j3 = j2;
                        gH189hEdB = gH189hEdB2;
                    }
                    z4 = this.K9OlLG;
                    String str2 = this.qLct9R1Ik;
                    set = this.rj2oTU;
                    rIs4oPKOG = this.nxY6Wnl;
                    if (z4) {
                        for (SupportWhjgu_4e0584 wrzndvw : list4) {
                            if (set.contains(wrzndvw.f6rOkeW)) {
                                f2 = f7;
                                j4 = j3;
                                rIs4oPKOG2 = rIs4oPKOG;
                                jal4kp1rj3 = jal4kp1rj2;
                                map7 = map6;
                            } else {
                                f2 = f7;
                                j4 = j3;
                                rIs4oPKOG2 = rIs4oPKOG;
                                jal4kp1rj3 = jal4kp1rj2;
                                map7 = map6;
                            }
                            long j8 = j4;
                            f7 = f2;
                            j3 = j8;
                            map6 = map7;
                            jal4kp1rj2 = jal4kp1rj3;
                            rIs4oPKOG = rIs4oPKOG2;
                        }
                    }
                    long j9 = j3;
                    f = f7;
                    RIs4oPKOG rIs4oPKOG3 = rIs4oPKOG;
                    SupportF6rokew_5b3fe0 jal4kp1rj4 = jal4kp1rj2;
                    Map map8 = map6;
                    if (z4) {
                        if (OR1Qejm.f6rOkeW.HFMOOd6dn() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z5) {
                        }
                    }
                    if (z4) {
                        lc1.yzolvGg(gH189hEdB, list2, f, gH189hEdB.f6rOkeW());
                    }
                    ixine3 = this.O6GpiiET;
                    if (ixine3 != null) {
                        fJYycKj = gH189hEdB.JYycKj(1.5f) / f;
                        Support_9a0988 gH189hEdB3 = gH189hEdB;
                        j = jKYyJL6z;
                        AbstractC0961s4.vnhhF08tq(gH189hEdB3, ixine4, ixine3, f4, f5, SupportAawjf6fh_53f22f.lfEweIeJ, fJYycKj);
                        gH189hEdB = gH189hEdB3;
                        rBMrQ = this.LjzdkTaiR;
                        if (rBMrQ != null) {
                            SupportA05t2pmh_da8547.nccOKIk2y(gH189hEdB, rBMrQ, ixine3, f4, f5, set3, SupportAawjf6fh_53f22f.LjzdkTaiR, fJYycKj);
                        }
                    } else {
                        j = jKYyJL6z;
                    }
                    KfTransformOverlayHelper.drawCenterGuides(gH189hEdB, f);
                    SupportAawjf6fh_94613f.kYyJL6z(un0Var, j);
                    return SupportTostring_a86e5b.f6rOkeW;
                }
                try {
                    Iterator it = list4.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            nMJWMwF = nMJWMwF3;
                            next = null;
                            break;
                        }
                        next = it.next();
                        nMJWMwF = nMJWMwF3;
                        if (NetworkCallback_011370.efpUr(((SupportWhjgu_4e0584) next).f6rOkeW, str)) {
                            break;
                        }
                        nMJWMwF3 = nMJWMwF;
                    }
                    SupportWhjgu_4e0584 wrzndvw2 = (SupportWhjgu_4e0584) next;
                    if (wrzndvw2 == null) {
                        un0Var = un0VarKrCyMP;
                        j2 = j6;
                        r13 = set3;
                        z = this.wZgCypW;
                        jal4kp1rj = this.JDp16;
                        map = this.j8bBm6Bc;
                        map2 = this.Nz1TwXGk;
                        ixine = this.IexGxNR;
                        listFilterSelectedNullLayers = PreviewSyncController.filterSelectedNullLayers(this.BeCsUfuE, r13);
                        z2 = this.jFnKp;
                        map3 = this.HyZdy;
                        if (z) {
                            z3 = z2;
                            j3 = j2;
                            gH189hEdB = gH189hEdB2;
                            map5 = map2;
                            NetworkCallback_011370.pCMOplmOO(gH189hEdB, list4, jal4kp1rj, j3, j7, z6, set2, map, map5, linkedHashMap, xiow1c, ixine, listFilterSelectedNullLayers, z3, map3, f7, true);
                            map4 = map;
                            ixine2 = ixine;
                            list = listFilterSelectedNullLayers;
                            map6 = map3;
                            list4 = list4;
                            jal4kp1rj2 = jal4kp1rj;
                        } else {
                            jal4kp1rj2 = jal4kp1rj;
                            map4 = map;
                            map5 = map2;
                            ixine2 = ixine;
                            list = listFilterSelectedNullLayers;
                            z3 = z2;
                            map6 = map3;
                            j3 = j2;
                            gH189hEdB = gH189hEdB2;
                        }
                        z4 = this.K9OlLG;
                        String str3 = this.qLct9R1Ik;
                        set = this.rj2oTU;
                        rIs4oPKOG = this.nxY6Wnl;
                        if (z4) {
                            while (r7.hasNext()) {
                                if (set.contains(wrzndvw.f6rOkeW) || !((Boolean) dlg4i.invoke(wrzndvw)).booleanValue()) {
                                    f2 = f7;
                                    j4 = j3;
                                    rIs4oPKOG2 = rIs4oPKOG;
                                    jal4kp1rj3 = jal4kp1rj2;
                                    map7 = map6;
                                } else {
                                    rIs4oPKOG2 = rIs4oPKOG;
                                    float f8 = f7;
                                    long j10 = j3;
                                    Map map9 = map4;
                                    Map map10 = map5;
                                    List list5 = list;
                                    boolean z7 = z3;
                                    long j11 = j7;
                                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                                    SupportEquals_867610 xiow1c2 = xiow1c;
                                    SupportF6rokew_5b3fe0 jal4kp1rj5 = jal4kp1rj2;
                                    map7 = map6;
                                    NetworkCallback_011370.HFMOOd6dn(gH189hEdB, str3, rIs4oPKOG2, map9, map10, linkedHashMap2, xiow1c2, ixine2, list5, list4, z7, jal4kp1rj5, j10, j11, map7, wrzndvw, f8, true);
                                    jal4kp1rj3 = jal4kp1rj5;
                                    linkedHashMap = linkedHashMap2;
                                    map4 = map9;
                                    map5 = map10;
                                    f2 = f8;
                                    j4 = j10;
                                    xiow1c = xiow1c2;
                                    list = list5;
                                    j7 = j11;
                                    z3 = z7;
                                }
                                long j12 = j4;
                                f7 = f2;
                                j3 = j12;
                                map6 = map7;
                                jal4kp1rj2 = jal4kp1rj3;
                                rIs4oPKOG = rIs4oPKOG2;
                            }
                        }
                        long j13 = j3;
                        f = f7;
                        RIs4oPKOG rIs4oPKOG4 = rIs4oPKOG;
                        SupportF6rokew_5b3fe0 jal4kp1rj6 = jal4kp1rj2;
                        Map map11 = map6;
                        if (z4) {
                            if (OR1Qejm.f6rOkeW.HFMOOd6dn() > 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (!z5 && ((Boolean) OR1Qejm.whjgU.getValue()).booleanValue() && str3 != null) {
                                Iterator it2 = list4.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it2.next();
                                } while (!NetworkCallback_011370.efpUr(((SupportWhjgu_4e0584) next2).f6rOkeW, str3));
                                SupportWhjgu_4e0584 wrzndvw3 = (SupportWhjgu_4e0584) next2;
                                if (wrzndvw3 != null) {
                                    SupportWhjgu_4e0584 wrzndvw4 = !NetworkCallback_011370.efpUr(jal4kp1rj6.get(wrzndvw3.f6rOkeW), Boolean.FALSE) ? wrzndvw3 : null;
                                    if (wrzndvw4 != null) {
                                        SupportF6rokew_fa15e8 w6rmK8cRj2oTU = NetworkCallback_011370.rj2oTU(map4, map5, linkedHashMap, xiow1c, ixine2, list, list4, z3, jal4kp1rj6, j13, j7, map11, wrzndvw4, true);
                                        if (w6rmK8cRj2oTU != null) {
                                            int i = zo2DwT.whjgU;
                                            zo2DwT.f6rOkeW(gH189hEdB, w6rmK8cRj2oTU.whjgU, rIs4oPKOG4, f, true);
                                        }
                                    }
                                }
                            }
                        }
                        if (z4 && str3 != null && set.contains(str3) && (list2 = this.rGxYDgGQl) != null) {
                            lc1.yzolvGg(gH189hEdB, list2, f, gH189hEdB.f6rOkeW());
                        }
                        ixine3 = this.O6GpiiET;
                        if (ixine3 != null) {
                            fJYycKj = gH189hEdB.JYycKj(1.5f) / f;
                            Support_9a0988 gH189hEdB4 = gH189hEdB;
                            j = jKYyJL6z;
                            try {
                                AbstractC0961s4.vnhhF08tq(gH189hEdB4, ixine4, ixine3, f4, f5, SupportAawjf6fh_53f22f.lfEweIeJ, fJYycKj);
                                gH189hEdB = gH189hEdB4;
                                rBMrQ = this.LjzdkTaiR;
                                if (rBMrQ != null) {
                                    SupportA05t2pmh_da8547.nccOKIk2y(gH189hEdB, rBMrQ, ixine3, f4, f5, set3, SupportAawjf6fh_53f22f.LjzdkTaiR, fJYycKj);
                                }
                            } catch (Throwable th) {
                                th = th;
                                un0VarKrCyMP = un0Var;
                                SupportAawjf6fh_94613f.kYyJL6z(un0VarKrCyMP, j);
                                throw th;
                            }
                        } else {
                            j = jKYyJL6z;
                        }
                        KfTransformOverlayHelper.drawCenterGuides(gH189hEdB, f);
                        SupportAawjf6fh_94613f.kYyJL6z(un0Var, j);
                        return SupportTostring_a86e5b.f6rOkeW;
                    }
                    if (!wrzndvw2.K9OlLG(j6, j7)) {
                        wrzndvw2 = null;
                    }
                    if (wrzndvw2 != null) {
                        SupportF6rokew_1b93b2 m9fuur = (SupportF6rokew_1b93b2) linkedHashMap.get(wrzndvw2.f6rOkeW);
                        if (m9fuur == null) {
                            m9fuur = wrzndvw2.l844Z;
                        }
                        k2Ltq k2ltqF6rOkeW = wrzndvw2.f6rOkeW();
                        float fWhjgU = k2ltqF6rOkeW.whjgU();
                        float fF6rOkeW = k2ltqF6rOkeW.f6rOkeW();
                        try {
                            m9fuur.getClass();
                            SupportWhjgu_4e0584 wrzndvw5 = wrzndvw2;
                            Matrix matrix = new Matrix();
                            float f9 = m9fuur.f6rOkeW;
                            float f10 = m9fuur.whjgU;
                            float f11 = m9fuur.HFMOOd6dn * fWhjgU;
                            float f12 = m9fuur.pCMOplmOO * fF6rOkeW;
                            matrix.preTranslate(f9 + f11, f10 + f12);
                            float f13 = m9fuur.l844Z;
                            if (f13 != 0.0f) {
                                matrix.preRotate(f13);
                            }
                            matrix.preScale(m9fuur.ezDzCv6, m9fuur.ul9uLJUM);
                            matrix.preTranslate(-f11, -f12);
                            float[] fArrF6rOkeW = NpRM5k.f6rOkeW();
                            ZbzY8.lfEweIeJ(matrix, fArrF6rOkeW);
                            aj7olK aj7olkRGxYDgGQl = gH189hEdB2.krCyMP().rGxYDgGQl();
                            aj7olkRGxYDgGQl.HFMOOd6dn();
                            aj7olkRGxYDgGQl.AAWjF6fH(fArrF6rOkeW);
                            DCw78 dCw78 = AbstractC0664lr.HFMOOd6dn;
                            bf7HG layoutDirection = gH189hEdB2.getLayoutDirection();
                            long jL844Z = gH189hEdB2.l844Z();
                            pUn1Sv9b pun1sv9b = iPZeZUvD1.ADIKda;
                            RIs4oPKOG rIs4oPKOG5 = pun1sv9b.f6rOkeW;
                            un0Var = un0VarKrCyMP;
                            try {
                                bf7HG bf7hg = pun1sv9b.whjgU;
                                aj7olK aj7olk = pun1sv9b.ezDzCv6;
                                long j14 = pun1sv9b.ul9uLJUM;
                                pun1sv9b.f6rOkeW = dCw78;
                                pun1sv9b.whjgU = layoutDirection;
                                pun1sv9b.ezDzCv6 = aj7olkRGxYDgGQl;
                                pun1sv9b.ul9uLJUM = jL844Z;
                                aj7olkRGxYDgGQl.HFMOOd6dn();
                                H7oSE h7oSE = H7oSE.ETXmI;
                                gt9xXj4M1 gt9xxj4m1 = new gt9xXj4M1(27);
                                j2 = j6;
                                t78RT.rj2oTU(iPZeZUvD1, wrzndvw5, nMJWMwF, umloksz, h7oSE, gt9xxj4m1, vflyhM, j2, null, null, xiow1c.ezDzCv6);
                                aj7olkRGxYDgGQl.VqSO4Lt();
                                pUn1Sv9b pun1sv9b2 = iPZeZUvD1.ADIKda;
                                pun1sv9b2.f6rOkeW = rIs4oPKOG5;
                                pun1sv9b2.whjgU = bf7hg;
                                pun1sv9b2.ezDzCv6 = aj7olk;
                                pun1sv9b2.ul9uLJUM = j14;
                                aj7olkRGxYDgGQl.VqSO4Lt();
                                r13 = gt9xxj4m1;
                            } catch (Throwable th2) {
                                th = th2;
                                j = jKYyJL6z;
                                un0VarKrCyMP = un0Var;
                                SupportAawjf6fh_94613f.kYyJL6z(un0VarKrCyMP, j);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            un0Var = un0VarKrCyMP;
                            j = jKYyJL6z;
                            un0VarKrCyMP = un0Var;
                            SupportAawjf6fh_94613f.kYyJL6z(un0VarKrCyMP, j);
                            throw th;
                        }
                    } else {
                        un0Var = un0VarKrCyMP;
                        j2 = j6;
                        r13 = set3;
                    }
                    z = this.wZgCypW;
                    jal4kp1rj = this.JDp16;
                    map = this.j8bBm6Bc;
                    map2 = this.Nz1TwXGk;
                    ixine = this.IexGxNR;
                    listFilterSelectedNullLayers = PreviewSyncController.filterSelectedNullLayers(this.BeCsUfuE, r13);
                    z2 = this.jFnKp;
                    map3 = this.HyZdy;
                    if (z) {
                        z3 = z2;
                        j3 = j2;
                        gH189hEdB = gH189hEdB2;
                        map5 = map2;
                        NetworkCallback_011370.pCMOplmOO(gH189hEdB, list4, jal4kp1rj, j3, j7, z6, set2, map, map5, linkedHashMap, xiow1c, ixine, listFilterSelectedNullLayers, z3, map3, f7, true);
                        map4 = map;
                        ixine2 = ixine;
                        list = listFilterSelectedNullLayers;
                        map6 = map3;
                        list4 = list4;
                        jal4kp1rj2 = jal4kp1rj;
                    } else {
                        jal4kp1rj2 = jal4kp1rj;
                        map4 = map;
                        map5 = map2;
                        ixine2 = ixine;
                        list = listFilterSelectedNullLayers;
                        z3 = z2;
                        map6 = map3;
                        j3 = j2;
                        gH189hEdB = gH189hEdB2;
                    }
                    z4 = this.K9OlLG;
                    String str4 = this.qLct9R1Ik;
                    set = this.rj2oTU;
                    rIs4oPKOG = this.nxY6Wnl;
                    if (z4) {
                        while (r7.hasNext()) {
                            if (set.contains(wrzndvw.f6rOkeW)) {
                                f2 = f7;
                                j4 = j3;
                                rIs4oPKOG2 = rIs4oPKOG;
                                jal4kp1rj3 = jal4kp1rj2;
                                map7 = map6;
                            } else {
                                f2 = f7;
                                j4 = j3;
                                rIs4oPKOG2 = rIs4oPKOG;
                                jal4kp1rj3 = jal4kp1rj2;
                                map7 = map6;
                            }
                            long j15 = j4;
                            f7 = f2;
                            j3 = j15;
                            map6 = map7;
                            jal4kp1rj2 = jal4kp1rj3;
                            rIs4oPKOG = rIs4oPKOG2;
                        }
                    }
                    long j16 = j3;
                    f = f7;
                    RIs4oPKOG rIs4oPKOG6 = rIs4oPKOG;
                    SupportF6rokew_5b3fe0 jal4kp1rj7 = jal4kp1rj2;
                    Map map12 = map6;
                    if (z4) {
                        if (OR1Qejm.f6rOkeW.HFMOOd6dn() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z5) {
                        }
                    }
                    if (z4) {
                        lc1.yzolvGg(gH189hEdB, list2, f, gH189hEdB.f6rOkeW());
                    }
                    ixine3 = this.O6GpiiET;
                    if (ixine3 != null) {
                        fJYycKj = gH189hEdB.JYycKj(1.5f) / f;
                        Support_9a0988 gH189hEdB5 = gH189hEdB;
                        j = jKYyJL6z;
                        AbstractC0961s4.vnhhF08tq(gH189hEdB5, ixine4, ixine3, f4, f5, SupportAawjf6fh_53f22f.lfEweIeJ, fJYycKj);
                        gH189hEdB = gH189hEdB5;
                        rBMrQ = this.LjzdkTaiR;
                        if (rBMrQ != null) {
                            SupportA05t2pmh_da8547.nccOKIk2y(gH189hEdB, rBMrQ, ixine3, f4, f5, set3, SupportAawjf6fh_53f22f.LjzdkTaiR, fJYycKj);
                        }
                    } else {
                        j = jKYyJL6z;
                    }
                    KfTransformOverlayHelper.drawCenterGuides(gH189hEdB, f);
                    SupportAawjf6fh_94613f.kYyJL6z(un0Var, j);
                    return SupportTostring_a86e5b.f6rOkeW;
                } catch (Throwable th4) {
                    th = th4;
                    j = jKYyJL6z;
                    SupportAawjf6fh_94613f.kYyJL6z(un0VarKrCyMP, j);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            j = jKYyJL6z;
        }
        SupportAawjf6fh_94613f.kYyJL6z(un0VarKrCyMP, j);
        throw th;
    }
}
