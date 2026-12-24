package com.tsuki.mai.p006ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.Suki_930144;
import androidx.compose.foundation.layout.Suki_32756f;
import androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Locale;
import support.SupportUhkhm3qdn_117c78;
import support.SupportA05t2pmh_8603db;
import support.SupportF6rokew_26d7e9;
import support.SupportG6qht2s_f472d8;
import support.SupportAawjf6fh_e30dd9;
import support.SupportValueof_a1f196;
import support.SupportA05t2pmh_dab2b6;
import support.Support_7dc2da;
import support.SupportEquals_d2032f;
import support.SupportInvoke_3c0529;
import support.SupportAawjf6fh_635ea6;
import support.SupportCgcjahsiim_3c7454;
import support.SupportEquals_d69b16;
import support.SupportUgssdblux_75f6ef;
import support.SupportAawjf6fh_53f22f;
import support.Support_a4fcec;
import support.ViewClickListener_5f63a4;
import support.ExceptionImpl_381ff7;
import support.SupportF6rokew_f5dfe5;
import support.Support_d4d68a;
import support.SupportF6rokew_1548f2;
import support.SupportInvoke_f43311;
import support.SupportInvoke_5dfd54;
import support.SupportF6rokew_a741e4;
import support.NetworkCallback_011370;
import support.SupportEtxmi_4a4f7d;
import support.SupportEzdzcv6_ed8c25;
import support.SupportA05t2pmh_c9af92;
import support.SupportF6rokew_46e2aa;
import support.SupportAawjf6fh_f68b9b;
import support.SupportValueof_705905;
import support.Support_aa037e;
import support.SupportWhjgu_85cffe;
import support.SupportInvoke_0f1a4e;
import support.SupportF6rokew_f303f5;
import support.SupportA05t2pmh_bd99de;
import support.SupportF6rokew_8629ba;
import support.SupportWhjgu_4e0584;
import support.SupportQvd7wzem_713fd1;
import support.Support_1d9714;
import p000.zoc2E;

/* JADX INFO: loaded from: classes3.dex */
public final class LandscapeIdlePanel {
    public static volatile boolean CGCJaHsiIM;
    public static volatile Bitmap GNJJJSAf;
    public static volatile String IIZXRTC;
    public static volatile SupportUgssdblux_75f6ef PQeTSVc;
    public static volatile SupportValueof_a1f196 TmbWSdE;
    public static volatile boolean be1UVu8;
    public static volatile SupportEquals_d2032f gF9zmS4;
    public static volatile Support_aa037e w0KhwPmH4;
    public static final LandscapeIdlePanel VjuiSz15 = new LandscapeIdlePanel();
    public static volatile WeakReference UHRdfFZU = new WeakReference(null);
    public static volatile WeakReference GKq38MfC = new WeakReference(null);
    public static volatile WeakReference c3kDDFvK3 = new WeakReference(null);
    public static volatile WeakReference sJLpDVHI = new WeakReference(null);
    public static volatile WeakReference hwGIq43 = new WeakReference(null);
    public static final SupportF6rokew_f303f5 rebHBOT7M = new SupportF6rokew_f303f5();

    public static final void CGCJaHsiIM() {
        Support_7dc2da oeH2scV0n = (Support_7dc2da) hwGIq43.get();
        if (oeH2scV0n == null) {
            return;
        }
        hwGIq43 = new WeakReference(null);
        try {
            oeH2scV0n.f6rOkeW();
        } catch (Throwable unused) {
        }
    }

    public static final void GKq38MfC(boolean z) {
        if (be1UVu8 != z) {
            be1UVu8 = z;
            try {
                SupportUgssdblux_75f6ef v5wTnZ = PQeTSVc;
                if (v5wTnZ != null) {
                    v5wTnZ.setValue(Boolean.valueOf(z));
                }
            } catch (Throwable unused) {
            }
        }
        if (z) {
            CGCJaHsiIM();
            try {
                Support_d4d68a bcoboemnl = (Support_d4d68a) UHRdfFZU.get();
                if (bcoboemnl != null && bcoboemnl.getValue() != null) {
                    bcoboemnl.setValue(null);
                }
                Support_d4d68a bcoboemnl2 = (Support_d4d68a) c3kDDFvK3.get();
                if (bcoboemnl2 == null || !SupportCgcjahsiim_3c7454.GNJJJSAf(bcoboemnl2.getValue(), Boolean.TRUE)) {
                    return;
                }
                bcoboemnl2.setValue(Boolean.FALSE);
            } catch (Throwable unused2) {
            }
        }
    }

    public static SupportAawjf6fh_f68b9b GNJJJSAf(float f) {
        SupportAawjf6fh_f68b9b ol8hshfc = new SupportAawjf6fh_f68b9b();
        for (int i = 0; i < 16; i++) {
            double d = (((double) i) / ((double) 16)) * 3.141592653589793d * 2.0d;
            float fCos = (((float) Math.cos(d)) * 2.0f) + 12.0f;
            float fSin = (((float) Math.sin(d)) * 2.0f) + f;
            if (i == 0) {
                ol8hshfc.AAWjF6fH(fCos, fSin);
            } else {
                ol8hshfc.pCMOplmOO(fCos, fSin);
            }
        }
        ol8hshfc.ezDzCv6();
        return ol8hshfc;
    }

    public static boolean UHRdfFZU(SupportValueof_a1f196 k0ByhRNIW, SupportValueof_705905 rminpd) {
        if (rminpd == null) {
            return false;
        }
        if (k0ByhRNIW == SupportValueof_a1f196.LyrUgTu || k0ByhRNIW == SupportValueof_a1f196.wZgCypW) {
            return rminpd == SupportValueof_705905.TEXT;
        }
        if (k0ByhRNIW == SupportValueof_a1f196.VqSO4Lt) {
            return rminpd == SupportValueof_705905.SHAPE;
        }
        if (k0ByhRNIW == SupportValueof_a1f196.K9OlLG) {
            return rminpd == SupportValueof_705905.SOLID;
        }
        if (k0ByhRNIW == SupportValueof_a1f196.qLct9R1Ik || k0ByhRNIW == SupportValueof_a1f196.v1apS) {
            return rminpd == SupportValueof_705905.CAMERA;
        }
        if (k0ByhRNIW == SupportValueof_a1f196.rj2oTU) {
            return rminpd == SupportValueof_705905.LIGHT;
        }
        if (k0ByhRNIW == SupportValueof_a1f196.yzolvGg) {
            return rminpd == SupportValueof_705905.AUDIO || rminpd == SupportValueof_705905.VIDEO;
        }
        if (k0ByhRNIW == SupportValueof_a1f196.rGxYDgGQl) {
            return rminpd == SupportValueof_705905.VECTOR || rminpd == SupportValueof_705905.SHAPE;
        }
        if (k0ByhRNIW == SupportValueof_a1f196.AAWjF6fH) {
            return rminpd != SupportValueof_705905.AUDIO;
        }
        if (k0ByhRNIW == SupportValueof_a1f196.ADIKda || k0ByhRNIW == SupportValueof_a1f196.QVd7WzeM || k0ByhRNIW == SupportValueof_a1f196.ETXmI || k0ByhRNIW == SupportValueof_a1f196.O6GpiiET || k0ByhRNIW == SupportValueof_a1f196.LjzdkTaiR || k0ByhRNIW == SupportValueof_a1f196.kYyJL6z || k0ByhRNIW == SupportValueof_a1f196.u7AVZt5 || k0ByhRNIW == SupportValueof_a1f196.nccOKIk2y || k0ByhRNIW == SupportValueof_a1f196.efpUr || k0ByhRNIW == SupportValueof_a1f196.wG8XtF) {
            return true;
        }
        throw new ExceptionImpl_381ff7();
    }

    public static final Bitmap VjuiSz15(Context context) {
        LandscapeIdlePanel landscapeIdlePanel = VjuiSz15;
        Bitmap bitmap = GNJJJSAf;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        if (!CGCJaHsiIM) {
            synchronized (landscapeIdlePanel) {
                Bitmap bitmap2 = GNJJJSAf;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    return bitmap2;
                }
                if (CGCJaHsiIM) {
                    return null;
                }
                CGCJaHsiIM = true;
                try {
                    InputStream inputStreamOpen = context.getAssets().open("tsuki_idle_mascot.png");
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen, null, options);
                        if (bitmapDecodeStream != null) {
                            GNJJJSAf = bitmapDecodeStream;
                        }
                        SupportCgcjahsiim_3c7454.c3kDDFvK3(inputStreamOpen, null);
                        return bitmapDecodeStream;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            SupportCgcjahsiim_3c7454.c3kDDFvK3(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    public static final Support_1d9714 applyPanelContentHeight(Support_1d9714 xxxbs8, float f) {
        try {
            return gF9zmS4() ? Suki_32756f.ADIKda(xxxbs8, Float.NaN, f) : Suki_32756f.pCMOplmOO(xxxbs8, f);
        } catch (Throwable unused) {
            return Suki_32756f.pCMOplmOO(xxxbs8, f);
        }
    }

    public static final Support_1d9714 buildLockedLandscapeOverlayModifier(Object obj) {
        SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
        SupportCgcjahsiim_3c7454.gF9zmS4(obj, "null cannot be cast to non-null type defpackage.Support_a4fcec");
        Support_1d9714 xxxbs8VqSO4Lt = SupportEzdzcv6_eee0ac.VqSO4Lt(((Support_a4fcec) obj).f6rOkeW(ag92vGOx1, SupportA05t2pmh_dab2b6.rj2oTU), 0.0f, 0.0f, 77.0f, 0.0f);
        float f = 360.0f;
        try {
            Object value = SupportF6rokew_8629ba.whjgU.getValue();
            zoc2E zoc2e = value instanceof zoc2E ? (zoc2E) value : null;
            if (zoc2e != null) {
                f = zoc2e.ADIKda;
            }
        } catch (Throwable unused) {
        }
        float f2 = f - 77.0f;
        if (f2 < 180.0f) {
            f2 = 180.0f;
        }
        return Suki_32756f.rj2oTU(xxxbs8VqSO4Lt, f2);
    }

    public static final void captureActivePanelState(Object obj) {
        if (obj instanceof Support_d4d68a) {
            UHRdfFZU = new WeakReference(obj);
        }
    }

    public static final void captureLayersList(Object obj) {
        if (obj instanceof SupportEtxmi_4a4f7d) {
            sJLpDVHI = new WeakReference(obj);
        }
    }

    public static final void captureSelectedLayerState(Object obj) {
        if (obj instanceof Support_d4d68a) {
            GKq38MfC = new WeakReference(obj);
        }
    }

    public static final void captureShowAddShapeState(Object obj) {
        if (obj instanceof Support_d4d68a) {
            c3kDDFvK3 = new WeakReference(obj);
        }
    }

    public static final Support_1d9714 decorateRightPanelColumnModifier(Support_1d9714 xxxbs8) {
        if (!gF9zmS4()) {
            return xxxbs8;
        }
        try {
            return Suki_32756f.pCMOplmOO(xxxbs8, SupportAawjf6fh_53f22f.pCMOplmOO());
        } catch (Throwable unused) {
            return xxxbs8;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:114:0x013b  */
    /* JADX WARN: Code duplicated, block: B:144:0x0197  */
    /* JADX WARN: Code duplicated, block: B:153:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:159:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:168:0x01db  */
    /* JADX WARN: Code duplicated, block: B:183:0x0209  */
    /* JADX WARN: Code duplicated, block: B:189:0x0218  */
    /* JADX WARN: Code duplicated, block: B:197:0x022b  */
    /* JADX WARN: Code duplicated, block: B:203:0x023a  */
    /* JADX WARN: Code duplicated, block: B:209:0x0249  */
    /* JADX WARN: Code duplicated, block: B:215:0x0258  */
    /* JADX WARN: Code duplicated, block: B:217:0x025c  */
    /* JADX WARN: Code duplicated, block: B:57:0x007b  */
    /* JADX WARN: Code duplicated, block: B:58:0x007e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0080  */
    /* JADX WARN: Code duplicated, block: B:63:0x009e  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:99:0x010d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Support_1d9714 decorateRightRailItemModifier(Support_1d9714 xxxbs8, String str, Support_7dc2da oeH2scV0n) {
        boolean zF6rOkeW;
        boolean zGNJJJSAf;
        String string;
        int iHashCode;
        int i;
        boolean z = false;
        try {
            zF6rOkeW = SupportF6rokew_8629ba.f6rOkeW();
        } catch (Throwable unused) {
            zF6rOkeW = false;
        }
        if (zF6rOkeW) {
            SupportValueof_a1f196 k0ByhRNIW = null;
            try {
                Support_d4d68a bcoboemnl = (Support_d4d68a) UHRdfFZU.get();
                Object value = bcoboemnl != null ? bcoboemnl.getValue() : null;
                if (value instanceof SupportValueof_a1f196) {
                    k0ByhRNIW = (SupportValueof_a1f196) value;
                }
            } catch (Throwable unused2) {
            }
            try {
                Support_d4d68a bcoboemnl2 = (Support_d4d68a) c3kDDFvK3.get();
                zGNJJJSAf = bcoboemnl2 != null ? SupportCgcjahsiim_3c7454.GNJJJSAf(bcoboemnl2.getValue(), Boolean.TRUE) : false;
            } catch (Throwable unused3) {
            }
            if ((oeH2scV0n instanceof SupportF6rokew_f5dfe5) && k0ByhRNIW != null) {
                int i2 = ((SupportF6rokew_f5dfe5) oeH2scV0n).ADIKda;
                if (i2 != 4) {
                    if (i2 != 12) {
                        switch (i2) {
                            case 23:
                                if (k0ByhRNIW != SupportValueof_a1f196.rj2oTU) {
                                    if (str != null) {
                                        String lowerCase = string.toLowerCase(Locale.ROOT);
                                        SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase, "toLowerCase(...)");
                                        iHashCode = lowerCase.hashCode();
                                        if (iHashCode != -1392642657) {
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 24:
                                if (k0ByhRNIW != SupportValueof_a1f196.efpUr) {
                                    if (str != null) {
                                        String lowerCase2 = string.toLowerCase(Locale.ROOT);
                                        SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase2, "toLowerCase(...)");
                                        iHashCode = lowerCase2.hashCode();
                                        if (iHashCode != -1392642657) {
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 25:
                                if (k0ByhRNIW != SupportValueof_a1f196.ADIKda) {
                                    if (str != null) {
                                        String lowerCase3 = string.toLowerCase(Locale.ROOT);
                                        SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase3, "toLowerCase(...)");
                                        iHashCode = lowerCase3.hashCode();
                                        if (iHashCode != -1392642657) {
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 26:
                                if (k0ByhRNIW != SupportValueof_a1f196.AAWjF6fH) {
                                    if (str != null) {
                                        String lowerCase4 = string.toLowerCase(Locale.ROOT);
                                        SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase4, "toLowerCase(...)");
                                        iHashCode = lowerCase4.hashCode();
                                        if (iHashCode != -1392642657) {
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 27:
                                if (k0ByhRNIW != SupportValueof_a1f196.QVd7WzeM) {
                                    if (str != null) {
                                        String lowerCase5 = string.toLowerCase(Locale.ROOT);
                                        SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase5, "toLowerCase(...)");
                                        iHashCode = lowerCase5.hashCode();
                                        if (iHashCode != -1392642657) {
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 28:
                                if (k0ByhRNIW != SupportValueof_a1f196.yzolvGg) {
                                    if (str != null) {
                                        String lowerCase6 = string.toLowerCase(Locale.ROOT);
                                        SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase6, "toLowerCase(...)");
                                        iHashCode = lowerCase6.hashCode();
                                        if (iHashCode != -1392642657) {
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 29:
                                if (k0ByhRNIW != SupportValueof_a1f196.qLct9R1Ik) {
                                    if (str != null) {
                                        String lowerCase7 = string.toLowerCase(Locale.ROOT);
                                        SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase7, "toLowerCase(...)");
                                        iHashCode = lowerCase7.hashCode();
                                        if (iHashCode != -1392642657) {
                                        }
                                    }
                                    break;
                                }
                                break;
                            default:
                                if (str != null) {
                                    String lowerCase8 = string.toLowerCase(Locale.ROOT);
                                    SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase8, "toLowerCase(...)");
                                    iHashCode = lowerCase8.hashCode();
                                    if (iHashCode != -1392642657) {
                                    }
                                }
                                break;
                        }
                    } else if (k0ByhRNIW != SupportValueof_a1f196.nccOKIk2y) {
                        if (str != null) {
                            String lowerCase9 = string.toLowerCase(Locale.ROOT);
                            SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase9, "toLowerCase(...)");
                            iHashCode = lowerCase9.hashCode();
                            z = iHashCode != -1392642657 ? zGNJJJSAf : zGNJJJSAf;
                        }
                    }
                } else if (k0ByhRNIW != SupportValueof_a1f196.kYyJL6z) {
                    if (str != null) {
                        String lowerCase10 = string.toLowerCase(Locale.ROOT);
                        SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase10, "toLowerCase(...)");
                        iHashCode = lowerCase10.hashCode();
                        if (iHashCode != -1392642657) {
                        }
                    }
                }
                z = true;
            } else if (str != null && (string = SupportG6qht2s_f472d8.YlnM712G(str).toString()) != null) {
                String lowerCase11 = string.toLowerCase(Locale.ROOT);
                SupportCgcjahsiim_3c7454.UHRdfFZU(lowerCase11, "toLowerCase(...)");
                iHashCode = lowerCase11.hashCode();
                if (iHashCode != -1392642657 ? !lowerCase11.equals("bentuk") : !(iHashCode == -903568142 ? lowerCase11.equals("shapes") : !(iHashCode != 109399969 || !lowerCase11.equals("shape")))) {
                    if (k0ByhRNIW != null) {
                        switch (lowerCase11.hashCode()) {
                            case -1856500934:
                                if (lowerCase11.equals("sunting")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.LyrUgTu || k0ByhRNIW == SupportValueof_a1f196.wZgCypW || k0ByhRNIW == SupportValueof_a1f196.VqSO4Lt || k0ByhRNIW == SupportValueof_a1f196.K9OlLG || k0ByhRNIW == SupportValueof_a1f196.rGxYDgGQl || k0ByhRNIW == SupportValueof_a1f196.nccOKIk2y) {
                                        z = true;
                                    }
                                }
                                break;
                            case -1833928446:
                                if (lowerCase11.equals("effects")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.ADIKda) {
                                        z = true;
                                    }
                                }
                                break;
                            case -1383422182:
                                if (lowerCase11.equals("boneka")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.u7AVZt5) {
                                        z = true;
                                    }
                                }
                                break;
                            case -1367904481:
                                if (lowerCase11.equals("cahaya")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.rj2oTU) {
                                        z = true;
                                    }
                                }
                                break;
                            case -1367751899:
                                if (lowerCase11.equals("camera")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.qLct9R1Ik || k0ByhRNIW == SupportValueof_a1f196.v1apS) {
                                        z = true;
                                    }
                                }
                                break;
                            case -1367741218:
                                if (lowerCase11.equals("campur")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.QVd7WzeM) {
                                        z = true;
                                    }
                                }
                                break;
                            case -1306084975:
                                if (lowerCase11.equals("effect")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.ADIKda) {
                                        z = true;
                                    }
                                }
                                break;
                            case -1267206133:
                                if (lowerCase11.equals("opacity")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.QVd7WzeM) {
                                        z = true;
                                    }
                                }
                                break;
                            case -1138718691:
                                if (lowerCase11.equals("kamera")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.qLct9R1Ik) {
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                }
                                break;
                            case -988156458:
                                if (lowerCase11.equals("pindah")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.AAWjF6fH) {
                                        z = true;
                                    }
                                }
                                break;
                            case -977002956:
                                if (lowerCase11.equals("puppet")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.u7AVZt5) {
                                        z = true;
                                    }
                                }
                                break;
                            case -868037783:
                                if (lowerCase11.equals("topeng")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.LjzdkTaiR) {
                                        z = true;
                                    }
                                }
                                break;
                            case -810883302:
                                if (lowerCase11.equals("volume")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.yzolvGg) {
                                        z = true;
                                    }
                                }
                                break;
                            case -613908752:
                                if (lowerCase11.equals("opasitas")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.QVd7WzeM) {
                                        z = true;
                                    }
                                }
                                break;
                            case 112912:
                                if (lowerCase11.equals("rig")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.efpUr) {
                                        z = true;
                                    }
                                }
                                break;
                            case 3108362:
                                if (lowerCase11.equals("edit")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.LyrUgTu) {
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                }
                                break;
                            case 3110151:
                                if (lowerCase11.equals("efek")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.ADIKda) {
                                        z = true;
                                    }
                                }
                                break;
                            case 3344108:
                                if (lowerCase11.equals("mask")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.LjzdkTaiR) {
                                        z = true;
                                    }
                                }
                                break;
                            case 3357649:
                                if (lowerCase11.equals("move")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.AAWjF6fH) {
                                        z = true;
                                    }
                                }
                                break;
                            case 3446929:
                                if (lowerCase11.equals("pose") && k0ByhRNIW == SupportValueof_a1f196.kYyJL6z) {
                                    z = true;
                                }
                                break;
                            case 3556249:
                                if (lowerCase11.equals("teks")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.LyrUgTu) {
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                }
                                break;
                            case 3556653:
                                if (lowerCase11.equals("text")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.LyrUgTu) {
                                        z = true;
                                    } else {
                                        z = true;
                                    }
                                }
                                break;
                            case 3641992:
                                if (lowerCase11.equals("warp")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.wG8XtF) {
                                        z = true;
                                    }
                                }
                                break;
                            case 93166550:
                                if (lowerCase11.equals("audio")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.yzolvGg) {
                                        z = true;
                                    }
                                }
                                break;
                            case 93823057:
                                if (lowerCase11.equals("blend")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.QVd7WzeM) {
                                        z = true;
                                    }
                                }
                                break;
                            case 102970646:
                                if (lowerCase11.equals("light")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.rj2oTU) {
                                        z = true;
                                    }
                                }
                                break;
                            case 109641799:
                                if (lowerCase11.equals("speed")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.ETXmI) {
                                        z = true;
                                    }
                                }
                                break;
                            case 109787310:
                                if (lowerCase11.equals("suara")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.yzolvGg) {
                                        z = true;
                                    }
                                }
                                break;
                            case 472619604:
                                if (lowerCase11.equals("kecepatan")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.ETXmI) {
                                        z = true;
                                    }
                                }
                                break;
                            case 1052666732:
                                if (lowerCase11.equals("transform")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.AAWjF6fH) {
                                        z = true;
                                    }
                                }
                                break;
                            case 1936146581:
                                if (lowerCase11.equals("lengkung")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.wG8XtF) {
                                        z = true;
                                    }
                                }
                                break;
                            case 1954460585:
                                if (lowerCase11.equals("parameter")) {
                                    if (k0ByhRNIW == SupportValueof_a1f196.efpUr) {
                                        z = true;
                                    }
                                }
                                break;
                        }
                    }
                }
            }
            if (z) {
                try {
                    SupportWhjgu_85cffe tjvwlVarWhjgU = SupportEzdzcv6_ed8c25.whjgU(8.0f);
                    Support_1d9714 xxxbs8KYyJL6z = SupportA05t2pmh_8603db.kYyJL6z(SupportEzdzcv6_eee0ac.QVd7WzeM(xxxbs8, 4.0f, 2.0f), tjvwlVarWhjgU);
                    ThemeColorManager.VjuiSz15.hwGIq43();
                    int i3 = ThemeColorManager.UHRdfFZU;
                    boolean zWMfnL4Ss = ThemeColorManager.wMfnL4Ss();
                    boolean zKFWzVXZUa = ThemeColorManager.KFWzVXZUa(i3);
                    int iF7PKgqLlb0 = -637534209;
                    if (zWMfnL4Ss) {
                        i = -14803422;
                    } else if (zKFWzVXZUa) {
                        i = 419430399;
                    } else {
                        int iGKq38MfC = ThemeColorManager.GKq38MfC(-15461354, i3, 0.16f);
                        iF7PKgqLlb0 = ThemeColorManager.f7PKgqLlb0(i3, 230);
                        i = iGKq38MfC;
                    }
                    return androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(xxxbs8KYyJL6z, ThemeColorManager.Pklcmu2(i), tjvwlVarWhjgU).l844Z(new BorderModifierNodeElement(1.0f, new SupportEquals_d69b16(ThemeColorManager.Pklcmu2(iF7PKgqLlb0)), tjvwlVarWhjgU));
                } catch (Throwable unused4) {
                    return xxxbs8;
                }
            }
        }
        return xxxbs8;
    }

    public static boolean gF9zmS4() {
        try {
            return SupportF6rokew_8629ba.f6rOkeW();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static final boolean observeShowLayerOptions() {
        try {
            SupportUgssdblux_75f6ef v5wTnZNz1TwXGk = PQeTSVc;
            if (v5wTnZNz1TwXGk == null) {
                v5wTnZNz1TwXGk = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.valueOf(be1UVu8));
                PQeTSVc = v5wTnZNz1TwXGk;
            }
            Object value = v5wTnZNz1TwXGk.getValue();
            if (value instanceof Boolean) {
                return ((Boolean) value).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return be1UVu8;
    }

    public static final void registerCurveCloseCallback(Support_7dc2da oeH2scV0n) {
        hwGIq43 = oeH2scV0n != null ? new WeakReference(oeH2scV0n) : new WeakReference(null);
    }

    public static final void render(SupportUhkhm3qdn_117c78 a9wpCYS) {
        a9wpCYS.rinpGNjq6(1388412688);
        androidx.compose.p003ui.viewinterop.SupportEzdzcv6_eee0ac.f6rOkeW(new SupportInvoke_3c0529(), SupportF6rokew_26d7e9.f6rOkeW.l844Z(Suki_32756f.ezDzCv6), new SupportInvoke_0f1a4e(), a9wpCYS, 48, 0);
        a9wpCYS.VqSO4Lt(false);
    }

    public static final void renderLandscapeCenterSpacer(Object obj, SupportUhkhm3qdn_117c78 a9wpCYS) {
        if (gF9zmS4()) {
            try {
                SupportF6rokew_a741e4 jmuqrVar = obj instanceof SupportF6rokew_a741e4 ? (SupportF6rokew_a741e4) obj : null;
                if (jmuqrVar == null) {
                    jmuqrVar = SupportF6rokew_a741e4.f6rOkeW;
                }
                SupportAawjf6fh_635ea6.l844Z(a9wpCYS, jmuqrVar.f6rOkeW(SupportF6rokew_26d7e9.f6rOkeW, 1.0f, true));
            } catch (Throwable unused) {
            }
        }
    }

    public static final void renderLeftRailLayerOptionsButton(SupportUhkhm3qdn_117c78 a9wpCYS) {
        a9wpCYS.rinpGNjq6(1388412720);
        boolean zObserveShowLayerOptions = observeShowLayerOptions();
        Support_1d9714 xxxbs8IIZXRTC = ThemeColorManager.IIZXRTC(null, zObserveShowLayerOptions, 44.0f, 4.0f);
        long topBarToggleActiveIconComposeColor = zObserveShowLayerOptions ? ThemeColorManager.getTopBarToggleActiveIconComposeColor() : SupportAawjf6fh_e30dd9.l844Z;
        LandscapeIdlePanel landscapeIdlePanel = VjuiSz15;
        SupportEquals_d2032f pKZt48WhjgU = gF9zmS4;
        if (pKZt48WhjgU == null) {
            synchronized (landscapeIdlePanel) {
                pKZt48WhjgU = gF9zmS4;
                if (pKZt48WhjgU == null) {
                    SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2("Tsuki.LayerOptionsMoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.whjgU);
                    SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, GNJJJSAf(5.5f).f6rOkeW, 0, t6lqm57d, 1.0f, null, 0.0f, 1, 1, 4.0f);
                    SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, GNJJJSAf(12.0f).f6rOkeW, 0, t6lqm57d, 1.0f, null, 0.0f, 1, 1, 4.0f);
                    SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, GNJJJSAf(18.5f).f6rOkeW, 0, t6lqm57d, 1.0f, null, 0.0f, 1, 1, 4.0f);
                    pKZt48WhjgU = d5fsfvv1s.whjgU();
                    gF9zmS4 = pKZt48WhjgU;
                }
            }
        }
        SupportA05t2pmh_bd99de.ADIKda(rebHBOT7M, xxxbs8IIZXRTC, false, null, null, ViewClickListener_5f63a4.ABtCvv(1322201461, new SupportInvoke_f43311(pKZt48WhjgU, topBarToggleActiveIconComposeColor), a9wpCYS), a9wpCYS, 1572870, 60);
        a9wpCYS.VqSO4Lt(false);
    }

    public static final Support_aa037e resolveCurveColumnArrangement(Support_aa037e satmbpofb) {
        return satmbpofb;
    }

    public static final Support_1d9714 resolveCurveGraphModifier(Support_1d9714 xxxbs8) {
        return xxxbs8;
    }

    public static final Support_aa037e resolveCurvePresetsArrangement(Support_aa037e satmbpofb) {
        if (gF9zmS4()) {
            Support_aa037e satmbpofb2 = w0KhwPmH4;
            if (satmbpofb2 != null) {
                return satmbpofb2;
            }
            try {
                SupportQvd7wzem_713fd1 xckivj = new SupportQvd7wzem_713fd1(4.0f, false, new SupportInvoke_5dfd54());
                w0KhwPmH4 = xckivj;
                return xckivj;
            } catch (Throwable unused) {
            }
        }
        return satmbpofb;
    }

    public static final Support_1d9714 resolveInnerCurveCanvasModifier(Support_1d9714 xxxbs8) {
        if (!gF9zmS4()) {
            return xxxbs8;
        }
        float f = 360.0f;
        try {
            Object value = SupportF6rokew_8629ba.whjgU.getValue();
            zoc2E zoc2e = value instanceof zoc2E ? (zoc2E) value : null;
            if (zoc2e != null) {
                f = zoc2e.ADIKda;
            }
        } catch (Throwable unused) {
        }
        float f2 = (f - 77.0f) - 112.0f;
        if (f2 < 140.0f) {
            f2 = 140.0f;
        }
        try {
            return Suki_930144.f6rOkeW.f6rOkeW(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(SupportF6rokew_26d7e9.f6rOkeW, 1.0f), f2 + 24.0f), SupportA05t2pmh_dab2b6.wZgCypW);
        } catch (Throwable unused2) {
            return xxxbs8;
        }
    }

    public static final Support_aa037e resolvePanelContentArrangement(Support_aa037e satmbpofb) {
        return satmbpofb;
    }

    public static final Support_aa037e resolveRightPanelOuterArrangement(Support_aa037e satmbpofb) {
        if (!gF9zmS4()) {
            return satmbpofb;
        }
        try {
            return NetworkCallback_011370.ul9uLJUM;
        } catch (Throwable unused) {
            return satmbpofb;
        }
    }

    public static final void syncPanelState() {
        Support_d4d68a bcoboemnl;
        SupportWhjgu_4e0584 wrzndvw;
        boolean zF6rOkeW;
        try {
            Support_d4d68a bcoboemnl2 = (Support_d4d68a) GKq38MfC.get();
            if (bcoboemnl2 != null && (bcoboemnl = (Support_d4d68a) UHRdfFZU.get()) != null) {
                SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) sJLpDVHI.get();
                Support_d4d68a bcoboemnl3 = (Support_d4d68a) c3kDDFvK3.get();
                Object value = bcoboemnl2.getValue();
                String str = value instanceof String ? (String) value : null;
                boolean z = false;
                if (str != null && ku1ncc8j != null) {
                    int size = ku1ncc8j.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            wrzndvw = null;
                            break;
                        }
                        Object obj = ku1ncc8j.get(i);
                        wrzndvw = obj instanceof SupportWhjgu_4e0584 ? (SupportWhjgu_4e0584) obj : null;
                        if (wrzndvw != null && SupportCgcjahsiim_3c7454.GNJJJSAf(wrzndvw.f6rOkeW, str)) {
                            break;
                        }
                        i++;
                    }
                } else {
                    wrzndvw = null;
                    break;
                }
                if (str != null && ku1ncc8j != null && wrzndvw == null) {
                    bcoboemnl2.setValue(null);
                    str = null;
                }
                Object value2 = bcoboemnl.getValue();
                SupportValueof_a1f196 k0ByhRNIW = value2 instanceof SupportValueof_a1f196 ? (SupportValueof_a1f196) value2 : null;
                if (str == null) {
                    IIZXRTC = null;
                    CGCJaHsiIM();
                    if (be1UVu8) {
                        GKq38MfC(false);
                    }
                    if (k0ByhRNIW != SupportValueof_a1f196.O6GpiiET) {
                        TmbWSdE = null;
                        if (k0ByhRNIW != null) {
                            bcoboemnl.setValue(null);
                            return;
                        }
                        return;
                    }
                    boolean z2 = TmbWSdE != SupportValueof_a1f196.O6GpiiET;
                    if (bcoboemnl3 != null && SupportCgcjahsiim_3c7454.GNJJJSAf(bcoboemnl3.getValue(), Boolean.TRUE)) {
                        z = true;
                    }
                    if (z2 && z) {
                        if (bcoboemnl3 != null) {
                            bcoboemnl3.setValue(Boolean.FALSE);
                        }
                        TmbWSdE = k0ByhRNIW;
                        return;
                    } else if (z2 || !z) {
                        TmbWSdE = k0ByhRNIW;
                        return;
                    } else {
                        bcoboemnl.setValue(null);
                        TmbWSdE = null;
                        return;
                    }
                }
                if (k0ByhRNIW != TmbWSdE) {
                    SupportValueof_a1f196 k0ByhRNIW2 = TmbWSdE;
                    TmbWSdE = k0ByhRNIW;
                    if (k0ByhRNIW2 != null && k0ByhRNIW != null) {
                        CGCJaHsiIM();
                    }
                }
                if (k0ByhRNIW != null && be1UVu8) {
                    GKq38MfC(false);
                }
                if (bcoboemnl3 != null && SupportCgcjahsiim_3c7454.GNJJJSAf(bcoboemnl3.getValue(), Boolean.TRUE)) {
                    bcoboemnl3.setValue(Boolean.FALSE);
                }
                try {
                    zF6rOkeW = SupportF6rokew_8629ba.f6rOkeW();
                } catch (Throwable unused) {
                    zF6rOkeW = false;
                }
                if (!zF6rOkeW || str.equals(IIZXRTC)) {
                    if (zF6rOkeW) {
                        return;
                    }
                    IIZXRTC = str;
                    return;
                }
                IIZXRTC = str;
                CGCJaHsiIM();
                if (be1UVu8) {
                    GKq38MfC(false);
                }
                SupportValueof_705905 rminpd = wrzndvw != null ? wrzndvw.ezDzCv6 : null;
                if (k0ByhRNIW == null || !UHRdfFZU(k0ByhRNIW, rminpd)) {
                    SupportValueof_a1f196 k0ByhRNIW3 = rminpd == SupportValueof_705905.AUDIO ? SupportValueof_a1f196.yzolvGg : SupportValueof_a1f196.AAWjF6fH;
                    if (k0ByhRNIW != k0ByhRNIW3) {
                        bcoboemnl.setValue(k0ByhRNIW3);
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public static final Support_7dc2da wrapRightRailClick(Support_7dc2da oeH2scV0n) {
        if (oeH2scV0n == null) {
            return null;
        }
        return new SupportF6rokew_46e2aa(oeH2scV0n);
    }
}
