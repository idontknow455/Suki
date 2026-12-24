package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import p000.Agf6HYCC;
import p000.CWnn3LT3;
import p000.FUSQDn;
import p000.LGOwEirfL;
import p000.P7QN3tBz;
import p000.QbB3Yj;
import p000.UkNN4wF;
import p000.WmKiLjjMF;
import p000.XpT5l;
import p000.fUJkroJoT;
import p000.kc5ja;
import p000.nlSvfQ9z;
import p000.oOwmwT;
import p000.oPISZ;
import p000.p2R7XI;
import p000.pM7cIXOB;
import p000.tpdBX5TzA;
import p000.xAHeaZ;

/* JADX INFO: loaded from: classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int ul9uLJUM = 0;
    public final oOwmwT f6rOkeW = new oOwmwT(WmKiLjjMF.class, ExecutorService.class);
    public final oOwmwT whjgU = new oOwmwT(Agf6HYCC.class, ExecutorService.class);
    public final oOwmwT ezDzCv6 = new oOwmwT(tpdBX5TzA.class, ExecutorService.class);

    static {
        Map map = XpT5l.whjgU;
        pM7cIXOB pm7cixob = pM7cIXOB.ADIKda;
        if (map.containsKey(pm7cixob)) {
            pm7cixob.toString();
        } else {
            map.put(pm7cixob, new nlSvfQ9z(new CountDownLatch(1)));
            pm7cixob.toString();
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        LGOwEirfL lGOwEirfLWhjgU = FUSQDn.whjgU(p2R7XI.class);
        lGOwEirfLWhjgU.QVd7WzeM = "fire-cls";
        lGOwEirfLWhjgU.whjgU(CWnn3LT3.whjgU(xAHeaZ.class));
        lGOwEirfLWhjgU.whjgU(CWnn3LT3.whjgU(oPISZ.class));
        lGOwEirfLWhjgU.whjgU(new CWnn3LT3(this.f6rOkeW, 1, 0));
        lGOwEirfLWhjgU.whjgU(new CWnn3LT3(this.whjgU, 1, 0));
        lGOwEirfLWhjgU.whjgU(new CWnn3LT3(this.ezDzCv6, 1, 0));
        lGOwEirfLWhjgU.whjgU(new CWnn3LT3(0, 2, QbB3Yj.class));
        lGOwEirfLWhjgU.whjgU(new CWnn3LT3(0, 2, kc5ja.class));
        lGOwEirfLWhjgU.whjgU(new CWnn3LT3(0, 2, fUJkroJoT.class));
        lGOwEirfLWhjgU.wZgCypW = new UkNN4wF(4, this);
        lGOwEirfLWhjgU.ul9uLJUM();
        return Arrays.asList(lGOwEirfLWhjgU.ezDzCv6(), P7QN3tBz.K9OlLG("fire-cls", "20.1.0"));
    }
}
