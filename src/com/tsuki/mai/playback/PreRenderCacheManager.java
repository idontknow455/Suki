package com.tsuki.mai.playback;

import java.lang.ref.WeakReference;
import support.Support_7dc2da;
import support.SupportEtxmi_6b479a;
import support.SupportF6rokew_fff4ac;
import support.ViewImpl_80df23;
import support.SupportF6rokew_eb63ca;

/* JADX INFO: loaded from: classes3.dex */
public final class PreRenderCacheManager {
    public static volatile WeakReference VjuiSz15;

    public static void GNJJJSAf() {
        ViewImpl_80df23 qcmlacwnVjuiSz15 = VjuiSz15();
        if (qcmlacwnVjuiSz15 == null) {
            return;
        }
        try {
            SupportEtxmi_6b479a yh9SB1 = qcmlacwnVjuiSz15.wZgCypW;
            if (yh9SB1 != null) {
                yh9SB1.K9OlLG++;
                SupportF6rokew_eb63ca tw5ksc8x = yh9SB1.ezDzCv6;
                if (tw5ksc8x != null) {
                    tw5ksc8x.ul9uLJUM();
                }
            }
        } catch (Throwable unused) {
        }
        try {
            qcmlacwnVjuiSz15.NypfFTf();
        } catch (Throwable unused2) {
        }
        try {
            Support_7dc2da oeH2scV0n = qcmlacwnVjuiSz15.whjgU;
            if (oeH2scV0n != null) {
                oeH2scV0n.f6rOkeW();
            }
        } catch (Throwable unused3) {
        }
    }

    public static final ViewImpl_80df23 VjuiSz15() {
        try {
            ViewImpl_80df23 qcmlacwn = SupportF6rokew_fff4ac.f6rOkeW;
            if (qcmlacwn != null) {
                return qcmlacwn;
            }
        } catch (Throwable unused) {
        }
        try {
            WeakReference weakReference = VjuiSz15;
            if (weakReference != null) {
                return (ViewImpl_80df23) weakReference.get();
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static final void registerEditorRenderer(ViewImpl_80df23 qcmlacwn) {
        if (qcmlacwn != null) {
            VjuiSz15 = new WeakReference(qcmlacwn);
        }
    }
}
