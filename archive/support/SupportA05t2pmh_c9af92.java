package support;

import android.content.Intent;
import android.graphics.DashPathEffect;
import android.net.Uri;
import android.os.Build;
import androidx.compose.foundation.layout.Suki_32756f;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes.dex */
public abstract class SupportA05t2pmh_c9af92 implements SyYIMECNS {
    public static final /* synthetic */ int AAWjF6fH = 0;
    public static SupportEquals_d2032f ADIKda;

    public static Intent A05T2PMh(String str, String str2, Map map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority("play.google.com").path("store/apps/details").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals("referrer")) {
                    builderAppendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW", builderAppendQueryParameter.build());
        intent.setPackage("com.android.vending");
        return intent;
    }

    public static void AAWjF6fH(yCstJF ycstjf, List list, tjtcvTYgF tjtcvtygf) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iEzDzCv6 = ycstjf.ezDzCv6((mZqYa7MrZ) list.get(i));
            int iHyZdy = ycstjf.HyZdy(ycstjf.qLct9R1Ik(iEzDzCv6), ycstjf.whjgU);
            Object obj = iHyZdy < ycstjf.HFMOOd6dn(ycstjf.qLct9R1Ik(iEzDzCv6 + 1), ycstjf.whjgU) ? ycstjf.ezDzCv6[ycstjf.pCMOplmOO(iHyZdy)] : Support_67dc41.f6rOkeW;
            SupportEzdzcv6_cbba2d d1j8kzvblVar = obj instanceof SupportEzdzcv6_cbba2d ? (SupportEzdzcv6_cbba2d) obj : null;
            if (d1j8kzvblVar != null) {
                d1j8kzvblVar.f6rOkeW = tjtcvtygf;
            }
        }
    }

    public static float ABtCvv(Map map, String str, float f) {
        Float f2 = (Float) map.get(str);
        return f2 != null ? f2.floatValue() : f;
    }

    public static final Support_d4d68a BeCsUfuE(SupportUhkhm3qdn_117c78 a9wpCYS, Support_340a26 hZG6iE9, Object obj) {
        Object objNypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = Support_67dc41.f6rOkeW;
        if (objNypfFTf == ss1Var) {
            objNypfFTf = Nz1TwXGk(obj);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
        Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
        boolean zADIKda = a9wpCYS.ADIKda(hZG6iE9);
        Object objNypfFTf2 = a9wpCYS.NypfFTf();
        if (zADIKda || objNypfFTf2 == ss1Var) {
            objNypfFTf2 = new QrfmNVO(hZG6iE9, bcoboemnl, null, 0);
            a9wpCYS.IlzY9q(objNypfFTf2);
        }
        SupportA05t2pmh_673af7.HyZdy(a9wpCYS, (Support_340a26) objNypfFTf2, SupportTostring_a86e5b.f6rOkeW);
        return bcoboemnl;
    }

    public static final Support_d4d68a DeqBrqJkz(Object obj, Object[] objArr, Support_340a26 hZG6iE9, SupportUhkhm3qdn_117c78 a9wpCYS) {
        Object objNypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = Support_67dc41.f6rOkeW;
        if (objNypfFTf == ss1Var) {
            objNypfFTf = Nz1TwXGk(obj);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
        Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zADIKda = a9wpCYS.ADIKda(hZG6iE9);
        Object objNypfFTf2 = a9wpCYS.NypfFTf();
        if (zADIKda || objNypfFTf2 == ss1Var) {
            objNypfFTf2 = new QrfmNVO(hZG6iE9, bcoboemnl, null, 4);
            a9wpCYS.IlzY9q(objNypfFTf2);
        }
        SupportA05t2pmh_673af7.vnhhF08tq(objArrCopyOf, (Support_340a26) objNypfFTf2, a9wpCYS);
        return bcoboemnl;
    }

    public static void ETXmI(int i, int i2) {
        if (i < 0 || i > i2) {
            xd5R7wH.pCMOplmOO(kYyJL6z(i, i2, "index"));
        }
    }

    public static SupportEzdzcv6_5fa930 EdgpIq(List list, etFoia etfoia) {
        list.getClass();
        etfoia.getClass();
        SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
        oEaADF6rOkeW.LyrUgTu(etfoia == etFoia.EVEN_ODD ? 1 : 0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TIe1hOChq tIe1hOChq = (TIe1hOChq) it.next();
            List list2 = tIe1hOChq.f6rOkeW;
            if (!list2.isEmpty()) {
                oEaADF6rOkeW.AAWjF6fH(((VlqFMIt) list2.get(0)).f6rOkeW, ((VlqFMIt) list2.get(0)).whjgU);
                int iWhjgU = tIe1hOChq.whjgU();
                int i = 0;
                while (i < iWhjgU) {
                    List list3 = tIe1hOChq.f6rOkeW;
                    VlqFMIt vlqFMIt = (VlqFMIt) list3.get(i);
                    int i2 = i + 1;
                    VlqFMIt vlqFMIt2 = (VlqFMIt) list3.get(i2 % list3.size());
                    float f = vlqFMIt.f6rOkeW;
                    float f2 = vlqFMIt.whjgU;
                    float f3 = vlqFMIt.l844Z + f;
                    float f4 = vlqFMIt.UgSSdblux + f2;
                    float f5 = vlqFMIt2.f6rOkeW;
                    float f6 = vlqFMIt2.ezDzCv6 + f5;
                    float f7 = vlqFMIt2.whjgU;
                    float f8 = vlqFMIt2.ul9uLJUM + f7;
                    if (f3 == f && f4 == f2 && f6 == f5 && f8 == f7) {
                        oEaADF6rOkeW.ADIKda(f5, f7);
                    } else {
                        oEaADF6rOkeW.HFMOOd6dn(f3, f4, f6, f8, f5, f7);
                    }
                    i = i2;
                }
                if (tIe1hOChq.whjgU && list2.size() > 1) {
                    oEaADF6rOkeW.UgSSdblux();
                }
            }
        }
        return oEaADF6rOkeW;
    }

    public static final void HFMOOd6dn(Support_7dc2da oeH2scV0n, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        oeH2scV0n.getClass();
        a9wpCYS2.tGbU5au(2020697398);
        int i2 = i | (a9wpCYS2.ADIKda(oeH2scV0n) ? 4 : 2);
        byte b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8K9OlLG = SupportEzdzcv6_eee0ac.K9OlLG(androidx.compose.foundation.SupportEzdzcv6_eee0ac.HFMOOd6dn(androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 52.0f), SupportEzdzcv6_ed8c25.whjgU(8.0f)), SupportAawjf6fh_53f22f.K9OlLG, SupportA05t2pmh_a6ff8b.l844Z), false, null, null, oeH2scV0n, 15), 12.0f, 0.0f, 2);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(10.0f, true, new SupportInvoke_e5e3ca(3, b)), SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 54);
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
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            SupportF6rokew_d4c550.f6rOkeW(AbstractC0961s4.CaRhJh1(), null, Suki_32756f.wZgCypW(ag92vGOx1, 20.0f), SupportAawjf6fh_53f22f.LjzdkTaiR, a9wpCYS2, 3504, 0);
            SupportA05t2pmh_3b707e.pCMOplmOO(clntcv2m.jsrRc(), new LayoutWeightElement(1.0f, true), SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(13), SupportEquals_1a8804.wZgCypW, null, 0L, 0, null, 0.0f, a9wpCYS, 28032, 992);
            SupportF6rokew_d4c550.f6rOkeW(SupportA05t2pmh_9846f2.rDKpR1(), null, Suki_32756f.wZgCypW(ag92vGOx1, 20.0f), SupportAawjf6fh_53f22f.nxY6Wnl, a9wpCYS, 3504, 0);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new N21sYh(oeH2scV0n, i, 4);
        }
    }

    public static final Support_d4d68a HyZdy(Object obj, Object obj2, Object obj3, Support_340a26 hZG6iE9, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        Object objNypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = Support_67dc41.f6rOkeW;
        if (objNypfFTf == ss1Var) {
            objNypfFTf = Nz1TwXGk(obj);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
        Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
        boolean zADIKda = a9wpCYS.ADIKda(hZG6iE9);
        Object objNypfFTf2 = a9wpCYS.NypfFTf();
        if (zADIKda || objNypfFTf2 == ss1Var) {
            objNypfFTf2 = new QrfmNVO(hZG6iE9, bcoboemnl, null, 2);
            a9wpCYS.IlzY9q(objNypfFTf2);
        }
        SupportA05t2pmh_673af7.DeqBrqJkz(obj2, obj3, (Support_340a26) objNypfFTf2, a9wpCYS);
        return bcoboemnl;
    }

    public static SupportEquals_80e020 IexGxNR(Map map, float f, float f2, float f3, float f4) {
        map.getClass();
        return new SupportEquals_80e020(Float.valueOf((ABtCvv(map, "positionX", 0.0f) * f3) + (f * 0.5f)), Float.valueOf((ABtCvv(map, "positionY", 0.0f) * f4) + (f2 * 0.5f)));
    }

    public static boolean JDp16(I3SCFW i3scfw) {
        i3scfw.getClass();
        if (w1oFEcp8(i3scfw) > 0.0f) {
            return AzTh91e.CaRhJh1(i3scfw, lzfJt10.TAPER_START) > 0.0f || AzTh91e.CaRhJh1(i3scfw, lzfJt10.TAPER_END) > 0.0f;
        }
        return false;
    }

    public static boolean Je7HgT() {
        if (Build.VERSION.SDK_INT < 31) {
            return Build.DEVICE.startsWith("generic");
        }
        String str = Build.FINGERPRINT;
        return str.contains("generic") || str.contains("emulator") || Build.HARDWARE.contains("ranchu");
    }

    public static void K9OlLG(int i, int i2, int i3) {
        String strKYyJL6z;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strKYyJL6z = kYyJL6z(i, i3, "start index");
            } else {
                strKYyJL6z = (i2 < 0 || i2 > i3) ? kYyJL6z(i2, i3, "end index") : m6rBuRHqC.AAWjF6fH("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strKYyJL6z);
        }
    }

    public static List LjzdkTaiR(I3SCFW i3scfw) {
        float f;
        Iterator it;
        List listKrCyMP;
        i3scfw.getClass();
        float fCaRhJh1 = AzTh91e.CaRhJh1(i3scfw, lzfJt10.TRIM_START);
        float fCaRhJh2 = AzTh91e.CaRhJh1(i3scfw, lzfJt10.TRIM_END);
        float fAbs = Math.abs(fCaRhJh1 - fCaRhJh2);
        List list = i3scfw.f6rOkeW;
        if (fAbs >= 100.0f) {
            return list;
        }
        float fCaRhJh3 = AzTh91e.CaRhJh1(i3scfw, lzfJt10.TRIM_OFFSET);
        list.getClass();
        float fMin = Math.min(fCaRhJh1, fCaRhJh2) / 100.0f;
        float fMax = (Math.max(fCaRhJh1, fCaRhJh2) / 100.0f) - fMin;
        List list2 = iSrlW8ZYG.ADIKda;
        if (fMax <= 0.0f) {
            return list2;
        }
        float f2 = 1.0f;
        if (fMax >= 1.0f) {
            return list;
        }
        float f3 = ((fCaRhJh3 / 360.0f) + fMin) % 1.0f;
        if (f3 < 0.0f) {
            f3 += 1.0f;
        }
        float f4 = fMax + f3;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TIe1hOChq tIe1hOChq = (TIe1hOChq) it2.next();
            tIe1hOChq.getClass();
            int iWhjgU = tIe1hOChq.whjgU();
            ArrayList arrayList2 = new ArrayList(iWhjgU);
            for (int i = 0; i < iWhjgU; i++) {
                arrayList2.add(mkhcLAB.JDp16(tIe1hOChq, i));
            }
            if (arrayList2.isEmpty()) {
                f = f2;
                it = it2;
            } else {
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    arrayList3.add(((SEssj) obj).ul9uLJUM());
                }
                int size2 = arrayList3.size();
                double dHnbcH = 0.0d;
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    dHnbcH += (double) vgE25n5N.hnbcH((float[]) obj2);
                    f2 = f2;
                    it2 = it2;
                }
                f = f2;
                it = it2;
                float f5 = (float) dHnbcH;
                if (f5 > 0.0f) {
                    if (f4 <= f) {
                        ArrayList arrayListNATouEU = NetworkCallback_011370.nATouEU(arrayList2, arrayList3, f3 * f5, f5 * f4);
                        listKrCyMP = oq9Xze3p.UhKhm3qDn(arrayListNATouEU != null ? mkhcLAB.BeCsUfuE(arrayListNATouEU, false) : null);
                    } else {
                        List listNATouEU = NetworkCallback_011370.nATouEU(arrayList2, arrayList3, f3 * f5, f5);
                        List listNATouEU2 = NetworkCallback_011370.nATouEU(arrayList2, arrayList3, 0.0f, (f4 - f) * f5);
                        if (tIe1hOChq.whjgU) {
                            if (listNATouEU == null) {
                                listNATouEU = list2;
                            }
                            if (listNATouEU2 == null) {
                                listNATouEU2 = list2;
                            }
                            ArrayList arrayListUwABhz = BVWVeKmIb.UwABhz(listNATouEU2, listNATouEU);
                            if (arrayListUwABhz.isEmpty()) {
                                arrayListUwABhz = null;
                            }
                            listKrCyMP = oq9Xze3p.UhKhm3qDn(arrayListUwABhz != null ? mkhcLAB.BeCsUfuE(arrayListUwABhz, false) : null);
                        } else {
                            listKrCyMP = vgE25n5N.krCyMP(new TIe1hOChq[]{listNATouEU != null ? mkhcLAB.BeCsUfuE(listNATouEU, false) : null, listNATouEU2 != null ? mkhcLAB.BeCsUfuE(listNATouEU2, false) : null});
                        }
                    }
                }
                kD6XDyk.rinpGNjq6(listKrCyMP, arrayList);
                f2 = f;
                it2 = it;
            }
            listKrCyMP = list2;
            kD6XDyk.rinpGNjq6(listKrCyMP, arrayList);
            f2 = f;
            it2 = it;
        }
        return arrayList;
    }

    public static final void LyrUgTu(UCRH6ME ucrh6me, QM13DLl5f qM13DLl5f) {
        if (!qM13DLl5f.ul9uLJUM() || qM13DLl5f.f6rOkeW.UgSSdblux == 3) {
            return;
        }
        long j = qM13DLl5f.ezDzCv6;
        ucrh6me.pCMOplmOO(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
    }

    public static SupportEquals_243012 NypfFTf(I3SCFW i3scfw) {
        i3scfw.getClass();
        Support_8c5676 mwicn = null;
        if (w1oFEcp8(i3scfw) <= 0.0f) {
            return null;
        }
        float fCaRhJh1 = AzTh91e.CaRhJh1(i3scfw, lzfJt10.DASH);
        if (fCaRhJh1 > 0.0f) {
            float fCaRhJh2 = AzTh91e.CaRhJh1(i3scfw, lzfJt10.GAP);
            if (fCaRhJh2 <= 0.0f) {
                fCaRhJh2 = fCaRhJh1;
            }
            mwicn = new Support_8c5676(new DashPathEffect(new float[]{fCaRhJh1, fCaRhJh2}, AzTh91e.CaRhJh1(i3scfw, lzfJt10.DASH_OFFSET)));
        }
        return new SupportEquals_243012(w1oFEcp8(i3scfw) * (i3scfw.ADIKda ? 2.0f : 1.0f), 4.0f, yzolvGg(i3scfw), rDKpR1(i3scfw), mwicn);
    }

    public static SupportUgssdblux_75f6ef Nz1TwXGk(Object obj) {
        return new SupportUgssdblux_75f6ef(obj, yhKfRoIU.nccOKIk2y);
    }

    public static void O6GpiiET(Support_9a0988 gH189hEdB, QM13DLl5f qM13DLl5f, LfEb3 lfEb3, long j, int i) {
        z3U0iR z3u0ir = qM13DLl5f.f6rOkeW;
        Support_47ebd7 ytmfren3v = Support_47ebd7.f6rOkeW;
        float fWhjgU = (i & 8) != 0 ? Float.NaN : 1.0f;
        int i2 = (i & Token.CATCH) != 0 ? 3 : 4;
        lgwbZ1J lgwbz1j = z3u0ir.whjgU.f6rOkeW;
        PjpjxCns pjpjxCns = lgwbz1j.LyrUgTu;
        YTBtfvRE4 yTBtfvRE4 = lgwbz1j.yzolvGg;
        un0 un0VarKrCyMP = gH189hEdB.krCyMP();
        long jKYyJL6z = un0VarKrCyMP.kYyJL6z();
        un0VarKrCyMP.rGxYDgGQl().HFMOOd6dn();
        try {
            UCRH6ME ucrh6me = (UCRH6ME) un0VarKrCyMP.AAWjF6fH;
            ucrh6me.wG8XtF(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            LyrUgTu(ucrh6me, qM13DLl5f);
            k7lr2I k7lr2i = qM13DLl5f.whjgU;
            aj7olK aj7olkRGxYDgGQl = gH189hEdB.krCyMP().rGxYDgGQl();
            if (Float.isNaN(fWhjgU)) {
                fWhjgU = z3u0ir.whjgU.whjgU();
            }
            k7lr2i.AAWjF6fH(aj7olkRGxYDgGQl, lfEb3, fWhjgU, pjpjxCns, yTBtfvRE4, ytmfren3v, i2);
        } finally {
            SupportAawjf6fh_94613f.kYyJL6z(un0VarKrCyMP, jKYyJL6z);
        }
    }

    public static SupportEquals_80e020 QVd7WzeM(Map map, float f, float f2) {
        map.getClass();
        return new SupportEquals_80e020(Float.valueOf(ABtCvv(map, "anchorX", 0.5f) * f), Float.valueOf(ABtCvv(map, "anchorY", 0.5f) * f2));
    }

    public static final void QsFrG(StringBuilder sb, Iterator it, String str) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) str);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public static final void UgSSdblux(String str, Support_7dc2da oeH2scV0n, Support_7dc2da oeH2scV0n2, Support_1d9714 xxxbs8, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        Support_1d9714 xxxbs9;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        str.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        a9wpCYS2.tGbU5au(1396867646);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | 3072;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8PCMOplmOO = Suki_32756f.pCMOplmOO(t4HKSl2w.yzolvGg(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f)), 56.0f);
            long j = SupportAawjf6fh_53f22f.QVd7WzeM;
            SupportF6rokew_947720 tkgrjv = SupportA05t2pmh_a6ff8b.l844Z;
            Support_1d9714 xxxbs8WhjgU = androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(xxxbs8PCMOplmOO, j, tkgrjv);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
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
            SupportA05t2pmh_bd99de.ADIKda(oeH2scV0n, SupportEzdzcv6_eee0ac.qLct9R1Ik(ag92vGOx1, 4.0f, 0.0f, 0.0f, 0.0f, 14), false, null, null, ViewClickListener_5f63a4.ABtCvv(-2072638400, new Kdu3iXl5e(23, clntcv2m), a9wpCYS2), a9wpCYS2, 1572918, 60);
            SupportEquals_d2032f pKZt48V1apS = SzY3wFc.v1apS();
            long j2 = SupportAawjf6fh_53f22f.LjzdkTaiR;
            SupportF6rokew_d4c550.f6rOkeW(pKZt48V1apS, null, Suki_32756f.wZgCypW(ag92vGOx1, 20.0f), j2, a9wpCYS, 3504, 0);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS, Suki_32756f.rj2oTU(ag92vGOx1, 8.0f));
            SupportEzdzcv6_65f9f5.whjgU(str, new LayoutWeightElement(1.0f, true), SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(16), null, SupportEquals_1a8804.K9OlLG, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 1597824 | (i2 & 14), 24960, 241576);
            Support_1d9714 xxxbs8WZgCypW = SupportEzdzcv6_eee0ac.wZgCypW(androidx.compose.foundation.SupportEzdzcv6_eee0ac.HFMOOd6dn(androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.AAWjF6fH(SupportEzdzcv6_eee0ac.K9OlLG(ag92vGOx1, 12.0f, 0.0f, 2), 40.0f, 0.0f, 2), SupportEzdzcv6_ed8c25.whjgU(8.0f)), j2, tkgrjv), false, null, null, oeH2scV0n2, 15), 18.0f, 8.0f);
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
            int iHashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8WZgCypW);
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
            xxxbs9 = ag92vGOx1;
            SupportEzdzcv6_65f9f5.whjgU(clntcv2m.QtK94(), null, SupportAawjf6fh_53f22f.nccOKIk2y, SupportBecsufue_41d3a8.kYyJL6z(13), null, SupportEquals_1a8804.wZgCypW, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 1597824, 24576, 245674);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
            xxxbs9 = xxxbs8;
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new bERKTYS2P(str, (Object) oeH2scV0n, (Object) oeH2scV0n2, (Object) xxxbs9, i, 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x0317 A[LOOP:4: B:84:0x0314->B:86:0x0317, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x0327 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x030a A[SYNTHETIC] */
    public static SupportEzdzcv6_5fa930 UhKhm3qDn(I3SCFW i3scfw, List list) {
        float f;
        Iterator it;
        int i;
        int i2;
        TOx3m tOx3m;
        float[] fArr;
        float f2;
        float fPow;
        float f3;
        float fHFMOOd6dn;
        float fPCMOplmOO;
        I3SCFW i3scfw2 = i3scfw;
        i3scfw2.getClass();
        list.getClass();
        float fW1oFEcp8 = w1oFEcp8(i3scfw2);
        SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
        oEaADF6rOkeW.LyrUgTu(0);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TIe1hOChq tIe1hOChq = (TIe1hOChq) it2.next();
            float fCaRhJh1 = AzTh91e.CaRhJh1(i3scfw2, lzfJt10.TAPER_START) / 100.0f;
            float fCaRhJh2 = AzTh91e.CaRhJh1(i3scfw2, lzfJt10.TAPER_END) / 100.0f;
            float fCaRhJh3 = AzTh91e.CaRhJh1(i3scfw2, lzfJt10.TAPER_EASE) / 100.0f;
            int iCaRhJh1 = (int) AzTh91e.CaRhJh1(i3scfw2, lzfJt10.CAP);
            float fCaRhJh4 = AzTh91e.CaRhJh1(i3scfw2, lzfJt10.DASH);
            float fCaRhJh5 = AzTh91e.CaRhJh1(i3scfw2, lzfJt10.GAP);
            float fCaRhJh6 = AzTh91e.CaRhJh1(i3scfw2, lzfJt10.DASH_OFFSET);
            tIe1hOChq.getClass();
            Iterable<float[]> iterableLjzdkTaiR = iSrlW8ZYG.ADIKda;
            if (fW1oFEcp8 <= 0.0f || tIe1hOChq.whjgU() == 0) {
                f = fW1oFEcp8;
                it = it2;
            } else {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int iWhjgU = tIe1hOChq.whjgU();
                float fSqrt = 0.0f;
                float f4 = 0.0f;
                float f5 = 0.0f;
                int i3 = 0;
                while (i3 < iWhjgU) {
                    float f6 = fW1oFEcp8;
                    List list2 = tIe1hOChq.f6rOkeW;
                    int i4 = i3;
                    VlqFMIt vlqFMIt = (VlqFMIt) list2.get(i3);
                    int i5 = i4 + 1;
                    int i6 = iWhjgU;
                    VlqFMIt vlqFMIt2 = (VlqFMIt) list2.get(i5 % list2.size());
                    float f7 = vlqFMIt.f6rOkeW;
                    float f8 = vlqFMIt.whjgU;
                    float f9 = f7 + vlqFMIt.l844Z;
                    float f10 = f8 + vlqFMIt.UgSSdblux;
                    float f11 = vlqFMIt2.f6rOkeW;
                    float f12 = f11 + vlqFMIt2.ezDzCv6;
                    float f13 = vlqFMIt2.whjgU;
                    SEssj sEssj = new SEssj(f7, f8, f9, f10, f12, f13 + vlqFMIt2.ul9uLJUM, f11, f13);
                    Iterator it3 = it2;
                    int iNz1TwXGk = p54LN8d.Nz1TwXGk((int) Math.ceil(vgE25n5N.hnbcH(sEssj.ul9uLJUM()) / 4.0f), 1, 96);
                    int i7 = i4 == 0 ? 0 : 1;
                    if (i7 <= iNz1TwXGk) {
                        while (true) {
                            float f14 = i7 / iNz1TwXGk;
                            fHFMOOd6dn = sEssj.HFMOOd6dn(f14);
                            fPCMOplmOO = sEssj.pCMOplmOO(f14);
                            if (!arrayList.isEmpty()) {
                                float f15 = fHFMOOd6dn - f4;
                                float f16 = fPCMOplmOO - f5;
                                fSqrt += (float) Math.sqrt((f16 * f16) + (f15 * f15));
                            }
                            arrayList.add(Float.valueOf(fHFMOOd6dn));
                            arrayList2.add(Float.valueOf(fPCMOplmOO));
                            arrayList3.add(Float.valueOf(fSqrt));
                            if (i7 == iNz1TwXGk) {
                                break;
                            }
                            i7++;
                            f5 = fPCMOplmOO;
                            f4 = fHFMOOd6dn;
                            sEssj = sEssj;
                            fCaRhJh4 = fCaRhJh4;
                            fCaRhJh5 = fCaRhJh5;
                        }
                        f5 = fPCMOplmOO;
                        f4 = fHFMOOd6dn;
                    } else {
                        fCaRhJh4 = fCaRhJh4;
                        fCaRhJh5 = fCaRhJh5;
                    }
                    fW1oFEcp8 = f6;
                    i3 = i5;
                    it2 = it3;
                    iWhjgU = i6;
                    fCaRhJh4 = fCaRhJh4;
                    fCaRhJh5 = fCaRhJh5;
                }
                f = fW1oFEcp8;
                it = it2;
                float f17 = fCaRhJh4;
                float f18 = fCaRhJh5;
                float[] fArrYAWRFT8N = BVWVeKmIb.yAWRFT8N(arrayList);
                float[] fArrYAWRFT8N2 = BVWVeKmIb.yAWRFT8N(arrayList2);
                float[] fArrYAWRFT8N3 = BVWVeKmIb.yAWRFT8N(arrayList3);
                TOx3m tOx3m2 = new TOx3m(fArrYAWRFT8N, fArrYAWRFT8N2, fArrYAWRFT8N3);
                float fHnbcH = vgE25n5N.hnbcH(fArrYAWRFT8N3);
                if (fHnbcH > 0.0f) {
                    float f19 = f / 2.0f;
                    float f20 = 1.0f;
                    float f21 = 0.0f;
                    float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(fCaRhJh1, 0.0f, 1.0f) * fHnbcH;
                    float fJ8bBm6Bc2 = p54LN8d.j8bBm6Bc(fCaRhJh2, 0.0f, 1.0f) * fHnbcH;
                    int length = fArrYAWRFT8N.length;
                    float[] fArr2 = new float[length];
                    int i8 = 0;
                    while (i8 < length) {
                        float f22 = fArrYAWRFT8N3[i8];
                        if (fJ8bBm6Bc > f21) {
                            f2 = f20;
                            fPow = ((float) Math.pow(p54LN8d.j8bBm6Bc(f22 / fJ8bBm6Bc, f21, f20), (p54LN8d.j8bBm6Bc(fCaRhJh3, f21, f20) * 2.0f) + f20)) * f2;
                        } else {
                            f2 = f20;
                            fPow = f2;
                        }
                        if (fJ8bBm6Bc2 > f21) {
                            f3 = f2;
                            float f23 = f21;
                            fPow *= (float) Math.pow(p54LN8d.j8bBm6Bc((fHnbcH - f22) / fJ8bBm6Bc2, f23, f3), (p54LN8d.j8bBm6Bc(fCaRhJh3, f23, f3) * 2.0f) + f3);
                        } else {
                            f3 = f2;
                        }
                        fArr2[i8] = fPow * f19;
                        i8++;
                        f20 = f3;
                        fCaRhJh3 = fCaRhJh3;
                        length = length;
                        f19 = f19;
                        fCaRhJh6 = fCaRhJh6;
                        fJ8bBm6Bc2 = fJ8bBm6Bc2;
                        f21 = 0.0f;
                    }
                    float f24 = fCaRhJh6;
                    float f25 = f21;
                    float[] fArr3 = tOx3m2.whjgU;
                    float[] fArr4 = tOx3m2.f6rOkeW;
                    if (f17 <= f25) {
                        iterableLjzdkTaiR = SupportAawjf6fh_913689.LjzdkTaiR(ATPsxy9L.YjE2wtb2(fArr4, fArr3, fArr2, tIe1hOChq.whjgU, iCaRhJh1));
                    } else {
                        float f26 = f17 + (f18 > f25 ? f18 : f17);
                        ArrayList arrayList4 = new ArrayList();
                        float f27 = -(((f24 % f26) + f26) % f26);
                        while (f27 < fHnbcH) {
                            float f28 = f27 < 0.0f ? 0.0f : f27;
                            float f29 = f27 + f17;
                            if (f29 > fHnbcH) {
                                f29 = fHnbcH;
                            }
                            if (f29 - f28 > 0.001f) {
                                ArrayList arrayList5 = new ArrayList();
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                tOx3m = tOx3m2;
                                fArr = fArr2;
                                ATPsxy9L.rDKpR1(tOx3m, arrayList5, arrayList6, arrayList7, fArr, f28);
                                float f30 = f28;
                                int length2 = fArrYAWRFT8N3.length;
                                int i9 = 0;
                                while (i9 < length2) {
                                    float f31 = fArrYAWRFT8N3[i9];
                                    if (f31 > f30 && f31 < f29) {
                                        arrayList5.add(Float.valueOf(fArr4[i9]));
                                        arrayList6.add(Float.valueOf(fArr3[i9]));
                                        arrayList7.add(Float.valueOf(fArr[i9]));
                                    }
                                    i9++;
                                    f30 = f30;
                                }
                                ATPsxy9L.rDKpR1(tOx3m, arrayList5, arrayList6, arrayList7, fArr, f29);
                                ghIqyIBc ghiqyibc = arrayList5.size() < 2 ? null : new ghIqyIBc(BVWVeKmIb.yAWRFT8N(arrayList5), BVWVeKmIb.yAWRFT8N(arrayList6), BVWVeKmIb.yAWRFT8N(arrayList7));
                                if (ghiqyibc != null) {
                                    arrayList4.add(ATPsxy9L.YjE2wtb2((float[]) ghiqyibc.ADIKda, (float[]) ghiqyibc.AAWjF6fH, (float[]) ghiqyibc.QVd7WzeM, false, iCaRhJh1));
                                }
                            } else {
                                tOx3m = tOx3m2;
                                fArr = fArr2;
                            }
                            f27 += f26;
                            tOx3m2 = tOx3m;
                            fArr2 = fArr;
                        }
                        i = 2;
                        iterableLjzdkTaiR = arrayList4;
                    }
                }
                for (float[] fArr5 : iterableLjzdkTaiR) {
                    if (fArr5.length >= 6) {
                        oEaADF6rOkeW.AAWjF6fH(fArr5[0], fArr5[1]);
                        for (i2 = i; i2 < fArr5.length; i2 += 2) {
                            oEaADF6rOkeW.ADIKda(fArr5[i2], fArr5[i2 + 1]);
                        }
                        oEaADF6rOkeW.UgSSdblux();
                    }
                }
                i3scfw2 = i3scfw;
                fW1oFEcp8 = f;
                it2 = it;
            }
            i = 2;
            while (r0.hasNext()) {
                if (fArr5.length >= 6) {
                    oEaADF6rOkeW.AAWjF6fH(fArr5[0], fArr5[1]);
                    while (i2 < fArr5.length) {
                        oEaADF6rOkeW.ADIKda(fArr5[i2], fArr5[i2 + 1]);
                    }
                    oEaADF6rOkeW.UgSSdblux();
                }
            }
            i3scfw2 = i3scfw;
            fW1oFEcp8 = f;
            it2 = it;
        }
        return oEaADF6rOkeW;
    }

    public static final ob1 VIhQS3(Object obj, Object obj2) {
        ob1 ob1Var = (ob1) obj;
        ob1 ob1Var2 = (ob1) obj2;
        if (!ob1Var2.isEmpty()) {
            if (!ob1Var.ADIKda) {
                if (ob1Var.isEmpty()) {
                    ob1Var = new ob1();
                } else {
                    ob1 ob1Var3 = new ob1(ob1Var);
                    ob1Var3.ADIKda = true;
                    ob1Var = ob1Var3;
                }
            }
            ob1Var.whjgU();
            if (!ob1Var2.isEmpty()) {
                ob1Var.putAll(ob1Var2);
            }
        }
        return ob1Var;
    }

    public static boolean VqSO4Lt(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt != ')' || (i2 = i2 - 1) != 0 || i3 == str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                return NetworkCallback_011370.efpUr(SupportA05t2pmh_43dce3.KGq6Kc274(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    public static float[] YjE2wtb2(Map map, float f, float f2, float f3, float f4) {
        map.getClass();
        float[] fArrLfEweIeJ = lfEweIeJ(map);
        float f5 = (fArrLfEweIeJ[0] * fArrLfEweIeJ[3]) - (fArrLfEweIeJ[2] * fArrLfEweIeJ[1]);
        if (Math.abs(f5) < 1.0E-6f || Math.abs(f5) > Float.MAX_VALUE) {
            return null;
        }
        float f6 = fArrLfEweIeJ[3] / f5;
        float f7 = (-fArrLfEweIeJ[1]) / f5;
        float f8 = (-fArrLfEweIeJ[2]) / f5;
        float f9 = fArrLfEweIeJ[0] / f5;
        SupportEquals_80e020 yluyeVarQVd7WzeM = QVd7WzeM(map, f, f2);
        float fFloatValue = ((Number) yluyeVarQVd7WzeM.ADIKda).floatValue();
        float fFloatValue2 = ((Number) yluyeVarQVd7WzeM.AAWjF6fH).floatValue();
        SupportEquals_80e020 yluyeVarIexGxNR = IexGxNR(map, f, f2, f3, f4);
        float fFloatValue3 = ((Number) yluyeVarIexGxNR.ADIKda).floatValue();
        float fFloatValue4 = ((Number) yluyeVarIexGxNR.AAWjF6fH).floatValue();
        return new float[]{f6, f7, 0.0f, f8, f9, 0.0f, fFloatValue - ((f8 * fFloatValue4) + (f6 * fFloatValue3)), fFloatValue2 - ((fFloatValue4 * f9) + (fFloatValue3 * f7)), 1.0f};
    }

    public static final SupportEquals_d2032f efpUr() {
        SupportEquals_d2032f pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2("Filled.WbSunny", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.whjgU);
        SupportAawjf6fh_f68b9b ol8hshfc = new SupportAawjf6fh_f68b9b();
        ol8hshfc.AAWjF6fH(6.76f, 4.84f);
        ol8hshfc.ADIKda(-1.8f, -1.79f);
        ol8hshfc.ADIKda(-1.41f, 1.41f);
        SupportAawjf6fh_94613f.LjzdkTaiR(ol8hshfc, 1.79f, 1.79f, 1.42f, -1.41f);
        ol8hshfc.AAWjF6fH(4.0f, 10.5f);
        ol8hshfc.pCMOplmOO(1.0f, 10.5f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(13.0f, 0.55f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.pCMOplmOO(11.0f, 3.5f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(13.0f, 0.55f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(20.45f, 4.46f);
        ol8hshfc.ADIKda(-1.41f, -1.41f);
        ol8hshfc.ADIKda(-1.79f, 1.79f);
        SupportAawjf6fh_94613f.LjzdkTaiR(ol8hshfc, 1.41f, 1.41f, 1.79f, -1.79f);
        ol8hshfc.AAWjF6fH(17.24f, 18.16f);
        ol8hshfc.ADIKda(1.79f, 1.8f);
        ol8hshfc.ADIKda(1.41f, -1.41f);
        SupportAawjf6fh_94613f.LjzdkTaiR(ol8hshfc, -1.8f, -1.79f, -1.4f, 1.4f);
        ol8hshfc.AAWjF6fH(20.0f, 10.5f);
        ol8hshfc.LyrUgTu(2.0f);
        ol8hshfc.HFMOOd6dn(3.0f);
        ol8hshfc.LyrUgTu(-2.0f);
        ol8hshfc.HFMOOd6dn(-3.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(12.0f, 5.5f);
        ol8hshfc.l844Z(-3.31f, 0.0f, -6.0f, 2.69f, -6.0f, 6.0f);
        ol8hshfc.ETXmI(2.69f, 6.0f, 6.0f, 6.0f);
        ol8hshfc.ETXmI(6.0f, -2.69f, 6.0f, -6.0f);
        ol8hshfc.ETXmI(-2.69f, -6.0f, -6.0f, -6.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(11.0f, 22.45f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(13.0f, 19.5f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.LyrUgTu(2.95f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(3.55f, 18.54f);
        ol8hshfc.ADIKda(1.41f, 1.41f);
        ol8hshfc.ADIKda(1.79f, -1.8f);
        SupportAawjf6fh_94613f.LjzdkTaiR(ol8hshfc, -1.41f, -1.41f, -1.79f, 1.8f);
        SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        SupportEquals_d2032f pKZt48WhjgU = d5fsfvv1s.whjgU();
        ADIKda = pKZt48WhjgU;
        return pKZt48WhjgU;
    }

    public static final void ezDzCv6(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        Support_205ba0 skjdi;
        Object next;
        eCD0vO1o ecd0vo1o;
        gkvO8DQb.getClass();
        a9wpCYS.tGbU5au(352752393);
        int i2 = 4;
        int i3 = (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | i | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16);
        int i4 = 0;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            bBuM7W7Q bbum7w7q = (bBuM7W7Q) gkvO8DQb.AAWjF6fH.getValue();
            if (bbum7w7q == null) {
                SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
                if (d1j8kzvblVarV1apS != null) {
                    d1j8kzvblVarV1apS.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, i2);
                    return;
                }
                return;
            }
            ListIterator listIterator = wcEWMG.f6rOkeW.listIterator();
            do {
                l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                skjdi = null;
                if (!l3yuamda6.hasNext()) {
                    next = null;
                    break;
                }
                next = l3yuamda6.next();
            } while (!NetworkCallback_011370.efpUr(((SupportWhjgu_4e0584) next).f6rOkeW, bbum7w7q.f6rOkeW));
            SupportWhjgu_4e0584 wrzndvw = (SupportWhjgu_4e0584) next;
            fGWhN fgwhnEzDzCv6 = (wrzndvw == null || (ecd0vo1o = wrzndvw.VqSO4Lt) == null) ? null : ecd0vo1o.ezDzCv6(bbum7w7q.whjgU);
            if (wrzndvw == null || fgwhnEzDzCv6 == null) {
                a9wpCYS.rinpGNjq6(-938169482);
                boolean zADIKda = a9wpCYS.ADIKda(gkvO8DQb) | a9wpCYS.HFMOOd6dn(bbum7w7q);
                Object objNypfFTf = a9wpCYS.NypfFTf();
                if (zADIKda || objNypfFTf == Support_67dc41.f6rOkeW) {
                    objNypfFTf = new EoC7Goa(gkvO8DQb, bbum7w7q, skjdi, i4);
                    a9wpCYS.IlzY9q(objNypfFTf);
                }
                SupportA05t2pmh_673af7.HyZdy(a9wpCYS, (Support_340a26) objNypfFTf, bbum7w7q);
                a9wpCYS.VqSO4Lt(false);
                SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS2 = a9wpCYS.v1apS();
                if (d1j8kzvblVarV1apS2 != null) {
                    d1j8kzvblVarV1apS2.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, 5);
                    return;
                }
                return;
            }
            a9wpCYS.rinpGNjq6(-940047431);
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.QsFrG(-307351939, bbum7w7q);
            whjgU(wcEWMG, gkvO8DQb, wrzndvw, fgwhnEzDzCv6, a9wpCYS, i3 & Token.VAR);
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS3 = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS3 != null) {
            d1j8kzvblVarV1apS3.ul9uLJUM = new rZUCQ(wcEWMG, gkvO8DQb, i, 6);
        }
    }

    public static final SupportEtxmi_4a4f7d j8bBm6Bc() {
        return new SupportEtxmi_4a4f7d();
    }

    public static final Support_d4d68a jFnKp(Object obj, Object obj2, Support_340a26 hZG6iE9, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        Object objNypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = Support_67dc41.f6rOkeW;
        if (objNypfFTf == ss1Var) {
            objNypfFTf = Nz1TwXGk(obj);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
        Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
        boolean zADIKda = a9wpCYS.ADIKda(hZG6iE9);
        Object objNypfFTf2 = a9wpCYS.NypfFTf();
        if (zADIKda || objNypfFTf2 == ss1Var) {
            objNypfFTf2 = new QrfmNVO(hZG6iE9, bcoboemnl, null, 1);
            a9wpCYS.IlzY9q(objNypfFTf2);
        }
        SupportA05t2pmh_673af7.HyZdy(a9wpCYS, (Support_340a26) objNypfFTf2, obj2);
        return bcoboemnl;
    }

    public static String kYyJL6z(int i, int i2, String str) {
        if (i < 0) {
            return m6rBuRHqC.AAWjF6fH("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return m6rBuRHqC.AAWjF6fH("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        NetworkCallback_dd8298.wZgCypW(lwH0w.pCMOplmOO(i2, "negative size: "));
        return null;
    }

    public static final void l844Z(uxoGxbTU uxogxbtu, Support_c5689e dlg4i, boolean z, Support_7dc2da oeH2scV0n, Support_7dc2da oeH2scV0n2, Support_7dc2da oeH2scV0n3, Support_1d9714 xxxbs8, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        Support_1d9714 xxxbs9;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        uxogxbtu.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        oeH2scV0n3.getClass();
        a9wpCYS2.tGbU5au(-1419241023);
        int i2 = i | (a9wpCYS2.l844Z(uxogxbtu.ordinal()) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(z) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(oeH2scV0n3) ? 131072 : Parser.ARGC_LIMIT) | 1572864;
        if (a9wpCYS2.EdgpIq(i2 & 1, (599187 & i2) != 599186)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8PCMOplmOO = Suki_32756f.pCMOplmOO(merbN6e.qLct9R1Ik(a9wpCYS2, Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f)), 56.0f);
            long j = SupportAawjf6fh_53f22f.QVd7WzeM;
            SupportF6rokew_947720 tkgrjv = SupportA05t2pmh_a6ff8b.l844Z;
            Support_1d9714 xxxbs8K9OlLG = SupportEzdzcv6_eee0ac.K9OlLG(androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(xxxbs8PCMOplmOO, j, tkgrjv), 4.0f, 0.0f, 2);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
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
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            SupportEquals_d2032f pKZt48 = (SupportEquals_d2032f) jW6AA4Gg.UgSSdblux.getValue();
            String strCuyukJgsw = clntcv2m.cuyukJgsw();
            boolean z2 = uxogxbtu == uxoGxbTU.ADIKda;
            Object objNypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = Support_67dc41.f6rOkeW;
            if (objNypfFTf == ss1Var) {
                objNypfFTf = new NDgmBkj(dlg4i, 26);
                a9wpCYS2.IlzY9q(objNypfFTf);
            }
            ul9uLJUM(6, a9wpCYS2, (Support_7dc2da) objNypfFTf, pKZt48, strCuyukJgsw, z2);
            SupportEquals_d2032f pKZt48PCMOplmOO = GrA1D9F.pCMOplmOO();
            String strHwtiy2jFx = clntcv2m.hwtiy2jFx();
            boolean z3 = uxogxbtu == uxoGxbTU.AAWjF6fH;
            Object objNypfFTf2 = a9wpCYS2.NypfFTf();
            if (objNypfFTf2 == ss1Var) {
                objNypfFTf2 = new NDgmBkj(dlg4i, 27);
                a9wpCYS2.IlzY9q(objNypfFTf2);
            }
            ul9uLJUM(6, a9wpCYS2, (Support_7dc2da) objNypfFTf2, pKZt48PCMOplmOO, strHwtiy2jFx, z3);
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.pCMOplmOO(Suki_32756f.rj2oTU(ag92vGOx1, 1.0f), 24.0f), SupportAawjf6fh_53f22f.rGxYDgGQl, tkgrjv), a9wpCYS2, 6);
            ul9uLJUM(((i2 << 3) & 7168) | 24582, a9wpCYS2, oeH2scV0n, t4HKSl2w.ADIKda(), clntcv2m.zvVt8V1ny(), z);
            a9wpCYS2 = a9wpCYS;
            ul9uLJUM(27654, a9wpCYS2, oeH2scV0n2, AzTh91e.nccOKIk2y(), clntcv2m.cW5EbA(), false);
            ul9uLJUM(3078 | ((i2 >> 3) & 57344), a9wpCYS2, oeH2scV0n3, SzY3wFc.v1apS(), clntcv2m.omWECnm3(), false);
            a9wpCYS2.VqSO4Lt(true);
            xxxbs9 = ag92vGOx1;
        } else {
            a9wpCYS2.VIhQS3();
            xxxbs9 = xxxbs8;
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new ezmZP4ul(uxogxbtu, dlg4i, z, oeH2scV0n, oeH2scV0n2, oeH2scV0n3, xxxbs9, i);
        }
    }

    public static float[] lfEweIeJ(Map map) {
        map.getClass();
        SupportEquals_80e020 yluyeVarVnhhF08tq = vnhhF08tq(map);
        float fFloatValue = ((Number) yluyeVarVnhhF08tq.ADIKda).floatValue();
        float fFloatValue2 = ((Number) yluyeVarVnhhF08tq.AAWjF6fH).floatValue();
        float fTan = ((float) Math.tan(Math.toRadians(p54LN8d.j8bBm6Bc(ABtCvv(map, "skew", 0.0f), -85.0f, 85.0f)))) * (-1.0f);
        double radians = Math.toRadians(ABtCvv(map, "skewAxis", 0.0f));
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f = fTan * fCos;
        float f2 = 1.0f - (f * fSin);
        float f3 = f * fCos;
        float f4 = (-fTan) * fSin * fSin;
        float fWG8XtF = SupportAawjf6fh_94613f.wG8XtF(fTan, fSin, fCos, 1.0f);
        double radians2 = Math.toRadians(ABtCvv(map, "rotation", 0.0f));
        float fCos2 = (float) Math.cos(radians2);
        float fSin2 = (float) Math.sin(radians2);
        return new float[]{((fCos2 * f2) - (fSin2 * f4)) * fFloatValue, ((f4 * fCos2) + (f2 * fSin2)) * fFloatValue, ((fCos2 * f3) - (fSin2 * fWG8XtF)) * fFloatValue2, ((fCos2 * fWG8XtF) + (fSin2 * f3)) * fFloatValue2};
    }

    public static Intent nRQYckxJL(String str, String str2, String str3, HashMap map) {
        Intent intent = new Intent("android.intent.action.VIEW", vm8bbaTX(str, str2, map));
        intent.setPackage("com.android.vending");
        intent.putExtra("overlay", true);
        intent.putExtra("callerId", str3);
        intent.putExtra("hsdp_caller_source", "hpoa");
        return intent;
    }

    public static final fu4co nccOKIk2y(QM13DLl5f qM13DLl5f, int i) {
        z3U0iR z3u0ir = qM13DLl5f.f6rOkeW;
        k7lr2I k7lr2i = qM13DLl5f.whjgU;
        if (z3u0ir.f6rOkeW.AAWjF6fH.length() != 0) {
            int iUl9uLJUM = k7lr2i.ul9uLJUM(i);
            if ((i != 0 && iUl9uLJUM == k7lr2i.ul9uLJUM(i - 1)) || (i != z3u0ir.f6rOkeW.AAWjF6fH.length() && iUl9uLJUM == k7lr2i.ul9uLJUM(i + 1))) {
                return qM13DLl5f.f6rOkeW(i);
            }
        }
        return qM13DLl5f.pCMOplmOO(i);
    }

    public static final Support_d4d68a nxY6Wnl(Object obj, SupportUhkhm3qdn_117c78 a9wpCYS) {
        Object objNypfFTf = a9wpCYS.NypfFTf();
        if (objNypfFTf == Support_67dc41.f6rOkeW) {
            objNypfFTf = Nz1TwXGk(obj);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
        Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
        bcoboemnl.setValue(obj);
        return bcoboemnl;
    }

    public static void pCMOplmOO(int i, int i2) {
        String strAAWjF6fH;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strAAWjF6fH = m6rBuRHqC.AAWjF6fH("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    NetworkCallback_dd8298.wZgCypW(lwH0w.pCMOplmOO(i2, "negative size: "));
                    return;
                }
                strAAWjF6fH = m6rBuRHqC.AAWjF6fH("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strAAWjF6fH);
        }
    }

    public static final vu2EyTO qLct9R1Ik() {
        SupportAdikda_6280bb lv1Var = jvggMH0.whjgU;
        vu2EyTO vu2eyto = (vu2EyTO) lv1Var.get();
        if (vu2eyto != null) {
            return vu2eyto;
        }
        vu2EyTO vu2eyto2 = new vu2EyTO(new sIBPr[0]);
        lv1Var.j8bBm6Bc(vu2eyto2);
        return vu2eyto2;
    }

    public static int rDKpR1(I3SCFW i3scfw) {
        i3scfw.getClass();
        lzfJt10 lzfjt10 = lzfJt10.JOIN;
        lzfjt10.getClass();
        Float f = (Float) i3scfw.HFMOOd6dn.get(lzfjt10.getId());
        int iJ8bBm6Bc = (int) p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : lzfjt10.f6rOkeW(), lzfjt10.ul9uLJUM(), lzfjt10.ezDzCv6());
        if (iJ8bBm6Bc != 0) {
            return iJ8bBm6Bc != 2 ? 1 : 2;
        }
        return 0;
    }

    public static final RYpepIW rGxYDgGQl(Support_7dc2da oeH2scV0n, MQJI7Wx mQJI7Wx) {
        SupportAdikda_6280bb lv1Var = jvggMH0.f6rOkeW;
        return new RYpepIW(oeH2scV0n, mQJI7Wx);
    }

    public static final RYpepIW rj2oTU(Support_7dc2da oeH2scV0n) {
        SupportAdikda_6280bb lv1Var = jvggMH0.f6rOkeW;
        return new RYpepIW(oeH2scV0n, null);
    }

    public static float[] u7AVZt5(Map map, float f, float f2, float f3, float f4) {
        map.getClass();
        float[] fArrLfEweIeJ = lfEweIeJ(map);
        SupportEquals_80e020 yluyeVarQVd7WzeM = QVd7WzeM(map, f, f2);
        float fFloatValue = ((Number) yluyeVarQVd7WzeM.ADIKda).floatValue();
        float fFloatValue2 = ((Number) yluyeVarQVd7WzeM.AAWjF6fH).floatValue();
        SupportEquals_80e020 yluyeVarIexGxNR = IexGxNR(map, f, f2, f3, f4);
        float fFloatValue3 = ((Number) yluyeVarIexGxNR.ADIKda).floatValue();
        float fFloatValue4 = ((Number) yluyeVarIexGxNR.AAWjF6fH).floatValue();
        float f5 = fArrLfEweIeJ[0];
        float f6 = fArrLfEweIeJ[1];
        float f7 = fArrLfEweIeJ[2];
        float f8 = fArrLfEweIeJ[3];
        return new float[]{f5, f6, 0.0f, f7, f8, 0.0f, fFloatValue3 - ((f7 * fFloatValue2) + (f5 * fFloatValue)), fFloatValue4 - ((fFloatValue2 * f8) + (fFloatValue * f6)), 1.0f};
    }

    public static final NkUGF udFZ2CUi(Support_7dc2da oeH2scV0n) {
        return new NkUGF(1, new Uh7pZ(oeH2scV0n, null));
    }

    public static final void ul9uLJUM(int i, SupportUhkhm3qdn_117c78 a9wpCYS, Support_7dc2da oeH2scV0n, SupportEquals_d2032f pKZt48, String str, boolean z) {
        int i2;
        a9wpCYS.tGbU5au(-1364130781);
        int i3 = i & 6;
        JBDvxFC jBDvxFC = JBDvxFC.f6rOkeW;
        if (i3 == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(jBDvxFC) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(pKZt48) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 16384 : 8192;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            SupportEtxmi_0ad8ed i5TUgJERABtCvv = ViewClickListener_5f63a4.ABtCvv(-612080357, new aDsHfHm5X(pKZt48, str, z, 7), a9wpCYS);
            Support_1d9714 xxxbs8EzDzCv6 = Suki_32756f.ezDzCv6(jBDvxFC.ezDzCv6(SupportF6rokew_26d7e9.f6rOkeW, 1.0f, true), 1.0f);
            boolean z2 = (i2 & 7168) == 2048;
            Object objNypfFTf = a9wpCYS.NypfFTf();
            if (z2 || objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = new tWZdrgNAJ(17, z);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            smRyB1C.pCMOplmOO(i5TUgJERABtCvv, str, oeH2scV0n, JJERC.f6rOkeW(xxxbs8EzDzCv6, false, (Support_c5689e) objNypfFTf), z ? SupportAawjf6fh_53f22f.LjzdkTaiR : SupportAawjf6fh_53f22f.nxY6Wnl, a9wpCYS, ((i2 >> 3) & Token.DOT) | 6 | ((i2 >> 6) & 896), 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new keItQ(pKZt48, str, z, oeH2scV0n, i, 5);
        }
    }

    public static void v1apS(Support_9a0988 gH189hEdB, QM13DLl5f qM13DLl5f, long j, long j2, float f, Support_734111 aE05qdu, int i, int i2) {
        long jEzDzCv6 = (i2 & 2) != 0 ? SupportAawjf6fh_e30dd9.yzolvGg : j;
        float fWhjgU = (i2 & 8) != 0 ? Float.NaN : f;
        Support_734111 aE05qdu2 = (i2 & 64) != 0 ? null : aE05qdu;
        int i3 = (i2 & Token.CATCH) != 0 ? 3 : i;
        lgwbZ1J lgwbz1j = qM13DLl5f.f6rOkeW.whjgU.f6rOkeW;
        PjpjxCns pjpjxCns = lgwbz1j.LyrUgTu;
        YTBtfvRE4 yTBtfvRE4 = lgwbz1j.yzolvGg;
        if (aE05qdu2 == null) {
            aE05qdu2 = lgwbz1j.K9OlLG;
        }
        un0 un0VarKrCyMP = gH189hEdB.krCyMP();
        long jKYyJL6z = un0VarKrCyMP.kYyJL6z();
        un0VarKrCyMP.rGxYDgGQl().HFMOOd6dn();
        try {
            UCRH6ME ucrh6me = (UCRH6ME) un0VarKrCyMP.AAWjF6fH;
            ucrh6me.wG8XtF(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
            LyrUgTu(ucrh6me, qM13DLl5f);
            k7lr2I k7lr2i = qM13DLl5f.whjgU;
            k9aSAXlAz k9asaxlaz = qM13DLl5f.f6rOkeW.whjgU;
            GzURhGOF gzURhGOFWhjgU = k9asaxlaz.f6rOkeW.f6rOkeW.whjgU();
            if (gzURhGOFWhjgU == null || jEzDzCv6 != 16) {
                Support_734111 aE05qdu3 = aE05qdu2;
                aj7olK aj7olkRGxYDgGQl = gH189hEdB.krCyMP().rGxYDgGQl();
                if (jEzDzCv6 == 16) {
                    jEzDzCv6 = k9asaxlaz.ezDzCv6();
                }
                k7lr2i.ADIKda(aj7olkRGxYDgGQl, N1wyc.yzolvGg(jEzDzCv6, fWhjgU), pjpjxCns, yTBtfvRE4, aE05qdu3, i3);
            } else {
                aj7olK aj7olkRGxYDgGQl2 = gH189hEdB.krCyMP().rGxYDgGQl();
                if (Float.isNaN(fWhjgU)) {
                    fWhjgU = k9asaxlaz.whjgU();
                }
                k7lr2i.AAWjF6fH(aj7olkRGxYDgGQl2, gzURhGOFWhjgU, fWhjgU, pjpjxCns, yTBtfvRE4, aE05qdu2, i3);
            }
        } finally {
            SupportAawjf6fh_94613f.kYyJL6z(un0VarKrCyMP, jKYyJL6z);
        }
    }

    public static Uri vm8bbaTX(String str, String str2, HashMap map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority("play.google.com").path("d").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            if (!str3.equals("id") && !str3.equals("referrer")) {
                builderAppendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
            }
        }
        return builderAppendQueryParameter.build();
    }

    public static SupportEquals_80e020 vnhhF08tq(Map map) {
        map.getClass();
        float fABtCvv = ABtCvv(map, "scale", 1.0f);
        return new SupportEquals_80e020(Float.valueOf(ABtCvv(map, "uniformScale", 1.0f) >= 0.5f ? fABtCvv : ABtCvv(map, "scaleWidth", 1.0f)), Float.valueOf(fABtCvv));
    }

    public static float w1oFEcp8(I3SCFW i3scfw) {
        i3scfw.getClass();
        lzfJt10 lzfjt10 = lzfJt10.STROKE_WIDTH;
        lzfjt10.getClass();
        Float f = (Float) i3scfw.HFMOOd6dn.get(lzfjt10.getId());
        float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : lzfjt10.f6rOkeW(), lzfjt10.ul9uLJUM(), lzfjt10.ezDzCv6());
        if (fJ8bBm6Bc <= 0.0f || (i3scfw.l844Z >>> 24) == 0) {
            return 0.0f;
        }
        return fJ8bBm6Bc;
    }

    public static boolean wDcZsq(Map map) {
        map.getClass();
        return ABtCvv(map, "mode", 0.0f) >= 0.5f;
    }

    public static float wG8XtF(I3SCFW i3scfw) {
        float f;
        i3scfw.getClass();
        float fW1oFEcp8 = w1oFEcp8(i3scfw) * (i3scfw.ADIKda ? 2.0f : 1.0f);
        if (fW1oFEcp8 > 0.0f) {
            float f2 = fW1oFEcp8 / 2.0f;
            float fMax = rDKpR1(i3scfw) == 0 ? 4.0f * f2 : f2;
            if (yzolvGg(i3scfw) == 2) {
                fMax = Math.max(fMax, f2 * ((float) Math.sqrt(2.0d)));
            }
            f = fMax + 1.0f;
        } else {
            f = 0.0f;
        }
        float[] fArrWG8XtF = mkhcLAB.wG8XtF(i3scfw.f6rOkeW);
        if (fArrWG8XtF == null) {
            return f;
        }
        float fIexGxNR = SupportA05t2pmh_a7e81a.IexGxNR(-fArrWG8XtF[0], -fArrWG8XtF[1], fArrWG8XtF[2] - i3scfw.whjgU, fArrWG8XtF[3] - i3scfw.ezDzCv6, 0.0f);
        return fIexGxNR > 0.0f ? f + fIexGxNR : f;
    }

    public static final Support_d4d68a wZgCypW(w53NJuo74 w53njuo74, SupportUhkhm3qdn_117c78 a9wpCYS) {
        Object value = w53njuo74.getValue();
        eNIMli enimli = eNIMli.ADIKda;
        boolean zADIKda = a9wpCYS.ADIKda(enimli) | a9wpCYS.ADIKda(w53njuo74);
        Object objNypfFTf = a9wpCYS.NypfFTf();
        if (zADIKda || objNypfFTf == Support_67dc41.f6rOkeW) {
            objNypfFTf = new eC9x0(enimli, w53njuo74, null, 12);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
        return HyZdy(value, w53njuo74, enimli, (Support_340a26) objNypfFTf, a9wpCYS, 0);
    }

    public static final void whjgU(WcEWMG wcEWMG, GkvO8DQb gkvO8DQb, SupportWhjgu_4e0584 wrzndvw, fGWhN fgwhn, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        String str = wrzndvw.f6rOkeW;
        String str2 = fgwhn.f6rOkeW;
        a9wpCYS.tGbU5au(-1155064711);
        int i2 = 2;
        int i3 = i | (a9wpCYS.HFMOOd6dn(wcEWMG) ? 4 : 2) | (a9wpCYS.ADIKda(gkvO8DQb) ? 32 : 16) | (a9wpCYS.ADIKda(wrzndvw) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(fgwhn) ? 2048 : 1024);
        byte b = 0;
        int i4 = 1;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS.QVd7WzeM(OiS52pa.f6rOkeW);
            boolean zHFMOOd6dn = ((i3 & 14) == 4) | a9wpCYS.HFMOOd6dn(gkvO8DQb);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = Support_67dc41.f6rOkeW;
            if (zHFMOOd6dn || objNypfFTf == ss1Var) {
                objNypfFTf = new AdiWBdA(wcEWMG, gkvO8DQb);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            AdiWBdA adiWBdA = (AdiWBdA) objNypfFTf;
            SupportEtxmi_4a4f7d ku1ncc8j = wcEWMG.f6rOkeW;
            int i5 = ((SupportEquals_867610) wcEWMG.pCMOplmOO.getValue()).f6rOkeW;
            kzQZc kzqzcADIKda = FnJjO.ADIKda(ku1ncc8j, str, str2, true, i5);
            kzQZc kzqzcADIKda2 = FnJjO.ADIKda(ku1ncc8j, str, str2, false, i5);
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (objNypfFTf2 == ss1Var) {
                objNypfFTf2 = Nz1TwXGk(Boolean.valueOf(kzqzcADIKda.whjgU > 0 || kzqzcADIKda2.whjgU == 0));
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf2;
            if (!((Boolean) bcoboemnl.getValue()).booleanValue()) {
                kzqzcADIKda = kzqzcADIKda2;
            }
            boolean z = gkvO8DQb.f6rOkeW() != null;
            boolean zADIKda = a9wpCYS.ADIKda(gkvO8DQb);
            Object objNypfFTf3 = a9wpCYS.NypfFTf();
            if (zADIKda || objNypfFTf3 == ss1Var) {
                objNypfFTf3 = new fwjMbrFke(gkvO8DQb, i2);
                a9wpCYS.IlzY9q(objNypfFTf3);
            }
            Support_7dc2da oeH2scV0n = (Support_7dc2da) objNypfFTf3;
            kzQZc kzqzc = kzqzcADIKda;
            P7QN3tBz.f6rOkeW(oeH2scV0n, ViewClickListener_5f63a4.ABtCvv(-1309332287, new ifOu1Z(kzqzc, z, oeH2scV0n, wcEWMG, wrzndvw, fgwhn, clntcv2m, adiWBdA, bcoboemnl), a9wpCYS), null, ViewClickListener_5f63a4.ABtCvv(-882777789, new CxhWm2f8(oeH2scV0n, clntcv2m, 17, b), a9wpCYS), ViewClickListener_5f63a4.ABtCvv(-456223291, new anaFe(clntcv2m, fgwhn, i4), a9wpCYS), ViewClickListener_5f63a4.ABtCvv(1904537606, new bERKTYS2P(clntcv2m, fgwhn, kzqzc, bcoboemnl, 23), a9wpCYS), null, SupportAawjf6fh_53f22f.QVd7WzeM, 0L, 0L, 0L, null, a9wpCYS, 102435888, 0, 16020);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new R9qz2(wcEWMG, gkvO8DQb, wrzndvw, fgwhn, i, 2);
        }
    }

    public static int yzolvGg(I3SCFW i3scfw) {
        i3scfw.getClass();
        lzfJt10 lzfjt10 = lzfJt10.CAP;
        lzfjt10.getClass();
        Float f = (Float) i3scfw.HFMOOd6dn.get(lzfjt10.getId());
        int iJ8bBm6Bc = (int) p54LN8d.j8bBm6Bc(f != null ? f.floatValue() : lzfjt10.f6rOkeW(), lzfjt10.ul9uLJUM(), lzfjt10.ezDzCv6());
        if (iJ8bBm6Bc != 0) {
            return iJ8bBm6Bc != 2 ? 1 : 2;
        }
        return 0;
    }
}
