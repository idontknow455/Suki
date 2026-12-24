package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p000.Agf6HYCC;
import p000.CWnn3LT3;
import p000.FUSQDn;
import p000.H9416mMY;
import p000.LGOwEirfL;
import p000.N1NvM;
import p000.P7QN3tBz;
import p000.VduczD;
import p000.WmKiLjjMF;
import p000.gp59EoWi;
import support.NetworkCallback_dd8298;
import p000.oOwmwT;
import p000.oPISZ;
import p000.t78RT;
import p000.xAHeaZ;
import p000.yFuKzuWZ;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static oPISZ lambda$getComponents$0(VduczD vduczD) {
        return new H9416mMY((xAHeaZ) vduczD.f6rOkeW(xAHeaZ.class), vduczD.l844Z(N1NvM.class), (ExecutorService) vduczD.ADIKda(new oOwmwT(WmKiLjjMF.class, ExecutorService.class)), new gp59EoWi((Executor) vduczD.ADIKda(new oOwmwT(Agf6HYCC.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<FUSQDn> getComponents() {
        LGOwEirfL lGOwEirfLWhjgU = FUSQDn.whjgU(oPISZ.class);
        lGOwEirfLWhjgU.QVd7WzeM = LIBRARY_NAME;
        lGOwEirfLWhjgU.whjgU(CWnn3LT3.whjgU(xAHeaZ.class));
        int i = 0;
        lGOwEirfLWhjgU.whjgU(new CWnn3LT3(0, 1, N1NvM.class));
        lGOwEirfLWhjgU.whjgU(new CWnn3LT3(new oOwmwT(WmKiLjjMF.class, ExecutorService.class), 1, 0));
        lGOwEirfLWhjgU.whjgU(new CWnn3LT3(new oOwmwT(Agf6HYCC.class, Executor.class), 1, 0));
        lGOwEirfLWhjgU.wZgCypW = new NetworkCallback_dd8298(9);
        FUSQDn fUSQDnEzDzCv6 = lGOwEirfLWhjgU.ezDzCv6();
        t78RT t78rt = new t78RT(i);
        LGOwEirfL lGOwEirfLWhjgU2 = FUSQDn.whjgU(t78RT.class);
        lGOwEirfLWhjgU2.AAWjF6fH = 1;
        lGOwEirfLWhjgU2.wZgCypW = new yFuKzuWZ(i, t78rt);
        return Arrays.asList(fUSQDnEzDzCv6, lGOwEirfLWhjgU2.ezDzCv6(), P7QN3tBz.K9OlLG(LIBRARY_NAME, "19.1.2"));
    }
}
