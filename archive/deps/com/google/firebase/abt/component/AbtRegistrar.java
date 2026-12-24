package com.google.firebase.abt.component;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p000.CWnn3LT3;
import p000.FUSQDn;
import p000.LGOwEirfL;
import p000.P7QN3tBz;
import p000.T03oww;
import p000.VduczD;
import p000.kc5ja;
import p000.xd5R7wH;

/* JADX INFO: loaded from: classes2.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    public static /* synthetic */ T03oww lambda$getComponents$0(VduczD vduczD) {
        return new T03oww((Context) vduczD.f6rOkeW(Context.class), vduczD.l844Z(kc5ja.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<FUSQDn> getComponents() {
        LGOwEirfL lGOwEirfLWhjgU = FUSQDn.whjgU(T03oww.class);
        lGOwEirfLWhjgU.QVd7WzeM = LIBRARY_NAME;
        lGOwEirfLWhjgU.whjgU(CWnn3LT3.whjgU(Context.class));
        lGOwEirfLWhjgU.whjgU(new CWnn3LT3(0, 1, kc5ja.class));
        lGOwEirfLWhjgU.wZgCypW = new xd5R7wH(0);
        return Arrays.asList(lGOwEirfLWhjgU.ezDzCv6(), P7QN3tBz.K9OlLG(LIBRARY_NAME, "21.1.1"));
    }
}
