package support;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.widget.VideoView;
import androidx.compose.foundation.SupportEzdzcv6_eee0ac;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.Suki_32756f;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.iPX7E8r;
import androidx.compose.foundation.selection.Suki_930144;
import androidx.compose.p003ui.platform.AndroidCompositionLocals_androidKt;
import com.tsuki.mai.export.ExportCacheManager;
import com.tsuki.mai.p006ui.ThemeColorManager;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes.dex */
public abstract class SupportA05t2pmh_673af7 {
    public static final C1105w0 AAWjF6fH;
    public static final C1105w0 ADIKda;
    public static final C1105w0 ETXmI;
    public static final C1105w0 HFMOOd6dn;
    public static SupportEquals_d2032f JDp16;
    public static final C1105w0 K9OlLG;
    public static final C1105w0 LjzdkTaiR;
    public static final C1105w0 LyrUgTu;
    public static final C1105w0 O6GpiiET;
    public static final C1105w0 QVd7WzeM;
    public static final C1105w0 UgSSdblux;
    public static final C1105w0 VqSO4Lt;
    public static SupportEquals_d2032f YjE2wtb2;
    public static final C1105w0 kYyJL6z;
    public static final C1105w0 l844Z;
    public static final C1105w0 pCMOplmOO;
    public static final C1105w0 qLct9R1Ik;
    public static SupportEquals_d2032f rDKpR1;
    public static final C1105w0 rGxYDgGQl;
    public static final C1105w0 rj2oTU;
    public static final C1105w0 u7AVZt5;
    public static final C1105w0 v1apS;
    public static SupportEquals_d2032f wDcZsq;
    public static SupportEquals_d2032f wG8XtF;
    public static final C1105w0 wZgCypW;
    public static final C1105w0 yzolvGg;
    public static final float[] f6rOkeW = {0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    public static final HSWWpyqj whjgU = new HSWWpyqj();
    public static final StackTraceElement[] ezDzCv6 = new StackTraceElement[0];
    public static final ii4P44R ul9uLJUM = new ii4P44R(0, new long[0], new Object[0]);
    public static final p40 nccOKIk2y = new p40(22);
    public static final int[] efpUr = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    static {
        String str = "";
        int i = 4;
        int i2 = 20;
        l844Z = new C1105w0("gads:afs:csa:experiment_id", str, i, i2);
        UgSSdblux = new C1105w0("gads:app_index:experiment_id", str, i, i2);
        HFMOOd6dn = new C1105w0("gads:block_autoclicks_experiment_id", str, i, i2);
        pCMOplmOO = new C1105w0("gads:sdk_core_experiment_id", str, i, i2);
        ADIKda = new C1105w0("gads:spam_app_context:experiment_id", str, i, i2);
        AAWjF6fH = new C1105w0("gads:temporary_experiment_id:1", str, i, i2);
        QVd7WzeM = new C1105w0("gads:temporary_experiment_id:10", str, i, i2);
        ETXmI = new C1105w0("gads:temporary_experiment_id:11", str, i, i2);
        yzolvGg = new C1105w0("gads:temporary_experiment_id:12", str, i, i2);
        LyrUgTu = new C1105w0("gads:temporary_experiment_id:13", str, i, i2);
        wZgCypW = new C1105w0("gads:temporary_experiment_id:14", str, i, i2);
        K9OlLG = new C1105w0("gads:temporary_experiment_id:15", str, i, i2);
        VqSO4Lt = new C1105w0("gads:temporary_experiment_id:2", str, i, i2);
        qLct9R1Ik = new C1105w0("gads:temporary_experiment_id:3", str, i, i2);
        rj2oTU = new C1105w0("gads:temporary_experiment_id:4", str, i, i2);
        rGxYDgGQl = new C1105w0("gads:temporary_experiment_id:5", str, i, i2);
        O6GpiiET = new C1105w0("gads:temporary_experiment_id:6", str, i, i2);
        v1apS = new C1105w0("gads:temporary_experiment_id:7", str, i, i2);
        LjzdkTaiR = new C1105w0("gads:temporary_experiment_id:8", str, i, i2);
        kYyJL6z = new C1105w0("gads:temporary_experiment_id:9", str, i, i2);
        u7AVZt5 = new C1105w0("gads:corewebview:experiment_id", str, i, i2);
    }

    public static final void A05T2PMh(String str, Support_1d9714 xxxbs8, SupportUhkhm3qdn_117c78 a9wpCYS, int i, int i2) {
        Support_1d9714 xxxbs9;
        int i3;
        Support_1d9714 xxxbs10;
        a9wpCYS.tGbU5au(1691730336);
        int i4 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            xxxbs9 = xxxbs8;
        } else {
            xxxbs9 = xxxbs8;
            i3 = i4 | (a9wpCYS.HFMOOd6dn(xxxbs9) ? 32 : 16);
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            Support_1d9714 xxxbs11 = i5 != 0 ? SupportF6rokew_26d7e9.f6rOkeW : xxxbs9;
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            SupportEzdzcv6_65f9f5.whjgU(upperCase, xxxbs11, SupportAawjf6fh_53f22f.vnhhF08tq, SupportBecsufue_41d3a8.kYyJL6z(11), null, SupportEquals_1a8804.K9OlLG, null, SupportBecsufue_41d3a8.kYyJL6z(1), null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i3 & Token.DOT) | 102261120, 0, 261800);
            xxxbs10 = xxxbs11;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs10 = xxxbs9;
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new d4EhmVL6r(str, xxxbs10, i, i2, 1);
        }
    }

    public static final void AAWjF6fH(Object[] objArr, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS) {
        boolean zHFMOOd6dn = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zHFMOOd6dn |= a9wpCYS.HFMOOd6dn(obj);
        }
        Object objNypfFTf = a9wpCYS.NypfFTf();
        if (zHFMOOd6dn || objNypfFTf == Support_67dc41.f6rOkeW) {
            a9wpCYS.IlzY9q(new PRbpKfl(dlg4i));
        }
    }

    public static final void ABtCvv(String str, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(1054575128);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            A05T2PMh(str, null, a9wpCYS, i2 & 14, 2);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS, Suki_32756f.pCMOplmOO(SupportF6rokew_26d7e9.f6rOkeW, 8.0f));
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new skLZXB(str, i, 17);
        }
    }

    public static final void ADIKda(Object obj, Object obj2, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS) {
        boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.HFMOOd6dn(obj2);
        Object objNypfFTf = a9wpCYS.NypfFTf();
        if (zHFMOOd6dn || objNypfFTf == Support_67dc41.f6rOkeW) {
            objNypfFTf = new PRbpKfl(dlg4i);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
    }

    public static final void BeCsUfuE(NCJVZmqK nCJVZmqK, Support_c5689e dlg4i, Support_7dc2da oeH2scV0n, V7NJtcpjE v7NJtcpjE, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        int i2;
        float f;
        nCJVZmqK.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(183783764);
        int i3 = i | (a9wpCYS.HFMOOd6dn(nCJVZmqK) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(v7NJtcpjE) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS.QVd7WzeM(OiS52pa.f6rOkeW);
            SupportEzdzcv6_de577c i54hsdtQVd7WzeM = SupportAawjf6fh_8b5e3d.QVd7WzeM(a9wpCYS);
            RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            int iTbvUv = rIs4oPKOG.tbvUv(4.0f);
            int iTbvUv2 = rIs4oPKOG.tbvUv(8.0f);
            int iTbvUv3 = rIs4oPKOG.tbvUv(16.0f);
            WeakHashMap weakHashMap = DVH0zZ.v1apS;
            int iMax = Math.max(SidGeT8.LyrUgTu(a9wpCYS).l844Z.l844Z().ul9uLJUM, SidGeT8.LyrUgTu(a9wpCYS).ul9uLJUM.l844Z().ul9uLJUM);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = Support_67dc41.f6rOkeW;
            if (objNypfFTf == ss1Var) {
                objNypfFTf = H6OWkXZ5h.yzolvGg(-1, a9wpCYS);
            }
            rDGEZzxE rdgezzxe = (rDGEZzxE) objNypfFTf;
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (objNypfFTf2 == ss1Var) {
                objNypfFTf2 = H6OWkXZ5h.yzolvGg(Integer.MAX_VALUE, a9wpCYS);
            }
            rDGEZzxE rdgezzxe2 = (rDGEZzxE) objNypfFTf2;
            boolean zL844Z = a9wpCYS.l844Z(iTbvUv) | a9wpCYS.l844Z(iTbvUv2) | a9wpCYS.l844Z(iTbvUv3) | a9wpCYS.l844Z(iMax);
            Object objNypfFTf3 = a9wpCYS.NypfFTf();
            if (zL844Z || objNypfFTf3 == ss1Var) {
                i2 = Integer.MAX_VALUE;
                objNypfFTf3 = new KBPp3(iTbvUv, iTbvUv2, iTbvUv3, iMax, new LOUczobE(rdgezzxe, 20, rdgezzxe2));
                a9wpCYS.IlzY9q(objNypfFTf3);
            } else {
                i2 = Integer.MAX_VALUE;
            }
            KBPp3 kBPp3 = (KBPp3) objNypfFTf3;
            if (rdgezzxe2.HFMOOd6dn() == i2) {
                f = Float.POSITIVE_INFINITY;
            } else {
                zoc2E zoc2e = new zoc2E(rIs4oPKOG.UhKhm3qDn(rdgezzxe2.HFMOOd6dn()) - 6.0f);
                zoc2E zoc2e2 = new zoc2E(80.0f);
                if (zoc2e.compareTo(zoc2e2) < 0) {
                    zoc2e = zoc2e2;
                }
                f = zoc2e.ADIKda;
            }
            M5fnhTK.f6rOkeW(kBPp3, oeH2scV0n, new Eq1ja(14, true), ViewClickListener_5f63a4.ABtCvv(-1178035470, new zNOKuDf(f, i54hsdtQVd7WzeM, rdgezzxe, v7NJtcpjE, clntcv2m, nCJVZmqK, dlg4i), a9wpCYS), a9wpCYS, 3504, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new bERKTYS2P(nCJVZmqK, dlg4i, oeH2scV0n, v7NJtcpjE, i, 12);
        }
    }

    public static final String CaRhJh1(float f) {
        int iJYycKj = QJYaQJypl.JYycKj(f * 10.0f);
        if (iJYycKj < 0) {
            iJYycKj = 0;
        }
        return (iJYycKj / 10) + "." + (iJYycKj % 10);
    }

    public static final long DVehOvVpO(iPX7E8r ipx7e8r, float f, float f2, SupportUhkhm3qdn_117c78 a9wpCYS) {
        zoc2E zoc2e = new zoc2E(((Configuration) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.f6rOkeW)).screenHeightDp * 0.5f);
        zoc2E zoc2e2 = new zoc2E(520.0f);
        if (zoc2e.compareTo(zoc2e2) > 0) {
            zoc2e = zoc2e2;
        }
        boolean zEzDzCv6 = uj7tU9.ezDzCv6(ipx7e8r.whjgU);
        float f3 = zoc2e.ADIKda;
        Comparable comparableBeCsUfuE = SupportA05t2pmh_a7e81a.BeCsUfuE(new zoc2E(zEzDzCv6 ? ipx7e8r.whjgU() - f2 : f3), new zoc2E(f3));
        zoc2E zoc2e3 = new zoc2E(0.0f);
        if (((zoc2E) comparableBeCsUfuE).compareTo(zoc2e3) < 0) {
            comparableBeCsUfuE = zoc2e3;
        }
        float f4 = ((zoc2E) comparableBeCsUfuE).ADIKda;
        Float fValueOf = Float.valueOf(f);
        if (f <= 0.0f || Math.abs(f) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
        return Float.compare(ipx7e8r.ezDzCv6() / fFloatValue, f4) <= 0 ? ViewClickListener_5f63a4.ezDzCv6(ipx7e8r.ezDzCv6(), ipx7e8r.ezDzCv6() / fFloatValue) : ViewClickListener_5f63a4.ezDzCv6(fFloatValue * f4, f4);
    }

    public static final void DeqBrqJkz(Object obj, Object obj2, Support_340a26 hZG6iE9, SupportUhkhm3qdn_117c78 a9wpCYS) {
        URTwCe9Pt uRTwCe9Pt = a9wpCYS.NypfFTf;
        boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.HFMOOd6dn(obj2);
        Object objNypfFTf = a9wpCYS.NypfFTf();
        if (zHFMOOd6dn || objNypfFTf == Support_67dc41.f6rOkeW) {
            objNypfFTf = new iL5azNS(uRTwCe9Pt, hZG6iE9);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
    }

    /* JADX WARN: Code duplicated, block: B:273:0x06c1  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void ETXmI(final String str, final String str2, final Support_7dc2da oeH2scV0n, final Support_7dc2da oeH2scV0n2, final SupportEquals_867610 xiow1c, final long j, Support_1d9714 xxxbs8, SupportUhkhm3qdn_117c78 a9wpCYS, final int i) {
        final Support_1d9714 xxxbs9;
        Support_d4d68a bcoboemnl;
        Support_205ba0 skjdi;
        Object obj;
        Object obj2;
        int i2;
        long j2;
        Context context;
        Support_d4d68a bcoboemnl2;
        Support_d4d68a bcoboemnl3;
        int i3;
        Support_d4d68a bcoboemnl4;
        final Support_d4d68a bcoboemnl5;
        final Support_d4d68a bcoboemnl6;
        Context context2;
        List list;
        Support_205ba0 skjdi2;
        Object obj3;
        int i4;
        Object obj4;
        Support_7dc2da oeH2scV0n3;
        Support_d4d68a bcoboemnl7;
        Support_d4d68a bcoboemnl8;
        Object obj5;
        int iRound;
        float f;
        String strConcat;
        String strAVT8UTdKa;
        int iIntValue;
        SupportF6rokew_543f96 ov6mvb;
        Object next;
        Object obj6;
        str.getClass();
        str2.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(83924646);
        int i5 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xiow1c) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j) ? 131072 : Parser.ARGC_LIMIT) | 1572864;
        if (a9wpCYS.EdgpIq(i5 & 1, (599187 & i5) != 599186)) {
            int iMin = Math.min(xiow1c.f6rOkeW, xiow1c.whjgU);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            Object obj7 = Support_67dc41.f6rOkeW;
            Object obj8 = objNypfFTf;
            if (objNypfFTf == obj7) {
                if (iMin <= 720) {
                    obj6 = "720p";
                } else {
                    obj6 = iMin <= 1080 ? "1080p" : "4K";
                }
                Object objNz1TwXGk = SupportA05t2pmh_c9af92.Nz1TwXGk(obj6);
                a9wpCYS.IlzY9q(objNz1TwXGk);
                obj8 = objNz1TwXGk;
            }
            final Support_d4d68a bcoboemnl9 = (Support_d4d68a) obj8;
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            Object obj9 = objNypfFTf2;
            if (objNypfFTf2 == obj7) {
                Object objNz1TwXGk2 = SupportA05t2pmh_c9af92.Nz1TwXGk(Integer.valueOf(p54LN8d.Nz1TwXGk(xiow1c.ezDzCv6, 1, 120)));
                a9wpCYS.IlzY9q(objNz1TwXGk2);
                obj9 = objNz1TwXGk2;
            }
            final Support_d4d68a bcoboemnl10 = (Support_d4d68a) obj9;
            Object objNypfFTf3 = a9wpCYS.NypfFTf();
            Object obj10 = objNypfFTf3;
            if (objNypfFTf3 == obj7) {
                Object objNz1TwXGk3 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNz1TwXGk3);
                obj10 = objNz1TwXGk3;
            }
            final Support_d4d68a bcoboemnl11 = (Support_d4d68a) obj10;
            Object objNypfFTf4 = a9wpCYS.NypfFTf();
            Object obj11 = objNypfFTf4;
            if (objNypfFTf4 == obj7) {
                Object objNz1TwXGk4 = SupportA05t2pmh_c9af92.Nz1TwXGk(Float.valueOf(0.0f));
                a9wpCYS.IlzY9q(objNz1TwXGk4);
                obj11 = objNz1TwXGk4;
            }
            final Support_d4d68a bcoboemnl12 = (Support_d4d68a) obj11;
            Object objNypfFTf5 = a9wpCYS.NypfFTf();
            Object obj12 = objNypfFTf5;
            if (objNypfFTf5 == obj7) {
                Object objNz1TwXGk5 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNz1TwXGk5);
                obj12 = objNz1TwXGk5;
            }
            final Support_d4d68a bcoboemnl13 = (Support_d4d68a) obj12;
            Object objNypfFTf6 = a9wpCYS.NypfFTf();
            Object obj13 = objNypfFTf6;
            if (objNypfFTf6 == obj7) {
                Object objNz1TwXGk6 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNz1TwXGk6);
                obj13 = objNz1TwXGk6;
            }
            final Support_d4d68a bcoboemnl14 = (Support_d4d68a) obj13;
            Object objNypfFTf7 = a9wpCYS.NypfFTf();
            Object obj14 = objNypfFTf7;
            if (objNypfFTf7 == obj7) {
                Object objNz1TwXGk7 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNz1TwXGk7);
                obj14 = objNz1TwXGk7;
            }
            final Support_d4d68a bcoboemnl15 = (Support_d4d68a) obj14;
            Object objNypfFTf8 = a9wpCYS.NypfFTf();
            Object obj15 = objNypfFTf8;
            if (objNypfFTf8 == obj7) {
                Object objNz1TwXGk8 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNz1TwXGk8);
                obj15 = objNz1TwXGk8;
            }
            final Support_d4d68a bcoboemnl16 = (Support_d4d68a) obj15;
            Object objNypfFTf9 = a9wpCYS.NypfFTf();
            Object obj16 = objNypfFTf9;
            if (objNypfFTf9 == obj7) {
                Object cc6426 = new cC6426(0L);
                a9wpCYS.IlzY9q(cc6426);
                obj16 = cc6426;
            }
            final cC6426 cc6427 = (cC6426) obj16;
            Object objNypfFTf10 = a9wpCYS.NypfFTf();
            Object obj17 = objNypfFTf10;
            if (objNypfFTf10 == obj7) {
                Object objNz1TwXGk9 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNz1TwXGk9);
                obj17 = objNz1TwXGk9;
            }
            final Support_d4d68a bcoboemnl17 = (Support_d4d68a) obj17;
            Object objNypfFTf11 = a9wpCYS.NypfFTf();
            Object obj18 = objNypfFTf11;
            if (objNypfFTf11 == obj7) {
                Object objNz1TwXGk10 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNz1TwXGk10);
                obj18 = objNz1TwXGk10;
            }
            final Support_d4d68a bcoboemnl18 = (Support_d4d68a) obj18;
            Object objNypfFTf12 = a9wpCYS.NypfFTf();
            Object obj19 = objNypfFTf12;
            if (objNypfFTf12 == obj7) {
                Object objNz1TwXGk11 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNz1TwXGk11);
                obj19 = objNz1TwXGk11;
            }
            Support_d4d68a bcoboemnl19 = (Support_d4d68a) obj19;
            Object objNypfFTf13 = a9wpCYS.NypfFTf();
            Object obj20 = objNypfFTf13;
            if (objNypfFTf13 == obj7) {
                Object objNz1TwXGk12 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNz1TwXGk12);
                obj20 = objNz1TwXGk12;
            }
            final Support_d4d68a bcoboemnl20 = (Support_d4d68a) obj20;
            Object objNypfFTf14 = a9wpCYS.NypfFTf();
            Object obj21 = objNypfFTf14;
            if (objNypfFTf14 == obj7) {
                Object objNz1TwXGk13 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNz1TwXGk13);
                obj21 = objNz1TwXGk13;
            }
            final Support_d4d68a bcoboemnl21 = (Support_d4d68a) obj21;
            Object objNypfFTf15 = a9wpCYS.NypfFTf();
            Object obj22 = objNypfFTf15;
            if (objNypfFTf15 == obj7) {
                Object objNz1TwXGk14 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNz1TwXGk14);
                obj22 = objNz1TwXGk14;
            }
            final Support_d4d68a bcoboemnl22 = (Support_d4d68a) obj22;
            Object objNypfFTf16 = a9wpCYS.NypfFTf();
            Object obj23 = objNypfFTf16;
            if (objNypfFTf16 == obj7) {
                Object objNz1TwXGk15 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNz1TwXGk15);
                obj23 = objNz1TwXGk15;
            }
            Support_d4d68a bcoboemnl23 = (Support_d4d68a) obj23;
            Object objNypfFTf17 = a9wpCYS.NypfFTf();
            Object obj24 = objNypfFTf17;
            if (objNypfFTf17 == obj7) {
                Object objNz1TwXGk16 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNz1TwXGk16);
                obj24 = objNz1TwXGk16;
            }
            final Support_d4d68a bcoboemnl24 = (Support_d4d68a) obj24;
            Context context3 = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            final Support_169a62 clntcv2m = (Support_169a62) a9wpCYS.QVd7WzeM(OiS52pa.f6rOkeW);
            Object objNypfFTf18 = a9wpCYS.NypfFTf();
            Object obj25 = objNypfFTf18;
            if (objNypfFTf18 == obj7) {
                Object objBZnQgG = bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(objBZnQgG);
                obj25 = objBZnQgG;
            }
            final umLoksz umloksz = (umLoksz) obj25;
            Object objNypfFTf19 = a9wpCYS.NypfFTf();
            if (objNypfFTf19 == obj7) {
                context3.getClass();
                SupportF6rokew_543f96 ov6mvb2 = SupportF6rokew_543f96.ezDzCv6;
                bcoboemnl = bcoboemnl19;
                String string = ((SharedPreferences) merbN6e.udFZ2CUi(context3, "tsuki_settings").AAWjF6fH).getString("export_bitrate", null);
                if (string == null || SupportA05t2pmh_43dce3.M2b6zB(string)) {
                    skjdi = null;
                    ov6mvb = SupportF6rokew_543f96.ezDzCv6;
                } else {
                    skjdi = null;
                    String strRB9Whqf = SupportA05t2pmh_43dce3.RB9Whqf(string, ':', string);
                    SupportValueof_1fe402.QVd7WzeM.getClass();
                    Iterator it = SupportValueof_1fe402.wZgCypW.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((SupportValueof_1fe402) next).ADIKda.equals(strRB9Whqf));
                    SupportValueof_1fe402 ou8pzVar = (SupportValueof_1fe402) next;
                    if (ou8pzVar == null) {
                        ov6mvb = SupportF6rokew_543f96.ezDzCv6;
                    } else {
                        Float fYjE2wtb2 = HmzFimK.YjE2wtb2(SupportA05t2pmh_43dce3.Jtx7w0m(string, ':', ""));
                        ov6mvb = new SupportF6rokew_543f96(ou8pzVar, VVuLd.IexGxNR(fYjE2wtb2 != null ? fYjE2wtb2.floatValue() : 12.0f) / 1000000.0f);
                    }
                }
                SupportUgssdblux_75f6ef v5wTnZNz1TwXGk = SupportA05t2pmh_c9af92.Nz1TwXGk(ov6mvb);
                a9wpCYS.IlzY9q(v5wTnZNz1TwXGk);
                ExportCacheManager.stageRestoreArgs(context3, str, str2, xiow1c);
                ExportCacheManager.tryRestoreOnOpen(bcoboemnl9, bcoboemnl10, v5wTnZNz1TwXGk, bcoboemnl);
                obj = v5wTnZNz1TwXGk;
            } else {
                bcoboemnl = bcoboemnl19;
                skjdi = null;
                obj = objNypfFTf19;
            }
            Support_d4d68a bcoboemnl25 = (Support_d4d68a) obj;
            Object objNypfFTf20 = a9wpCYS.NypfFTf();
            Object obj26 = objNypfFTf20;
            if (objNypfFTf20 == obj7) {
                Object objNz1TwXGk17 = SupportA05t2pmh_c9af92.Nz1TwXGk(skjdi);
                a9wpCYS.IlzY9q(objNz1TwXGk17);
                obj26 = objNz1TwXGk17;
            }
            final Support_d4d68a bcoboemnl26 = (Support_d4d68a) obj26;
            JnfqfOBx jnfqfOBx = new JnfqfOBx(5);
            boolean zADIKda = a9wpCYS.ADIKda(clntcv2m);
            Object objNypfFTf21 = a9wpCYS.NypfFTf();
            if (zADIKda || objNypfFTf21 == obj7) {
                objNypfFTf21 = new qVqctzF(clntcv2m, bcoboemnl26, bcoboemnl15, bcoboemnl14, 0);
                a9wpCYS.IlzY9q(objNypfFTf21);
            }
            final sqkxMv2h sqkxmv2hQsFrG = SupportA05t2pmh_bd99de.QsFrG(jnfqfOBx, (Support_c5689e) objNypfFTf21, a9wpCYS, 0);
            SupportAawjf6fh_69b418 bw8tfpp = SupportEzdzcv6_b7adf3.f6rOkeW;
            Support_d4d68a bcoboemnlWZgCypW = SupportA05t2pmh_c9af92.wZgCypW(SupportEzdzcv6_b7adf3.whjgU, a9wpCYS);
            Object objNypfFTf22 = a9wpCYS.NypfFTf();
            Object obj27 = objNypfFTf22;
            if (objNypfFTf22 == obj7) {
                Object objNz1TwXGk18 = SupportA05t2pmh_c9af92.Nz1TwXGk(skjdi);
                a9wpCYS.IlzY9q(objNz1TwXGk18);
                obj27 = objNz1TwXGk18;
            }
            final Support_d4d68a bcoboemnl27 = (Support_d4d68a) obj27;
            int i6 = i5 & 14;
            boolean z = i6 == 4;
            Object objNypfFTf23 = a9wpCYS.NypfFTf();
            Object obj28 = objNypfFTf23;
            if (z || objNypfFTf23 == obj7) {
                Object objNz1TwXGk19 = SupportA05t2pmh_c9af92.Nz1TwXGk(skjdi);
                a9wpCYS.IlzY9q(objNz1TwXGk19);
                obj28 = objNz1TwXGk19;
            }
            Support_d4d68a bcoboemnl28 = (Support_d4d68a) obj28;
            boolean z2 = i6 == 4;
            Object objNypfFTf24 = a9wpCYS.NypfFTf();
            Object obj29 = objNypfFTf24;
            if (z2 || objNypfFTf24 == obj7) {
                Object objNz1TwXGk20 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNz1TwXGk20);
                obj29 = objNz1TwXGk20;
            }
            Support_d4d68a bcoboemnl29 = (Support_d4d68a) obj29;
            boolean zADIKda2 = a9wpCYS.ADIKda(context3) | (i6 == 4) | ((i5 & Token.DOT) == 32) | a9wpCYS.HFMOOd6dn(bcoboemnl28) | a9wpCYS.HFMOOd6dn(bcoboemnl29);
            Object objNypfFTf25 = a9wpCYS.NypfFTf();
            if (zADIKda2 || objNypfFTf25 == obj7) {
                obj2 = obj7;
                i2 = 0;
                j2 = 0;
                context = context3;
                Object ruzapgb = new ruZAPGb(9, (Support_205ba0) null, bcoboemnl27, bcoboemnl28, bcoboemnl29, context, str, str2);
                bcoboemnl2 = bcoboemnl28;
                bcoboemnl3 = bcoboemnl29;
                i3 = 5;
                a9wpCYS.IlzY9q(ruzapgb);
                objNypfFTf25 = ruzapgb;
            } else {
                bcoboemnl2 = bcoboemnl28;
                i2 = 0;
                j2 = 0;
                i3 = 5;
                obj2 = obj7;
                bcoboemnl3 = bcoboemnl29;
                context = context3;
            }
            HyZdy(a9wpCYS, (Support_340a26) objNypfFTf25, str);
            int i7 = i5 & 57344;
            boolean z3 = ((((a9wpCYS.HFMOOd6dn((String) bcoboemnl9.getValue()) ? 1 : 0) | ((r47 == 4 ? 1 : i2) | (i7 == 16384 ? 1 : i2))) | (a9wpCYS.l844Z(u7AVZt5(bcoboemnl10)) ? 1 : 0)) == true ? 1 : 0) | (a9wpCYS.HFMOOd6dn((SupportF6rokew_543f96) bcoboemnl25.getValue()) ? 1 : 0) | (a9wpCYS.HFMOOd6dn((Long) bcoboemnl2.getValue()) ? 1 : 0);
            Object objNypfFTf26 = a9wpCYS.NypfFTf();
            Object obj30 = objNypfFTf26;
            if (z3 || objNypfFTf26 == obj2) {
                Object objNz1TwXGk21 = SupportA05t2pmh_c9af92.Nz1TwXGk(skjdi);
                a9wpCYS.IlzY9q(objNz1TwXGk21);
                obj30 = objNz1TwXGk21;
            }
            Support_d4d68a bcoboemnl30 = (Support_d4d68a) obj30;
            Object[] objArr = {str, xiow1c, (String) bcoboemnl9.getValue(), Integer.valueOf(((Number) bcoboemnl10.getValue()).intValue()), (SupportF6rokew_543f96) bcoboemnl25.getValue(), (Long) bcoboemnl2.getValue()};
            int i8 = (a9wpCYS.HFMOOd6dn(bcoboemnl2) ? 1 : 0) | (a9wpCYS.HFMOOd6dn(bcoboemnl30) ? 1 : 0) | (a9wpCYS.ADIKda(context) ? 1 : 0) | (i6 == 4 ? 1 : i2) | (i7 == 16384 ? 1 : i2);
            Object objNypfFTf27 = a9wpCYS.NypfFTf();
            if (i8 != 0 || objNypfFTf27 == obj2) {
                Support_d4d68a bcoboemnl31 = bcoboemnl2;
                Context context4 = context;
                Object gstqlcx = new gsTqLCx(bcoboemnl31, context4, str, xiow1c, bcoboemnl9, bcoboemnl10, bcoboemnl25, bcoboemnl30, null);
                bcoboemnl4 = bcoboemnl31;
                bcoboemnl5 = bcoboemnl25;
                bcoboemnl6 = bcoboemnl30;
                context2 = context4;
                a9wpCYS.IlzY9q(gstqlcx);
                objNypfFTf27 = gstqlcx;
            } else {
                bcoboemnl5 = bcoboemnl25;
                bcoboemnl4 = bcoboemnl2;
                context2 = context;
                bcoboemnl6 = bcoboemnl30;
            }
            vnhhF08tq(objArr, (Support_340a26) objNypfFTf27, a9wpCYS);
            Object objNypfFTf28 = a9wpCYS.NypfFTf();
            Object obj31 = objNypfFTf28;
            if (objNypfFTf28 == obj2) {
                Object objNz1TwXGk22 = SupportA05t2pmh_c9af92.Nz1TwXGk(skjdi);
                a9wpCYS.IlzY9q(objNz1TwXGk22);
                obj31 = objNz1TwXGk22;
            }
            final Support_d4d68a bcoboemnl32 = (Support_d4d68a) obj31;
            int i9 = (((Boolean) bcoboemnlWZgCypW.getValue()).booleanValue() && ((w92sRi2E8) bcoboemnl32.getValue()) == w92sRi2E8.AAWjF6fH) ? 1 : i2;
            n5w0Vs4q n5w0vs4q = n5w0Vs4q.f6rOkeW;
            Support_d4d68a bcoboemnlWZgCypW2 = SupportA05t2pmh_c9af92.wZgCypW(n5w0Vs4q.l844Z, a9wpCYS);
            int i10 = ((((Boolean) bcoboemnlWZgCypW.getValue()).booleanValue() && i9 == 0) || (list = (List) bcoboemnl27.getValue()) == null || list.isEmpty() || (((Boolean) bcoboemnlWZgCypW2.getValue()).booleanValue() && !((Boolean) bcoboemnlWZgCypW.getValue()).booleanValue())) ? i2 : 1;
            final boolean z4 = (i10 == 0 || ((Boolean) bcoboemnlWZgCypW.getValue()).booleanValue() || !((Boolean) SupportA05t2pmh_c9af92.wZgCypW(SupportEzdzcv6_b7adf3.ul9uLJUM, a9wpCYS).getValue()).booleanValue()) ? i2 : 1;
            Object objNypfFTf29 = a9wpCYS.NypfFTf();
            Object obj32 = objNypfFTf29;
            if (objNypfFTf29 == obj2) {
                Object objNz1TwXGk23 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNz1TwXGk23);
                obj32 = objNz1TwXGk23;
            }
            final Support_d4d68a bcoboemnl33 = (Support_d4d68a) obj32;
            Object objNypfFTf30 = a9wpCYS.NypfFTf();
            Object obj33 = objNypfFTf30;
            if (objNypfFTf30 == obj2) {
                Object objNz1TwXGk24 = SupportA05t2pmh_c9af92.Nz1TwXGk(skjdi);
                a9wpCYS.IlzY9q(objNz1TwXGk24);
                obj33 = objNz1TwXGk24;
            }
            final Support_d4d68a bcoboemnl34 = (Support_d4d68a) obj33;
            Object objNypfFTf31 = a9wpCYS.NypfFTf();
            Object obj34 = objNypfFTf31;
            if (objNypfFTf31 == obj2) {
                Object objNz1TwXGk25 = SupportA05t2pmh_c9af92.Nz1TwXGk(Integer.valueOf(i2));
                a9wpCYS.IlzY9q(objNz1TwXGk25);
                obj34 = objNz1TwXGk25;
            }
            final Support_d4d68a bcoboemnl35 = (Support_d4d68a) obj34;
            Boolean bool = (Boolean) bcoboemnl33.getValue();
            bool.getClass();
            Object objNypfFTf32 = a9wpCYS.NypfFTf();
            if (objNypfFTf32 == obj2) {
                skjdi2 = skjdi;
                Object czVczO4a0 = new CzVczO4a0(bcoboemnl35, skjdi2, 2);
                a9wpCYS.IlzY9q(czVczO4a0);
                obj3 = czVczO4a0;
            } else {
                skjdi2 = skjdi;
                obj3 = objNypfFTf32;
            }
            HyZdy(a9wpCYS, (Support_340a26) obj3, bool);
            Object objNypfFTf33 = a9wpCYS.NypfFTf();
            Object obj35 = objNypfFTf33;
            if (objNypfFTf33 == obj2) {
                Object objNz1TwXGk26 = SupportA05t2pmh_c9af92.Nz1TwXGk(skjdi2);
                a9wpCYS.IlzY9q(objNz1TwXGk26);
                obj35 = objNz1TwXGk26;
            }
            final Support_d4d68a bcoboemnl36 = (Support_d4d68a) obj35;
            Boolean bool2 = (Boolean) bcoboemnlWZgCypW2.getValue();
            bool2.getClass();
            boolean zADIKda3 = a9wpCYS.ADIKda(context2);
            Object objNypfFTf34 = a9wpCYS.NypfFTf();
            if (zADIKda3 || objNypfFTf34 == obj2) {
                i4 = i2;
                Object o1cghlga = new o1cGhLgA(context2, bcoboemnl36, skjdi2, i4);
                a9wpCYS.IlzY9q(o1cghlga);
                obj4 = o1cghlga;
            } else {
                i4 = i2;
                obj4 = objNypfFTf34;
            }
            HyZdy(a9wpCYS, (Support_340a26) obj4, bool2);
            Object objNypfFTf35 = a9wpCYS.NypfFTf();
            Object obj36 = objNypfFTf35;
            if (objNypfFTf35 == obj2) {
                Object objNz1TwXGk27 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNz1TwXGk27);
                obj36 = objNz1TwXGk27;
            }
            final Support_d4d68a bcoboemnl37 = (Support_d4d68a) obj36;
            boolean z5 = (efpUr(bcoboemnl11) || LjzdkTaiR(bcoboemnl21) || O6GpiiET(bcoboemnl20) || ((Support_7dc2da) bcoboemnl26.getValue()) != null) ? i4 : 1;
            Object objNypfFTf36 = a9wpCYS.NypfFTf();
            if (objNypfFTf36 == obj2) {
                oeH2scV0n3 = oeH2scV0n;
                bcoboemnl7 = bcoboemnl;
                bcoboemnl8 = bcoboemnl23;
                Object xp2aC = new Xp2aC(oeH2scV0n3, bcoboemnl7, bcoboemnl8, 2);
                a9wpCYS.IlzY9q(xp2aC);
                obj5 = xp2aC;
            } else {
                oeH2scV0n3 = oeH2scV0n;
                bcoboemnl7 = bcoboemnl;
                bcoboemnl8 = bcoboemnl23;
                obj5 = objNypfFTf36;
            }
            q6Jrxn.whjgU(z5, (Support_7dc2da) obj5, a9wpCYS, 0, 0);
            String str3 = (String) bcoboemnl9.getValue();
            SupportValueof_0921ec.QVd7WzeM.getClass();
            SupportValueof_0921ec grZwgLyrUgTu = SupportLjzdktair_ea712e.LyrUgTu(str3);
            int iIntValue2 = ((Number) bcoboemnl10.getValue()).intValue();
            Support_d4d68a bcoboemnl38 = bcoboemnl4;
            SupportF6rokew_543f96 ov6mvb3 = (SupportF6rokew_543f96) bcoboemnl5.getValue();
            ov6mvb3.getClass();
            float fF6rOkeW = xiow1c.f6rOkeW();
            float f2 = 1.0f;
            int iRound2 = grZwgLyrUgTu.AAWjF6fH;
            if (fF6rOkeW >= 1.0f) {
                iRound = iRound2;
                iRound2 = Math.round(iRound2 * fF6rOkeW);
            } else {
                iRound = Math.round(iRound2 / fF6rOkeW);
            }
            if (iRound2 % 2 != 0) {
                iRound2++;
            }
            if (iRound % 2 != 0) {
                iRound++;
            }
            boolean z6 = z5;
            int iBeCsUfuE = (int) p54LN8d.BeCsUfuE((long) (((double) Integer.valueOf(iRound2).intValue()) * ((double) Integer.valueOf(iRound).intValue()) * ((double) iIntValue2) * 0.16d), 2000000L, 60000000L);
            SupportValueof_1fe402 ou8pzVar2 = ov6mvb3.f6rOkeW;
            int iOrdinal = ou8pzVar2.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != i3) {
                    iBeCsUfuE = (int) p54LN8d.BeCsUfuE(QJYaQJypl.RJNeFuOXC(((double) iBeCsUfuE) * ou8pzVar2.AAWjF6fH), 1000000L, 100000000L);
                } else {
                    SupportF6rokew_543f96 ov6mvb4 = SupportF6rokew_543f96.ezDzCv6;
                    iBeCsUfuE = VVuLd.IexGxNR(ov6mvb3.whjgU);
                }
            }
            Long l = (Long) bcoboemnl38.getValue();
            if (l != null) {
                long jLongValue = l.longValue();
                P3kFyK0g4 p3kFyK0g4 = (P3kFyK0g4) bcoboemnl6.getValue();
                if (p3kFyK0g4 != null) {
                    int i11 = p3kFyK0g4.AAWjF6fH;
                    Integer numValueOf = i11 > 0 ? Integer.valueOf(i11) : null;
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = iBeCsUfuE;
                    }
                } else {
                    iIntValue = iBeCsUfuE;
                }
                long j3 = iIntValue;
                if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                    j2 = 192000;
                }
                strConcat = "~".concat(VVuLd.v1apS(((j3 + j2) * jLongValue) / 8000));
            } else {
                String str4 = (String) bcoboemnl9.getValue();
                int iHashCode = str4.hashCode();
                if (iHashCode != 1687) {
                    if (iHashCode != 1688155) {
                        if (iHashCode == 46737913) {
                            str4.equals("1080p");
                        }
                    } else if (str4.equals("720p")) {
                        f = 0.5f;
                    }
                } else {
                    f = !str4.equals("4K") ? 1.0f : 4.0f;
                }
                int iIntValue3 = ((Number) bcoboemnl10.getValue()).intValue();
                if (iIntValue3 == 24) {
                    f2 = 0.8f;
                } else if (iIntValue3 != 30 && iIntValue3 == 60) {
                    f2 = 1.8f;
                }
                strConcat = "~" + (QJYaQJypl.JYycKj(((f * 12.5f) * f2) * 10.0f) / 10.0f) + " MB";
            }
            final String str5 = strConcat;
            if (yzolvGg(bcoboemnl12) < 0.3f) {
                strAVT8UTdKa = clntcv2m.mEMVIKn1G();
            } else if (((Number) bcoboemnl12.getValue()).floatValue() < 0.7f) {
                strAVT8UTdKa = clntcv2m.xNkxVAt((int) (((Number) bcoboemnl12.getValue()).floatValue() * 100.0f));
            } else {
                strAVT8UTdKa = ((Number) bcoboemnl12.getValue()).floatValue() < 0.95f ? clntcv2m.aVT8UTdKa() : clntcv2m.xNkxVAt(100);
            }
            final String str6 = strAVT8UTdKa;
            final Support_d4d68a bcoboemnl39 = bcoboemnl7;
            final Support_d4d68a bcoboemnl40 = bcoboemnl8;
            SupportEtxmi_0ad8ed i5TUgJERABtCvv = ViewClickListener_5f63a4.ABtCvv(-41597846, new rKEKClb(clntcv2m, str2, z6, oeH2scV0n3, bcoboemnl39, bcoboemnl40), a9wpCYS);
            SupportUgssdblux_75f6ef v5wTnZ = SupportAawjf6fh_53f22f.f6rOkeW;
            final int i12 = iBeCsUfuE;
            final Context context5 = context2;
            final boolean z7 = i9;
            final boolean z8 = i10;
            kkE67MZZm.ezDzCv6(null, i5TUgJERABtCvv, null, null, null, 0, SupportAawjf6fh_53f22f.ADIKda, 0L, null, ViewClickListener_5f63a4.ABtCvv(-810490891, new GDlMcAC() { // from class: Q208zQ
                @Override // p000.GDlMcAC
                public final Object whjgU(Object obj37, Object obj38, Object obj39) {
                    int iIntValue4 = ((Integer) obj39).intValue();
                    SupportA05t2pmh_673af7.LyrUgTu(bcoboemnl11, bcoboemnl21, bcoboemnl13, bcoboemnl14, bcoboemnl39, bcoboemnl40, z8, z7, z4, context5, umloksz, str, str2, xiow1c, clntcv2m, i12, str5, j, oeH2scV0n2, bcoboemnl9, bcoboemnl6, bcoboemnl10, bcoboemnl5, bcoboemnl37, bcoboemnl32, bcoboemnl15, bcoboemnl16, bcoboemnl27, bcoboemnl22, bcoboemnl36, bcoboemnl33, bcoboemnl35, bcoboemnl34, cc6427, bcoboemnl12, bcoboemnl18, oeH2scV0n, str6, bcoboemnl17, bcoboemnl24, sqkxmv2hQsFrG, bcoboemnl20, bcoboemnl26, (zFzmRRpJ) obj37, (SupportUhkhm3qdn_117c78) obj38, iIntValue4);
                    return SupportTostring_a86e5b.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 806879280, 445);
            xxxbs9 = SupportF6rokew_26d7e9.f6rOkeW;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs9 = xxxbs8;
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new Support_340a26(str, str2, oeH2scV0n, oeH2scV0n2, xiow1c, j, xxxbs9, i) { // from class: jTCmpZh
                public final /* synthetic */ String AAWjF6fH;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ Support_7dc2da ETXmI;
                public final /* synthetic */ long LyrUgTu;
                public final /* synthetic */ Support_7dc2da QVd7WzeM;
                public final /* synthetic */ Support_1d9714 wZgCypW;
                public final /* synthetic */ SupportEquals_867610 yzolvGg;

                @Override // support.Support_340a26
                public final Object invoke(Object obj37, Object obj38) {
                    ((Integer) obj38).getClass();
                    int iYjE2wtb2 = m6rBuRHqC.YjE2wtb2(3457);
                    SupportA05t2pmh_673af7.ETXmI(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, (SupportUhkhm3qdn_117c78) obj37, iYjE2wtb2);
                    return SupportTostring_a86e5b.f6rOkeW;
                }
            };
        }
    }

    public static final void EdgpIq(float f, float f2, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(446954278);
        int i2 = 1;
        if (a9wpCYS.EdgpIq(i & 1, (i & 19) != 18)) {
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS, Suki_32756f.pCMOplmOO(ag92vGOx1, f));
            wu3fxQOM.f6rOkeW(SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 1.0f), SupportAawjf6fh_53f22f.rGxYDgGQl, SupportA05t2pmh_a6ff8b.l844Z), a9wpCYS, 6);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS, Suki_32756f.pCMOplmOO(ag92vGOx1, f2));
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new sOTH71i(f, f2, i, i2);
        }
    }

    public static final void HFMOOd6dn(int i, int i2, SupportUhkhm3qdn_117c78 a9wpCYS, Support_c5689e dlg4i, List list) {
        a9wpCYS.tGbU5au(2010095614);
        int i3 = 256;
        int i4 = (a9wpCYS.ADIKda(list) ? 4 : 2) | i2 | (a9wpCYS.l844Z(i) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        byte b = 0;
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & Token.DOTDOT) != 146)) {
            Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(SupportF6rokew_26d7e9.f6rOkeW, 1.0f);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(8.0f, true, new SupportInvoke_e5e3ca(3, b)), SupportA05t2pmh_dab2b6.rGxYDgGQl, a9wpCYS, 6);
            int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS, xxxbs8UgSSdblux);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi);
            }
            Iterator itQLct9R1Ik = SupportAawjf6fh_94613f.qLct9R1Ik(a9wpCYS, xxxbs8HnbcH, SupportF6rokew_5c7f72.ul9uLJUM, -646849404, list);
            int i5 = 0;
            while (itQLct9R1Ik.hasNext()) {
                Object next = itQLct9R1Ik.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                String str = (String) next;
                boolean z = i5 == i;
                boolean zL844Z = ((i4 & 896) == i3) | a9wpCYS.l844Z(i5);
                Object objNypfFTf = a9wpCYS.NypfFTf();
                if (zL844Z || objNypfFTf == Support_67dc41.f6rOkeW) {
                    objNypfFTf = new VZ5KUK(dlg4i, i5, 8);
                    a9wpCYS.IlzY9q(objNypfFTf);
                }
                l844Z(6, a9wpCYS, (Support_7dc2da) objNypfFTf, str, z);
                i5 = i6;
                i3 = 256;
            }
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new g0KQnUWR(list, i, dlg4i, i2);
        }
    }

    public static final void HyZdy(SupportUhkhm3qdn_117c78 a9wpCYS, Support_340a26 hZG6iE9, Object obj) {
        URTwCe9Pt uRTwCe9Pt = a9wpCYS.NypfFTf;
        boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(obj);
        Object objNypfFTf = a9wpCYS.NypfFTf();
        if (zHFMOOd6dn || objNypfFTf == Support_67dc41.f6rOkeW) {
            objNypfFTf = new iL5azNS(uRTwCe9Pt, hZG6iE9);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
    }

    public static final void ICM9sxe(Hgara hgara, int i, float[] fArr, float f) {
        hgara.getClass();
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = (4 * i) + i2;
            int i4 = hgara.f6rOkeW[i3] & 255;
            fArr[i4] = (hgara.whjgU[i3] * f) + fArr[i4];
        }
    }

    public static GWv0u Iae6nVod2(Object obj, Object obj2, String str) {
        String strF6rOkeW = DHsPDwe.f6rOkeW(obj2.getClass()).f6rOkeW();
        StringBuilder sb = new StringBuilder("Value ");
        sb.append(obj2);
        sb.append(" at ");
        sb.append(obj);
        sb.append(" of type ");
        return new GWv0u(lwH0w.LyrUgTu(strF6rOkeW, " cannot be converted to ", str, sb), 6);
    }

    public static final void IexGxNR(SupportEquals_d2032f pKZt48, String str, String str2, boolean z, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        boolean z2;
        boolean z3 = z;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-894965033);
        int i2 = (a9wpCYS2.HFMOOd6dn(pKZt48) ? 4 : 2) | i | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(str2) ? 256 : Token.CATCH;
        }
        int i3 = i2 | (a9wpCYS2.pCMOplmOO(z3) ? 2048 : 1024) | (a9wpCYS2.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8PCMOplmOO = Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), str2 == null ? 40.0f : 46.0f);
            Object objNypfFTf = a9wpCYS2.NypfFTf();
            if (objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS2);
            }
            Support_1d9714 xxxbs8K9OlLG = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(Suki_930144.ezDzCv6(xxxbs8PCMOplmOO, z3, (SupportF6rokew_2e472b) objNypfFTf, true, new SupportEquals_01a2ce(2), dlg4i), 14.0f, 0.0f, 2);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS2, xxxbs8K9OlLG);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, wf0ukyyF6rOkeW);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi3);
            }
            B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH);
            SupportF6rokew_d4c550.f6rOkeW(pKZt48, null, Suki_32756f.wZgCypW(ag92vGOx1, 18.0f), z ? SupportAawjf6fh_53f22f.LjzdkTaiR : SupportAawjf6fh_53f22f.vnhhF08tq, a9wpCYS2, (i3 & 14) | 432, 0);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 10.0f));
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(NetworkCallback_011370.ezDzCv6, SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS2, 0);
            int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = hnbcH(a9wpCYS2, layoutWeightElement);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, utzmxF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH2);
            SupportA05t2pmh_3b707e.pCMOplmOO(str, null, SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(13), null, null, 0L, 0, null, 0.0f, a9wpCYS, ((i3 >> 3) & 14) | 3456, 1010);
            a9wpCYS2 = a9wpCYS;
            if (str2 != null) {
                a9wpCYS2.rinpGNjq6(-421027292);
                SupportA05t2pmh_3b707e.pCMOplmOO(str2, null, SupportAawjf6fh_53f22f.vnhhF08tq, SupportBecsufue_41d3a8.kYyJL6z(10), null, null, 0L, 0, null, 0.0f, a9wpCYS2, ((i3 >> 6) & 14) | 3456, 1010);
                z2 = false;
            } else {
                z2 = false;
                a9wpCYS2.rinpGNjq6(-438990459);
            }
            a9wpCYS2.VqSO4Lt(z2);
            a9wpCYS2.VqSO4Lt(true);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 8.0f));
            z3 = z;
            p54LN8d.ul9uLJUM((i3 >> 9) & 14, a9wpCYS2, z3);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new dFDrTw0(pKZt48, str, str2, z3, dlg4i, i, 0);
        }
    }

    public static final long IlzY9q(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i = inputStream.read(bArr);
        long j = 0;
        while (i >= 0) {
            outputStream.write(bArr, 0, i);
            j += (long) i;
            i = inputStream.read(bArr);
        }
        return j;
    }

    public static final void JDp16(boolean z, Support_7dc2da oeH2scV0n, umLoksz umloksz, Support_d4d68a bcoboemnl, Support_d4d68a bcoboemnl2) {
        if (!z) {
            oeH2scV0n.f6rOkeW();
        } else {
            if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                return;
            }
            bcoboemnl.setValue(Boolean.TRUE);
            NetworkCallback_011370.udFZ2CUi(umloksz, null, null, new EUrJB(bcoboemnl2, bcoboemnl, null, 1), 3);
        }
    }

    public static final Support_1d9714 JYycKj(Support_1d9714 xxxbs8, GDlMcAC gDlMcAC) {
        return xxxbs8.l844Z(new wH2HD7w(gDlMcAC));
    }

    public static final void Je7HgT(int i, SupportUhkhm3qdn_117c78 a9wpCYS, Support_7dc2da oeH2scV0n, SupportEquals_d2032f pKZt48, String str, boolean z) {
        int i2;
        String str2;
        a9wpCYS.tGbU5au(-16783229);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(pKZt48) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i2 |= a9wpCYS.HFMOOd6dn(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8WhjgU = SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.K9OlLG(ag92vGOx1, 32.0f, 28.0f), SupportEzdzcv6_ed8c25.whjgU(6.0f)), SupportAawjf6fh_53f22f.qLct9R1Ik, SupportA05t2pmh_a6ff8b.l844Z);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            if (objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
            }
            Support_1d9714 xxxbs8UgSSdblux = SupportEzdzcv6_eee0ac.UgSSdblux(xxxbs8WhjgU, (SupportF6rokew_2e472b) objNypfFTf, null, z, new SupportEquals_01a2ce(0), oeH2scV0n, 8);
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
            int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS, xxxbs8UgSSdblux);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            SupportF6rokew_d4c550.f6rOkeW(pKZt48, str2, Suki_32756f.wZgCypW(ag92vGOx1, 16.0f), z ? SupportAawjf6fh_53f22f.IexGxNR : SupportAawjf6fh_53f22f.NypfFTf, a9wpCYS, (i2 & 14) | 384 | (i2 & Token.DOT), 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new keItQ(pKZt48, str, z, oeH2scV0n, i, 4);
        }
    }

    public static cGMDuv8 Jtx7w0m(cGMDuv8 cgmduv8, float[] fArr) {
        List<KluSSK> list = cgmduv8.whjgU;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (KluSSK kluSSK : list) {
            H2ruV h2ruV = kluSSK.UgSSdblux;
            h2ruV.getClass();
            float[] fArr2 = new float[4];
            for (int i = 0; i < 4; i++) {
                fArr2[i] = (fArr[i + 8] * h2ruV.ezDzCv6) + (fArr[i + 4] * h2ruV.whjgU) + (fArr[i] * h2ruV.f6rOkeW) + fArr[i + 12];
            }
            arrayList.add(KluSSK.f6rOkeW(kluSSK, vw9q9qHLp(fArr, kluSSK.whjgU).UgSSdblux(), 0.0f, null, new H2ruV(fArr2[0], fArr2[1], fArr2[2]), 0.0f, 477));
        }
        return cGMDuv8.f6rOkeW(cgmduv8, arrayList);
    }

    public static final SupportEquals_d2032f K54fJgGL() {
        SupportEquals_d2032f pKZt48 = JDp16;
        if (pKZt48 != null) {
            return pKZt48;
        }
        SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2("Filled.Gesture", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.whjgU);
        SupportAawjf6fh_f68b9b ol8hshfcHFMOOd6dn = x81uH1X.HFMOOd6dn(4.59f, 6.89f);
        ol8hshfcHFMOOd6dn.l844Z(0.7f, -0.71f, 1.4f, -1.35f, 1.71f, -1.22f);
        ol8hshfcHFMOOd6dn.l844Z(0.5f, 0.2f, 0.0f, 1.03f, -0.3f, 1.52f);
        ol8hshfcHFMOOd6dn.l844Z(-0.25f, 0.42f, -2.86f, 3.89f, -2.86f, 6.31f);
        ol8hshfcHFMOOd6dn.l844Z(0.0f, 1.28f, 0.48f, 2.34f, 1.34f, 2.98f);
        ol8hshfcHFMOOd6dn.l844Z(0.75f, 0.56f, 1.74f, 0.73f, 2.64f, 0.46f);
        ol8hshfcHFMOOd6dn.l844Z(1.07f, -0.31f, 1.95f, -1.4f, 3.06f, -2.77f);
        ol8hshfcHFMOOd6dn.l844Z(1.21f, -1.49f, 2.83f, -3.44f, 4.08f, -3.44f);
        ol8hshfcHFMOOd6dn.l844Z(1.63f, 0.0f, 1.65f, 1.01f, 1.76f, 1.79f);
        ol8hshfcHFMOOd6dn.l844Z(-3.78f, 0.64f, -5.38f, 3.67f, -5.38f, 5.37f);
        ol8hshfcHFMOOd6dn.l844Z(0.0f, 1.7f, 1.44f, 3.09f, 3.21f, 3.09f);
        ol8hshfcHFMOOd6dn.l844Z(1.63f, 0.0f, 4.29f, -1.33f, 4.69f, -6.1f);
        ol8hshfcHFMOOd6dn.pCMOplmOO(21.0f, 14.88f);
        ol8hshfcHFMOOd6dn.LyrUgTu(-2.5f);
        ol8hshfcHFMOOd6dn.HFMOOd6dn(-2.47f);
        ol8hshfcHFMOOd6dn.l844Z(-0.15f, -1.65f, -1.09f, -4.2f, -4.03f, -4.2f);
        ol8hshfcHFMOOd6dn.l844Z(-2.25f, 0.0f, -4.18f, 1.91f, -4.94f, 2.84f);
        ol8hshfcHFMOOd6dn.l844Z(-0.58f, 0.73f, -2.06f, 2.48f, -2.29f, 2.72f);
        ol8hshfcHFMOOd6dn.l844Z(-0.25f, 0.3f, -0.68f, 0.84f, -1.11f, 0.84f);
        ol8hshfcHFMOOd6dn.l844Z(-0.45f, 0.0f, -0.72f, -0.83f, -0.36f, -1.92f);
        ol8hshfcHFMOOd6dn.l844Z(0.35f, -1.09f, 1.4f, -2.86f, 1.85f, -3.52f);
        ol8hshfcHFMOOd6dn.l844Z(0.78f, -1.14f, 1.3f, -1.92f, 1.3f, -3.28f);
        ol8hshfcHFMOOd6dn.ul9uLJUM(8.95f, 3.69f, 7.31f, 3.0f, 6.44f, 3.0f);
        ol8hshfcHFMOOd6dn.ul9uLJUM(5.12f, 3.0f, 3.97f, 4.0f, 3.72f, 4.25f);
        ol8hshfcHFMOOd6dn.l844Z(-0.36f, 0.36f, -0.66f, 0.66f, -0.88f, 0.93f);
        ol8hshfcHFMOOd6dn.ADIKda(1.75f, 1.71f);
        ol8hshfcHFMOOd6dn.ezDzCv6();
        ol8hshfcHFMOOd6dn.AAWjF6fH(13.88f, 18.55f);
        ol8hshfcHFMOOd6dn.l844Z(-0.31f, 0.0f, -0.74f, -0.26f, -0.74f, -0.72f);
        ol8hshfcHFMOOd6dn.l844Z(0.0f, -0.6f, 0.73f, -2.2f, 2.87f, -2.76f);
        ol8hshfcHFMOOd6dn.l844Z(-0.3f, 2.69f, -1.43f, 3.48f, -2.13f, 3.48f);
        ol8hshfcHFMOOd6dn.ezDzCv6();
        SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfcHFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        SupportEquals_d2032f pKZt48WhjgU = d5fsfvv1s.whjgU();
        JDp16 = pKZt48WhjgU;
        return pKZt48WhjgU;
    }

    public static final boolean K9OlLG(Support_d4d68a bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    public static final void KGq6Kc274(Hgara hgara, int i, float[] fArr) {
        float f;
        int i2;
        hgara.getClass();
        int[] iArr = new int[4];
        iArr[0] = -1;
        iArr[1] = -1;
        iArr[2] = -1;
        iArr[3] = -1;
        int length = fArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            float f2 = fArr[i3];
            if (f2 > 0.0f && ((i2 = iArr[3]) < 0 || f2 > fArr[i2])) {
                int i4 = 3;
                while (i4 > 0) {
                    int i5 = iArr[i4 - 1];
                    if (i5 >= 0 && fArr[i3] <= fArr[i5]) {
                        break;
                    }
                    iArr[i4] = i5;
                    i4--;
                }
                iArr[i4] = i3;
            }
        }
        double d = 0.0d;
        for (int i6 = 0; i6 < 4; i6++) {
            int i7 = iArr[i6];
            d += i7 < 0 ? 0.0d : fArr[i7];
        }
        float f3 = (float) d;
        for (int i8 = 0; i8 < 4; i8++) {
            int i9 = (i * 4) + i8;
            hgara.f6rOkeW[i9] = (byte) Math.max(0, iArr[i8]);
            float[] fArr2 = hgara.whjgU;
            if (f3 != 0.0f) {
                int i10 = iArr[i8];
                if (i10 < 0) {
                    f = 0.0f;
                } else {
                    f = fArr[i10] / f3;
                }
            } else if (i8 == 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            fArr2[i9] = f;
        }
    }

    public static Double Kw4VCW3(String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = NetworkCallback_011370.rDKpR1(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return HmzFimK.wG8XtF(str.subSequence(i, length + 1).toString());
    }

    public static final boolean LjzdkTaiR(Support_d4d68a bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 68951. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void LyrUgTu(support.Support_d4d68a r98, support.Support_d4d68a r99, support.Support_d4d68a r100, support.Support_d4d68a r101, support.Support_d4d68a r102, support.Support_d4d68a r103, boolean r104, boolean r105, boolean r106, android.content.Context r107, p000.umLoksz r108, java.lang.String r109, java.lang.String r110, support.SupportEquals_867610 r111, support.Support_169a62 r112, int r113, java.lang.String r114, long r115, support.Support_7dc2da r117, support.Support_d4d68a r118, support.Support_d4d68a r119, support.Support_d4d68a r120, support.Support_d4d68a r121, support.Support_d4d68a r122, support.Support_d4d68a r123, support.Support_d4d68a r124, support.Support_d4d68a r125, support.Support_d4d68a r126, support.Support_d4d68a r127, support.Support_d4d68a r128, support.Support_d4d68a r129, support.Support_d4d68a r130, support.Support_d4d68a r131, p000.cC6426 r132, support.Support_d4d68a r133, support.Support_d4d68a r134, support.Support_7dc2da r135, java.lang.String r136, support.Support_d4d68a r137, support.Support_d4d68a r138, p000.sqkxMv2h r139, support.Support_d4d68a r140, support.Support_d4d68a r141, p000.zFzmRRpJ r142, support.SupportUhkhm3qdn_117c78 r143, int r144) {
        /*
            Method dump skipped, instruction units count: 6895
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: support.SupportA05t2pmh_673af7.LyrUgTu(Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, boolean, boolean, boolean, android.content.Context, umLoksz, java.lang.String, java.lang.String, SupportEquals_867610, Support_169a62, int, java.lang.String, long, Support_7dc2da, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, cC6426, Support_d4d68a, Support_d4d68a, Support_7dc2da, java.lang.String, Support_d4d68a, Support_d4d68a, sqkxMv2h, Support_d4d68a, Support_d4d68a, zFzmRRpJ, SupportUhkhm3qdn_117c78, int):void");
    }

    public static final Bitmap M2b6zB(d1CbL d1cbl) {
        if (d1cbl instanceof d1CbL) {
            return d1cbl.f6rOkeW;
        }
        w0AmcI.qLct9R1Ik("Unable to obtain android.graphics.Bitmap");
        return null;
    }

    public static final String NrZbcH(long j) {
        if (j < 0) {
            j = 0;
        }
        return SupportAawjf6fh_94613f.ETXmI(OR3ZV9Ue((int) j), ".", SupportA05t2pmh_43dce3.RJNeFuOXC(2, String.valueOf((j % 1000) / 10)));
    }

    public static final void NypfFTf(float f, float f2, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1572372919);
        if (a9wpCYS.EdgpIq(i & 1, (i & 19) != 18)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS.QVd7WzeM(OiS52pa.f6rOkeW);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS, Suki_32756f.pCMOplmOO(ag92vGOx1, f));
            SupportEzdzcv6_65f9f5.whjgU(clntcv2m.yRmmncVe(), androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(ag92vGOx1, f2, 0.0f, 2), SupportAawjf6fh_53f22f.JDp16, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 261096);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new sOTH71i(f, f2, i, 0);
        }
    }

    public static final void Nz1TwXGk(float f, int i, SupportUhkhm3qdn_117c78 a9wpCYS, Support_c5689e dlg4i, String str) {
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1708163353);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            PZx69Wt pZx69Wt = new PZx69Wt(0.1f, 1.0f);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8K9OlLG = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 14.0f, 0.0f, 2);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS2, xxxbs8K9OlLG);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            SupportA05t2pmh_3b707e.pCMOplmOO(str, null, SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(13), null, null, 0L, 0, null, 0.0f, a9wpCYS, (i2 & 14) | 3456, 1010);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS, Suki_32756f.rj2oTU(ag92vGOx1, 8.0f));
            float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(f, 0.1f, 1.0f);
            Ecl51LNZV ecl51LNZV = Ecl51LNZV.f6rOkeW;
            long j = SupportAawjf6fh_53f22f.LjzdkTaiR;
            long j2 = SupportAawjf6fh_53f22f.O6GpiiET;
            long j3 = SupportAawjf6fh_e30dd9.ETXmI;
            GAL5vw gAL5vwL844Z = Ecl51LNZV.l844Z(j, j, j3, j2, j3, 0L, 0L, 0L, a9wpCYS, 992);
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            boolean zHFMOOd6dn = ((i2 & 896) == 256) | a9wpCYS.HFMOOd6dn(pZx69Wt);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn || objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = new LOUczobE(dlg4i, 21, pZx69Wt);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            jBGSIfX.f6rOkeW(fJ8bBm6Bc, (Support_c5689e) objNypfFTf, layoutWeightElement, false, pZx69Wt, 8, null, gAL5vwL844Z, null, a9wpCYS, 196608, 328);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS, Suki_32756f.rj2oTU(ag92vGOx1, 8.0f));
            SupportA05t2pmh_3b707e.pCMOplmOO(SupportAawjf6fh_94613f.HFMOOd6dn(QJYaQJypl.JYycKj(100.0f * f), "%"), Suki_32756f.rj2oTU(ag92vGOx1, 36.0f), SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, 0L, 2, null, 0.0f, a9wpCYS, 3504, 880);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new nhUTGq1hN(str, f, dlg4i, i, 1);
        }
    }

    public static final boolean O6GpiiET(Support_d4d68a bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    public static void OOSfM96gc(EditorInfo editorInfo, CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            uVWYXEyMv.pCMOplmOO(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i >= 30) {
            uVWYXEyMv.pCMOplmOO(editorInfo, charSequence);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = charSequence.length();
        if (i4 < 0 || i2 > length) {
            ofb4fG(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            ofb4fG(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            ofb4fG(editorInfo, charSequence, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int iMin = Math.min(charSequence.length() - i2, i8 - Math.min(i4, (int) (((double) i8) * 0.8d)));
        int iMin2 = Math.min(i4, i8 - iMin);
        int i9 = i4 - iMin2;
        if (Character.isLowSurrogate(charSequence.charAt(i9))) {
            i9++;
            iMin2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i2 + iMin) - 1))) {
            iMin--;
        }
        int i10 = iMin2 + i7;
        ofb4fG(editorInfo, i7 != i6 ? TextUtils.concat(charSequence.subSequence(i9, i9 + iMin2), charSequence.subSequence(i2, iMin + i2)) : charSequence.subSequence(i9, i10 + iMin + i9), iMin2, i10);
    }

    public static final String OR3ZV9Ue(int i) {
        int i2 = i / 1000;
        if (i2 < 0) {
            i2 = 0;
        }
        return H6OWkXZ5h.LyrUgTu(i2 / 60, ":", SupportA05t2pmh_43dce3.RJNeFuOXC(2, String.valueOf(i2 % 60)));
    }

    public static final void QVd7WzeM(final String str, final float f, Support_1d9714 xxxbs8, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        rDGEZzxE rdgezzxe;
        rDGEZzxE rdgezzxe2;
        a9wpCYS.tGbU5au(814023592);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Object objNypfFTf = a9wpCYS.NypfFTf();
            Object obj = Support_67dc41.f6rOkeW;
            if (objNypfFTf == obj) {
                objNypfFTf = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            final Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (z || objNypfFTf2 == obj) {
                objNypfFTf2 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.TRUE);
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            final Support_d4d68a bcoboemnl2 = (Support_d4d68a) objNypfFTf2;
            boolean z2 = i3 == 4;
            Object objNypfFTf3 = a9wpCYS.NypfFTf();
            if (z2 || objNypfFTf3 == obj) {
                objNypfFTf3 = H6OWkXZ5h.yzolvGg(0, a9wpCYS);
            }
            rDGEZzxE rdgezzxe3 = (rDGEZzxE) objNypfFTf3;
            boolean z3 = i3 == 4;
            Object objNypfFTf4 = a9wpCYS.NypfFTf();
            if (z3 || objNypfFTf4 == obj) {
                objNypfFTf4 = H6OWkXZ5h.yzolvGg(0, a9wpCYS);
            }
            rDGEZzxE rdgezzxe4 = (rDGEZzxE) objNypfFTf4;
            Object objNypfFTf5 = a9wpCYS.NypfFTf();
            if (objNypfFTf5 == obj) {
                objNypfFTf5 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNypfFTf5);
            }
            final Support_d4d68a bcoboemnl3 = (Support_d4d68a) objNypfFTf5;
            VideoView videoView = (VideoView) bcoboemnl.getValue();
            Boolean bool = (Boolean) bcoboemnl2.getValue();
            bool.getClass();
            Boolean boolValueOf = Boolean.valueOf(((Integer) bcoboemnl3.getValue()) == null);
            boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.HFMOOd6dn(rdgezzxe4) | a9wpCYS.HFMOOd6dn(rdgezzxe3);
            Object objNypfFTf6 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn || objNypfFTf6 == obj) {
                rdgezzxe = rdgezzxe4;
                rdgezzxe2 = rdgezzxe3;
                Object ruzapgb = new ruZAPGb(bcoboemnl, bcoboemnl2, bcoboemnl3, rdgezzxe, rdgezzxe2, (Support_205ba0) null);
                a9wpCYS.IlzY9q(ruzapgb);
                objNypfFTf6 = ruzapgb;
            } else {
                rdgezzxe = rdgezzxe4;
                rdgezzxe2 = rdgezzxe3;
            }
            nxY6Wnl(videoView, bool, boolValueOf, (Support_340a26) objNypfFTf6, a9wpCYS);
            final rDGEZzxE rdgezzxe5 = rdgezzxe;
            final rDGEZzxE rdgezzxe6 = rdgezzxe2;
            SupportA05t2pmh_3b707e.f6rOkeW(xxxbs8, SupportA05t2pmh_dab2b6.wZgCypW, ViewClickListener_5f63a4.ABtCvv(-2121804910, new GDlMcAC() { // from class: Kw4vBR
                @Override // p000.GDlMcAC
                public final Object whjgU(Object obj2, Object obj3, Object obj4) {
                    String str2;
                    rDGEZzxE rdgezzxe7;
                    Support_d4d68a bcoboemnl4;
                    Support_d4d68a bcoboemnl5;
                    iPX7E8r ipx7e8r = (iPX7E8r) obj2;
                    SupportUhkhm3qdn_117c78 a9wpCYS2 = (SupportUhkhm3qdn_117c78) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ipx7e8r.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= a9wpCYS2.HFMOOd6dn(ipx7e8r) ? 4 : 2;
                    }
                    if (a9wpCYS2.EdgpIq(iIntValue & 1, (iIntValue & 19) != 18)) {
                        long jDVehOvVpO = SupportA05t2pmh_673af7.DVehOvVpO(ipx7e8r, f, 58.0f, a9wpCYS2);
                        zoc2E zoc2e = new zoc2E(Z6fZ8Q.whjgU(jDVehOvVpO));
                        zoc2E zoc2e2 = new zoc2E(280.0f);
                        if (zoc2e.compareTo(zoc2e2) < 0) {
                            zoc2e = zoc2e2;
                        }
                        zoc2E zoc2e3 = new zoc2E(ipx7e8r.ezDzCv6());
                        if (zoc2e.compareTo(zoc2e3) > 0) {
                            zoc2e = zoc2e3;
                        }
                        uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(NetworkCallback_011370.ezDzCv6, SupportA05t2pmh_dab2b6.kYyJL6z, a9wpCYS2, 48);
                        int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
                        SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
                        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, ag92vGOx1);
                        Support_4c702f.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, utzmxF6rOkeW);
                        B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg);
                        B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi3);
                        }
                        B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH);
                        FillElement fillElement = Suki_32756f.f6rOkeW;
                        Support_1d9714 xxxbs8KYyJL6z = SupportA05t2pmh_8603db.kYyJL6z(SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.K9OlLG(ag92vGOx1, Z6fZ8Q.whjgU(jDVehOvVpO), Z6fZ8Q.f6rOkeW(jDVehOvVpO)), SupportAawjf6fh_e30dd9.whjgU, SupportEzdzcv6_ed8c25.whjgU(16.0f)), SupportEzdzcv6_ed8c25.whjgU(16.0f));
                        Support_d4d68a bcoboemnl6 = bcoboemnl2;
                        boolean zHFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(bcoboemnl6);
                        Object objNypfFTf7 = a9wpCYS2.NypfFTf();
                        Support_d4d68a bcoboemnl7 = bcoboemnl;
                        ss1 ss1Var = Support_67dc41.f6rOkeW;
                        if (zHFMOOd6dn2 || objNypfFTf7 == ss1Var) {
                            objNypfFTf7 = new puc7ir8(bcoboemnl7, bcoboemnl6, 18);
                            a9wpCYS2.IlzY9q(objNypfFTf7);
                        }
                        Support_1d9714 xxxbs8HFMOOd6dn = SupportEzdzcv6_eee0ac.HFMOOd6dn(xxxbs8KYyJL6z, false, null, null, (Support_7dc2da) objNypfFTf7, 15);
                        String str3 = str;
                        boolean zHFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(str3);
                        rDGEZzxE rdgezzxe8 = rdgezzxe6;
                        boolean zHFMOOd6dn4 = zHFMOOd6dn3 | a9wpCYS2.HFMOOd6dn(rdgezzxe8) | a9wpCYS2.HFMOOd6dn(bcoboemnl6);
                        Object objNypfFTf8 = a9wpCYS2.NypfFTf();
                        if (zHFMOOd6dn4 || objNypfFTf8 == ss1Var) {
                            objNypfFTf8 = new vCrHxP(str3, rdgezzxe8, bcoboemnl6, bcoboemnl7, 23);
                            str2 = str3;
                            rdgezzxe7 = rdgezzxe8;
                            bcoboemnl4 = bcoboemnl7;
                            a9wpCYS2.IlzY9q(objNypfFTf8);
                        } else {
                            rdgezzxe7 = rdgezzxe8;
                            str2 = str3;
                            bcoboemnl4 = bcoboemnl7;
                        }
                        Support_c5689e dlg4i = (Support_c5689e) objNypfFTf8;
                        boolean zHFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(str2);
                        Object objNypfFTf9 = a9wpCYS2.NypfFTf();
                        if (zHFMOOd6dn5 || objNypfFTf9 == ss1Var) {
                            objNypfFTf9 = new xQfjhxRp(str2, bcoboemnl4, 0);
                            a9wpCYS2.IlzY9q(objNypfFTf9);
                        }
                        Support_d4d68a bcoboemnl8 = bcoboemnl4;
                        androidx.compose.p003ui.viewinterop.SupportEzdzcv6_eee0ac.f6rOkeW(dlg4i, xxxbs8HFMOOd6dn, (Support_c5689e) objNypfFTf9, a9wpCYS2, 0, 0);
                        SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.pCMOplmOO(ag92vGOx1, 10.0f));
                        Support_1d9714 xxxbs8Rj2oTU = Suki_32756f.rj2oTU(ag92vGOx1, zoc2e.ADIKda);
                        SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
                        int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
                        Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8Rj2oTU);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, wf0ukyyF6rOkeW);
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg2);
                        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi3);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH2);
                        boolean zHFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(r21);
                        Object objNypfFTf10 = a9wpCYS2.NypfFTf();
                        if (zHFMOOd6dn6 || objNypfFTf10 == ss1Var) {
                            objNypfFTf10 = new puc7ir8(bcoboemnl8, r21, 19);
                            a9wpCYS2.IlzY9q(objNypfFTf10);
                        }
                        SupportA05t2pmh_bd99de.ADIKda((Support_7dc2da) objNypfFTf10, Suki_32756f.wZgCypW(ag92vGOx1, 36.0f), false, null, null, ViewClickListener_5f63a4.ABtCvv(-1469718502, new xiegq(bcoboemnl6, 4), a9wpCYS2), a9wpCYS2, 1572912, 60);
                        Support_d4d68a bcoboemnl9 = bcoboemnl3;
                        Integer num = (Integer) bcoboemnl9.getValue();
                        rDGEZzxE rdgezzxe9 = rdgezzxe5;
                        int iIntValue2 = num != null ? num.intValue() : rdgezzxe9.HFMOOd6dn();
                        String strOR3ZV9Ue = SupportA05t2pmh_673af7.OR3ZV9Ue(iIntValue2);
                        long j = SupportAawjf6fh_53f22f.nxY6Wnl;
                        long jKYyJL6z = SupportBecsufue_41d3a8.kYyJL6z(12);
                        r5AKkNX r5akknx = lCFmWy0v.ETXmI;
                        SupportEzdzcv6_65f9f5.whjgU(strOR3ZV9Ue, null, j, jKYyJL6z, null, null, r5akknx, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 261994);
                        float f2 = iIntValue2;
                        int iHFMOOd6dn = rdgezzxe7.HFMOOd6dn();
                        if (iHFMOOd6dn < 1) {
                            iHFMOOd6dn = 1;
                        }
                        PZx69Wt pZx69Wt = new PZx69Wt(0.0f, iHFMOOd6dn);
                        Ecl51LNZV ecl51LNZV = Ecl51LNZV.f6rOkeW;
                        long j2 = SupportAawjf6fh_53f22f.LjzdkTaiR;
                        GAL5vw gAL5vwL844Z = Ecl51LNZV.l844Z(j2, j2, 0L, SupportAawjf6fh_53f22f.rGxYDgGQl, 0L, 0L, 0L, 0L, a9wpCYS2, 1012);
                        Support_1d9714 xxxbs8K9OlLG = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(new LayoutWeightElement(1.0f, true), 8.0f, 0.0f, 2);
                        Object objNypfFTf11 = a9wpCYS2.NypfFTf();
                        if (objNypfFTf11 == ss1Var) {
                            bcoboemnl5 = bcoboemnl9;
                            objNypfFTf11 = new vQg7V(bcoboemnl5, 25);
                            a9wpCYS2.IlzY9q(objNypfFTf11);
                        } else {
                            bcoboemnl5 = bcoboemnl9;
                        }
                        Support_c5689e dlg4i2 = (Support_c5689e) objNypfFTf11;
                        boolean zHFMOOd6dn7 = a9wpCYS2.HFMOOd6dn(rdgezzxe9);
                        Object objNypfFTf12 = a9wpCYS2.NypfFTf();
                        if (zHFMOOd6dn7 || objNypfFTf12 == ss1Var) {
                            objNypfFTf12 = new p0i3W26S(9, bcoboemnl5, bcoboemnl8, rdgezzxe9);
                            a9wpCYS2.IlzY9q(objNypfFTf12);
                        }
                        jBGSIfX.f6rOkeW(f2, dlg4i2, xxxbs8K9OlLG, false, pZx69Wt, 0, (Support_7dc2da) objNypfFTf12, gAL5vwL844Z, null, a9wpCYS2, 48, 296);
                        SupportEzdzcv6_65f9f5.whjgU(SupportA05t2pmh_673af7.OR3ZV9Ue(rdgezzxe7.HFMOOd6dn()), null, j, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, r5akknx, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 261994);
                        a9wpCYS2.VqSO4Lt(true);
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return SupportTostring_a86e5b.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, ((i2 >> 6) & 14) | 3120, 4);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new lCqYPf5Qs(str, f, xxxbs8, i, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object QsFrG(OxXHWrK oxXHWrK, LEH56G leh56g, Throwable th, ZoQjxgQI zoQjxgQI) {
        EPV1P epv1p;
        if (zoQjxgQI instanceof EPV1P) {
            epv1p = (EPV1P) zoQjxgQI;
            int i = epv1p.QVd7WzeM;
            if ((i & Integer.MIN_VALUE) != 0) {
                epv1p.QVd7WzeM = i - Integer.MIN_VALUE;
            } else {
                epv1p = new EPV1P(zoQjxgQI);
            }
        } else {
            epv1p = new EPV1P(zoQjxgQI);
        }
        Object obj = epv1p.AAWjF6fH;
        int i2 = epv1p.QVd7WzeM;
        try {
            if (i2 == 0) {
                SupportAawjf6fh_730b25.rGxYDgGQl(obj);
                epv1p.ADIKda = th;
                epv1p.QVd7WzeM = 1;
                Object objWhjgU = leh56g.whjgU(oxXHWrK, th, epv1p);
                Object obj2 = cHVQD.ADIKda;
                if (objWhjgU == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = epv1p.ADIKda;
                SupportAawjf6fh_730b25.rGxYDgGQl(obj);
            }
            return SupportTostring_a86e5b.f6rOkeW;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                SupportA05t2pmh_3b707e.yzolvGg(th2, th);
            }
            throw th2;
        }
    }

    public static float[] RB9Whqf(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE) {
            NetworkCallback_dd8298.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f4 = fArr[4];
        float f5 = fArr[5];
        float f6 = fArr[6];
        if (Math.abs(f4) > Float.MAX_VALUE || Math.abs(f5) > Float.MAX_VALUE || Math.abs(f6) > Float.MAX_VALUE) {
            NetworkCallback_dd8298.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f7 = fArr[8];
        float f8 = fArr[9];
        float f9 = fArr[10];
        if (Math.abs(f7) > Float.MAX_VALUE || Math.abs(f8) > Float.MAX_VALUE || Math.abs(f9) > Float.MAX_VALUE) {
            NetworkCallback_dd8298.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        if (Math.abs(f10) > Float.MAX_VALUE || Math.abs(f11) > Float.MAX_VALUE || Math.abs(f12) > Float.MAX_VALUE) {
            NetworkCallback_dd8298.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float f14 = Math.abs(f13) > 1.0E-12f ? 1.0f / f13 : 0.0f;
        H2ruV h2ruV = new H2ruV(f10 * f14, f11 * f14, f12 * f14);
        float f15 = (f8 * f3) - (f9 * f2);
        float f16 = (f9 * f) - (f7 * f3);
        float f17 = (f7 * f2) - (f8 * f);
        if (Math.abs(f15) > Float.MAX_VALUE || Math.abs(f16) > Float.MAX_VALUE || Math.abs(f17) > Float.MAX_VALUE) {
            NetworkCallback_dd8298.wZgCypW("Nonfinite model vector");
            return null;
        }
        H2ruV h2ruV2 = new H2ruV(f15 * f14, f16 * f14, f17 * f14);
        float f18 = (f2 * f6) - (f3 * f5);
        float f19 = (f3 * f4) - (f6 * f);
        float f20 = (f * f5) - (f2 * f4);
        if (Math.abs(f18) > Float.MAX_VALUE || Math.abs(f19) > Float.MAX_VALUE || Math.abs(f20) > Float.MAX_VALUE) {
            NetworkCallback_dd8298.wZgCypW("Nonfinite model vector");
            return null;
        }
        List listW1oFEcp8 = oq9Xze3p.w1oFEcp8(h2ruV, h2ruV2, new H2ruV(f18 * f14, f19 * f14, f20 * f14));
        return new float[]{((H2ruV) listW1oFEcp8.get(0)).f6rOkeW, ((H2ruV) listW1oFEcp8.get(0)).whjgU, ((H2ruV) listW1oFEcp8.get(0)).ezDzCv6, 0.0f, ((H2ruV) listW1oFEcp8.get(1)).f6rOkeW, ((H2ruV) listW1oFEcp8.get(1)).whjgU, ((H2ruV) listW1oFEcp8.get(1)).ezDzCv6, 0.0f, ((H2ruV) listW1oFEcp8.get(2)).f6rOkeW, ((H2ruV) listW1oFEcp8.get(2)).whjgU, ((H2ruV) listW1oFEcp8.get(2)).ezDzCv6, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static long RJNeFuOXC(long j, ivc5u0u ivc5u0uVar) {
        ivc5u0u ivc5u0uVar2 = ivc5u0u.ADIKda;
        return WbezOwy.f6rOkeW(ivc5u0uVar == ivc5u0uVar2 ? uj7tU9.AAWjF6fH(j) : uj7tU9.ADIKda(j), ivc5u0uVar == ivc5u0uVar2 ? uj7tU9.pCMOplmOO(j) : uj7tU9.HFMOOd6dn(j), ivc5u0uVar == ivc5u0uVar2 ? uj7tU9.ADIKda(j) : uj7tU9.AAWjF6fH(j), ivc5u0uVar == ivc5u0uVar2 ? uj7tU9.HFMOOd6dn(j) : uj7tU9.pCMOplmOO(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r9v10 */
    public static final void UgSSdblux(List list, int i, int i2, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS, int i3) {
        int i4;
        a9wpCYS.tGbU5au(-1105621093);
        int i5 = 4;
        int i6 = i3 | (a9wpCYS.ADIKda(list) ? 4 : 2) | (a9wpCYS.l844Z(i) ? 32 : 16) | 384 | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024);
        ?? r9 = 0;
        Object[] objArr = 0;
        if (a9wpCYS.EdgpIq(i6 & 1, (i6 & 1171) != 1170)) {
            int i7 = 3;
            float f = 8.0f;
            uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(new SupportQvd7wzem_713fd1(8.0f, true, new SupportInvoke_e5e3ca(i7, objArr == true ? 1 : 0)), SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS, 6);
            int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS, ag92vGOx1);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.UgSSdblux, utzmxF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            a9wpCYS.rinpGNjq6(842395302);
            ArrayList arrayListKrCyMP = BVWVeKmIb.krCyMP(oq9Xze3p.udFZ2CUi(list), 4);
            int size = arrayListKrCyMP.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayListKrCyMP.get(i8);
                i8++;
                List list2 = (List) obj;
                Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f);
                int i9 = i5;
                SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(f, true, new SupportInvoke_e5e3ca(i7, r9)), SupportA05t2pmh_dab2b6.rGxYDgGQl, a9wpCYS, 6);
                int iHashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS.yzolvGg();
                Support_1d9714 xxxbs8HnbcH2 = hnbcH(a9wpCYS, xxxbs8UgSSdblux);
                Support_4c702f.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR6 = SupportF6rokew_5c7f72.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR6);
                } else {
                    a9wpCYS.tbvUv();
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg2);
                B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode2))) {
                    SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS, iHashCode2, b4nhmkOZi2);
                }
                Iterator itQLct9R1Ik = SupportAawjf6fh_94613f.qLct9R1Ik(a9wpCYS, xxxbs8HnbcH2, SupportF6rokew_5c7f72.ul9uLJUM, 1624175416, list2);
                while (itQLct9R1Ik.hasNext()) {
                    int iIntValue = ((Number) itQLct9R1Ik.next()).intValue();
                    String str = (String) list.get(iIntValue);
                    boolean z = iIntValue == i;
                    boolean zL844Z = ((i6 & 7168) == 2048) | a9wpCYS.l844Z(iIntValue);
                    Object objNypfFTf = a9wpCYS.NypfFTf();
                    if (zL844Z || objNypfFTf == Support_67dc41.f6rOkeW) {
                        objNypfFTf = new VZ5KUK(dlg4i, iIntValue, 9);
                        a9wpCYS.IlzY9q(objNypfFTf);
                    }
                    l844Z(6, a9wpCYS, (Support_7dc2da) objNypfFTf, str, z);
                }
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.rinpGNjq6(1624180365);
                int size2 = 4 - list2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    if (1.0f <= 0.0d) {
                        v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                    }
                    SupportAawjf6fh_635ea6.l844Z(a9wpCYS, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true));
                }
                r9 = 0;
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.VqSO4Lt(true);
                i5 = i9;
                i7 = 3;
                f = 8.0f;
            }
            a9wpCYS.VqSO4Lt(r9);
            a9wpCYS.VqSO4Lt(true);
            i4 = i5;
        } else {
            a9wpCYS.VIhQS3();
            i4 = i2;
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new tQnTlqg(list, i, i4, dlg4i, i3, 2);
        }
    }

    public static final void UhKhm3qDn(final String str, final SupportEquals_867610 xiow1c, final Support_c5689e dlg4i, final Support_c5689e dlg4i2, final float f, final Support_c5689e dlg4i3, final long j, final Support_7dc2da oeH2scV0n, final Support_7dc2da oeH2scV0n2, SupportUhkhm3qdn_117c78 a9wpCYS, final int i) {
        List listIae6nVod2;
        String str2;
        str.getClass();
        int i2 = xiow1c.whjgU;
        int i3 = xiow1c.f6rOkeW;
        dlg4i.getClass();
        oeH2scV0n2.getClass();
        a9wpCYS.tGbU5au(-393691572);
        int i4 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(xiow1c) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i2) ? 2048 : 1024) | (a9wpCYS.ul9uLJUM(f) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i3) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.UgSSdblux(j) ? 1048576 : 524288);
        if (a9wpCYS.EdgpIq(i4 & 1, (38347923 & i4) != 38347922)) {
            final Support_169a62 clntcv2m = (Support_169a62) a9wpCYS.QVd7WzeM(OiS52pa.f6rOkeW);
            SupportEquals_867610 xiow1c2 = SupportEquals_867610.ul9uLJUM;
            final String strNccOKIk2y = ZbzY8.nccOKIk2y(i3, i2);
            List list = SupportEquals_867610.l844Z;
            if (list != null && list.isEmpty()) {
                listIae6nVod2 = BVWVeKmIb.Iae6nVod2(SupportEquals_867610.l844Z, strNccOKIk2y);
                break;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    listIae6nVod2 = BVWVeKmIb.Iae6nVod2(SupportEquals_867610.l844Z, strNccOKIk2y);
                    break;
                }
                String str3 = (String) it.next();
                SupportEquals_867610 xiow1c3 = SupportEquals_867610.ul9uLJUM;
                if (ZbzY8.JDp16(str3, strNccOKIk2y)) {
                    listIae6nVod2 = SupportEquals_867610.l844Z;
                    break;
                }
            }
            final List list2 = SupportEquals_867610.UgSSdblux;
            final List listW1oFEcp8 = oq9Xze3p.w1oFEcp8(24, 30, 60);
            final List listW1oFEcp9 = oq9Xze3p.w1oFEcp8(90, Integer.valueOf(org.mozilla.javascript.Context.VERSION_1_8), 270, 360);
            int iMin = Math.min(i3, i2);
            if (iMin != 720) {
                str2 = iMin != 2160 ? "1080p" : "4K";
            } else {
                str2 = "720p";
            }
            final String str4 = str2;
            final List list3 = listIae6nVod2;
            lEaEuxc.HFMOOd6dn(oeH2scV0n2, null, ViewClickListener_5f63a4.ABtCvv(1291142229, new Support_340a26() { // from class: XTRbQx
                @Override // support.Support_340a26
                public final Object invoke(Object obj, Object obj2) {
                    Object wd1oe4;
                    List list4;
                    SupportF6rokew_26d7e9 ag92vGOx1;
                    B4nhmkOZi b4nhmkOZi;
                    SupportF6rokew_947720 tkgrjv = SupportA05t2pmh_a6ff8b.l844Z;
                    SupportEquals_867610 xiow1c4 = xiow1c;
                    int i5 = xiow1c4.ezDzCv6;
                    SupportUhkhm3qdn_117c78 a9wpCYS2 = (SupportUhkhm3qdn_117c78) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (a9wpCYS2.EdgpIq(iIntValue & 1, (iIntValue & 3) != 2)) {
                        SupportF6rokew_26d7e9 ag92vGOx2 = SupportF6rokew_26d7e9.f6rOkeW;
                        Support_1d9714 xxxbs8K9OlLG = rFNUJbAal.K9OlLG(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.UgSSdblux(ag92vGOx2, 1.0f), SupportEzdzcv6_ed8c25.whjgU(20.0f)), SupportAawjf6fh_53f22f.QVd7WzeM, tkgrjv), 1.0f, SupportAawjf6fh_53f22f.rGxYDgGQl, SupportEzdzcv6_ed8c25.whjgU(20.0f));
                        gLNyYS glnyys = NetworkCallback_011370.ezDzCv6;
                        NcUaWNd ncUaWNd = SupportA05t2pmh_dab2b6.LjzdkTaiR;
                        uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS2, 0);
                        int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
                        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8K9OlLG);
                        Support_4c702f.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.UgSSdblux;
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, utzmxF6rOkeW);
                        B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.l844Z;
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, sLvc5MhYzolvGg);
                        B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi4);
                        }
                        B4nhmkOZi b4nhmkOZi5 = SupportF6rokew_5c7f72.ul9uLJUM;
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH);
                        Support_1d9714 xxxbs8K9OlLG2 = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(SupportAawjf6fh_8b5e3d.yzolvGg(new LayoutWeightElement(1.0f, false), SupportAawjf6fh_8b5e3d.QVd7WzeM(a9wpCYS2), true), 20.0f, 0.0f, 2);
                        uTZMx utzmxF6rOkeW2 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS2, 0);
                        int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
                        Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8K9OlLG2);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, utzmxF6rOkeW2);
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, sLvc5MhYzolvGg2);
                        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi4);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH2);
                        SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.pCMOplmOO(ag92vGOx2, 20.0f));
                        Support_169a62 clntcv2m2 = clntcv2m;
                        SupportEzdzcv6_65f9f5.whjgU(clntcv2m2.fwD8htm(), null, SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(18), null, SupportEquals_1a8804.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                        SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.pCMOplmOO(ag92vGOx2, 3.0f));
                        SupportEzdzcv6_65f9f5.whjgU(str, null, SupportAawjf6fh_53f22f.udFZ2CUi, SupportBecsufue_41d3a8.kYyJL6z(13), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                        SupportA05t2pmh_673af7.EdgpIq(18.0f, 4.0f, a9wpCYS2, 54);
                        SupportA05t2pmh_673af7.jFnKp(clntcv2m2.chGev(), xiow1c4.f6rOkeW + " ﾃ " + xiow1c4.whjgU, a9wpCYS2, 0);
                        String strVIhQS3 = clntcv2m2.VIhQS3();
                        String str5 = strNccOKIk2y;
                        SupportA05t2pmh_673af7.jFnKp(strVIhQS3, str5, a9wpCYS2, 0);
                        SupportA05t2pmh_673af7.EdgpIq(4.0f, 18.0f, a9wpCYS2, 54);
                        SupportA05t2pmh_673af7.ABtCvv(clntcv2m2.f14kZkD(), a9wpCYS2, 0);
                        List list5 = list3;
                        Iterator it2 = list5.iterator();
                        int i6 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                i6 = -1;
                                break;
                            }
                            String str6 = (String) it2.next();
                            SupportEquals_867610 xiow1c5 = SupportEquals_867610.ul9uLJUM;
                            if (ZbzY8.JDp16(str6, str5)) {
                                break;
                            }
                            i6++;
                        }
                        boolean zADIKda = a9wpCYS2.ADIKda(list5) | a9wpCYS2.HFMOOd6dn(str5);
                        Support_c5689e dlg4i4 = dlg4i2;
                        boolean zHFMOOd6dn = zADIKda | a9wpCYS2.HFMOOd6dn(dlg4i4);
                        Object objNypfFTf = a9wpCYS2.NypfFTf();
                        ss1 ss1Var = Support_67dc41.f6rOkeW;
                        if (zHFMOOd6dn || objNypfFTf == ss1Var) {
                            objNypfFTf = new M6ZM7EjC(list5, str5, dlg4i4, 26);
                            a9wpCYS2.IlzY9q(objNypfFTf);
                        }
                        SupportA05t2pmh_673af7.UgSSdblux(list5, i6, 0, (Support_c5689e) objNypfFTf, a9wpCYS2, 0);
                        SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.pCMOplmOO(ag92vGOx2, 18.0f));
                        SupportA05t2pmh_673af7.ABtCvv(clntcv2m2.knEam5CU(), a9wpCYS2, 0);
                        List list6 = list2;
                        int iIndexOf = list6.indexOf(str4);
                        Support_c5689e dlg4i5 = dlg4i;
                        boolean zHFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(dlg4i5) | a9wpCYS2.ADIKda(list6) | a9wpCYS2.HFMOOd6dn(str5) | a9wpCYS2.HFMOOd6dn(xiow1c4);
                        Object objNypfFTf2 = a9wpCYS2.NypfFTf();
                        if (zHFMOOd6dn2 || objNypfFTf2 == ss1Var) {
                            list4 = list6;
                            ag92vGOx1 = ag92vGOx2;
                            wd1oe4 = new wD1oe4(dlg4i5, list4, str5, xiow1c4, 12);
                            a9wpCYS2.IlzY9q(wd1oe4);
                        } else {
                            list4 = list6;
                            ag92vGOx1 = ag92vGOx2;
                            wd1oe4 = objNypfFTf2;
                        }
                        SupportA05t2pmh_673af7.HFMOOd6dn(iIndexOf, r5, a9wpCYS2, (Support_c5689e) wd1oe4, list4);
                        SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.pCMOplmOO(ag92vGOx1, 18.0f));
                        SupportA05t2pmh_673af7.ABtCvv(clntcv2m2.M4CMoUT(), a9wpCYS2, r5);
                        boolean zHFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(dlg4i5) | a9wpCYS2.HFMOOd6dn(xiow1c4);
                        Object objNypfFTf3 = a9wpCYS2.NypfFTf();
                        if (zHFMOOd6dn3 || objNypfFTf3 == ss1Var) {
                            objNypfFTf3 = new EP5YqZ(dlg4i5, 29, xiow1c4);
                            a9wpCYS2.IlzY9q(objNypfFTf3);
                        }
                        P7QN3tBz.l844Z(i5, (Support_c5689e) objNypfFTf3, null, a9wpCYS2, r5);
                        SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.pCMOplmOO(ag92vGOx1, 8.0f));
                        List list7 = listW1oFEcp8;
                        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list7, 10));
                        Iterator it3 = list7.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((Number) it3.next()).intValue() + " fps");
                        }
                        int iIndexOf2 = list7.indexOf(Integer.valueOf(i5));
                        boolean zHFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(dlg4i5) | a9wpCYS2.HFMOOd6dn(xiow1c4);
                        Object objNypfFTf4 = a9wpCYS2.NypfFTf();
                        if (zHFMOOd6dn4 || objNypfFTf4 == ss1Var) {
                            objNypfFTf4 = new M6ZM7EjC(27, dlg4i5, xiow1c4, list7);
                            a9wpCYS2.IlzY9q(objNypfFTf4);
                        }
                        SupportA05t2pmh_673af7.HFMOOd6dn(iIndexOf2, 0, a9wpCYS2, (Support_c5689e) objNypfFTf4, arrayList);
                        SupportA05t2pmh_673af7.EdgpIq(18.0f, 2.0f, a9wpCYS2, r11);
                        Support_1d9714 xxxbs8KYyJL6z = SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), SupportEzdzcv6_ed8c25.whjgU(10.0f));
                        Support_7dc2da oeH2scV0n3 = oeH2scV0n;
                        boolean zHFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(oeH2scV0n3);
                        Object objNypfFTf5 = a9wpCYS2.NypfFTf();
                        if (zHFMOOd6dn5 || objNypfFTf5 == ss1Var) {
                            objNypfFTf5 = new yfKa3Cq9(28, oeH2scV0n3);
                            a9wpCYS2.IlzY9q(objNypfFTf5);
                        }
                        Support_1d9714 xxxbs8K9OlLG3 = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(SupportEzdzcv6_eee0ac.HFMOOd6dn(xxxbs8KYyJL6z, false, null, null, (Support_7dc2da) objNypfFTf5, 15), 0.0f, 10.0f, 1);
                        Rn7KVJ rn7KVJ = SupportA05t2pmh_dab2b6.O6GpiiET;
                        SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.UgSSdblux, rn7KVJ, a9wpCYS2, 54);
                        int iHashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SupportUgssdblux_0b671b sLvc5MhYzolvGg3 = a9wpCYS2.yzolvGg();
                        Support_1d9714 xxxbs8HnbcH3 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8K9OlLG3);
                        Support_4c702f.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR6 = SupportF6rokew_5c7f72.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR6);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        B4nhmkOZi b4nhmkOZi6 = SupportF6rokew_5c7f72.UgSSdblux;
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, wf0ukyyF6rOkeW);
                        B4nhmkOZi b4nhmkOZi7 = SupportF6rokew_5c7f72.l844Z;
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, sLvc5MhYzolvGg3);
                        B4nhmkOZi b4nhmkOZi8 = SupportF6rokew_5c7f72.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode3))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode3, a9wpCYS2, iHashCode3, b4nhmkOZi8);
                        }
                        B4nhmkOZi b4nhmkOZi9 = SupportF6rokew_5c7f72.ul9uLJUM;
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, xxxbs8HnbcH3);
                        SupportF6rokew_26d7e9 ag92vGOx3 = ag92vGOx1;
                        SupportEzdzcv6_65f9f5.whjgU(clntcv2m2.hSbmOOYpS(), null, SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24960, 0, 262122);
                        wu3fxQOM.f6rOkeW(rFNUJbAal.K9OlLG(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.wZgCypW(ag92vGOx3, 28.0f), SupportEzdzcv6_ed8c25.whjgU(8.0f)), SupportA05t2pmh_da8547.ezDzCv6(j), tkgrjv), 1.0f, SupportAawjf6fh_53f22f.O6GpiiET, SupportEzdzcv6_ed8c25.whjgU(8.0f)), a9wpCYS2, 0);
                        a9wpCYS2.VqSO4Lt(true);
                        SupportA05t2pmh_673af7.EdgpIq(2.0f, 18.0f, a9wpCYS2, 54);
                        Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(ag92vGOx3, 1.0f);
                        SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW2 = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, rn7KVJ, a9wpCYS2, 48);
                        int iHashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SupportUgssdblux_0b671b sLvc5MhYzolvGg4 = a9wpCYS2.yzolvGg();
                        Support_1d9714 xxxbs8HnbcH4 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8UgSSdblux);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR6);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, wf0ukyyF6rOkeW2);
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, sLvc5MhYzolvGg4);
                        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode4))) {
                            b4nhmkOZi = b4nhmkOZi8;
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode4, a9wpCYS2, iHashCode4, b4nhmkOZi);
                        } else {
                            b4nhmkOZi = b4nhmkOZi8;
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, xxxbs8HnbcH4);
                        SupportA05t2pmh_673af7.A05T2PMh(clntcv2m2.k7QjIk(), new LayoutWeightElement(1.0f, true), a9wpCYS2, 0, 0);
                        float f2 = f;
                        B4nhmkOZi b4nhmkOZi10 = b4nhmkOZi;
                        SupportEzdzcv6_65f9f5.whjgU(SupportAawjf6fh_94613f.HFMOOd6dn(QJYaQJypl.JYycKj(f2), "ﾂｰ"), null, SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(18), null, SupportEquals_1a8804.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                        a9wpCYS2.VqSO4Lt(true);
                        SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.pCMOplmOO(ag92vGOx3, 4.0f));
                        SupportEzdzcv6_65f9f5.whjgU(clntcv2m2.i0XyEa(), null, SupportAawjf6fh_53f22f.udFZ2CUi, SupportBecsufue_41d3a8.kYyJL6z(11), null, null, null, 0L, null, SupportBecsufue_41d3a8.kYyJL6z(15), 0, false, 0, 0, null, null, a9wpCYS2, 24960, 48, 260074);
                        SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.pCMOplmOO(ag92vGOx3, 10.0f));
                        Support_1d9714 xxxbs8KYyJL6z2 = SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx3, 1.0f), SupportAawjf6fh_53f22f.UgSSdblux), SupportEzdzcv6_ed8c25.whjgU(10.0f));
                        long j2 = SupportAawjf6fh_53f22f.wZgCypW;
                        Support_1d9714 xxxbs8WhjgU = SupportEzdzcv6_eee0ac.whjgU(xxxbs8KYyJL6z2, j2, tkgrjv);
                        Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.QVd7WzeM, false);
                        int iHashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SupportUgssdblux_0b671b sLvc5MhYzolvGg5 = a9wpCYS2.yzolvGg();
                        Support_1d9714 xxxbs8HnbcH5 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8WhjgU);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR6);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, brWb7vUl9uLJUM);
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, sLvc5MhYzolvGg5);
                        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode5))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode5, a9wpCYS2, iHashCode5, b4nhmkOZi10);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, xxxbs8HnbcH5);
                        int iJYycKj = QJYaQJypl.JYycKj(f2);
                        Support_c5689e dlg4i6 = dlg4i3;
                        boolean zHFMOOd6dn6 = a9wpCYS2.HFMOOd6dn(dlg4i6);
                        Object objNypfFTf6 = a9wpCYS2.NypfFTf();
                        if (zHFMOOd6dn6 || objNypfFTf6 == ss1Var) {
                            objNypfFTf6 = new iQi7puyI(dlg4i6, 19);
                            a9wpCYS2.IlzY9q(objNypfFTf6);
                        }
                        Support_c5689e dlg4i7 = (Support_c5689e) objNypfFTf6;
                        yLL1s yll1s = new yLL1s(0, 720, 1);
                        ZD4P9q zD4P9q = new ZD4P9q(1.6f, 15, 90, false);
                        Object objNypfFTf7 = a9wpCYS2.NypfFTf();
                        if (objNypfFTf7 == ss1Var) {
                            objNypfFTf7 = new lAMYYDs(7);
                            a9wpCYS2.IlzY9q(objNypfFTf7);
                        }
                        sZJ9jWcP.f6rOkeW(iJYycKj, dlg4i7, yll1s, zD4P9q, (Support_c5689e) objNypfFTf7, 0, false, j2, Suki_32756f.ezDzCv6, a9wpCYS2, 113270784, 96);
                        a9wpCYS2.VqSO4Lt(true);
                        SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.pCMOplmOO(ag92vGOx3, 8.0f));
                        List list8 = listW1oFEcp9;
                        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list8, 10));
                        Iterator it4 = list8.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(((Number) it4.next()).intValue() + "ﾂｰ");
                        }
                        int iIndexOf3 = list8.indexOf(Integer.valueOf(QJYaQJypl.JYycKj(f2)));
                        boolean zHFMOOd6dn7 = a9wpCYS2.HFMOOd6dn(dlg4i6);
                        Object objNypfFTf8 = a9wpCYS2.NypfFTf();
                        if (zHFMOOd6dn7 || objNypfFTf8 == ss1Var) {
                            objNypfFTf8 = new Ubrh8(2, dlg4i6, list8);
                            a9wpCYS2.IlzY9q(objNypfFTf8);
                        }
                        SupportA05t2pmh_673af7.HFMOOd6dn(iIndexOf3, 0, a9wpCYS2, (Support_c5689e) objNypfFTf8, arrayList2);
                        SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.pCMOplmOO(ag92vGOx3, 20.0f));
                        a9wpCYS2.VqSO4Lt(true);
                        SupportA05t2pmh_8603db.QVd7WzeM(oeH2scV0n2, androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.qLct9R1Ik(Suki_32756f.UgSSdblux(ag92vGOx3, 1.0f), 20.0f, 0.0f, 20.0f, 20.0f, 2), clntcv2m2.NsycAc6(), null, SupportAawjf6fh_53f22f.LjzdkTaiR, SupportAawjf6fh_53f22f.kYyJL6z, ThemeColorManager.getOnAccentComposeColor(), 0.0f, 0.0f, 0.0f, SupportBecsufue_41d3a8.kYyJL6z(14), false, false, 0.0f, a9wpCYS2, 1794096, 54, 13192);
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return SupportTostring_a86e5b.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 390, 2);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new Support_340a26(str, xiow1c, dlg4i, dlg4i2, f, dlg4i3, j, oeH2scV0n, oeH2scV0n2, i) { // from class: z230c
                public final /* synthetic */ SupportEquals_867610 AAWjF6fH;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ Support_c5689e ETXmI;
                public final /* synthetic */ Support_7dc2da K9OlLG;
                public final /* synthetic */ Support_c5689e LyrUgTu;
                public final /* synthetic */ Support_c5689e QVd7WzeM;
                public final /* synthetic */ Support_7dc2da VqSO4Lt;
                public final /* synthetic */ long wZgCypW;
                public final /* synthetic */ float yzolvGg;

                @Override // support.Support_340a26
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iYjE2wtb2 = m6rBuRHqC.YjE2wtb2(113246209);
                    SupportA05t2pmh_673af7.UhKhm3qDn(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, (SupportUhkhm3qdn_117c78) obj, iYjE2wtb2);
                    return SupportTostring_a86e5b.f6rOkeW;
                }
            };
        }
    }

    public static Long UwABhz(Object obj) {
        Double dKw4VCW3;
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (!(obj instanceof String) || (dKw4VCW3 = Kw4VCW3((String) obj)) == null) {
            return null;
        }
        return Long.valueOf((long) dKw4VCW3.doubleValue());
    }

    public static final void VIhQS3(Support_7dc2da oeH2scV0n, SupportUhkhm3qdn_117c78 a9wpCYS) {
        GtD5mWqR gtD5mWqR = a9wpCYS.HyZdy.whjgU.rGxYDgGQl;
        gtD5mWqR.hRCPsn(OO6yIe6i.ezDzCv6);
        lEaEuxc.vnhhF08tq(gtD5mWqR, 0, oeH2scV0n);
    }

    public static final void VqSO4Lt(Support_d4d68a bcoboemnl, boolean z) {
        bcoboemnl.setValue(Boolean.valueOf(z));
    }

    public static float[] WfEYtijf(float[] fArr, J9QzZ j9QzZ) {
        j9QzZ.getClass();
        int length = fArr.length / 2;
        if (length < 3) {
            return new float[0];
        }
        ArrayList arrayList = new ArrayList(fArr.length + 4);
        int i = 0;
        while (i < length) {
            int i2 = i * 2;
            float f = fArr[i2];
            float f2 = fArr[i2 + 1];
            i++;
            int i3 = (i % length) * 2;
            float f3 = fArr[i3];
            float f4 = fArr[i3 + 1];
            float fF6rOkeW = j9QzZ.f6rOkeW(f, f2);
            float fF6rOkeW2 = j9QzZ.f6rOkeW(f3, f4);
            if (fF6rOkeW >= 0.0f) {
                arrayList.add(Float.valueOf(f));
                arrayList.add(Float.valueOf(f2));
            }
            if ((fF6rOkeW >= 0.0f) != (fF6rOkeW2 >= 0.0f)) {
                float f5 = fF6rOkeW / (fF6rOkeW - fF6rOkeW2);
                arrayList.add(Float.valueOf(((f3 - f) * f5) + f));
                arrayList.add(Float.valueOf(((f4 - f2) * f5) + f2));
            }
        }
        return arrayList.size() < 6 ? new float[0] : BVWVeKmIb.yAWRFT8N(arrayList);
    }

    public static final Bitmap.Config Wfzx5PyIL(int i) {
        if (i == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        return i == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final void YjE2wtb2(Support_7dc2da oeH2scV0n, Support_d4d68a bcoboemnl, Support_d4d68a bcoboemnl2) {
        SupportHfmood6dn_cf0908 otmiHZcyb = (SupportHfmood6dn_cf0908) bcoboemnl.getValue();
        if (otmiHZcyb != null) {
            try {
                ExportCacheManager.deleteIfNotCached(otmiHZcyb.f6rOkeW);
            } catch (Throwable unused) {
            }
        }
        bcoboemnl.setValue(null);
        NIurx nIurx = (NIurx) bcoboemnl2.getValue();
        if (nIurx != null) {
            try {
                new File(nIurx.f6rOkeW).delete();
            } catch (Throwable unused2) {
            }
        }
        bcoboemnl2.setValue(null);
        oeH2scV0n.f6rOkeW();
    }

    public static final void ZcicS(Object[] objArr, int i, int i2) {
        objArr.getClass();
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    public static final umLoksz bZnQgG(SupportUhkhm3qdn_117c78 a9wpCYS) {
        return new dOglFRh(a9wpCYS.NypfFTf);
    }

    public static final boolean efpUr(Support_d4d68a bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ezDzCv6(final V7NJtcpjE v7NJtcpjE, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        int i2;
        boolean z;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1627669133);
        int i3 = i | (a9wpCYS2.HFMOOd6dn(v7NJtcpjE) ? 4 : 2);
        final int i4 = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 3) != 2)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            float fHFMOOd6dn = v7NJtcpjE.f6rOkeW.HFMOOd6dn();
            boolean z2 = v7NJtcpjE.f6rOkeW.HFMOOd6dn() == 1.0f && SupportAawjf6fh_8e9b58.ul9uLJUM(v7NJtcpjE.f6rOkeW(), 0L);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8K9OlLG = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 40.0f), 14.0f, 0.0f, 2);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS2, xxxbs8K9OlLG);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, wf0ukyyF6rOkeW);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi3);
            }
            B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH);
            SupportF6rokew_d4c550.f6rOkeW((SupportEquals_d2032f) dqGlHv.l844Z.getValue(), null, Suki_32756f.wZgCypW(ag92vGOx1, 18.0f), z2 ? SupportAawjf6fh_53f22f.vnhhF08tq : SupportAawjf6fh_53f22f.LjzdkTaiR, a9wpCYS, 432, 0);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS, Suki_32756f.rj2oTU(ag92vGOx1, 10.0f));
            SupportEquals_d2032f pKZt48RGxYDgGQl = SzY3wFc.rGxYDgGQl();
            String strP4n5oRHB = clntcv2m.p4n5oRHB();
            boolean z3 = fHFMOOd6dn > 0.25f;
            int i5 = i3 & 14;
            boolean z4 = i5 == 4;
            Object objNypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = Support_67dc41.f6rOkeW;
            if (z4 || objNypfFTf == ss1Var) {
                objNypfFTf = new Support_7dc2da() { // from class: KAutOEQN
                    @Override // support.Support_7dc2da
                    public final Object f6rOkeW() {
                        int i6 = i4;
                        SupportTostring_a86e5b rHta768t = SupportTostring_a86e5b.f6rOkeW;
                        V7NJtcpjE v7NJtcpjE2 = v7NJtcpjE;
                        switch (i6) {
                            case 0:
                                v7NJtcpjE2.HFMOOd6dn(0L, mkhcLAB.oi1me3gJ(v7NJtcpjE2.f6rOkeW.HFMOOd6dn(), false));
                                break;
                            default:
                                v7NJtcpjE2.HFMOOd6dn(0L, mkhcLAB.oi1me3gJ(v7NJtcpjE2.f6rOkeW.HFMOOd6dn(), true));
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Je7HgT(0, a9wpCYS, (Support_7dc2da) objNypfFTf, pKZt48RGxYDgGQl, strP4n5oRHB, z3);
            String strHFMOOd6dn = SupportAawjf6fh_94613f.HFMOOd6dn(QJYaQJypl.JYycKj(100.0f * fHFMOOd6dn), "%");
            long j = SupportAawjf6fh_53f22f.IexGxNR;
            i2 = 12;
            SupportA05t2pmh_3b707e.pCMOplmOO(strHFMOOd6dn, Suki_32756f.rj2oTU(ag92vGOx1, 52.0f), j, SupportBecsufue_41d3a8.kYyJL6z(13), SupportEquals_1a8804.K9OlLG, null, 0L, 3, null, 0.0f, a9wpCYS, 28080, 864);
            SupportEquals_d2032f pKZt48UdFZ2CUi = a21.udFZ2CUi();
            String strE6RLb2C = clntcv2m.E6RLb2C();
            boolean z5 = fHFMOOd6dn < 8.0f;
            boolean z6 = i5 == 4;
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (z6 || objNypfFTf2 == ss1Var) {
                z = true;
                final char c = 1 == true ? 1 : 0;
                objNypfFTf2 = new Support_7dc2da() { // from class: KAutOEQN
                    @Override // support.Support_7dc2da
                    public final Object f6rOkeW() {
                        int i6 = c;
                        SupportTostring_a86e5b rHta768t = SupportTostring_a86e5b.f6rOkeW;
                        V7NJtcpjE v7NJtcpjE2 = v7NJtcpjE;
                        switch (i6) {
                            case 0:
                                v7NJtcpjE2.HFMOOd6dn(0L, mkhcLAB.oi1me3gJ(v7NJtcpjE2.f6rOkeW.HFMOOd6dn(), false));
                                break;
                            default:
                                v7NJtcpjE2.HFMOOd6dn(0L, mkhcLAB.oi1me3gJ(v7NJtcpjE2.f6rOkeW.HFMOOd6dn(), true));
                                break;
                        }
                        return rHta768t;
                    }
                };
                a9wpCYS.IlzY9q(objNypfFTf2);
            } else {
                z = true;
            }
            Je7HgT(0, a9wpCYS, (Support_7dc2da) objNypfFTf2, pKZt48UdFZ2CUi, strE6RLb2C, z5);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS, new LayoutWeightElement(1.0f, z));
            Support_1d9714 xxxbs8WhjgU = SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(ag92vGOx1, 28.0f), SupportEzdzcv6_ed8c25.whjgU(6.0f)), SupportAawjf6fh_53f22f.qLct9R1Ik, SupportA05t2pmh_a6ff8b.l844Z);
            Object objNypfFTf3 = a9wpCYS.NypfFTf();
            if (objNypfFTf3 == ss1Var) {
                objNypfFTf3 = H6OWkXZ5h.ETXmI(a9wpCYS);
            }
            SupportF6rokew_2e472b fz3a4Var = (SupportF6rokew_2e472b) objNypfFTf3;
            SupportEquals_01a2ce wiscaxpx = new SupportEquals_01a2ce(0);
            boolean z7 = i5 == 4 ? z : false;
            Object objNypfFTf4 = a9wpCYS.NypfFTf();
            if (z7 || objNypfFTf4 == ss1Var) {
                PxYfQ pxYfQ = new PxYfQ(0, v7NJtcpjE, V7NJtcpjE.class, "fit", "fit()V", 0, 0, 13);
                a9wpCYS.IlzY9q(pxYfQ);
                objNypfFTf4 = pxYfQ;
            }
            Support_1d9714 xxxbs8K9OlLG2 = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(SupportEzdzcv6_eee0ac.UgSSdblux(xxxbs8WhjgU, fz3a4Var, null, false, wiscaxpx, (Support_7dc2da) ((igZqu) objNypfFTf4), 12), 12.0f, 0.0f, 2);
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
            int iHashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = hnbcH(a9wpCYS, xxxbs8K9OlLG2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, brWb7vUl9uLJUM);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS, iHashCode2, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH2);
            SupportA05t2pmh_3b707e.pCMOplmOO(clntcv2m.vVO1U0(), null, z2 ? SupportAawjf6fh_53f22f.LjzdkTaiR : j, SupportBecsufue_41d3a8.kYyJL6z(12), SupportEquals_1a8804.LyrUgTu, null, 0L, 0, null, 0.0f, a9wpCYS, 27648, 994);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i2 = 12;
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new CemLrv(v7NJtcpjE, i, i2);
        }
    }

    public static final void f6rOkeW(final Integer num, final boolean z, final int i, final boolean z2, String str, Support_7dc2da oeH2scV0n, SupportUhkhm3qdn_117c78 a9wpCYS, int i2) {
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(2014220121);
        int i3 = i2 | (a9wpCYS2.HFMOOd6dn(num) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(z) ? 32 : 16) | (a9wpCYS2.l844Z(i) ? 256 : Token.CATCH) | (a9wpCYS2.pCMOplmOO(z2) ? 2048 : 1024) | (a9wpCYS2.HFMOOd6dn(str) ? 16384 : 8192) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 131072 : Parser.ARGC_LIMIT);
        byte b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 74899) != 74898)) {
            final Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            final boolean z3 = num != null && num.intValue() == 0;
            boolean z4 = i > 0;
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f);
            uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(new SupportQvd7wzem_713fd1(6.0f, true, new SupportInvoke_e5e3ca(3, b)), SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS2, 6);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS2, xxxbs8UgSSdblux);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, utzmxF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            boolean z5 = (z || num == null || z3 || z4) ? false : true;
            Support_1d9714 xxxbs8AAWjF6fH = Suki_32756f.AAWjF6fH(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 52.0f, 0.0f, 2);
            SupportWhjgu_85cffe tjvwlVarWhjgU = SupportEzdzcv6_ed8c25.whjgU(16.0f);
            PNx7Pcb6 pNx7Pcb6F6rOkeW = mkhcLAB.f6rOkeW((z3 || z4) ? SupportAawjf6fh_53f22f.rGxYDgGQl : SupportAawjf6fh_53f22f.JDp16, 1.0f);
            Avma1e avma1e = gYxXJROzL.f6rOkeW;
            final boolean z6 = z4;
            boolean z7 = false;
            q6Jrxn.pCMOplmOO(oeH2scV0n, xxxbs8AAWjF6fH, z5, tjvwlVarWhjgU, gYxXJROzL.ezDzCv6(SupportAawjf6fh_53f22f.JDp16, a9wpCYS2), pNx7Pcb6F6rOkeW, null, ViewClickListener_5f63a4.ABtCvv(1105245297, new GDlMcAC() { // from class: Ll83Nvs7
                @Override // p000.GDlMcAC
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    String strPbssQT;
                    SupportUhkhm3qdn_117c78 a9wpCYS3 = (SupportUhkhm3qdn_117c78) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((deoSURiQh) obj).getClass();
                    if (a9wpCYS3.EdgpIq(iIntValue & 1, (iIntValue & 17) != 16)) {
                        boolean z8 = z;
                        Support_169a62 clntcv2m2 = clntcv2m;
                        if (z8) {
                            a9wpCYS3.rinpGNjq6(1143390109);
                            SupportF6rokew_26d7e9 ag92vGOx2 = SupportF6rokew_26d7e9.f6rOkeW;
                            pRyIHDHp.f6rOkeW(Suki_32756f.wZgCypW(ag92vGOx2, 18.0f), SupportAawjf6fh_53f22f.JDp16, 2.0f, 0L, 0, 0.0f, a9wpCYS3, 438, 56);
                            SupportAawjf6fh_635ea6.l844Z(a9wpCYS3, Suki_32756f.rj2oTU(ag92vGOx2, 10.0f));
                            SupportEzdzcv6_65f9f5.whjgU(clntcv2m2.V1hggBZum(), null, 0L, SupportBecsufue_41d3a8.kYyJL6z(14), null, SupportEquals_1a8804.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS3, 1597440, 0, 262062);
                            a9wpCYS3.VqSO4Lt(false);
                        } else {
                            a9wpCYS3.rinpGNjq6(1143775811);
                            if (z3) {
                                strPbssQT = clntcv2m2.UPqvNMx();
                            } else if (z6) {
                                int i4 = i;
                                strPbssQT = clntcv2m2.GbjrS((i4 / 60) + ":" + SupportA05t2pmh_43dce3.RJNeFuOXC(2, String.valueOf(i4 % 60)));
                            } else {
                                boolean z9 = z2;
                                Integer num2 = num;
                                if (z9) {
                                    strPbssQT = clntcv2m2.f9ngf(num2 != null ? num2.intValue() : 5);
                                } else {
                                    strPbssQT = clntcv2m2.PbssQT(num2 != null ? num2.intValue() : 5);
                                }
                            }
                            SupportEzdzcv6_65f9f5.whjgU(strPbssQT, null, 0L, SupportBecsufue_41d3a8.kYyJL6z(14), null, SupportEquals_1a8804.wZgCypW, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS3, 1597440, 0, 261038);
                            a9wpCYS3.VqSO4Lt(false);
                        }
                    } else {
                        a9wpCYS3.VIhQS3();
                    }
                    return SupportTostring_a86e5b.f6rOkeW;
                }
            }, a9wpCYS2), a9wpCYS2, ((i3 >> 15) & 14) | 805306416, 416);
            a9wpCYS2 = a9wpCYS2;
            if (str != null) {
                a9wpCYS2.rinpGNjq6(-986037314);
                SupportEzdzcv6_65f9f5.whjgU(str, Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, ((i3 >> 12) & 14) | 25008, 0, 261096);
                a9wpCYS2 = a9wpCYS;
                z7 = false;
            } else {
                a9wpCYS2.rinpGNjq6(-1056527873);
            }
            a9wpCYS2.VqSO4Lt(z7);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new UP8VG(num, z, i, z2, str, oeH2scV0n, i2);
        }
    }

    public static Integer f8UnRI8(Object obj) {
        Double dKw4VCW3;
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof String) || (dKw4VCW3 = Kw4VCW3((String) obj)) == null) {
            return null;
        }
        return Integer.valueOf((int) dKw4VCW3.doubleValue());
    }

    public static final SupportEquals_d2032f fOimT() {
        SupportEquals_d2032f pKZt48 = rDKpR1;
        if (pKZt48 != null) {
            return pKZt48;
        }
        SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2("Filled.PhotoCamera", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        long j = SupportAawjf6fh_e30dd9.whjgU;
        SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(12.0f, 12.0f));
        arrayList.add(new EvZ61(-3.2f, 0.0f));
        arrayList.add(new UxZ06EB(3.2f, 3.2f, 0.0f, true, true, 6.4f, 0.0f));
        arrayList.add(new UxZ06EB(3.2f, 3.2f, 0.0f, true, true, -6.4f, 0.0f));
        SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        SupportEquals_d69b16 t6lqm57d2 = new SupportEquals_d69b16(j);
        SupportAawjf6fh_f68b9b ol8hshfcHFMOOd6dn = lwH0w.HFMOOd6dn(9.0f, 2.0f, 7.17f, 4.0f);
        ol8hshfcHFMOOd6dn.pCMOplmOO(4.0f, 4.0f);
        ol8hshfcHFMOOd6dn.l844Z(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        ol8hshfcHFMOOd6dn.LyrUgTu(12.0f);
        ol8hshfcHFMOOd6dn.l844Z(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfcHFMOOd6dn.HFMOOd6dn(16.0f);
        ol8hshfcHFMOOd6dn.l844Z(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfcHFMOOd6dn.pCMOplmOO(22.0f, 6.0f);
        ol8hshfcHFMOOd6dn.l844Z(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        ol8hshfcHFMOOd6dn.HFMOOd6dn(-3.17f);
        cJndfciT.kYyJL6z(ol8hshfcHFMOOd6dn, 15.0f, 2.0f, 9.0f, 2.0f);
        ol8hshfcHFMOOd6dn.AAWjF6fH(12.0f, 17.0f);
        ol8hshfcHFMOOd6dn.l844Z(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        ol8hshfcHFMOOd6dn.ETXmI(2.24f, -5.0f, 5.0f, -5.0f);
        ol8hshfcHFMOOd6dn.ETXmI(5.0f, 2.24f, 5.0f, 5.0f);
        ol8hshfcHFMOOd6dn.ETXmI(-2.24f, 5.0f, -5.0f, 5.0f);
        ol8hshfcHFMOOd6dn.ezDzCv6();
        SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfcHFMOOd6dn.f6rOkeW, 0, t6lqm57d2, 1.0f, null, 1.0f, 0, 2, 1.0f);
        SupportEquals_d2032f pKZt48WhjgU = d5fsfvv1s.whjgU();
        rDKpR1 = pKZt48WhjgU;
        return pKZt48WhjgU;
    }

    public static final byte[] hRCPsn(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        IlzY9q(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public static final Support_1d9714 hnbcH(SupportUhkhm3qdn_117c78 a9wpCYS, Support_1d9714 xxxbs8) {
        a9wpCYS.rinpGNjq6(439770924);
        Support_1d9714 xxxbs8QKXwb9 = qKXwb9(a9wpCYS, xxxbs8);
        a9wpCYS.VqSO4Lt(false);
        return xxxbs8QKXwb9;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11141. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void j8bBm6Bc(p000.NCJVZmqK r64, support.Support_c5689e r65, support.SupportUhkhm3qdn_117c78 r66, int r67) {
        /*
            Method dump skipped, instruction units count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: support.SupportA05t2pmh_673af7.j8bBm6Bc(NCJVZmqK, Support_c5689e, SupportUhkhm3qdn_117c78, int):void");
    }

    public static final void jFnKp(String str, String str2, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        String str3;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1749010414);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(str2) ? 32 : 16);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            Support_1d9714 xxxbs8K9OlLG = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(Suki_32756f.UgSSdblux(SupportF6rokew_26d7e9.f6rOkeW, 1.0f), 0.0f, 7.0f, 1);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.UgSSdblux, SupportA05t2pmh_dab2b6.rGxYDgGQl, a9wpCYS2, 6);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS2, xxxbs8K9OlLG);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            SupportEzdzcv6_65f9f5.whjgU(str, null, SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262122);
            str3 = str2;
            SupportEzdzcv6_65f9f5.whjgU(str3, null, SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(14), null, SupportEquals_1a8804.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, ((i2 >> 3) & 14) | 1597824, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            str3 = str2;
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new b9Dvl(str, i, str3, 3);
        }
    }

    public static final long jaf6vzc1U(long j) {
        return WbezOwy.f6rOkeW(uj7tU9.AAWjF6fH(j), uj7tU9.pCMOplmOO(j), uj7tU9.ADIKda(j), uj7tU9.HFMOOd6dn(j));
    }

    public static float[] jdqpC(SupportEquals_25b4e8 ixine, float f) {
        ixine.getClass();
        float[] fArrOOSfM96gc = yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, 1.0f, 0.0f, 0.0f);
        float[] fArrOOSfM96gc2 = yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, 0.0f, 1.0f, 0.0f);
        float[] fArrOOSfM96gc3 = yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, 0.0f, 0.0f, 1.0f);
        float[] fArr = {ixine.f6rOkeW, ixine.whjgU, yhKfRoIU.hRCPsn(f) - ixine.ezDzCv6};
        return new float[]{fArrOOSfM96gc[0], fArrOOSfM96gc2[0], fArrOOSfM96gc3[0], 0.0f, fArrOOSfM96gc[1], fArrOOSfM96gc2[1], fArrOOSfM96gc3[1], 0.0f, fArrOOSfM96gc[2], fArrOOSfM96gc2[2], fArrOOSfM96gc3[2], 0.0f, -xBmcM(fArr, fArrOOSfM96gc), -xBmcM(fArr, fArrOOSfM96gc2), -xBmcM(fArr, fArrOOSfM96gc3), 1.0f};
    }

    public static final NIurx kYyJL6z(Support_d4d68a bcoboemnl) {
        return (NIurx) bcoboemnl.getValue();
    }

    public static long krCyMP(int i, long j) {
        return WbezOwy.f6rOkeW(0, uj7tU9.pCMOplmOO(j), (i & 4) != 0 ? uj7tU9.ADIKda(j) : 0, uj7tU9.HFMOOd6dn(j));
    }

    public static final void l844Z(int i, SupportUhkhm3qdn_117c78 a9wpCYS, Support_7dc2da oeH2scV0n, String str, boolean z) {
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1995712827);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(z) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            Support_1d9714 xxxbs8K9OlLG = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(SupportEzdzcv6_eee0ac.HFMOOd6dn(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), SupportEzdzcv6_ed8c25.whjgU(10.0f)), z ? SupportAawjf6fh_53f22f.LjzdkTaiR : SupportAawjf6fh_53f22f.rGxYDgGQl, SupportA05t2pmh_a6ff8b.l844Z), false, null, null, oeH2scV0n, 15), 0.0f, 10.0f, 1);
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS2, xxxbs8K9OlLG);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            SupportEzdzcv6_65f9f5.whjgU(str, null, z ? ThemeColorManager.getOnAccentComposeColor() : SupportAawjf6fh_53f22f.BeCsUfuE, SupportBecsufue_41d3a8.kYyJL6z(13), null, SupportEquals_1a8804.LyrUgTu, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS2, ((i2 >> 3) & 14) | 1597440, 24576, 245674);
            a9wpCYS2 = a9wpCYS2;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new afaSqG95r(str, z, oeH2scV0n, i, 4);
        }
    }

    public static final void lfEweIeJ(String str, int i, boolean z, String str2, String str3, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS, int i2) {
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1865088814);
        int i3 = i2 | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.l844Z(i) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(z) ? 256 : Token.CATCH) | (a9wpCYS2.HFMOOd6dn(str2) ? 2048 : 1024) | (a9wpCYS2.HFMOOd6dn(str3) ? 16384 : 8192) | (a9wpCYS2.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS2.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            int iNz1TwXGk = p54LN8d.Nz1TwXGk(i, 2, 24);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8QLct9R1Ik = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.qLct9R1Ik(SupportA05t2pmh_3b707e.LyrUgTu(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 36.0f), z ? 1.0f : 0.4f), 42.0f, 0.0f, 14.0f, 0.0f, 10);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS2, xxxbs8QLct9R1Ik);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            SupportA05t2pmh_3b707e.pCMOplmOO(str, new LayoutWeightElement(1.0f, true), SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, 0L, 0, null, 0.0f, a9wpCYS, (i3 & 14) | 3456, 1008);
            SupportEquals_d2032f pKZt48RGxYDgGQl = SzY3wFc.rGxYDgGQl();
            boolean z2 = z && iNz1TwXGk > 2;
            int i4 = i3 & 458752;
            boolean zL844Z = (i4 == 131072) | a9wpCYS.l844Z(iNz1TwXGk);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = Support_67dc41.f6rOkeW;
            if (zL844Z || objNypfFTf == ss1Var) {
                objNypfFTf = new VZ5KUK(dlg4i, iNz1TwXGk, 3);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Je7HgT((i3 >> 6) & Token.DOT, a9wpCYS, (Support_7dc2da) objNypfFTf, pKZt48RGxYDgGQl, str2, z2);
            SupportA05t2pmh_3b707e.pCMOplmOO(String.valueOf(iNz1TwXGk), Suki_32756f.rj2oTU(ag92vGOx1, 32.0f), SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(13), SupportEquals_1a8804.K9OlLG, null, 0L, 3, null, 0.0f, a9wpCYS, 28080, 864);
            a9wpCYS2 = a9wpCYS;
            SupportEquals_d2032f pKZt48UdFZ2CUi = a21.udFZ2CUi();
            boolean z3 = z && iNz1TwXGk < 24;
            boolean zL844Z2 = (i4 == 131072) | a9wpCYS2.l844Z(iNz1TwXGk);
            Object objNypfFTf2 = a9wpCYS2.NypfFTf();
            if (zL844Z2 || objNypfFTf2 == ss1Var) {
                objNypfFTf2 = new VZ5KUK(dlg4i, iNz1TwXGk, 4);
                a9wpCYS2.IlzY9q(objNypfFTf2);
            }
            Je7HgT((i3 >> 9) & Token.DOT, a9wpCYS2, (Support_7dc2da) objNypfFTf2, pKZt48UdFZ2CUi, str3, z3);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new dFDrTw0(str, i, z, str2, str3, dlg4i, i2);
        }
    }

    public static float[] nATouEU(List list, float[] fArr) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fArr = WfEYtijf(fArr, (J9QzZ) it.next());
            if (fArr.length == 0) {
                break;
            }
        }
        return fArr;
    }

    public static final void nRQYckxJL(String str, final float f, Support_1d9714 xxxbs8, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1670202655);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            boolean z = (i2 & 14) == 4;
            Object objNypfFTf = a9wpCYS.NypfFTf();
            Support_205ba0 skjdi = null;
            if (z || objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = new AkL4EL2G4(str, skjdi, 27);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            final Support_d4d68a bcoboemnlJFnKp = SupportA05t2pmh_c9af92.jFnKp(null, str, (Support_340a26) objNypfFTf, a9wpCYS, ((i2 << 3) & Token.DOT) | 6);
            SupportA05t2pmh_3b707e.f6rOkeW(xxxbs8, SupportA05t2pmh_dab2b6.wZgCypW, ViewClickListener_5f63a4.ABtCvv(-1705009609, new GDlMcAC() { // from class: b0JpFivn
                @Override // p000.GDlMcAC
                public final Object whjgU(Object obj, Object obj2, Object obj3) {
                    iPX7E8r ipx7e8r = (iPX7E8r) obj;
                    SupportUhkhm3qdn_117c78 a9wpCYS2 = (SupportUhkhm3qdn_117c78) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ipx7e8r.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= a9wpCYS2.HFMOOd6dn(ipx7e8r) ? 4 : 2;
                    }
                    if (a9wpCYS2.EdgpIq(iIntValue & 1, (iIntValue & 19) != 18)) {
                        long jDVehOvVpO = SupportA05t2pmh_673af7.DVehOvVpO(ipx7e8r, f, 0.0f, a9wpCYS2);
                        FillElement fillElement = Suki_32756f.f6rOkeW;
                        float fWhjgU = Z6fZ8Q.whjgU(jDVehOvVpO);
                        float fF6rOkeW = Z6fZ8Q.f6rOkeW(jDVehOvVpO);
                        SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
                        Support_1d9714 xxxbs8WhjgU = SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.K9OlLG(ag92vGOx1, fWhjgU, fF6rOkeW), SupportEzdzcv6_ed8c25.whjgU(16.0f)), SupportAawjf6fh_e30dd9.whjgU, SupportA05t2pmh_a6ff8b.l844Z);
                        Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
                        int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
                        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8WhjgU);
                        Support_4c702f.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
                        B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
                        d1CbL d1cbl = (d1CbL) bcoboemnlJFnKp.getValue();
                        if (d1cbl != null) {
                            a9wpCYS2.rinpGNjq6(-1867362706);
                            SupportA05t2pmh_da8547.AAWjF6fH(d1cbl, null, Suki_32756f.ezDzCv6, pK9WRK.whjgU, a9wpCYS2, 25008, 232);
                            a9wpCYS2.VqSO4Lt(false);
                        } else {
                            a9wpCYS2.rinpGNjq6(-1867112691);
                            pRyIHDHp.f6rOkeW(Suki_32756f.wZgCypW(ag92vGOx1, 28.0f), SupportAawjf6fh_53f22f.LjzdkTaiR, 3.0f, 0L, 0, 0.0f, a9wpCYS2, 438, 56);
                            a9wpCYS2 = a9wpCYS2;
                            a9wpCYS2.VqSO4Lt(false);
                        }
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return SupportTostring_a86e5b.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, ((i2 >> 6) & 14) | 3120, 4);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new lCqYPf5Qs(str, f, xxxbs8, i, 0);
        }
    }

    public static final String nccOKIk2y(Support_d4d68a bcoboemnl) {
        return (String) bcoboemnl.getValue();
    }

    public static final void nxY6Wnl(Object obj, Object obj2, Object obj3, Support_340a26 hZG6iE9, SupportUhkhm3qdn_117c78 a9wpCYS) {
        URTwCe9Pt uRTwCe9Pt = a9wpCYS.NypfFTf;
        boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.HFMOOd6dn(obj2) | a9wpCYS.HFMOOd6dn(obj3);
        Object objNypfFTf = a9wpCYS.NypfFTf();
        if (zHFMOOd6dn || objNypfFTf == Support_67dc41.f6rOkeW) {
            objNypfFTf = new iL5azNS(uRTwCe9Pt, hZG6iE9);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
    }

    public static void ofb4fG(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    public static final float oi1me3gJ(Hgara hgara, int i, int i2) {
        hgara.getClass();
        float f = 0.0f;
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = (4 * i) + i3;
            if ((hgara.f6rOkeW[i4] & 255) == i2) {
                f += hgara.whjgU[i4];
            }
        }
        return f;
    }

    public static final void pCMOplmOO(Object obj, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS) {
        boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(obj);
        Object objNypfFTf = a9wpCYS.NypfFTf();
        if (zHFMOOd6dn || objNypfFTf == Support_67dc41.f6rOkeW) {
            objNypfFTf = new PRbpKfl(dlg4i);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
    }

    public static final Support_1d9714 qKXwb9(SupportUhkhm3qdn_117c78 a9wpCYS, Support_1d9714 xxxbs8) {
        if (xxxbs8.whjgU(b2K87u.wDcZsq)) {
            return xxxbs8;
        }
        a9wpCYS.oi1me3gJ(1219399079);
        Support_1d9714 xxxbs9 = (Support_1d9714) xxxbs8.f6rOkeW(new ek919ugx(3, a9wpCYS), SupportF6rokew_26d7e9.f6rOkeW);
        a9wpCYS.VqSO4Lt(false);
        return xxxbs9;
    }

    public static final long qLct9R1Ik(cC6426 cc6426) {
        return cc6426.HFMOOd6dn();
    }

    public static final void rDKpR1(Context context, sqkxMv2h sqkxmv2h, Support_d4d68a bcoboemnl, Support_d4d68a bcoboemnl2, Support_7dc2da oeH2scV0n) {
        if (O6GpiiET(bcoboemnl) || ((Support_7dc2da) bcoboemnl2.getValue()) != null) {
            return;
        }
        if (Build.VERSION.SDK_INT > 28 || SupportA05t2pmh_bd99de.HyZdy(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            oeH2scV0n.f6rOkeW();
        } else {
            bcoboemnl2.setValue(oeH2scV0n);
            sqkxmv2h.tbvUv("android.permission.WRITE_EXTERNAL_STORAGE", null);
        }
    }

    public static final fGBdQ rGxYDgGQl(Support_d4d68a bcoboemnl) {
        return (fGBdQ) bcoboemnl.getValue();
    }

    public static final boolean rhcemTaC(MKA2OqNGg mKA2OqNGg) {
        if (mKA2OqNGg.wZgCypW == null) {
            return false;
        }
        MKA2OqNGg mKA2OqNGgO6GpiiET = mKA2OqNGg.O6GpiiET();
        return (mKA2OqNGgO6GpiiET != null ? mKA2OqNGgO6GpiiET.wZgCypW : null) == null || mKA2OqNGg.DeqBrqJkz.whjgU;
    }

    public static final String rinpGNjq6(Object[] objArr, int i, int i2, N5T89 n5t89) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == n5t89) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final String rj2oTU(Support_d4d68a bcoboemnl) {
        return (String) bcoboemnl.getValue();
    }

    public static Double s58UT5AXy(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof String) {
            return Kw4VCW3((String) obj);
        }
        return null;
    }

    public static float tGbU5au(float[] fArr) {
        int length = fArr.length / 2;
        if (length < 3) {
            return 0.0f;
        }
        int i = 0;
        double dNccOKIk2y = 0.0d;
        while (i < length) {
            int i2 = i + 1;
            int i3 = i * 2;
            int i4 = (i2 % length) * 2;
            dNccOKIk2y = x81uH1X.nccOKIk2y(fArr[i4], fArr[i3 + 1], ((double) fArr[i3]) * ((double) fArr[i4 + 1]), dNccOKIk2y);
            i = i2;
        }
        return (float) (Math.abs(dNccOKIk2y) / 2.0d);
    }

    public static final SupportEquals_d2032f tbvUv() {
        SupportEquals_d2032f pKZt48 = wG8XtF;
        if (pKZt48 != null) {
            return pKZt48;
        }
        SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(9.0f, 16.17f));
        arrayList.add(new U8a9StTwD(4.83f, 12.0f));
        arrayList.add(new uonzo3H5s(-1.42f, 1.41f));
        arrayList.add(new U8a9StTwD(9.0f, 19.0f));
        arrayList.add(new U8a9StTwD(21.0f, 7.0f));
        arrayList.add(new uonzo3H5s(-1.41f, -1.41f));
        arrayList.add(t9lJdj.ezDzCv6);
        SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        SupportEquals_d2032f pKZt48WhjgU = d5fsfvv1s.whjgU();
        wG8XtF = pKZt48WhjgU;
        return pKZt48WhjgU;
    }

    public static final int u7AVZt5(Support_d4d68a bcoboemnl) {
        return ((Number) bcoboemnl.getValue()).intValue();
    }

    public static final void udFZ2CUi(int i, SupportUhkhm3qdn_117c78 a9wpCYS) {
        a9wpCYS.tGbU5au(1071453340);
        int i2 = 6;
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            wu3fxQOM.f6rOkeW(SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.wZgCypW(SupportF6rokew_26d7e9.f6rOkeW, 14.0f, 4.0f), 1.0f), 1.0f), SupportAawjf6fh_53f22f.qLct9R1Ik, SupportA05t2pmh_a6ff8b.l844Z), a9wpCYS, 6);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new kqX6QuKU(i, i2);
        }
    }

    public static final void ul9uLJUM(int i, SupportUhkhm3qdn_117c78 a9wpCYS, Support_7dc2da oeH2scV0n, String str, boolean z) {
        boolean z2;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(886652175);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(z) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8WZgCypW = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.wZgCypW(SupportEzdzcv6_eee0ac.HFMOOd6dn(rFNUJbAal.K9OlLG(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), SupportEzdzcv6_ed8c25.whjgU(16.0f)), SupportAawjf6fh_53f22f.QVd7WzeM, SupportA05t2pmh_a6ff8b.l844Z), 1.0f, SupportAawjf6fh_53f22f.rGxYDgGQl, SupportEzdzcv6_ed8c25.whjgU(16.0f)), false, null, null, oeH2scV0n, 15), 16.0f, 12.0f);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS2, xxxbs8WZgCypW);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, wf0ukyyF6rOkeW);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi3);
            }
            B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH);
            Support_1d9714 xxxbs8WhjgU = SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.wZgCypW(ag92vGOx1, 44.0f), SupportAawjf6fh_53f22f.rj2oTU, SupportEzdzcv6_ed8c25.whjgU(12.0f));
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
            int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = hnbcH(a9wpCYS2, xxxbs8WhjgU);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, brWb7vUl9uLJUM);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH2);
            SupportF6rokew_d4c550.f6rOkeW(fOimT(), null, null, SupportAawjf6fh_53f22f.LjzdkTaiR, a9wpCYS2, 3120, 4);
            a9wpCYS2.VqSO4Lt(true);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 12.0f));
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
            uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(NetworkCallback_011370.ezDzCv6, SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS2, 0);
            int iHashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg3 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH3 = hnbcH(a9wpCYS2, layoutWeightElement);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, utzmxF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode3))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode3, a9wpCYS2, iHashCode3, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH3);
            SupportEzdzcv6_65f9f5.whjgU(clntcv2m.sWTgFpF(), null, SupportAawjf6fh_e30dd9.l844Z, SupportBecsufue_41d3a8.kYyJL6z(15), null, SupportEquals_1a8804.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            SupportEzdzcv6_65f9f5.whjgU(str, null, SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            if (z) {
                a9wpCYS2.rinpGNjq6(50919956);
                SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 8.0f));
                SupportA05t2pmh_a6ff8b.QVd7WzeM(null, 18.0f, a9wpCYS2, 48, 1);
                z2 = false;
            } else {
                z2 = false;
                a9wpCYS2.rinpGNjq6(-15510409);
            }
            a9wpCYS2.VqSO4Lt(z2);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new afaSqG95r(str, z, oeH2scV0n, i, 0);
        }
    }

    public static final void v1apS(Support_d4d68a bcoboemnl, boolean z) {
        bcoboemnl.setValue(Boolean.valueOf(z));
    }

    public static final SupportEquals_d2032f vMWSEP5G() {
        SupportEquals_d2032f pKZt48 = wDcZsq;
        if (pKZt48 != null) {
            return pKZt48;
        }
        SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2("Filled.Draw", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.whjgU);
        SupportAawjf6fh_f68b9b ol8hshfc = new SupportAawjf6fh_f68b9b();
        ol8hshfc.AAWjF6fH(18.85f, 10.39f);
        ol8hshfc.ADIKda(1.06f, -1.06f);
        ol8hshfc.l844Z(0.78f, -0.78f, 0.78f, -2.05f, 0.0f, -2.83f);
        ol8hshfc.pCMOplmOO(18.5f, 5.09f);
        ol8hshfc.l844Z(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0.0f);
        ol8hshfc.ADIKda(-1.06f, 1.06f);
        ol8hshfc.pCMOplmOO(18.85f, 10.39f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.19f, 7.56f);
        ol8hshfc.pCMOplmOO(4.0f, 16.76f);
        ol8hshfc.yzolvGg(21.0f);
        ol8hshfc.HFMOOd6dn(4.24f);
        ol8hshfc.ADIKda(9.19f, -9.19f);
        ol8hshfc.pCMOplmOO(13.19f, 7.56f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 17.5f);
        ol8hshfc.l844Z(0.0f, 2.19f, -2.54f, 3.5f, -5.0f, 3.5f);
        ol8hshfc.l844Z(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        ol8hshfc.ETXmI(0.45f, -1.0f, 1.0f, -1.0f);
        ol8hshfc.l844Z(1.54f, 0.0f, 3.0f, -0.73f, 3.0f, -1.5f);
        ol8hshfc.l844Z(0.0f, -0.47f, -0.48f, -0.87f, -1.23f, -1.2f);
        ol8hshfc.ADIKda(1.48f, -1.48f);
        ol8hshfc.ul9uLJUM(18.32f, 15.45f, 19.0f, 16.29f, 19.0f, 17.5f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(4.58f, 13.35f);
        ol8hshfc.ul9uLJUM(3.61f, 12.79f, 3.0f, 12.06f, 3.0f, 11.0f);
        ol8hshfc.l844Z(0.0f, -1.8f, 1.89f, -2.63f, 3.56f, -3.36f);
        ol8hshfc.ul9uLJUM(7.59f, 7.18f, 9.0f, 6.56f, 9.0f, 6.0f);
        ol8hshfc.l844Z(0.0f, -0.41f, -0.78f, -1.0f, -2.0f, -1.0f);
        ol8hshfc.ul9uLJUM(5.74f, 5.0f, 5.2f, 5.61f, 5.17f, 5.64f);
        ol8hshfc.ul9uLJUM(4.82f, 6.05f, 4.19f, 6.1f, 3.77f, 5.76f);
        ol8hshfc.ul9uLJUM(3.36f, 5.42f, 3.28f, 4.81f, 3.62f, 4.38f);
        ol8hshfc.ul9uLJUM(3.73f, 4.24f, 4.76f, 3.0f, 7.0f, 3.0f);
        ol8hshfc.l844Z(2.24f, 0.0f, 4.0f, 1.32f, 4.0f, 3.0f);
        ol8hshfc.l844Z(0.0f, 1.87f, -1.93f, 2.72f, -3.64f, 3.47f);
        ol8hshfc.ul9uLJUM(6.42f, 9.88f, 5.0f, 10.5f, 5.0f, 11.0f);
        ol8hshfc.l844Z(0.0f, 0.31f, 0.43f, 0.6f, 1.07f, 0.86f);
        ol8hshfc.pCMOplmOO(4.58f, 13.35f);
        ol8hshfc.ezDzCv6();
        SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        SupportEquals_d2032f pKZt48WhjgU = d5fsfvv1s.whjgU();
        wDcZsq = pKZt48WhjgU;
        return pKZt48WhjgU;
    }

    public static final String vm8bbaTX(Support_169a62 clntcv2m, fHeMXd0 fhemxd0, String str) {
        switch (fhemxd0.ordinal()) {
            case 0:
                return clntcv2m.nV4sM42();
            case 1:
                return clntcv2m.ZguRX();
            case 2:
                return clntcv2m.g3Qmkc9();
            case 3:
                return clntcv2m.HtqhYjc();
            case 4:
                return clntcv2m.gUDwEioZs();
            case 5:
                return clntcv2m.ox4HGt();
            case 6:
                return clntcv2m.KJhseckpq();
            case 7:
                return clntcv2m.h2fRkSbJ();
            case 8:
                return clntcv2m.eqTAAq9U7();
            case 9:
                return clntcv2m.aEetka();
            case 10:
                return str == null ? clntcv2m.de7EoyJjq() : str;
            default:
                NetworkCallback_dd8298.ADIKda();
                return null;
        }
    }

    public static final void vnhhF08tq(Object[] objArr, Support_340a26 hZG6iE9, SupportUhkhm3qdn_117c78 a9wpCYS) {
        URTwCe9Pt uRTwCe9Pt = a9wpCYS.NypfFTf;
        boolean zHFMOOd6dn = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zHFMOOd6dn |= a9wpCYS.HFMOOd6dn(obj);
        }
        Object objNypfFTf = a9wpCYS.NypfFTf();
        if (zHFMOOd6dn || objNypfFTf == Support_67dc41.f6rOkeW) {
            a9wpCYS.IlzY9q(new iL5azNS(uRTwCe9Pt, hZG6iE9));
        }
    }

    public static H2ruV vw9q9qHLp(float[] fArr, H2ruV h2ruV) {
        fArr.getClass();
        h2ruV.getClass();
        float f = fArr[0];
        float f2 = h2ruV.f6rOkeW;
        float f3 = fArr[4];
        float f4 = h2ruV.whjgU;
        float f5 = (f3 * f4) + (f * f2);
        float f6 = fArr[8];
        float f7 = h2ruV.ezDzCv6;
        return new H2ruV((f6 * f7) + f5, (fArr[9] * f7) + (fArr[5] * f4) + (fArr[1] * f2), (fArr[10] * f7) + (fArr[6] * f4) + (fArr[2] * f2));
    }

    public static final void w1oFEcp8(List list, boolean z, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1559837746);
        int i2 = i | (a9wpCYS2.ADIKda(list) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(z) ? 32 : 16);
        byte b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            boolean zADIKda = a9wpCYS2.ADIKda(clntcv2m);
            Object objNypfFTf = a9wpCYS2.NypfFTf();
            if (zADIKda || objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = new ROs9uS2J(26, clntcv2m);
                a9wpCYS2.IlzY9q(objNypfFTf);
            }
            String strRB9Whqf = BVWVeKmIb.RB9Whqf(list, ", ", null, null, (Support_c5689e) objNypfFTf, 30);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8WhjgU = SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), SupportAawjf6fh_53f22f.QVd7WzeM, SupportEzdzcv6_ed8c25.whjgU(14.0f));
            long j = SupportAawjf6fh_53f22f.JDp16;
            Support_1d9714 xxxbs8LyrUgTu = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.LyrUgTu(rFNUJbAal.K9OlLG(xxxbs8WhjgU, 1.0f, j, SupportEzdzcv6_ed8c25.whjgU(14.0f)), 14.0f);
            uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(new SupportQvd7wzem_713fd1(6.0f, true, new SupportInvoke_e5e3ca(3, b)), SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS2, 6);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = hnbcH(a9wpCYS2, xxxbs8LyrUgTu);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, utzmxF6rOkeW);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi3);
            }
            B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
            int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH2);
            SupportA05t2pmh_a6ff8b.QVd7WzeM(null, 18.0f, a9wpCYS2, 48, 1);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS2, Suki_32756f.rj2oTU(ag92vGOx1, 8.0f));
            SupportEzdzcv6_65f9f5.whjgU(z ? clntcv2m.abfa99w() : clntcv2m.fhD5c(), null, SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(14), null, SupportEquals_1a8804.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
            a9wpCYS2.VqSO4Lt(true);
            SupportEzdzcv6_65f9f5.whjgU(strRB9Whqf, null, j, SupportBecsufue_41d3a8.kYyJL6z(13), null, SupportEquals_1a8804.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
            SupportEzdzcv6_65f9f5.whjgU(z ? clntcv2m.YhnlD() : clntcv2m.aX95f(), null, SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new usEymCAlp(list, z, i, 5);
        }
    }

    public static final void wDcZsq(umLoksz umloksz, Support_d4d68a bcoboemnl, Support_d4d68a bcoboemnl2, cC6426 cc6426, Support_d4d68a bcoboemnl3, Support_d4d68a bcoboemnl4, Support_d4d68a bcoboemnl5, Support_d4d68a bcoboemnl6, Context context, String str, String str2, SupportEquals_867610 xiow1c, Support_169a62 clntcv2m, Support_d4d68a bcoboemnl7, Support_d4d68a bcoboemnl8, Support_d4d68a bcoboemnl9, Support_d4d68a bcoboemnl10, Support_d4d68a bcoboemnl11, Support_d4d68a bcoboemnl12, SupportValueof_0921ec grZwg) {
        if (((Boolean) bcoboemnl.getValue()).booleanValue() || LjzdkTaiR(bcoboemnl2)) {
            return;
        }
        bcoboemnl.setValue(Boolean.TRUE);
        cc6426.ADIKda(SystemClock.elapsedRealtime());
        bcoboemnl3.setValue(Float.valueOf(0.0f));
        bcoboemnl4.setValue(null);
        bcoboemnl5.setValue(null);
        VqSO4Lt(bcoboemnl6, false);
        bcoboemnl12.setValue(NetworkCallback_011370.udFZ2CUi(umloksz, null, null, new lF3nWRL(context, str, str2, xiow1c, grZwg, clntcv2m, bcoboemnl7, bcoboemnl8, bcoboemnl3, bcoboemnl9, bcoboemnl5, bcoboemnl6, bcoboemnl4, bcoboemnl10, bcoboemnl11, bcoboemnl, null), 3));
    }

    public static final Integer wG8XtF(Support_d4d68a bcoboemnl) {
        return (Integer) bcoboemnl.getValue();
    }

    public static final fHeMXd0 wZgCypW(Support_d4d68a bcoboemnl) {
        return (fHeMXd0) bcoboemnl.getValue();
    }

    public static final void whjgU(boolean z, Support_7dc2da oeH2scV0n, SupportUhkhm3qdn_117c78 a9wpCYS, int i, int i2) {
        int i3;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1592040080);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (a9wpCYS.pCMOplmOO(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                z = true;
            }
            q6Jrxn.whjgU(z, oeH2scV0n, a9wpCYS, i3 & Token.VAR, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new X0RvCz(z, oeH2scV0n, i, i2);
        }
    }

    public static final float xBmcM(float[] fArr, float[] fArr2) {
        Iterator it = vgE25n5N.ICM9sxe(fArr2).iterator();
        double d = 0.0d;
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return (float) d;
            }
            int iNextInt = vga4y9fVar.nextInt();
            d += (double) (fArr2[iNextInt] * fArr[iNextInt]);
        }
    }

    public static final SupportEquals_d2032f y5Wb1RRUB() {
        SupportEquals_d2032f pKZt48 = YjE2wtb2;
        if (pKZt48 != null) {
            return pKZt48;
        }
        SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2("Filled.CropSquare", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.whjgU);
        SupportAawjf6fh_f68b9b ol8hshfcHFMOOd6dn = lwH0w.HFMOOd6dn(18.0f, 4.0f, 6.0f, 4.0f);
        ol8hshfcHFMOOd6dn.l844Z(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        ol8hshfcHFMOOd6dn.LyrUgTu(12.0f);
        ol8hshfcHFMOOd6dn.l844Z(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfcHFMOOd6dn.HFMOOd6dn(12.0f);
        ol8hshfcHFMOOd6dn.l844Z(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfcHFMOOd6dn.pCMOplmOO(20.0f, 6.0f);
        ol8hshfcHFMOOd6dn.l844Z(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        ol8hshfcHFMOOd6dn.ezDzCv6();
        ol8hshfcHFMOOd6dn.AAWjF6fH(18.0f, 18.0f);
        ol8hshfcHFMOOd6dn.pCMOplmOO(6.0f, 18.0f);
        ol8hshfcHFMOOd6dn.pCMOplmOO(6.0f, 6.0f);
        ol8hshfcHFMOOd6dn.HFMOOd6dn(12.0f);
        ol8hshfcHFMOOd6dn.LyrUgTu(12.0f);
        ol8hshfcHFMOOd6dn.ezDzCv6();
        SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfcHFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        SupportEquals_d2032f pKZt48WhjgU = d5fsfvv1s.whjgU();
        YjE2wtb2 = pKZt48WhjgU;
        return pKZt48WhjgU;
    }

    public static final float yzolvGg(Support_d4d68a bcoboemnl) {
        return ((Number) bcoboemnl.getValue()).floatValue();
    }
}
