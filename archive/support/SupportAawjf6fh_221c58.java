package support;

import android.graphics.Bitmap;
import android.graphics.DashPathEffect;
import androidx.compose.foundation.layout.Suki_930144;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.Suki_32756f;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac;
import androidx.compose.foundation.layout.iPX7E8r;
import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import com.tsuki.mai.p006ui.PickWhipManager;
import com.tsuki.mai.p006ui.ThemeColorManager;
import com.tsuki.mai.p006ui.TsukiUiKit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes.dex */
public abstract class SupportAawjf6fh_221c58 {
    public static final float f6rOkeW = 35.75f;
    public static final xTCUf4aI whjgU = new xTCUf4aI(new oDr12(25));
    public static final float ezDzCv6 = 108.0f;

    public static final float AAWjF6fH(int i, Support_7dc2da oeH2scV0n, Support_d4d68a bcoboemnl) {
        float fLongValue = ((Number) oeH2scV0n.f6rOkeW()).longValue();
        Float f = (Float) bcoboemnl.getValue();
        if (f != null) {
            float fFloatValue = f.floatValue();
            float fAbs = Math.abs(fFloatValue - fLongValue);
            if (i < 1) {
                i = 1;
            }
            if (fAbs <= (1000.0f / i) + 1.0f) {
                return fFloatValue;
            }
        }
        return fLongValue;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:106:0x042e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0458  */
    /* JADX WARN: Code duplicated, block: B:110:0x045c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0479  */
    /* JADX WARN: Code duplicated, block: B:118:0x0481  */
    /* JADX WARN: Code duplicated, block: B:119:0x0486  */
    /* JADX WARN: Code duplicated, block: B:122:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:80:0x0385  */
    /* JADX WARN: Code duplicated, block: B:82:0x038d  */
    /* JADX WARN: Code duplicated, block: B:87:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:93:0x03be  */
    /* JADX WARN: Code duplicated, block: B:94:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:96:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:97:0x03cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:99:0x03d1  */
    public static final void ADIKda(Set set, LinkedHashMap linkedHashMap, Support_d4d68a bcoboemnl, RIs4oPKOG rIs4oPKOG, Support_d4d68a bcoboemnl2, Support_d4d68a bcoboemnl3, Map map, Support_c5689e dlg4i, Map map2, Set set2, Set set3, Support_340a26 hZG6iE9, Support_d4d68a bcoboemnl4, Support_d4d68a bcoboemnl5, SupportF6rokew_5b3fe0 jal4kp1rj, List list, Support_d4d68a bcoboemnl6, Support_d4d68a bcoboemnl7, Support_d4d68a bcoboemnl8, K77fg k77fg, Support_d4d68a bcoboemnl9, Support_d4d68a bcoboemnl10, List[] listArr, boolean[] zArr, String[] strArr, Support_d4d68a bcoboemnl11, SupportEzdzcv6_de577c i54hsdt, Support_d4d68a bcoboemnl12, Support_d4d68a bcoboemnl13, SupportAdikda_b88db5 j7erpf, SupportAdikda_b88db5 j7erpf2, SupportAdikda_b88db5 j7erpf3, SupportAawjf6fh_a5fdc0 mnRVUi, SupportUhkhm3qdn_117c78 a9wpCYS) {
        Support_1d9714 xxxbs8;
        ss1 ss1Var;
        ss1 ss1Var2;
        SupportAawjf6fh_a5fdc0 mnRVUi2;
        dJrprtRJ djrprtrj;
        boolean z;
        int iHashCode;
        KJ6awnFR5 kJ6awnFR5;
        B4nhmkOZi b4nhmkOZi;
        SupportEquals_d2032f pKZt48L844Z;
        long j;
        int i;
        boolean zADIKda;
        Object objNypfFTf;
        int iHashCode2;
        SupportEquals_d2032f pKZt48VqSO4Lt;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        String str = mnRVUi.f6rOkeW;
        float fWhjgU = set.contains(str) ? whjgU(map, dlg4i, map2, set2, set3, hZG6iE9, mnRVUi.f6rOkeW) + 24 : 24.0f;
        zoc2E zoc2e = (zoc2E) linkedHashMap.get(str);
        float f = zoc2e != null ? zoc2e.ADIKda : 0.0f;
        Support_420b48 de0c1iF6rOkeW = eg233.f6rOkeW(f, null, lwH0w.ETXmI("vis_y_", str), a9wpCYS2, 10);
        boolean zContains = ((Set) bcoboemnl3.getValue()).contains(str);
        SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
        Support_1d9714 xxxbs8VqSO4Lt = N1wyc.VqSO4Lt(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), fWhjgU), zContains ? 1.0f : 0.0f);
        boolean zHFMOOd6dn = a9wpCYS2.HFMOOd6dn(bcoboemnl) | a9wpCYS2.HFMOOd6dn(rIs4oPKOG) | a9wpCYS2.HFMOOd6dn(bcoboemnl2) | a9wpCYS2.HFMOOd6dn(bcoboemnl3) | a9wpCYS2.pCMOplmOO(zContains) | a9wpCYS2.ul9uLJUM(f) | a9wpCYS2.HFMOOd6dn(de0c1iF6rOkeW);
        Object objNypfFTf2 = a9wpCYS2.NypfFTf();
        ss1 ss1Var3 = Support_67dc41.f6rOkeW;
        if (zHFMOOd6dn || objNypfFTf2 == ss1Var3) {
            xxxbs8 = xxxbs8VqSO4Lt;
            VzG86Y6l vzG86Y6l = new VzG86Y6l(zContains, f, de0c1iF6rOkeW, bcoboemnl4, bcoboemnl, rIs4oPKOG, bcoboemnl2, bcoboemnl3, bcoboemnl5, 0);
            a9wpCYS2.IlzY9q(vzG86Y6l);
            objNypfFTf2 = vzG86Y6l;
        } else {
            xxxbs8 = xxxbs8VqSO4Lt;
        }
        Support_1d9714 xxxbs8Ul9uLJUM = SupportEzdzcv6_eee0ac.ul9uLJUM(xxxbs8, (Support_c5689e) objNypfFTf2);
        Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.QVd7WzeM, false);
        int iHashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8Ul9uLJUM);
        Support_4c702f.whjgU.getClass();
        KJ6awnFR5 kJ6awnFR6 = SupportF6rokew_5c7f72.whjgU;
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(kJ6awnFR6);
        } else {
            a9wpCYS2.tbvUv();
        }
        B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.UgSSdblux;
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, brWb7vUl9uLJUM);
        B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.l844Z;
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, sLvc5MhYzolvGg);
        B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.HFMOOd6dn;
        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode3))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode3, a9wpCYS2, iHashCode3, b4nhmkOZi4);
        }
        B4nhmkOZi b4nhmkOZi5 = SupportF6rokew_5c7f72.ul9uLJUM;
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH);
        FillElement fillElement = Suki_32756f.ezDzCv6;
        uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(NetworkCallback_011370.ezDzCv6, SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS2, 0);
        int iHashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
        Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, fillElement);
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(kJ6awnFR6);
        } else {
            a9wpCYS2.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, utzmxF6rOkeW);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, sLvc5MhYzolvGg2);
        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode4))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode4, a9wpCYS2, iHashCode4, b4nhmkOZi4);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH2);
        boolean z2 = mnRVUi.yzolvGg == SupportValueof_705905.GROUP;
        Support_1d9714 xxxbs8AttachRowBoundsModifier = PickWhipManager.attachRowBoundsModifier(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 24.0f), mnRVUi);
        Support_2ada6a brWb7vUl9uLJUM2 = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.LyrUgTu, false);
        int iHashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg3 = a9wpCYS2.yzolvGg();
        Support_1d9714 xxxbs8HnbcH3 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8AttachRowBoundsModifier);
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(kJ6awnFR6);
        } else {
            a9wpCYS2.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, brWb7vUl9uLJUM2);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, sLvc5MhYzolvGg3);
        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode5))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode5, a9wpCYS2, iHashCode5, b4nhmkOZi4);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH3);
        Boolean bool = (Boolean) jal4kp1rj.get(str);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        boolean zContains2 = list.contains(str);
        boolean zContains3 = ((Set) bcoboemnl6.getValue()).contains(str);
        Support_1d9714 xxxbs8KYyJL6z = SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(SupportEzdzcv6_eee0ac.qLct9R1Ik(ag92vGOx1, 11.0f, 0.0f, 0.0f, 0.0f, 14), 18.0f), SupportEzdzcv6_ed8c25.whjgU(4.0f));
        long j2 = SupportAawjf6fh_53f22f.QVd7WzeM;
        SupportF6rokew_947720 tkgrjv = SupportA05t2pmh_a6ff8b.l844Z;
        Support_1d9714 xxxbs8L844Z = androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(xxxbs8KYyJL6z, j2, tkgrjv).l844Z(zContains2 ? rFNUJbAal.K9OlLG(ag92vGOx1, 1.0f, SupportAawjf6fh_53f22f.LjzdkTaiR, SupportEzdzcv6_ed8c25.whjgU(4.0f)) : ag92vGOx1);
        SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
        int iHashCode6 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg4 = a9wpCYS2.yzolvGg();
        Support_1d9714 xxxbs8HnbcH4 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8L844Z);
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            a9wpCYS2.ETXmI(kJ6awnFR6);
        } else {
            a9wpCYS2.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, wf0ukyyF6rOkeW);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, sLvc5MhYzolvGg4);
        if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode6))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode6, a9wpCYS2, iHashCode6, b4nhmkOZi4);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH4);
        Support_1d9714 xxxbs8EzDzCv6 = Suki_32756f.ezDzCv6(Suki_32756f.rj2oTU(ag92vGOx1, 24.0f), 1.0f);
        boolean zHFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(bcoboemnl7) | a9wpCYS2.HFMOOd6dn(bcoboemnl8) | a9wpCYS2.ADIKda(jal4kp1rj) | a9wpCYS2.ADIKda(k77fg) | a9wpCYS2.HFMOOd6dn(bcoboemnl9) | a9wpCYS2.HFMOOd6dn(bcoboemnl10) | a9wpCYS2.ADIKda(listArr) | a9wpCYS2.ADIKda(zArr) | a9wpCYS2.ADIKda(strArr) | a9wpCYS2.HFMOOd6dn(bcoboemnl11) | a9wpCYS2.HFMOOd6dn(i54hsdt) | a9wpCYS2.HFMOOd6dn(bcoboemnl) | a9wpCYS2.HFMOOd6dn(bcoboemnl12) | a9wpCYS2.HFMOOd6dn(rIs4oPKOG) | a9wpCYS2.HFMOOd6dn(bcoboemnl2) | a9wpCYS2.ADIKda(mnRVUi);
        Object objNypfFTf3 = a9wpCYS2.NypfFTf();
        if (!zHFMOOd6dn2) {
            ss1Var = ss1Var3;
            if (objNypfFTf3 != ss1Var) {
                ss1Var2 = ss1Var;
                mnRVUi2 = mnRVUi;
            }
            Support_1d9714 xxxbs8F6rOkeW = xSvDYbMr.f6rOkeW(xxxbs8EzDzCv6, str, (PointerInputEventHandler) objNypfFTf3);
            djrprtrj = SupportA05t2pmh_dab2b6.wZgCypW;
            z = false;
            Support_2ada6a brWb7vUl9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg5 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH5 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8F6rOkeW);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                kJ6awnFR5 = kJ6awnFR6;
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                kJ6awnFR5 = kJ6awnFR6;
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, brWb7vUl9uLJUM3);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, sLvc5MhYzolvGg5);
            if (a9wpCYS2.w1oFEcp8 && NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                b4nhmkOZi = b4nhmkOZi4;
            } else {
                b4nhmkOZi = b4nhmkOZi4;
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH5);
            if (zBooleanValue) {
                pKZt48L844Z = C0050b7.LjzdkTaiR();
            } else {
                pKZt48L844Z = QiFiuoIc.l844Z();
            }
            if (zContains2) {
                j = SupportAawjf6fh_53f22f.LjzdkTaiR;
            } else if (zBooleanValue) {
                j = SupportAawjf6fh_e30dd9.l844Z;
            } else {
                j = SupportAawjf6fh_53f22f.nxY6Wnl;
            }
            SupportF6rokew_d4c550.f6rOkeW(pKZt48L844Z, "Visibility", Suki_32756f.wZgCypW(ag92vGOx1, 13.0f), j, a9wpCYS2, 432, 0);
            i = 1;
            a9wpCYS2.VqSO4Lt(true);
            if (z2) {
                a9wpCYS2.rinpGNjq6(-953190535);
                wu3fxQOM.f6rOkeW(androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.ezDzCv6(Suki_32756f.rj2oTU(ag92vGOx1, 1.0f), 1.0f), SupportAawjf6fh_53f22f.rj2oTU, tkgrjv), a9wpCYS2, 6);
                Support_1d9714 xxxbs8EzDzCv7 = Suki_32756f.ezDzCv6(Suki_32756f.rj2oTU(ag92vGOx1, 18.0f), 1.0f);
                zADIKda = a9wpCYS2.ADIKda(mnRVUi2);
                objNypfFTf = a9wpCYS2.NypfFTf();
                if (zADIKda || objNypfFTf == ss1Var2) {
                    objNypfFTf = new GHWJe(mnRVUi2, i, bcoboemnl6);
                    a9wpCYS2.IlzY9q(objNypfFTf);
                }
                Support_1d9714 xxxbs8F6rOkeW2 = xSvDYbMr.f6rOkeW(xxxbs8EzDzCv7, str, (PointerInputEventHandler) objNypfFTf);
                Support_2ada6a brWb7vUl9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SupportUgssdblux_0b671b sLvc5MhYzolvGg6 = a9wpCYS2.yzolvGg();
                Support_1d9714 xxxbs8HnbcH6 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8F6rOkeW2);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, brWb7vUl9uLJUM4);
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, sLvc5MhYzolvGg6);
                if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                    SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi);
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH6);
                if (zContains3) {
                    pKZt48VqSO4Lt = AzTh91e.YjE2wtb2();
                } else {
                    pKZt48VqSO4Lt = SupportAawjf6fh_019c81.VqSO4Lt();
                }
                SupportF6rokew_d4c550.f6rOkeW(pKZt48VqSO4Lt, "Toggle group", Suki_32756f.wZgCypW(ag92vGOx1, 14.0f), SupportAawjf6fh_53f22f.wDcZsq, a9wpCYS2, 3504, 0);
                a9wpCYS2.VqSO4Lt(true);
                z = false;
            } else {
                a9wpCYS2.rinpGNjq6(-1139366336);
            }
            a9wpCYS2.VqSO4Lt(z);
            a9wpCYS2.VqSO4Lt(true);
            PickWhipManager.renderRowPickWhip(mnRVUi, a9wpCYS2);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        }
        ss1Var = ss1Var3;
        ss1Var2 = ss1Var;
        objNypfFTf3 = new wzKhri(mnRVUi, jal4kp1rj, k77fg, listArr, zArr, strArr, bcoboemnl7, bcoboemnl8, bcoboemnl9, bcoboemnl10, bcoboemnl13, bcoboemnl11, i54hsdt, j7erpf, j7erpf2, j7erpf3, bcoboemnl, bcoboemnl12, rIs4oPKOG, bcoboemnl2);
        a9wpCYS2 = a9wpCYS;
        mnRVUi2 = mnRVUi;
        a9wpCYS2.IlzY9q(objNypfFTf3);
        Support_1d9714 xxxbs8F6rOkeW3 = xSvDYbMr.f6rOkeW(xxxbs8EzDzCv6, str, (PointerInputEventHandler) objNypfFTf3);
        djrprtrj = SupportA05t2pmh_dab2b6.wZgCypW;
        z = false;
        Support_2ada6a brWb7vUl9uLJUM5 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
        iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg7 = a9wpCYS2.yzolvGg();
        Support_1d9714 xxxbs8HnbcH7 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8F6rOkeW3);
        a9wpCYS2.WfEYtijf();
        if (a9wpCYS2.w1oFEcp8) {
            kJ6awnFR5 = kJ6awnFR6;
            a9wpCYS2.ETXmI(kJ6awnFR5);
        } else {
            kJ6awnFR5 = kJ6awnFR6;
            a9wpCYS2.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, brWb7vUl9uLJUM5);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, sLvc5MhYzolvGg7);
        if (a9wpCYS2.w1oFEcp8) {
            b4nhmkOZi = b4nhmkOZi4;
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
        } else {
            b4nhmkOZi = b4nhmkOZi4;
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH7);
        if (zBooleanValue) {
            pKZt48L844Z = C0050b7.LjzdkTaiR();
        } else {
            pKZt48L844Z = QiFiuoIc.l844Z();
        }
        if (zContains2) {
            j = SupportAawjf6fh_53f22f.LjzdkTaiR;
        } else if (zBooleanValue) {
            j = SupportAawjf6fh_e30dd9.l844Z;
        } else {
            j = SupportAawjf6fh_53f22f.nxY6Wnl;
        }
        SupportF6rokew_d4c550.f6rOkeW(pKZt48L844Z, "Visibility", Suki_32756f.wZgCypW(ag92vGOx1, 13.0f), j, a9wpCYS2, 432, 0);
        i = 1;
        a9wpCYS2.VqSO4Lt(true);
        if (z2) {
            a9wpCYS2.rinpGNjq6(-953190535);
            wu3fxQOM.f6rOkeW(androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.ezDzCv6(Suki_32756f.rj2oTU(ag92vGOx1, 1.0f), 1.0f), SupportAawjf6fh_53f22f.rj2oTU, tkgrjv), a9wpCYS2, 6);
            Support_1d9714 xxxbs8EzDzCv8 = Suki_32756f.ezDzCv6(Suki_32756f.rj2oTU(ag92vGOx1, 18.0f), 1.0f);
            zADIKda = a9wpCYS2.ADIKda(mnRVUi2);
            objNypfFTf = a9wpCYS2.NypfFTf();
            if (zADIKda) {
                objNypfFTf = new GHWJe(mnRVUi2, i, bcoboemnl6);
                a9wpCYS2.IlzY9q(objNypfFTf);
            } else {
                objNypfFTf = new GHWJe(mnRVUi2, i, bcoboemnl6);
                a9wpCYS2.IlzY9q(objNypfFTf);
            }
            Support_1d9714 xxxbs8F6rOkeW4 = xSvDYbMr.f6rOkeW(xxxbs8EzDzCv8, str, (PointerInputEventHandler) objNypfFTf);
            Support_2ada6a brWb7vUl9uLJUM6 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg8 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH8 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8F6rOkeW4);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, brWb7vUl9uLJUM6);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, sLvc5MhYzolvGg8);
            if (a9wpCYS2.w1oFEcp8) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi);
            } else {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH8);
            if (zContains3) {
                pKZt48VqSO4Lt = AzTh91e.YjE2wtb2();
            } else {
                pKZt48VqSO4Lt = SupportAawjf6fh_019c81.VqSO4Lt();
            }
            SupportF6rokew_d4c550.f6rOkeW(pKZt48VqSO4Lt, "Toggle group", Suki_32756f.wZgCypW(ag92vGOx1, 14.0f), SupportAawjf6fh_53f22f.wDcZsq, a9wpCYS2, 3504, 0);
            a9wpCYS2.VqSO4Lt(true);
            z = false;
        } else {
            a9wpCYS2.rinpGNjq6(-1139366336);
        }
        a9wpCYS2.VqSO4Lt(z);
        a9wpCYS2.VqSO4Lt(true);
        PickWhipManager.renderRowPickWhip(mnRVUi, a9wpCYS2);
        a9wpCYS2.VqSO4Lt(true);
        a9wpCYS2.VqSO4Lt(true);
        a9wpCYS2.VqSO4Lt(true);
    }

    public static final void ETXmI(umLoksz umloksz, Support_d4d68a bcoboemnl, Support_7dc2da oeH2scV0n, Support_d4d68a bcoboemnl2) {
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) bcoboemnl.getValue();
        Support_205ba0 skjdi = null;
        if (lbpc7rgt0 != null) {
            lbpc7rgt0.f6rOkeW(null);
        }
        bcoboemnl.setValue(NetworkCallback_011370.udFZ2CUi(umloksz, null, null, new Suki_2aa27b(oeH2scV0n, bcoboemnl2, skjdi, 23), 3));
    }

    public static final void HFMOOd6dn(Set set, LinkedHashMap linkedHashMap, Support_d4d68a bcoboemnl, RIs4oPKOG rIs4oPKOG, Support_d4d68a bcoboemnl2, Support_d4d68a bcoboemnl3, Map map, Support_c5689e dlg4i, Map map2, Set set2, Set set3, Support_340a26 hZG6iE9, Support_d4d68a bcoboemnl4, Support_d4d68a bcoboemnl5, SupportAawjf6fh_a5fdc0 mnRVUi, SupportUhkhm3qdn_117c78 a9wpCYS) {
        float f;
        boolean z;
        String str = mnRVUi.f6rOkeW;
        boolean zContains = set.contains(str);
        float fWhjgU = zContains ? whjgU(map, dlg4i, map2, set2, set3, hZG6iE9, mnRVUi.f6rOkeW) + 24 : 24.0f;
        zoc2E zoc2e = (zoc2E) linkedHashMap.get(str);
        float f2 = zoc2e != null ? zoc2e.ADIKda : 0.0f;
        Support_420b48 de0c1iF6rOkeW = eg233.f6rOkeW(f2, null, lwH0w.ETXmI("grab_y_", str), a9wpCYS, 10);
        boolean zContains2 = ((Set) bcoboemnl3.getValue()).contains(str);
        SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
        Support_1d9714 xxxbs8VqSO4Lt = N1wyc.VqSO4Lt(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), fWhjgU), zContains2 ? 1.0f : 0.0f);
        boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.HFMOOd6dn(bcoboemnl2) | a9wpCYS.HFMOOd6dn(bcoboemnl3) | a9wpCYS.pCMOplmOO(zContains2) | a9wpCYS.ul9uLJUM(f2) | a9wpCYS.HFMOOd6dn(de0c1iF6rOkeW);
        Object objNypfFTf = a9wpCYS.NypfFTf();
        Object obj = Support_67dc41.f6rOkeW;
        if (zHFMOOd6dn || objNypfFTf == obj) {
            f = 1.0f;
            objNypfFTf = new VzG86Y6l(zContains2, f2, de0c1iF6rOkeW, bcoboemnl4, bcoboemnl, rIs4oPKOG, bcoboemnl2, bcoboemnl3, bcoboemnl5, 2);
            a9wpCYS.IlzY9q(objNypfFTf);
        } else {
            f = 1.0f;
        }
        Support_1d9714 xxxbs8WhjgU = androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(SupportEzdzcv6_eee0ac.ul9uLJUM(xxxbs8VqSO4Lt, (Support_c5689e) objNypfFTf), NetworkCallback_011370.efpUr(str, (String) bcoboemnl4.getValue()) ? SupportAawjf6fh_e30dd9.ezDzCv6(SupportAawjf6fh_e30dd9.l844Z, 0.08f) : SupportAawjf6fh_e30dd9.ETXmI, SupportA05t2pmh_a6ff8b.l844Z);
        Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.QVd7WzeM, false);
        int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8WhjgU);
        Support_4c702f.whjgU.getClass();
        Support_7dc2da oeH2scV0n = SupportF6rokew_5c7f72.whjgU;
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(oeH2scV0n);
        } else {
            a9wpCYS.tbvUv();
        }
        B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, brWb7vUl9uLJUM);
        B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg);
        B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
        if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi3);
        }
        B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH);
        FillElement fillElement = Suki_32756f.ezDzCv6;
        uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(NetworkCallback_011370.ezDzCv6, SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS, 0);
        int iHashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS.yzolvGg();
        Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, fillElement);
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(oeH2scV0n);
        } else {
            a9wpCYS.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, utzmxF6rOkeW);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg2);
        if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode2))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS, iHashCode2, b4nhmkOZi3);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH2);
        Support_1d9714 xxxbs8PCMOplmOO = Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, f), 24.0f);
        SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS, 48);
        int iHashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg3 = a9wpCYS.yzolvGg();
        Support_1d9714 xxxbs8HnbcH3 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8PCMOplmOO);
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(oeH2scV0n);
        } else {
            a9wpCYS.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, wf0ukyyF6rOkeW);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg3);
        if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode3))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode3, a9wpCYS, iHashCode3, b4nhmkOZi3);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH3);
        Support_1d9714 xxxbs8EzDzCv6 = Suki_32756f.ezDzCv6(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 1.0f);
        Support_2ada6a brWb7vUl9uLJUM2 = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
        int iHashCode4 = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg4 = a9wpCYS.yzolvGg();
        Support_1d9714 xxxbs8HnbcH4 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8EzDzCv6);
        a9wpCYS.WfEYtijf();
        if (a9wpCYS.w1oFEcp8) {
            a9wpCYS.ETXmI(oeH2scV0n);
        } else {
            a9wpCYS.tbvUv();
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, brWb7vUl9uLJUM2);
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg4);
        if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode4))) {
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode4, a9wpCYS, iHashCode4, b4nhmkOZi3);
        }
        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH4);
        boolean zEfpUr = NetworkCallback_011370.efpUr(str, (String) bcoboemnl4.getValue());
        Support_1d9714 xxxbs8K9OlLG = Suki_32756f.K9OlLG(ag92vGOx1, 16.0f, 10.0f);
        boolean zPCMOplmOO = a9wpCYS.pCMOplmOO(zEfpUr);
        Object objNypfFTf2 = a9wpCYS.NypfFTf();
        if (zPCMOplmOO || objNypfFTf2 == obj) {
            objNypfFTf2 = new tWZdrgNAJ(11, zEfpUr);
            a9wpCYS.IlzY9q(objNypfFTf2);
        }
        wUzRf.f6rOkeW(xxxbs8K9OlLG, (Support_c5689e) objNypfFTf2, a9wpCYS, 6);
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(true);
        if (zContains) {
            a9wpCYS.rinpGNjq6(-1022998478);
            SupportAawjf6fh_635ea6.l844Z(a9wpCYS, Suki_32756f.pCMOplmOO(ag92vGOx1, whjgU(map, dlg4i, map2, set2, set3, hZG6iE9, mnRVUi.f6rOkeW)));
            z = false;
        } else {
            z = false;
            a9wpCYS.rinpGNjq6(-1838977072);
        }
        a9wpCYS.VqSO4Lt(z);
        a9wpCYS.VqSO4Lt(true);
        a9wpCYS.VqSO4Lt(true);
    }

    public static final SupportEtxmi_e99cb3 JDp16(String str, long j, long j2, long j3, boolean z, boolean z2) {
        str.getClass();
        if (!str.equals("time:remap") || !z2) {
            return z ? new SupportEtxmi_e99cb3(j, j2) : new SupportEtxmi_e99cb3(0L, j3);
        }
        long j4 = j2 - j;
        if (j4 < 1) {
            j4 = 1;
        }
        return new SupportEtxmi_e99cb3(0L, Math.max((j4 * 10) + j, j3));
    }

    public static final String K9OlLG(Support_d4d68a bcoboemnl) {
        return (String) bcoboemnl.getValue();
    }

    public static final boolean LjzdkTaiR(Support_d4d68a bcoboemnl, float f, RIs4oPKOG rIs4oPKOG, Support_d4d68a bcoboemnl2, String str, int i, float f2) {
        zoc2E zoc2e;
        NjgezOm njgezOm = (NjgezOm) bcoboemnl.getValue();
        if (njgezOm == null || (zoc2e = (zoc2E) ((Map) bcoboemnl2.getValue()).get(str)) == null) {
            return false;
        }
        float f3 = zoc2e.ADIKda + 24.0f + (i * 24);
        if (Float.compare(f3, njgezOm.ezDzCv6) < 0 || Float.compare(f3, njgezOm.ul9uLJUM) >= 0) {
            return false;
        }
        float fJYycKj = f > 0.0f ? (rIs4oPKOG.JYycKj(12.0f) / f) * 1000.0f : 0.0f;
        return f2 >= ((float) njgezOm.f6rOkeW) - fJYycKj && f2 <= ((float) njgezOm.whjgU) + fJYycKj;
    }

    public static final float LyrUgTu(long j, float f) {
        return (f * j) / 1000.0f;
    }

    public static final void O6GpiiET(String[] strArr, boolean[] zArr, List[] listArr, Support_d4d68a bcoboemnl, Support_d4d68a bcoboemnl2, Support_d4d68a bcoboemnl3, String str) {
        String str2 = (String) bcoboemnl.getValue();
        if (str2 == null || str == null || str.equals(strArr[0])) {
            return;
        }
        strArr[0] = str;
        boolean z = zArr[0];
        List listUwABhz = listArr[0];
        if (listUwABhz == null) {
            listUwABhz = iSrlW8ZYG.ADIKda;
        }
        List list = (List) bcoboemnl2.getValue();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SupportAawjf6fh_a5fdc0) it.next()).f6rOkeW);
        }
        int iIndexOf = arrayList.indexOf(str2);
        if (iIndexOf >= 0) {
            int iIndexOf2 = arrayList.indexOf(str);
            Integer numValueOf = Integer.valueOf(iIndexOf2);
            if (iIndexOf2 < 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : iIndexOf;
            List listSubList = iIndexOf <= iIntValue ? arrayList.subList(iIndexOf, iIntValue + 1) : BVWVeKmIb.JYycKj(arrayList.subList(iIntValue, iIndexOf + 1));
            if (z) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listSubList) {
                    if (!listUwABhz.contains((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                listUwABhz = BVWVeKmIb.UwABhz(arrayList2, listUwABhz);
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listUwABhz) {
                    if (!listSubList.contains((String) obj2)) {
                        arrayList3.add(obj2);
                    }
                }
                listUwABhz = arrayList3;
            }
        }
        Support_340a26 hZG6iE9 = (Support_340a26) bcoboemnl3.getValue();
        if (!z) {
            str2 = null;
        }
        hZG6iE9.invoke(listUwABhz, str2);
    }

    public static final float QVd7WzeM(SupportAdikda_b88db5 j7erpf) {
        return j7erpf.HFMOOd6dn();
    }

    /* JADX WARN: Failed to calculate best type for var: r0v191 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v191 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v192 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v192 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v197 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v197 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v44 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v44 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v45 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v16 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v17 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v66 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v66 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v67 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v67 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v68 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v68 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v69 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v69 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v27 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v28 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v28 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v33 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v59 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v59 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v8 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v9 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v10 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v11 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v2 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v21 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v22 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v24 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v3 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v43 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v43 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v44 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v44 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v9 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r164v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r164v0 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r16v54 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v54 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r22v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v2 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v224 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v224 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v154 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v154 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v164 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v164 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v165 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v165 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v168 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v168 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v53 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v53 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v54 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v54 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v3 ??, new type: zoc2E
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v3 ??, new type: zoc2E
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v79 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v79 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r164v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r164v0 ??, new type: SupportUhkhm3qdn_117c78
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void UgSSdblux(java.lang.String r98, java.util.List r99, java.util.Set r100, support.Support_d4d68a r101, java.util.LinkedHashMap r102, support.Support_d4d68a r103, p000.RIs4oPKOG r104, support.Support_d4d68a r105, support.Support_d4d68a r106, java.util.Map r107, support.Support_c5689e r108, java.util.Map r109, java.util.Set r110, java.util.Set r111, support.Support_340a26 r112, support.Support_d4d68a r113, support.Support_d4d68a r114, java.util.Map r115, java.lang.String r116, support.Support_d4d68a r117, support.Support_d4d68a r118, support.Support_d4d68a r119, support.Support_d4d68a r120, float r121, support.Support_d4d68a r122, support.Support_c5689e r123, support.Support_d4d68a r124, int r125, support.Support_d4d68a r126, float r127, support.Support_d4d68a r128, java.util.Map r129, java.util.Set r130, support.Support_d4d68a r131, support.Support_d4d68a r132, support.Support_d4d68a r133, long r134, support.Support_d4d68a r136, support.Support_d4d68a r137, support.Support_d4d68a r138, support.Support_d4d68a r139, float r140, support.Support_7dc2da r141, float r142, support.Support_d4d68a r143, java.util.Set r144, java.util.Set r145, support.Support_d4d68a r146, support.Support_c5689e r147, support.Support_d4d68a r148, support.Support_d4d68a r149, support.SupportF6rokew_c7bf0d r150, support.SupportEtxmi_4a4f7d r151, float r152, float r153, int r154, support.Support_340a26 r155, support.Support_340a26 r156, support.Support_c5689e r157, support.Support_c5689e r158, support.Support_c5689e r159, support.Support_340a26 r0, support.Support_340a26 r161, support.Support_d4d68a r162, support.SupportAawjf6fh_a5fdc0 r163, support.SupportUhkhm3qdn_117c78 r164) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 7381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: support.SupportAawjf6fh_221c58.UgSSdblux(java.lang.String, java.util.List, java.util.Set, Support_d4d68a, java.util.LinkedHashMap, Support_d4d68a, RIs4oPKOG, Support_d4d68a, Support_d4d68a, java.util.Map, Support_c5689e, java.util.Map, java.util.Set, java.util.Set, Support_340a26, Support_d4d68a, Support_d4d68a, java.util.Map, java.lang.String, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, float, Support_d4d68a, Support_c5689e, Support_d4d68a, int, Support_d4d68a, float, Support_d4d68a, java.util.Map, java.util.Set, Support_d4d68a, Support_d4d68a, Support_d4d68a, long, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, float, Support_7dc2da, float, Support_d4d68a, java.util.Set, java.util.Set, Support_d4d68a, Support_c5689e, Support_d4d68a, Support_d4d68a, SupportF6rokew_c7bf0d, SupportEtxmi_4a4f7d, float, float, int, Support_340a26, Support_340a26, Support_c5689e, Support_c5689e, Support_c5689e, Support_340a26, Support_340a26, Support_d4d68a, SupportAawjf6fh_a5fdc0, SupportUhkhm3qdn_117c78):void");
    }

    public static final void VqSO4Lt(float f, Support_d4d68a bcoboemnl) {
        bcoboemnl.setValue(Float.valueOf(f));
    }

    public static final List YjE2wtb2(String str) {
        str.getClass();
        hdYbi.QVd7WzeM.getClass();
        List listRj2oTU = SupportLjzdktair_ea712e.rj2oTU(str);
        return listRj2oTU == null ? SupportAawjf6fh_913689.LjzdkTaiR(str) : listRj2oTU;
    }

    public static final float efpUr(Support_d4d68a bcoboemnl, Support_d4d68a bcoboemnl2, Support_d4d68a bcoboemnl3, rDGEZzxE rdgezzxe) {
        int iIntValue = ((Number) ((Support_7dc2da) bcoboemnl.getValue()).f6rOkeW()).intValue();
        return rdgezzxe.HFMOOd6dn() - (iIntValue >= 0 ? Math.max(iIntValue, ((Number) bcoboemnl2.getValue()).floatValue()) : ((Number) bcoboemnl3.getValue()).floatValue());
    }

    public static final ArrayList ezDzCv6(Map map, Support_c5689e dlg4i, Map map2, Set set, Set set2, Support_340a26 hZG6iE9, String str) {
        List list;
        Object obj;
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        keVpa kevpaYzolvGg = SupportAawjf6fh_913689.yzolvGg();
        if (set.contains(str)) {
            kevpaYzolvGg.add("kfPos*");
        }
        if (set2.contains(str)) {
            kevpaYzolvGg.add("kfRot*");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            list = iSrlW8ZYG.ADIKda;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            List list2 = (List) ((Map) entry.getValue()).get(str);
            if (list2 != null) {
                list = list2;
            }
            if (!list.isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setKeySet) {
            String str4 = (String) obj2;
            OymPr oymPr = hdYbi.wG8XtF;
            if (oymPr == null || !oymPr.isEmpty()) {
                oymPr.getClass();
                BKDHLJ bkdhlj = new BKDHLJ(oymPr);
                do {
                    if (bkdhlj.hasNext()) {
                    }
                } while (!((hdYbi) bkdhlj.next()).ADIKda.equals(str4));
            }
            arrayList2.add(obj2);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            hdYbi.QVd7WzeM.getClass();
            String strV1apS = SupportLjzdktair_ea712e.v1apS((String) obj3);
            if (strV1apS != null) {
                arrayList3.add(strV1apS);
            }
        }
        kevpaYzolvGg.addAll(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList3)));
        keVpa kevpaAAWjF6fH = SupportAawjf6fh_913689.AAWjF6fH(kevpaYzolvGg);
        ArrayList arrayList4 = new ArrayList();
        ListIterator listIterator = kevpaAAWjF6fH.listIterator(0);
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
            if (!l3yuamda6.hasNext()) {
                break;
            }
            String str5 = (String) l3yuamda6.next();
            hdYbi.QVd7WzeM.getClass();
            List listRj2oTU = SupportLjzdktair_ea712e.rj2oTU(str5);
            if (listRj2oTU == null) {
                listRj2oTU = list;
            }
            kD6XDyk.rinpGNjq6(listRj2oTU, arrayList4);
        }
        Set setVeVFw0SX = BVWVeKmIb.veVFw0SX(arrayList4);
        Iterator it2 = map.entrySet().iterator();
        while (true) {
            List listKpJ6UDC = null;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry2 = (Map.Entry) it2.next();
            String str6 = (String) entry2.getKey();
            Map map3 = (Map) entry2.getValue();
            if (!setVeVFw0SX.contains(str6)) {
                List list3 = (List) map3.get(str);
                if (list3 != null) {
                    ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(Long.valueOf(((SupportF6rokew_8c6358) it3.next()).AAWjF6fH));
                    }
                    listKpJ6UDC = BVWVeKmIb.kpJ6UDC(arrayList5);
                }
                if (listKpJ6UDC == null) {
                    listKpJ6UDC = list;
                }
                if (!listKpJ6UDC.isEmpty() && (str3 = (String) hZG6iE9.invoke(str, str6)) != null) {
                    arrayList.add(new DYomg81R(str3, str6, listKpJ6UDC, false));
                }
            }
        }
        ListIterator listIterator2 = kevpaAAWjF6fH.listIterator(0);
        while (true) {
            l3YuaMdA6 l3yuamda7 = (l3YuaMdA6) listIterator2;
            if (!l3yuamda7.hasNext()) {
                break;
            }
            String str7 = (String) l3yuamda7.next();
            hdYbi.QVd7WzeM.getClass();
            List listRj2oTU2 = SupportLjzdktair_ea712e.rj2oTU(str7);
            if (listRj2oTU2 == null) {
                listRj2oTU2 = list;
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it4 = listRj2oTU2.iterator();
            while (it4.hasNext()) {
                Map map4 = (Map) map.get((String) it4.next());
                List list4 = map4 != null ? (List) map4.get(str) : null;
                if (list4 == null) {
                    list4 = list;
                }
                kD6XDyk.rinpGNjq6(list4, arrayList6);
            }
            ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
            int size2 = arrayList6.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj4 = arrayList6.get(i2);
                i2++;
                arrayList7.add(Long.valueOf(((SupportF6rokew_8c6358) obj4).AAWjF6fH));
            }
            List listKpJ6UDC2 = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList7)));
            if (!listKpJ6UDC2.isEmpty() && (str2 = (String) hZG6iE9.invoke(str, str7)) != null) {
                arrayList.add(new DYomg81R(str2, str7, listKpJ6UDC2, false));
            }
        }
        for (SupportEquals_80e020 yluyeVar : (Iterable) dlg4i.invoke(str)) {
            String str8 = (String) yluyeVar.ADIKda;
            String str9 = (String) yluyeVar.AAWjF6fH;
            if (!arrayList.isEmpty()) {
                int size3 = arrayList.size();
                int i3 = 0;
                do {
                    if (i3 < size3) {
                        obj = arrayList.get(i3);
                        i3++;
                    }
                } while (!NetworkCallback_011370.efpUr(((DYomg81R) obj).whjgU, str8));
            }
            arrayList.add(new DYomg81R(str9, str8, list, false));
        }
        List<UZ4YvC7S4> list5 = (List) map2.get(str);
        if (list5 != null) {
            for (UZ4YvC7S4 uZ4YvC7S4 : list5) {
                arrayList.add(new DYomg81R(uZ4YvC7S4.ezDzCv6, uZ4YvC7S4.ul9uLJUM, uZ4YvC7S4.l844Z, true));
            }
        }
        return arrayList;
    }

    public static final void f6rOkeW(final Support_7dc2da oeH2scV0n, final Support_c5689e dlg4i, final long j, final int i, final Support_7dc2da oeH2scV0n2, final Support_7dc2da oeH2scV0n3, final Support_7dc2da oeH2scV0n4, final List list, final Support_c5689e dlg4i2, final Support_7dc2da oeH2scV0n5, final float f, final Support_7dc2da oeH2scV0n6, final List list2, final Support_c5689e dlg4i3, final Support_340a26 hZG6iE9, final boolean z, final List list3, final SupportF6rokew_5b3fe0 jal4kp1rj, final String str, final Support_c5689e dlg4i4, final Set set, final GDlMcAC gDlMcAC, final vcdmTr vcdmtr, final Support_340a26 hZG6iE10, final kmkB5Mu2w kmkb5mu2w, final Map map, final Map map2, final Support_340a26 hZG6iE11, final Support_c5689e dlg4i5, final Support_340a26 hZG6iE12, final Support_340a26 hZG6iE13, final Support_340a26 hZG6iE14, final Support_c5689e dlg4i6, final Set set2, final Set set3, final Support_c5689e dlg4i7, final Support_340a26 hZG6iE15, final int i2, final Support_340a26 hZG6iE16, final Support_c5689e dlg4i8, final Support_c5689e dlg4i9, final Support_c5689e dlg4i10, final Map map3, final Map map4, final String str2, final Set set4, final String str3, final Set set5, final Set set6, final Support_1d9714 xxxbs8, SupportUhkhm3qdn_117c78 a9wpCYS, final int i3) {
        Object obj;
        boolean z2;
        Object obj2;
        ArrayList arrayList;
        Support_d4d68a bcoboemnl;
        final ArrayList arrayList2;
        Support_d4d68a bcoboemnl2;
        Object objNypfFTf;
        zoc2E zoc2e;
        oeH2scV0n.getClass();
        dlg4i.getClass();
        list3.getClass();
        dlg4i4.getClass();
        gDlMcAC.getClass();
        vcdmtr.getClass();
        a9wpCYS.tGbU5au(-2056250787);
        int i4 = i3 | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.UgSSdblux(j) ? 256 : 128) | (a9wpCYS.l844Z(i) ? 2048 : 1024) | (a9wpCYS.ADIKda(list) ? 8388608 : 4194304) | (a9wpCYS.ADIKda(dlg4i2) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(oeH2scV0n5) ? 536870912 : 268435456);
        Map map5 = map2;
        if (a9wpCYS.EdgpIq(i4 & 1, ((i4 & 306783379) == 306783378 && (((((((((('0' | (a9wpCYS.ul9uLJUM(f) ? (char) 4 : (char) 2)) | (a9wpCYS.ADIKda(list2) ? 256 : 128)) | (a9wpCYS.ADIKda(dlg4i3) ? 2048 : 1024)) | (a9wpCYS.ADIKda(hZG6iE9) ? 16384 : 8192)) | (a9wpCYS.pCMOplmOO(z) ? 131072 : 65536)) | (a9wpCYS.ADIKda(list3) ? 1048576 : 524288)) | (a9wpCYS.ADIKda(jal4kp1rj) ? 8388608 : 4194304)) | (a9wpCYS.HFMOOd6dn(str) ? 67108864 : 33554432)) | (a9wpCYS.ADIKda(dlg4i4) ? 536870912 : 268435456)) & 306783379) == 306783378 && (((((((((((a9wpCYS.ADIKda(set) ? (char) 4 : (char) 2) | (a9wpCYS.ADIKda(gDlMcAC) ? ' ' : (char) 16)) | (a9wpCYS.ADIKda(vcdmtr) ? 256 : 128)) | (a9wpCYS.ADIKda(hZG6iE10) ? 2048 : 1024)) | (a9wpCYS.ADIKda(kmkb5mu2w) ? 16384 : 8192)) | (a9wpCYS.ADIKda(map) ? 131072 : 65536)) | (a9wpCYS.ADIKda(map5) ? 1048576 : 524288)) | (a9wpCYS.ADIKda(hZG6iE11) ? 8388608 : 4194304)) | (a9wpCYS.ADIKda(dlg4i5) ? 67108864 : 33554432)) | (a9wpCYS.ADIKda(hZG6iE12) ? 536870912 : 268435456)) & 306783379) == 306783378 && (((((((((((a9wpCYS.ADIKda(hZG6iE13) ? (char) 4 : (char) 2) | (a9wpCYS.ADIKda(hZG6iE14) ? ' ' : (char) 16)) | (a9wpCYS.ADIKda(dlg4i6) ? 256 : 128)) | (a9wpCYS.ADIKda(set2) ? 2048 : 1024)) | (a9wpCYS.ADIKda(set3) ? 16384 : 8192)) | (a9wpCYS.ADIKda(dlg4i7) ? 131072 : 65536)) | (a9wpCYS.ADIKda(hZG6iE15) ? 1048576 : 524288)) | (a9wpCYS.l844Z(i2) ? 8388608 : 4194304)) | (a9wpCYS.ADIKda(hZG6iE16) ? 67108864 : 33554432)) | (a9wpCYS.ADIKda(dlg4i8) ? (char) 0 : (char) 0)) & 306783379) == 306783378 && ((((((((((0 | (a9wpCYS.ADIKda(dlg4i9) ? (char) 4 : (char) 2)) | (a9wpCYS.ADIKda(dlg4i10) ? ' ' : (char) 16)) | (a9wpCYS.ADIKda(map3) ? (char) 256 : (char) 128)) | (a9wpCYS.ADIKda(map4) ? (char) 2048 : (char) 1024)) | (a9wpCYS.HFMOOd6dn(str2) ? (char) 16384 : (char) 8192)) | (a9wpCYS.ADIKda(set4) ? (char) 0 : (char) 0)) | (a9wpCYS.HFMOOd6dn(str3) ? (char) 0 : (char) 0)) | (a9wpCYS.ADIKda(set5) ? (char) 0 : (char) 0)) | (a9wpCYS.ADIKda(set6) ? (char) 0 : (char) 0)) & 306783379) == 306783378) ? false : true)) {
            final Support_d4d68a bcoboemnlNxY6Wnl = SupportA05t2pmh_c9af92.nxY6Wnl(list3, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl2 = SupportA05t2pmh_c9af92.nxY6Wnl(map5, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl3 = SupportA05t2pmh_c9af92.nxY6Wnl(dlg4i, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl4 = SupportA05t2pmh_c9af92.nxY6Wnl(vcdmtr, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl5 = SupportA05t2pmh_c9af92.nxY6Wnl(hZG6iE10, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl6 = SupportA05t2pmh_c9af92.nxY6Wnl(kmkb5mu2w, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl7 = SupportA05t2pmh_c9af92.nxY6Wnl(gDlMcAC, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl8 = SupportA05t2pmh_c9af92.nxY6Wnl(str, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl9 = SupportA05t2pmh_c9af92.nxY6Wnl(set4, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl10 = SupportA05t2pmh_c9af92.nxY6Wnl(str3, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl11 = SupportA05t2pmh_c9af92.nxY6Wnl(dlg4i3, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl12 = SupportA05t2pmh_c9af92.nxY6Wnl(str2, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl13 = SupportA05t2pmh_c9af92.nxY6Wnl(hZG6iE12, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl14 = SupportA05t2pmh_c9af92.nxY6Wnl(dlg4i10, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl15 = SupportA05t2pmh_c9af92.nxY6Wnl(Boolean.valueOf(z), a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl16 = SupportA05t2pmh_c9af92.nxY6Wnl(dlg4i4, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl17 = SupportA05t2pmh_c9af92.nxY6Wnl(list2, a9wpCYS);
            final Support_d4d68a bcoboemnlNxY6Wnl18 = SupportA05t2pmh_c9af92.nxY6Wnl(hZG6iE9, a9wpCYS);
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            Support_205ba0 skjdi = null;
            Object obj3 = Support_67dc41.f6rOkeW;
            if (objNypfFTf2 == obj3) {
                objNypfFTf2 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            final Support_d4d68a bcoboemnl3 = (Support_d4d68a) objNypfFTf2;
            Object objNypfFTf3 = a9wpCYS.NypfFTf();
            if (objNypfFTf3 == obj3) {
                z2 = true;
                List[] listArr = new List[1];
                a9wpCYS.IlzY9q(listArr);
                obj = listArr;
            } else {
                obj = objNypfFTf3;
                z2 = true;
            }
            final List[] listArr2 = (List[]) obj;
            boolean z3 = z2;
            Object objNypfFTf4 = a9wpCYS.NypfFTf();
            if (objNypfFTf4 == obj3) {
                boolean[] zArr = new boolean[2];
                zArr[0] = z3;
                zArr[z3 ? 1 : 0] = false;
                a9wpCYS.IlzY9q(zArr);
                obj2 = zArr;
            } else {
                obj2 = objNypfFTf4;
            }
            final boolean[] zArr2 = (boolean[]) obj2;
            Object objNypfFTf5 = a9wpCYS.NypfFTf();
            if (objNypfFTf5 == obj3) {
                String[] strArr = new String[z3 ? 1 : 0];
                a9wpCYS.IlzY9q(strArr);
                objNypfFTf5 = strArr;
            }
            final String[] strArr2 = (String[]) objNypfFTf5;
            Object objNypfFTf6 = a9wpCYS.NypfFTf();
            float fUl9uLJUM = 0.0f;
            if (objNypfFTf6 == obj3) {
                objNypfFTf6 = SupportAawjf6fh_c3b515.Nz1TwXGk(0.0f);
                a9wpCYS.IlzY9q(objNypfFTf6);
            }
            final SupportAdikda_b88db5 j7erpf = (SupportAdikda_b88db5) objNypfFTf6;
            Object objNypfFTf7 = a9wpCYS.NypfFTf();
            if (objNypfFTf7 == obj3) {
                objNypfFTf7 = SupportAawjf6fh_c3b515.Nz1TwXGk(0.0f);
                a9wpCYS.IlzY9q(objNypfFTf7);
            }
            final SupportAdikda_b88db5 j7erpf2 = (SupportAdikda_b88db5) objNypfFTf7;
            Object objNypfFTf8 = a9wpCYS.NypfFTf();
            if (objNypfFTf8 == obj3) {
                objNypfFTf8 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNypfFTf8);
            }
            final Support_d4d68a bcoboemnl4 = (Support_d4d68a) objNypfFTf8;
            Object objNypfFTf9 = a9wpCYS.NypfFTf();
            if (objNypfFTf9 == obj3) {
                objNypfFTf9 = SupportA05t2pmh_c9af92.Nz1TwXGk(Float.valueOf(0.0f));
                a9wpCYS.IlzY9q(objNypfFTf9);
            }
            final Support_d4d68a bcoboemnl5 = (Support_d4d68a) objNypfFTf9;
            Object objNypfFTf10 = a9wpCYS.NypfFTf();
            if (objNypfFTf10 == obj3) {
                objNypfFTf10 = SupportAawjf6fh_c3b515.Nz1TwXGk(0.0f);
                a9wpCYS.IlzY9q(objNypfFTf10);
            }
            final SupportAdikda_b88db5 j7erpf3 = (SupportAdikda_b88db5) objNypfFTf10;
            Object objNypfFTf11 = a9wpCYS.NypfFTf();
            if (objNypfFTf11 == obj3) {
                objNypfFTf11 = SupportAawjf6fh_c3b515.Nz1TwXGk(0.0f);
                a9wpCYS.IlzY9q(objNypfFTf11);
            }
            final SupportAdikda_b88db5 j7erpf4 = (SupportAdikda_b88db5) objNypfFTf11;
            Object objNypfFTf12 = a9wpCYS.NypfFTf();
            if (objNypfFTf12 == obj3) {
                objNypfFTf12 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNypfFTf12);
            }
            final Support_d4d68a bcoboemnl6 = (Support_d4d68a) objNypfFTf12;
            Object objNypfFTf13 = a9wpCYS.NypfFTf();
            if (objNypfFTf13 == obj3) {
                List[] listArr3 = new List[1];
                a9wpCYS.IlzY9q(listArr3);
                objNypfFTf13 = listArr3;
            }
            List[] listArr4 = (List[]) objNypfFTf13;
            Object objNypfFTf14 = a9wpCYS.NypfFTf();
            u3kuG u3kug = u3kuG.ADIKda;
            if (objNypfFTf14 == obj3) {
                objNypfFTf14 = SupportA05t2pmh_c9af92.Nz1TwXGk(u3kug);
                a9wpCYS.IlzY9q(objNypfFTf14);
            }
            Support_d4d68a bcoboemnl7 = (Support_d4d68a) objNypfFTf14;
            Object objNypfFTf15 = a9wpCYS.NypfFTf();
            if (objNypfFTf15 == obj3) {
                objNypfFTf15 = SupportA05t2pmh_c9af92.Nz1TwXGk(u3kug);
                a9wpCYS.IlzY9q(objNypfFTf15);
            }
            Support_d4d68a bcoboemnl8 = (Support_d4d68a) objNypfFTf15;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : list3) {
                List[] listArr5 = listArr4;
                if (((SupportAawjf6fh_a5fdc0) obj4).yzolvGg == SupportValueof_705905.GROUP) {
                    arrayList3.add(obj4);
                }
                listArr4 = listArr5;
            }
            final List[] listArr6 = listArr4;
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
            int size = arrayList3.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj5 = arrayList3.get(i5);
                i5++;
                arrayList4.add(((SupportAawjf6fh_a5fdc0) obj5).l844Z());
                arrayList3 = arrayList3;
            }
            boolean zADIKda = a9wpCYS.ADIKda(arrayList4);
            Object objNypfFTf16 = a9wpCYS.NypfFTf();
            if (zADIKda || objNypfFTf16 == obj3) {
                objNypfFTf16 = new RyQn1YFc(arrayList4, bcoboemnl7, bcoboemnl8, skjdi, 17);
                arrayList = arrayList4;
                bcoboemnl = bcoboemnl7;
                a9wpCYS.IlzY9q(objNypfFTf16);
            } else {
                arrayList = arrayList4;
                bcoboemnl = bcoboemnl7;
            }
            SupportA05t2pmh_673af7.HyZdy(a9wpCYS, (Support_340a26) objNypfFTf16, arrayList);
            String strWhjgU = deh3ea1kw.whjgU();
            boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(strWhjgU);
            Object objNypfFTf17 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn || objNypfFTf17 == obj3) {
                objNypfFTf17 = new ZIMTdmA(strWhjgU, bcoboemnl, null, 1);
                a9wpCYS.IlzY9q(objNypfFTf17);
            }
            SupportA05t2pmh_673af7.HyZdy(a9wpCYS, (Support_340a26) objNypfFTf17, strWhjgU);
            Object objNypfFTf18 = a9wpCYS.NypfFTf();
            if (objNypfFTf18 == obj3) {
                objNypfFTf18 = SupportA05t2pmh_c9af92.j8bBm6Bc();
                a9wpCYS.IlzY9q(objNypfFTf18);
            }
            final SupportEtxmi_4a4f7d ku1ncc8j = (SupportEtxmi_4a4f7d) objNypfFTf18;
            Object objNypfFTf19 = a9wpCYS.NypfFTf();
            if (objNypfFTf19 == obj3) {
                objNypfFTf19 = new YI9iFzkso(ku1ncc8j, null, 3);
                a9wpCYS.IlzY9q(objNypfFTf19);
            }
            SupportA05t2pmh_673af7.DeqBrqJkz(str, set, (Support_340a26) objNypfFTf19, a9wpCYS);
            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                SupportAawjf6fh_a5fdc0 mnRVUi = (SupportAawjf6fh_a5fdc0) it.next();
                arrayList5.add(new I4m96r(mnRVUi.l844Z(), mnRVUi.LyrUgTu));
                it = it;
                bcoboemnl = bcoboemnl;
            }
            final Support_d4d68a bcoboemnl9 = bcoboemnl;
            HashSet hashSetABtCvv = lEaEuxc.ABtCvv(arrayList5, (Set) bcoboemnl9.getValue());
            ArrayList arrayList6 = new ArrayList();
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Iterator it3 = it2;
                if (hashSetABtCvv.contains(((SupportAawjf6fh_a5fdc0) next).l844Z())) {
                    arrayList6.add(next);
                }
                it2 = it3;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(arrayList6, 10)), 16));
            int size2 = arrayList6.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj6 = arrayList6.get(i6);
                int i7 = i6 + 1;
                SupportAawjf6fh_a5fdc0 mnRVUi2 = (SupportAawjf6fh_a5fdc0) obj6;
                int i8 = size2;
                SupportEquals_80e020 yluyeVarLjzdkTaiR = L8WylxF6.LjzdkTaiR(mnRVUi2.l844Z(), zoc2E.f6rOkeW(set.contains(mnRVUi2.l844Z()) ? whjgU(map5, dlg4i7, map4, set5, set6, hZG6iE11, mnRVUi2.l844Z()) + 24 : 24.0f));
                linkedHashMap.put(yluyeVarLjzdkTaiR.ezDzCv6(), yluyeVarLjzdkTaiR.ul9uLJUM());
                map5 = map2;
                size2 = i8;
                i6 = i7;
            }
            final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int i9 = 0;
            float fUl9uLJUM2 = 0.0f;
            for (int size3 = arrayList6.size(); i9 < size3; size3 = size3) {
                Object obj7 = arrayList6.get(i9);
                i9++;
                SupportAawjf6fh_a5fdc0 mnRVUi3 = (SupportAawjf6fh_a5fdc0) obj7;
                linkedHashMap2.put(mnRVUi3.l844Z(), zoc2E.f6rOkeW(fUl9uLJUM2));
                fUl9uLJUM2 += ((zoc2E) P70L5.EdgpIq(mnRVUi3.l844Z(), linkedHashMap)).ul9uLJUM();
            }
            final Support_d4d68a bcoboemnlNxY6Wnl19 = SupportA05t2pmh_c9af92.nxY6Wnl(linkedHashMap2, a9wpCYS);
            WeakHashMap weakHashMap = DVH0zZ.v1apS;
            final float fVqSO4Lt = merbN6e.VqSO4Lt(a9wpCYS) + new pEIzG(SidGeT8.LyrUgTu(a9wpCYS).l844Z, (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO)).f6rOkeW();
            final float f2 = f + fVqSO4Lt;
            a9wpCYS.rinpGNjq6(-371325444);
            int size4 = arrayList6.size();
            int i10 = 0;
            while (i10 < size4) {
                Object obj8 = arrayList6.get(i10);
                i10++;
                fUl9uLJUM = ((zoc2E) P70L5.EdgpIq(((SupportAawjf6fh_a5fdc0) obj8).l844Z(), linkedHashMap)).ul9uLJUM() + fUl9uLJUM;
            }
            zoc2E zoc2eF6rOkeW = zoc2E.f6rOkeW(fUl9uLJUM + f2);
            zoc2E zoc2eF6rOkeW2 = zoc2E.f6rOkeW(((RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.ezDzCv6())).A05T2PMh(260000.0f));
            if (zoc2eF6rOkeW.compareTo(zoc2eF6rOkeW2) > 0) {
                zoc2eF6rOkeW = zoc2eF6rOkeW2;
            }
            final float fUl9uLJUM3 = zoc2eF6rOkeW.ul9uLJUM();
            a9wpCYS.O6GpiiET();
            final Support_d4d68a bcoboemnlNxY6Wnl20 = SupportA05t2pmh_c9af92.nxY6Wnl(arrayList6, a9wpCYS);
            Support_d4d68a bcoboemnlNxY6Wnl21 = SupportA05t2pmh_c9af92.nxY6Wnl(linkedHashMap, a9wpCYS);
            final RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.ezDzCv6());
            boolean zHFMOOd6dn2 = a9wpCYS.HFMOOd6dn((String) bcoboemnl4.getValue()) | a9wpCYS.HFMOOd6dn(list3);
            Object objNypfFTf20 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn2 || objNypfFTf20 == obj3) {
                String str4 = (String) bcoboemnl4.getValue();
                if (str4 != null) {
                    ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                    Iterator it4 = list3.iterator();
                    while (it4.hasNext()) {
                        ArrayList arrayList8 = arrayList6;
                        SupportAawjf6fh_a5fdc0 mnRVUi4 = (SupportAawjf6fh_a5fdc0) it4.next();
                        arrayList7.add(new I4m96r(mnRVUi4.l844Z(), mnRVUi4.LyrUgTu));
                        bcoboemnlNxY6Wnl21 = bcoboemnlNxY6Wnl21;
                        it4 = it4;
                        arrayList6 = arrayList8;
                    }
                    arrayList2 = arrayList6;
                    bcoboemnl2 = bcoboemnlNxY6Wnl21;
                    objNypfFTf = lEaEuxc.NypfFTf(str4, arrayList7);
                } else {
                    arrayList2 = arrayList6;
                    bcoboemnl2 = bcoboemnlNxY6Wnl21;
                    objNypfFTf = null;
                }
                if (objNypfFTf == null) {
                    objNypfFTf = u3kug;
                }
                a9wpCYS.IlzY9q(objNypfFTf);
                objNypfFTf20 = objNypfFTf;
            } else {
                arrayList2 = arrayList6;
                bcoboemnl2 = bcoboemnlNxY6Wnl21;
            }
            final Support_d4d68a bcoboemnlNxY6Wnl22 = SupportA05t2pmh_c9af92.nxY6Wnl((Set) objNypfFTf20, a9wpCYS);
            boolean z4 = z || !list2.isEmpty();
            final Float fValueOf = (z4 || str == null || (zoc2e = (zoc2E) linkedHashMap2.get(str)) == null) ? null : Float.valueOf(rIs4oPKOG.JYycKj(zoc2e.ul9uLJUM()));
            Object objNypfFTf21 = a9wpCYS.NypfFTf();
            if (objNypfFTf21 == obj3) {
                objNypfFTf21 = SupportA05t2pmh_c9af92.Nz1TwXGk(Float.valueOf(60.0f));
                a9wpCYS.IlzY9q(objNypfFTf21);
            }
            final Support_d4d68a bcoboemnl10 = (Support_d4d68a) objNypfFTf21;
            Object objNypfFTf22 = a9wpCYS.NypfFTf();
            if (objNypfFTf22 == obj3) {
                objNypfFTf22 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNypfFTf22);
            }
            final Support_d4d68a bcoboemnl11 = (Support_d4d68a) objNypfFTf22;
            Float fValueOf2 = Float.valueOf(ul9uLJUM(bcoboemnl10));
            Object objNypfFTf23 = a9wpCYS.NypfFTf();
            if (objNypfFTf23 == obj3) {
                objNypfFTf23 = new CzVczO4a0(bcoboemnl11, null, 1);
                a9wpCYS.IlzY9q(objNypfFTf23);
            }
            SupportA05t2pmh_673af7.HyZdy(a9wpCYS, (Support_340a26) objNypfFTf23, fValueOf2);
            Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(xxxbs8, 1.0f);
            SupportUgssdblux_75f6ef v5wTnZ = SupportAawjf6fh_53f22f.f6rOkeW;
            final boolean z5 = z4;
            final Support_d4d68a bcoboemnl12 = bcoboemnl2;
            SupportA05t2pmh_3b707e.f6rOkeW(androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(xxxbs8UgSSdblux, SupportAawjf6fh_53f22f.ADIKda(), SupportA05t2pmh_a6ff8b.l844Z), null, ViewClickListener_5f63a4.ABtCvv(-151124281, new GDlMcAC() { // from class: WzpfXCJ
                /* JADX WARN: Code duplicated, block: B:102:0x03c0  */
                /* JADX WARN: Code duplicated, block: B:108:0x03f9  */
                /* JADX WARN: Code duplicated, block: B:111:0x0438 A[LOOP:13: B:109:0x042f->B:111:0x0438, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:116:0x046b  */
                /* JADX WARN: Code duplicated, block: B:119:0x047e  */
                /* JADX WARN: Code duplicated, block: B:121:0x0481  */
                /* JADX WARN: Code duplicated, block: B:128:0x04ab  */
                /* JADX WARN: Code duplicated, block: B:131:0x04f0 A[LOOP:12: B:129:0x04ea->B:131:0x04f0, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:138:0x053a  */
                /* JADX WARN: Code duplicated, block: B:141:0x059c A[LOOP:10: B:139:0x0593->B:141:0x059c, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:145:0x05de A[LOOP:11: B:143:0x05d8->B:145:0x05de, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:150:0x0624  */
                /* JADX WARN: Code duplicated, block: B:153:0x065d  */
                /* JADX WARN: Code duplicated, block: B:155:0x0674  */
                /* JADX WARN: Code duplicated, block: B:157:0x0680  */
                /* JADX WARN: Code duplicated, block: B:161:0x0696  */
                /* JADX WARN: Code duplicated, block: B:166:0x06b5  */
                /* JADX WARN: Code duplicated, block: B:170:0x06cb  */
                /* JADX WARN: Code duplicated, block: B:176:0x06e4  */
                /* JADX WARN: Code duplicated, block: B:179:0x06fb  */
                /* JADX WARN: Code duplicated, block: B:208:0x07ef  */
                /* JADX WARN: Code duplicated, block: B:217:0x0891  */
                /* JADX WARN: Code duplicated, block: B:218:0x0895  */
                /* JADX WARN: Code duplicated, block: B:223:0x08b0  */
                /* JADX WARN: Code duplicated, block: B:229:0x0909  */
                /* JADX WARN: Code duplicated, block: B:232:0x0951  */
                /* JADX WARN: Code duplicated, block: B:233:0x0955  */
                /* JADX WARN: Code duplicated, block: B:238:0x0970  */
                /* JADX WARN: Code duplicated, block: B:241:0x09a4  */
                /* JADX WARN: Code duplicated, block: B:242:0x09a8  */
                /* JADX WARN: Code duplicated, block: B:247:0x09c3  */
                /* JADX WARN: Code duplicated, block: B:251:0x09ed  */
                /* JADX WARN: Code duplicated, block: B:257:0x0a6c  */
                /* JADX WARN: Code duplicated, block: B:260:0x0aa2  */
                /* JADX WARN: Code duplicated, block: B:261:0x0aae  */
                /* JADX WARN: Code duplicated, block: B:264:0x0acc  */
                /* JADX WARN: Code duplicated, block: B:265:0x0ad7  */
                /* JADX WARN: Code duplicated, block: B:271:0x0b09  */
                /* JADX WARN: Code duplicated, block: B:277:0x0b3b  */
                /* JADX WARN: Code duplicated, block: B:283:0x0b96  */
                /* JADX WARN: Code duplicated, block: B:286:0x0bd8  */
                /* JADX WARN: Code duplicated, block: B:287:0x0bdc  */
                /* JADX WARN: Code duplicated, block: B:292:0x0bf7  */
                /* JADX WARN: Code duplicated, block: B:295:0x0c2b  */
                /* JADX WARN: Code duplicated, block: B:296:0x0c2f  */
                /* JADX WARN: Code duplicated, block: B:301:0x0c4a  */
                /* JADX WARN: Code duplicated, block: B:307:0x0c7c  */
                /* JADX WARN: Code duplicated, block: B:311:0x0caf  */
                /* JADX WARN: Code duplicated, block: B:314:0x0cd6  */
                /* JADX WARN: Code duplicated, block: B:315:0x0cda  */
                /* JADX WARN: Code duplicated, block: B:320:0x0cf5  */
                /* JADX WARN: Code duplicated, block: B:324:0x0d24 A[LOOP:1: B:322:0x0d0d->B:324:0x0d24, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:327:0x0ec9  */
                /* JADX WARN: Code duplicated, block: B:329:0x0ed3  */
                /* JADX WARN: Code duplicated, block: B:332:0x0f40  */
                /* JADX WARN: Code duplicated, block: B:333:0x0f44  */
                /* JADX WARN: Code duplicated, block: B:338:0x0f5f  */
                /* JADX WARN: Code duplicated, block: B:341:0x0f8f  */
                /* JADX WARN: Code duplicated, block: B:342:0x0f93  */
                /* JADX WARN: Code duplicated, block: B:347:0x0fae  */
                /* JADX WARN: Code duplicated, block: B:350:0x0fc5 A[LOOP:2: B:349:0x0fc3->B:350:0x0fc5, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:353:0x10e0  */
                /* JADX WARN: Code duplicated, block: B:354:0x10e4  */
                /* JADX WARN: Code duplicated, block: B:359:0x10ff  */
                /* JADX WARN: Code duplicated, block: B:362:0x113f  */
                /* JADX WARN: Code duplicated, block: B:365:0x1144  */
                /* JADX WARN: Code duplicated, block: B:366:0x1152  */
                /* JADX WARN: Code duplicated, block: B:370:0x11ac  */
                /* JADX WARN: Code duplicated, block: B:371:0x11b0  */
                /* JADX WARN: Code duplicated, block: B:374:0x11bd  */
                /* JADX WARN: Code duplicated, block: B:376:0x11cb  */
                /* JADX WARN: Code duplicated, block: B:379:0x11e2 A[LOOP:3: B:378:0x11e0->B:379:0x11e2, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:382:0x123b  */
                /* JADX WARN: Code duplicated, block: B:385:0x127a A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:386:0x127c  */
                /* JADX WARN: Code duplicated, block: B:388:0x129b  */
                /* JADX WARN: Code duplicated, block: B:390:0x12a1  */
                /* JADX WARN: Code duplicated, block: B:396:0x0484 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:397:0x0e97 A[EDGE_INSN: B:397:0x0e97->B:325:0x0e97 BREAK  A[LOOP:1: B:322:0x0d0d->B:324:0x0d24], SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:400:0x06a9 A[EDGE_INSN: B:400:0x06a9->B:164:0x06a9 BREAK  A[LOOP:4: B:158:0x068e->B:401:?, LOOP_LABEL: LOOP:4: B:158:0x068e->B:401:?], SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:401:? A[LOOP:4: B:158:0x068e->B:401:?, LOOP_END, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:402:? A[LOOP:5: B:159:0x0690->B:402:?, LOOP_END, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:403:0x06de A[EDGE_INSN: B:403:0x06de->B:173:0x06de BREAK  A[LOOP:6: B:167:0x06c3->B:404:?, LOOP_LABEL: LOOP:6: B:167:0x06c3->B:404:?], SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:404:? A[LOOP:6: B:167:0x06c3->B:404:?, LOOP_END, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:405:? A[LOOP:7: B:168:0x06c5->B:405:?, LOOP_END, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:406:0x081d A[EDGE_INSN: B:406:0x081d->B:210:0x081d BREAK  A[LOOP:8: B:177:0x06f1->B:209:0x0803], SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:415:0x0452 A[EDGE_INSN: B:415:0x0452->B:112:0x0452 BREAK  A[LOOP:13: B:109:0x042f->B:111:0x0438], SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:81:0x0337  */
                /* JADX WARN: Code duplicated, block: B:83:0x033b  */
                /* JADX WARN: Code duplicated, block: B:89:0x0356  */
                /* JADX WARN: Code duplicated, block: B:92:0x038a  */
                /* JADX WARN: Code duplicated, block: B:93:0x0394  */
                /* JADX WARN: Code duplicated, block: B:96:0x03a0  */
                /* JADX WARN: Code duplicated, block: B:99:0x03b1  */
                @Override // p000.GDlMcAC
                public final Object whjgU(Object obj9, Object obj10, Object obj11) throws Throwable {
                    Support_d4d68a bcoboemnl13;
                    SupportAdikda_b88db5 j7erpf5;
                    SupportAdikda_b88db5 j7erpf6;
                    Boolean bool;
                    Object qHyWBnem;
                    RIs4oPKOG rIs4oPKOG2;
                    Support_d4d68a bcoboemnl14;
                    SupportAdikda_b88db5 j7erpf7;
                    Support_d4d68a bcoboemnl15;
                    Support_d4d68a bcoboemnl16;
                    Support_d4d68a bcoboemnl17;
                    Support_d4d68a bcoboemnl18;
                    List[] listArr7;
                    Support_d4d68a bcoboemnl19;
                    Support_d4d68a bcoboemnl20;
                    RIs4oPKOG rIs4oPKOG3;
                    Object aatgqb5;
                    boolean[] zArr3;
                    SupportEzdzcv6_de577c i54hsdt;
                    Support_d4d68a bcoboemnl21;
                    SupportAdikda_b88db5 j7erpf8;
                    rDGEZzxE rdgezzxe;
                    SupportAdikda_b88db5 j7erpf9;
                    Support_d4d68a bcoboemnl22;
                    Support_d4d68a bcoboemnl23;
                    Support_d4d68a bcoboemnl24;
                    Long lValueOf;
                    List[] listArr8;
                    float f3;
                    Support_d4d68a bcoboemnlNxY6Wnl23;
                    Support_d4d68a bcoboemnl25;
                    float fUl9uLJUM4;
                    float f4;
                    boolean zUl9uLJUM;
                    SupportAdikda_b88db5 j7erpf10;
                    Object objNypfFTf24;
                    final float fJYycKj;
                    float fLyrUgTu;
                    float fJYycKj2;
                    float fYjE2wtb2;
                    Object objNypfFTf25;
                    Object obj12;
                    final Support_d4d68a bcoboemnl26;
                    Object objNypfFTf26;
                    Support_d4d68a bcoboemnl27;
                    Object objNypfFTf27;
                    umLoksz umloksz;
                    Object objNypfFTf28;
                    Support_d4d68a bcoboemnl28;
                    float f5;
                    Support_d4d68a bcoboemnl29;
                    int i11;
                    boolean zL844Z;
                    Object objNypfFTf29;
                    float f6;
                    k9aSAXlAz k9asaxlaz;
                    ArrayList arrayList9;
                    Iterator it5;
                    vga4y9f vga4y9fVar;
                    List list4;
                    ArrayList arrayList10;
                    List list5;
                    Iterator it6;
                    float f7;
                    List listBZnQgG;
                    boolean zHFMOOd6dn3;
                    k9aSAXlAz k9asaxlaz2;
                    LinkedHashMap linkedHashMap3;
                    Iterator it7;
                    List list6;
                    Object obj13;
                    final Map map6;
                    boolean zHFMOOd6dn4;
                    Object objNypfFTf30;
                    k9aSAXlAz k9asaxlaz3;
                    k9aSAXlAz k9asaxlaz4;
                    int iTbvUv;
                    SupportF6rokew_c7bf0d vflyhM;
                    ArrayList arrayList11;
                    Iterator it8;
                    LinkedHashMap linkedHashMap4;
                    Iterator it9;
                    int i12;
                    final wfZqu wfzqu;
                    int i13;
                    boolean zL844Z2;
                    Object objNypfFTf31;
                    Support_7dc2da oeH2scV0n7;
                    Support_420b48 de0c1i;
                    int size5;
                    Set set7;
                    SupportEtxmi_4a4f7d ku1ncc8j2;
                    LinkedHashMap linkedHashMap5;
                    Map map7;
                    Support_c5689e dlg4i11;
                    Map map8;
                    Set set8;
                    Set set9;
                    Support_340a26 hZG6iE17;
                    l3YuaMdA6 l3yuamda6;
                    long jLongValue;
                    long j2;
                    l3YuaMdA6 l3yuamda7;
                    long jLongValue2;
                    long j3;
                    HashMap map9;
                    Iterator it10;
                    zoc2E zoc2e2;
                    l3YuaMdA6 l3yuamda8;
                    Set set10;
                    final Support_420b48 de0c1i2;
                    LinkedHashMap linkedHashMap6;
                    SupportF6rokew_c7bf0d vflyhM2;
                    Map map10;
                    Support_c5689e dlg4i12;
                    Map map11;
                    Set set11;
                    Set set12;
                    Support_340a26 hZG6iE18;
                    NjgezOm njgezOm;
                    String str5;
                    HashMap map12;
                    zoc2E zoc2e3;
                    zoc2E zoc2eF6rOkeW3;
                    K77fg k77fg;
                    SupportF6rokew_26d7e9 ag92vGOx1;
                    NjgezOm njgezOm2;
                    Support_d4d68a bcoboemnl30;
                    Support_d4d68a bcoboemnl31;
                    Set set13;
                    int iHashCode;
                    KJ6awnFR5 kJ6awnFR5QVd7WzeM;
                    B4nhmkOZi b4nhmkOZiPCMOplmOO;
                    Support_c5689e dlg4i13;
                    boolean zHFMOOd6dn5;
                    Object objNypfFTf32;
                    List list7;
                    float f8;
                    Support_7dc2da oeH2scV0n8;
                    int i14;
                    int iHashCode2;
                    KJ6awnFR5 kJ6awnFR5F6rOkeW;
                    B4nhmkOZi b4nhmkOZiADIKda;
                    int iHashCode3;
                    KJ6awnFR5 kJ6awnFR5F6rOkeW2;
                    B4nhmkOZi b4nhmkOZiADIKda2;
                    boolean zUl9uLJUM2;
                    Object objNypfFTf33;
                    final Support_7dc2da oeH2scV0n9;
                    final Support_7dc2da oeH2scV0n10;
                    final Support_7dc2da oeH2scV0n11;
                    boolean zHFMOOd6dn6;
                    Object objNypfFTf34;
                    Object objNypfFTf35;
                    int i15;
                    Object objNypfFTf36;
                    SupportAdikda_b88db5 j7erpf11;
                    boolean zHFMOOd6dn7;
                    Object objNypfFTf37;
                    Support_7dc2da oeH2scV0n12;
                    Support_d4d68a bcoboemnl32;
                    Support_d4d68a bcoboemnl33;
                    Support_7dc2da oeH2scV0n13;
                    SupportAdikda_b88db5 j7erpf12;
                    SupportTostring_a86e5b rHta768t;
                    Support_d4d68a bcoboemnl34;
                    boolean zHFMOOd6dn8;
                    SupportEzdzcv6_de577c i54hsdt2;
                    Object objNypfFTf38;
                    int i16;
                    Support_7dc2da oeH2scV0n14;
                    Support_d4d68a bcoboemnl35;
                    Support_c5689e dlg4i14;
                    boolean zHFMOOd6dn9;
                    Object objNypfFTf39;
                    long j4;
                    Support_7dc2da oeH2scV0n15;
                    int i17;
                    int iHashCode4;
                    KJ6awnFR5 kJ6awnFR5F6rOkeW3;
                    B4nhmkOZi b4nhmkOZiADIKda3;
                    int iHashCode5;
                    KJ6awnFR5 kJ6awnFR5F6rOkeW4;
                    B4nhmkOZi b4nhmkOZiADIKda4;
                    boolean zUl9uLJUM3;
                    Object objNypfFTf40;
                    float f9;
                    float f10;
                    float f11;
                    float f12;
                    boolean zUl9uLJUM4;
                    Object objNypfFTf41;
                    int iHashCode6;
                    KJ6awnFR5 kJ6awnFR5F6rOkeW5;
                    B4nhmkOZi b4nhmkOZiADIKda5;
                    ArrayList arrayList12;
                    int size6;
                    dJrprtRJ djrprtrj;
                    int i18;
                    SupportUhkhm3qdn_117c78 a9wpCYS2;
                    List list8;
                    float f13;
                    Support_d4d68a bcoboemnl36;
                    Support_7dc2da oeH2scV0n16;
                    Support_d4d68a bcoboemnl37;
                    Support_d4d68a bcoboemnl38;
                    Support_d4d68a bcoboemnl39;
                    Support_d4d68a bcoboemnl40;
                    Support_d4d68a bcoboemnl41;
                    ArrayList arrayList13;
                    ss1 ss1Var;
                    Support_d4d68a bcoboemnl42;
                    Support_d4d68a bcoboemnl43;
                    Support_340a26 hZG6iE19;
                    List list9;
                    Support_d4d68a bcoboemnl44;
                    float f14;
                    Support_d4d68a bcoboemnl45;
                    SupportEzdzcv6_de577c i54hsdt3;
                    final Support_420b48 de0c1i3;
                    RIs4oPKOG rIs4oPKOG4;
                    Map map13;
                    Set set14;
                    Support_d4d68a bcoboemnl46;
                    SupportAdikda_b88db5 j7erpf13;
                    float f15;
                    float f16;
                    Suki_930144 bJ6if9D7;
                    dJrprtRJ djrprtrj2;
                    int iHashCode7;
                    KJ6awnFR5 kJ6awnFR5QVd7WzeM2;
                    B4nhmkOZi b4nhmkOZiADIKda6;
                    int iHashCode8;
                    KJ6awnFR5 kJ6awnFR5F6rOkeW6;
                    B4nhmkOZi b4nhmkOZiADIKda7;
                    int size7;
                    int i19;
                    SupportUhkhm3qdn_117c78 a9wpCYS3;
                    final int i20;
                    Support_d4d68a bcoboemnl47;
                    RIs4oPKOG rIs4oPKOG5;
                    Support_d4d68a bcoboemnl48;
                    Support_d4d68a bcoboemnl49;
                    Support_d4d68a bcoboemnl50;
                    Set set15;
                    Support_d4d68a bcoboemnl51;
                    final float f17;
                    final Support_7dc2da oeH2scV0n17;
                    LinkedHashMap linkedHashMap7;
                    int iHashCode9;
                    KJ6awnFR5 kJ6awnFR5QVd7WzeM3;
                    B4nhmkOZi b4nhmkOZiADIKda8;
                    boolean zHFMOOd6dn10;
                    Object objNypfFTf42;
                    ss1 ss1Var2;
                    WzpfXCJ wzpfXCJ;
                    Support_d4d68a bcoboemnl52;
                    Support_d4d68a bcoboemnl53;
                    Support_d4d68a bcoboemnl54;
                    int iHashCode10;
                    KJ6awnFR5 kJ6awnFR5F6rOkeW7;
                    B4nhmkOZi b4nhmkOZiADIKda9;
                    int size8;
                    int i21;
                    SupportUhkhm3qdn_117c78 a9wpCYS4;
                    ss1 ss1Var3;
                    Object objNypfFTf43;
                    final Support_7dc2da oeH2scV0n18;
                    boolean zHFMOOd6dn11;
                    Object objNypfFTf44;
                    String str6;
                    WzpfXCJ wzpfXCJ2 = this;
                    iPX7E8r ipx7e8r = (iPX7E8r) obj9;
                    SupportUhkhm3qdn_117c78 a9wpCYS5 = (SupportUhkhm3qdn_117c78) obj10;
                    int iIntValue = ((Integer) obj11).intValue();
                    dJrprtRJ djrprtrj3 = SupportA05t2pmh_dab2b6.QVd7WzeM;
                    ipx7e8r.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= a9wpCYS5.HFMOOd6dn(ipx7e8r) ? 4 : 2;
                    }
                    boolean zEdgpIq = a9wpCYS5.EdgpIq(iIntValue & 1, (iIntValue & 19) != 18);
                    SupportTostring_a86e5b rHta768t2 = SupportTostring_a86e5b.f6rOkeW;
                    if (!zEdgpIq) {
                        a9wpCYS5.VIhQS3();
                        return rHta768t2;
                    }
                    SupportEzdzcv6_de577c i54hsdtQVd7WzeM = SupportAawjf6fh_8b5e3d.QVd7WzeM(a9wpCYS5);
                    Object objNypfFTf45 = a9wpCYS5.NypfFTf();
                    ss1 ss1Var4 = Support_67dc41.f6rOkeW;
                    if (objNypfFTf45 == ss1Var4) {
                        objNypfFTf45 = SupportAawjf6fh_c3b515.Nz1TwXGk(0.0f);
                        a9wpCYS5.IlzY9q(objNypfFTf45);
                    }
                    SupportAdikda_b88db5 j7erpf14 = (SupportAdikda_b88db5) objNypfFTf45;
                    Object objNypfFTf46 = a9wpCYS5.NypfFTf();
                    if (objNypfFTf46 == ss1Var4) {
                        objNypfFTf46 = SupportAawjf6fh_c3b515.Nz1TwXGk(0.0f);
                        a9wpCYS5.IlzY9q(objNypfFTf46);
                    }
                    SupportAdikda_b88db5 j7erpf15 = (SupportAdikda_b88db5) objNypfFTf46;
                    Float fValueOf3 = Float.valueOf(SupportAawjf6fh_221c58.QVd7WzeM(j7erpf15));
                    Object objNypfFTf47 = a9wpCYS5.NypfFTf();
                    Support_205ba0 skjdi2 = null;
                    if (objNypfFTf47 == ss1Var4) {
                        objNypfFTf47 = new Suki_2aa27b(j7erpf15, j7erpf14, skjdi2, 22);
                        a9wpCYS5.IlzY9q(objNypfFTf47);
                    }
                    SupportA05t2pmh_673af7.HyZdy(a9wpCYS5, (Support_340a26) objNypfFTf47, fValueOf3);
                    Boolean boolValueOf = Boolean.valueOf(z5);
                    boolean zHFMOOd6dn12 = a9wpCYS5.HFMOOd6dn(i54hsdtQVd7WzeM);
                    Float f18 = fValueOf;
                    boolean zHFMOOd6dn13 = zHFMOOd6dn12 | a9wpCYS5.HFMOOd6dn(f18);
                    Object objNypfFTf48 = a9wpCYS5.NypfFTf();
                    Support_d4d68a bcoboemnl55 = bcoboemnl4;
                    if (zHFMOOd6dn13 || objNypfFTf48 == ss1Var4) {
                        bcoboemnl13 = bcoboemnl55;
                        j7erpf5 = j7erpf15;
                        qenqFZ4 qenqfz4 = new qenqFZ4(f18, i54hsdtQVd7WzeM, bcoboemnl13, j7erpf14, j7erpf5, (Support_205ba0) null, 7);
                        j7erpf6 = j7erpf14;
                        a9wpCYS5.IlzY9q(qenqfz4);
                        objNypfFTf48 = qenqfz4;
                    } else {
                        j7erpf6 = j7erpf14;
                        bcoboemnl13 = bcoboemnl55;
                        j7erpf5 = j7erpf15;
                    }
                    String str7 = str;
                    SupportA05t2pmh_673af7.nxY6Wnl(str7, boolValueOf, f18, (Support_340a26) objNypfFTf48, a9wpCYS5);
                    Object objNypfFTf49 = a9wpCYS5.NypfFTf();
                    if (objNypfFTf49 == ss1Var4) {
                        objNypfFTf49 = FnJjO.AAWjF6fH(0);
                        a9wpCYS5.IlzY9q(objNypfFTf49);
                    }
                    rDGEZzxE rdgezzxe2 = (rDGEZzxE) objNypfFTf49;
                    boolean z6 = ((String) bcoboemnl13.getValue()) != null;
                    RIs4oPKOG rIs4oPKOG6 = rIs4oPKOG;
                    float fJYycKj3 = rIs4oPKOG6.JYycKj(f2);
                    float fJYycKj4 = rIs4oPKOG6.JYycKj(fVqSO4Lt);
                    Support_d4d68a bcoboemnlNxY6Wnl24 = SupportA05t2pmh_c9af92.nxY6Wnl(Float.valueOf(fJYycKj3), a9wpCYS5);
                    Support_d4d68a bcoboemnlNxY6Wnl25 = SupportA05t2pmh_c9af92.nxY6Wnl(Float.valueOf(fJYycKj4), a9wpCYS5);
                    Support_d4d68a bcoboemnlNxY6Wnl26 = SupportA05t2pmh_c9af92.nxY6Wnl(oeH2scV0n6, a9wpCYS5);
                    Boolean boolValueOf2 = Boolean.valueOf(z6);
                    boolean zPCMOplmOO = a9wpCYS5.pCMOplmOO(z6) | a9wpCYS5.HFMOOd6dn(rIs4oPKOG6) | a9wpCYS5.HFMOOd6dn(bcoboemnlNxY6Wnl26) | a9wpCYS5.HFMOOd6dn(bcoboemnlNxY6Wnl25) | a9wpCYS5.HFMOOd6dn(bcoboemnlNxY6Wnl24) | a9wpCYS5.HFMOOd6dn(i54hsdtQVd7WzeM);
                    Support_d4d68a bcoboemnl56 = bcoboemnlNxY6Wnl;
                    boolean zHFMOOd6dn14 = zPCMOplmOO | a9wpCYS5.HFMOOd6dn(bcoboemnl56);
                    List[] listArr9 = listArr6;
                    boolean zADIKda2 = zHFMOOd6dn14 | a9wpCYS5.ADIKda(listArr9);
                    Support_d4d68a bcoboemnl57 = bcoboemnlNxY6Wnl20;
                    boolean zHFMOOd6dn15 = zADIKda2 | a9wpCYS5.HFMOOd6dn(bcoboemnl57);
                    Support_d4d68a bcoboemnl58 = bcoboemnl12;
                    boolean zHFMOOd6dn16 = zHFMOOd6dn15 | a9wpCYS5.HFMOOd6dn(bcoboemnl58);
                    Support_d4d68a bcoboemnl59 = bcoboemnlNxY6Wnl7;
                    boolean zHFMOOd6dn17 = zHFMOOd6dn16 | a9wpCYS5.HFMOOd6dn(bcoboemnl59);
                    Object objNypfFTf50 = a9wpCYS5.NypfFTf();
                    String str8 = str7;
                    Support_d4d68a bcoboemnl60 = bcoboemnl6;
                    SupportAdikda_b88db5 j7erpf16 = j7erpf3;
                    Support_d4d68a bcoboemnl61 = bcoboemnl5;
                    if (zHFMOOd6dn17 || objNypfFTf50 == ss1Var4) {
                        bool = boolValueOf2;
                        SupportAdikda_b88db5 j7erpf17 = j7erpf6;
                        SupportAdikda_b88db5 j7erpf18 = j7erpf5;
                        qHyWBnem = new QHyWBnem(z6, rIs4oPKOG6, bcoboemnl13, bcoboemnl60, j7erpf16, bcoboemnlNxY6Wnl26, bcoboemnlNxY6Wnl25, bcoboemnlNxY6Wnl24, rdgezzxe2, bcoboemnl61, i54hsdtQVd7WzeM, j7erpf17, j7erpf18, listArr9, bcoboemnl56, bcoboemnl57, bcoboemnl58, bcoboemnl59, null);
                        rIs4oPKOG2 = rIs4oPKOG6;
                        bcoboemnl14 = bcoboemnl60;
                        j7erpf7 = j7erpf16;
                        bcoboemnl15 = bcoboemnlNxY6Wnl26;
                        bcoboemnl16 = bcoboemnlNxY6Wnl25;
                        bcoboemnl17 = bcoboemnlNxY6Wnl24;
                        bcoboemnl18 = bcoboemnl61;
                        i54hsdtQVd7WzeM = i54hsdtQVd7WzeM;
                        j7erpf5 = j7erpf18;
                        listArr7 = listArr9;
                        bcoboemnl19 = bcoboemnl56;
                        bcoboemnl20 = bcoboemnl59;
                        j7erpf6 = j7erpf17;
                        a9wpCYS5.IlzY9q(qHyWBnem);
                    } else {
                        qHyWBnem = objNypfFTf50;
                        bool = boolValueOf2;
                        bcoboemnl18 = bcoboemnl61;
                        rIs4oPKOG2 = rIs4oPKOG6;
                        bcoboemnl17 = bcoboemnlNxY6Wnl24;
                        j7erpf7 = j7erpf16;
                        bcoboemnl14 = bcoboemnl60;
                        bcoboemnl20 = bcoboemnl59;
                        bcoboemnl19 = bcoboemnl56;
                        listArr7 = listArr9;
                        bcoboemnl16 = bcoboemnlNxY6Wnl25;
                        bcoboemnl15 = bcoboemnlNxY6Wnl26;
                    }
                    SupportA05t2pmh_673af7.HyZdy(a9wpCYS5, (Support_340a26) qHyWBnem, bool);
                    Support_d4d68a bcoboemnl62 = bcoboemnl3;
                    boolean z7 = ((String) bcoboemnl62.getValue()) != null;
                    Boolean boolValueOf3 = Boolean.valueOf(z7);
                    boolean zPCMOplmOO2 = a9wpCYS5.pCMOplmOO(z7) | a9wpCYS5.HFMOOd6dn(rIs4oPKOG2);
                    Support_d4d68a bcoboemnl63 = bcoboemnl19;
                    boolean[] zArr4 = zArr2;
                    boolean zADIKda3 = zPCMOplmOO2 | a9wpCYS5.ADIKda(zArr4) | a9wpCYS5.HFMOOd6dn(bcoboemnl15) | a9wpCYS5.HFMOOd6dn(bcoboemnl16) | a9wpCYS5.HFMOOd6dn(bcoboemnl17) | a9wpCYS5.HFMOOd6dn(i54hsdtQVd7WzeM);
                    Support_d4d68a bcoboemnl64 = bcoboemnl17;
                    String[] strArr3 = strArr2;
                    boolean zADIKda4 = zADIKda3 | a9wpCYS5.ADIKda(strArr3);
                    String[] strArr4 = strArr3;
                    List[] listArr10 = listArr2;
                    boolean zADIKda5 = zADIKda4 | a9wpCYS5.ADIKda(listArr10) | a9wpCYS5.HFMOOd6dn(r29);
                    List[] listArr11 = listArr10;
                    Support_d4d68a bcoboemnl65 = bcoboemnlNxY6Wnl18;
                    boolean zHFMOOd6dn18 = zADIKda5 | a9wpCYS5.HFMOOd6dn(bcoboemnl65) | a9wpCYS5.HFMOOd6dn(r30);
                    Object objNypfFTf51 = a9wpCYS5.NypfFTf();
                    Support_d4d68a bcoboemnl66 = bcoboemnl16;
                    SupportAdikda_b88db5 j7erpf19 = j7erpf;
                    if (zHFMOOd6dn18 || objNypfFTf51 == ss1Var4) {
                        SupportEzdzcv6_de577c i54hsdt4 = i54hsdtQVd7WzeM;
                        rIs4oPKOG3 = rIs4oPKOG2;
                        SupportAdikda_b88db5 j7erpf20 = j7erpf6;
                        aatgqb5 = new aaTGqb5(z7, rIs4oPKOG3, zArr4, i54hsdt4, bcoboemnl62, j7erpf19, bcoboemnl15, bcoboemnl66, bcoboemnl64, rdgezzxe2, j7erpf20, j7erpf5, r29, r30, strArr4, listArr11, bcoboemnl65, null);
                        zArr3 = zArr4;
                        i54hsdt = i54hsdt4;
                        bcoboemnl21 = bcoboemnl62;
                        j7erpf8 = j7erpf19;
                        rdgezzxe = rdgezzxe2;
                        j7erpf9 = j7erpf20;
                        bcoboemnl22 = bcoboemnl65;
                        bcoboemnl23 = r29;
                        bcoboemnl24 = r30;
                        a9wpCYS5.IlzY9q(aatgqb5);
                    } else {
                        aatgqb5 = objNypfFTf51;
                        j7erpf8 = j7erpf19;
                        zArr3 = zArr4;
                        i54hsdt = i54hsdtQVd7WzeM;
                        bcoboemnl22 = bcoboemnl65;
                        rdgezzxe = rdgezzxe2;
                        bcoboemnl21 = bcoboemnl62;
                        j7erpf9 = j7erpf6;
                        bcoboemnl23 = bcoboemnl57;
                        bcoboemnl24 = bcoboemnl58;
                        rIs4oPKOG3 = rIs4oPKOG2;
                    }
                    SupportA05t2pmh_673af7.HyZdy(a9wpCYS5, (Support_340a26) aatgqb5, boolValueOf3);
                    SupportF6rokew_c7bf0d vflyhMKYyJL6z = HQZUzW.kYyJL6z(a9wpCYS5);
                    float fEzDzCv6 = ipx7e8r.ezDzCv6() / 2.0f;
                    Iterator it11 = list3.iterator();
                    if (it11.hasNext()) {
                        lValueOf = Long.valueOf(((SupportAawjf6fh_a5fdc0) it11.next()).ADIKda());
                        while (it11.hasNext()) {
                            Long lValueOf2 = Long.valueOf(((SupportAawjf6fh_a5fdc0) it11.next()).ADIKda());
                            if (lValueOf.compareTo(lValueOf2) < 0) {
                                lValueOf = lValueOf2;
                            }
                        }
                    } else {
                        lValueOf = null;
                    }
                    long jLongValue3 = lValueOf != null ? lValueOf.longValue() : 0L;
                    long j5 = j;
                    long jMax = Math.max(j5, jLongValue3);
                    float fF6rOkeW = rIs4oPKOG3.f6rOkeW();
                    if (jMax > 0 && fF6rOkeW > 0.0f) {
                        listArr8 = listArr7;
                        float f19 = (200000.0f / fF6rOkeW) / (jMax / 1000.0f);
                        if (f19 <= 400.0f) {
                            f3 = f19;
                        }
                        bcoboemnlNxY6Wnl23 = SupportA05t2pmh_c9af92.nxY6Wnl(Float.valueOf(f3), a9wpCYS5);
                        bcoboemnl25 = bcoboemnl10;
                        fUl9uLJUM4 = SupportAawjf6fh_221c58.ul9uLJUM(bcoboemnl25);
                        if (fUl9uLJUM4 > f3) {
                            f4 = f3;
                        } else {
                            f4 = fUl9uLJUM4;
                        }
                        Float fValueOf4 = Float.valueOf(f3);
                        zUl9uLJUM = a9wpCYS5.ul9uLJUM(f3);
                        j7erpf10 = j7erpf9;
                        objNypfFTf24 = a9wpCYS5.NypfFTf();
                        if (zUl9uLJUM || objNypfFTf24 == ss1Var4) {
                            objNypfFTf24 = new f65mcqRT(f3, bcoboemnl25, null, 2);
                            a9wpCYS5.IlzY9q(objNypfFTf24);
                        }
                        SupportA05t2pmh_673af7.HyZdy(a9wpCYS5, (Support_340a26) objNypfFTf24, fValueOf4);
                        fJYycKj = rIs4oPKOG3.JYycKj(f4);
                        fLyrUgTu = SupportAawjf6fh_221c58.LyrUgTu(jMax, f4);
                        float fWZgCypW = SupportAawjf6fh_221c58.wZgCypW(jMax, fJYycKj);
                        fJYycKj2 = rIs4oPKOG3.JYycKj(fEzDzCv6);
                        float f20 = fJYycKj2 * 2.0f;
                        fYjE2wtb2 = p54LN8d.YjE2wtb2(fWZgCypW - f20, 0.0f) / 2.0f;
                        objNypfFTf25 = a9wpCYS5.NypfFTf();
                        if (objNypfFTf25 == ss1Var4) {
                            obj12 = null;
                            objNypfFTf25 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                            a9wpCYS5.IlzY9q(objNypfFTf25);
                        } else {
                            obj12 = null;
                        }
                        bcoboemnl26 = (Support_d4d68a) objNypfFTf25;
                        objNypfFTf26 = a9wpCYS5.NypfFTf();
                        if (objNypfFTf26 == ss1Var4) {
                            objNypfFTf26 = SupportA05t2pmh_c9af92.Nz1TwXGk(obj12);
                            a9wpCYS5.IlzY9q(objNypfFTf26);
                        }
                        bcoboemnl27 = (Support_d4d68a) objNypfFTf26;
                        objNypfFTf27 = a9wpCYS5.NypfFTf();
                        if (objNypfFTf27 == ss1Var4) {
                            objNypfFTf27 = SupportA05t2pmh_673af7.bZnQgG(a9wpCYS5);
                            a9wpCYS5.IlzY9q(objNypfFTf27);
                        }
                        umloksz = (umLoksz) objNypfFTf27;
                        objNypfFTf28 = a9wpCYS5.NypfFTf();
                        if (objNypfFTf28 == ss1Var4) {
                            objNypfFTf28 = SupportA05t2pmh_c9af92.Nz1TwXGk(Float.valueOf(0.0f));
                            a9wpCYS5.IlzY9q(objNypfFTf28);
                        }
                        bcoboemnl28 = (Support_d4d68a) objNypfFTf28;
                        f5 = f20;
                        bcoboemnl29 = bcoboemnl25;
                        i11 = (int) (j5 / 1000);
                        zL844Z = a9wpCYS5.l844Z(i11) | a9wpCYS5.HFMOOd6dn(vflyhMKYyJL6z);
                        objNypfFTf29 = a9wpCYS5.NypfFTf();
                        f6 = f4;
                        if (zL844Z || objNypfFTf29 == ss1Var4) {
                            k9asaxlaz = new k9aSAXlAz(SupportAawjf6fh_53f22f.yzolvGg(), SupportBecsufue_41d3a8.kYyJL6z(8), SupportEquals_1a8804.yzolvGg, null, null, null, 0L, 0, 0L, null, 16777208);
                            yLL1s yll1s = new yLL1s(0, i11);
                            arrayList9 = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
                            it5 = yll1s.iterator();
                            while (true) {
                                vga4y9fVar = (vga4y9f) it5;
                                if (!vga4y9fVar.hasNext()) {
                                    break;
                                }
                                arrayList9.add(SupportF6rokew_c7bf0d.f6rOkeW(vflyhMKYyJL6z, String.valueOf(vga4y9fVar.nextInt()), k9asaxlaz, 0L, 1020));
                            }
                            a9wpCYS5.IlzY9q(arrayList9);
                            objNypfFTf29 = arrayList9;
                        }
                        list4 = (List) objNypfFTf29;
                        arrayList10 = new ArrayList();
                        list5 = list;
                        it6 = list5.iterator();
                        while (it6.hasNext()) {
                            float f21 = f5;
                            str6 = ((xG1gGP) it6.next()).whjgU;
                            if (SupportA05t2pmh_43dce3.M2b6zB(str6)) {
                                str6 = null;
                            }
                            if (str6 != null) {
                                arrayList10.add(str6);
                            }
                            f5 = f21;
                        }
                        f7 = f5;
                        listBZnQgG = BVWVeKmIb.bZnQgG(arrayList10);
                        zHFMOOd6dn3 = a9wpCYS5.HFMOOd6dn(listBZnQgG) | a9wpCYS5.HFMOOd6dn(r16);
                        Object objNypfFTf52 = a9wpCYS5.NypfFTf();
                        if (!zHFMOOd6dn3 || objNypfFTf52 == ss1Var4) {
                            long jADIKda = SupportAawjf6fh_53f22f.ADIKda();
                            long jKYyJL6z = SupportBecsufue_41d3a8.kYyJL6z(8);
                            SupportEquals_1a8804 zSYDwg6 = SupportEquals_1a8804.AAWjF6fH;
                            k9asaxlaz2 = new k9aSAXlAz(jADIKda, jKYyJL6z, SupportA05t2pmh_bd99de.UhKhm3qDn(), null, null, null, 0L, 0, 0L, null, 16777208);
                            linkedHashMap3 = new LinkedHashMap(p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(listBZnQgG, 10)), 16));
                            it7 = listBZnQgG.iterator();
                            while (it7.hasNext()) {
                                Object next2 = it7.next();
                                linkedHashMap3.put(next2, SupportF6rokew_c7bf0d.f6rOkeW(vflyhMKYyJL6z, (String) next2, k9asaxlaz2, 0L, 1020));
                                it7 = it7;
                                list4 = list4;
                            }
                            list6 = list4;
                            a9wpCYS5.IlzY9q(linkedHashMap3);
                            obj13 = linkedHashMap3;
                        } else {
                            list6 = list4;
                            obj13 = objNypfFTf52;
                        }
                        map6 = (Map) obj13;
                        zHFMOOd6dn4 = a9wpCYS5.HFMOOd6dn(listBZnQgG) | a9wpCYS5.HFMOOd6dn(r16) | a9wpCYS5.HFMOOd6dn(rIs4oPKOG3);
                        objNypfFTf30 = a9wpCYS5.NypfFTf();
                        if (!zHFMOOd6dn4 || objNypfFTf30 == ss1Var4) {
                            k9asaxlaz3 = new k9aSAXlAz(SupportAawjf6fh_53f22f.ADIKda(), SupportBecsufue_41d3a8.kYyJL6z(9), SupportEquals_1a8804.wZgCypW, null, null, null, 0L, 0, 0L, null, 16777208);
                            k9asaxlaz4 = new k9aSAXlAz(SupportAawjf6fh_53f22f.ADIKda(), SupportBecsufue_41d3a8.kYyJL6z(9), SupportA05t2pmh_bd99de.UhKhm3qDn(), null, null, null, 0L, 0, 0L, null, 16777208);
                            iTbvUv = rIs4oPKOG3.tbvUv(110.0f);
                            vflyhM = r16;
                            nAWvZYE nawvzye = new nAWvZYE('0', '9');
                            arrayList11 = new ArrayList(vughN.nRQYckxJL(nawvzye, 10));
                            it8 = nawvzye.iterator();
                            while (((OO6ss) it8).hasNext()) {
                                arrayList11.add(SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, String.valueOf(((Pmd0mgK) it8).f6rOkeW()), k9asaxlaz3, 0L, 1020));
                            }
                            QM13DLl5f qM13DLl5fF6rOkeW = SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, ":", k9asaxlaz3, 0L, 1020);
                            linkedHashMap4 = new LinkedHashMap(p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(listBZnQgG, 10)), 16));
                            it9 = listBZnQgG.iterator();
                            while (it9.hasNext()) {
                                Object next3 = it9.next();
                                linkedHashMap4.put(next3, SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, (String) next3, k9asaxlaz4, WbezOwy.whjgU(0, iTbvUv, 0, 13), 968));
                                it9 = it9;
                                i11 = i11;
                            }
                            i12 = i11;
                            wfZqu wfzqu2 = new wfZqu(arrayList11, qM13DLl5fF6rOkeW, linkedHashMap4);
                            a9wpCYS5.IlzY9q(wfzqu2);
                            objNypfFTf30 = wfzqu2;
                        } else {
                            vflyhM = vflyhMKYyJL6z;
                            i12 = i11;
                        }
                        wfzqu = (wfZqu) objNypfFTf30;
                        boolean zHFMOOd6dn19 = a9wpCYS5.HFMOOd6dn(list5);
                        i13 = i;
                        zL844Z2 = zHFMOOd6dn19 | a9wpCYS5.l844Z(i13);
                        objNypfFTf31 = a9wpCYS5.NypfFTf();
                        oeH2scV0n7 = oeH2scV0n;
                        if (zL844Z2 || objNypfFTf31 == ss1Var4) {
                            objNypfFTf31 = SupportA05t2pmh_c9af92.rj2oTU(new tnOsXP9a(i13, oeH2scV0n7, list5, 0));
                            a9wpCYS5.IlzY9q(objNypfFTf31);
                        }
                        de0c1i = (Support_420b48) objNypfFTf31;
                        SupportEtxmi_4a4f7d ku1ncc8j3 = ku1ncc8j;
                        size5 = ku1ncc8j3.size();
                        set7 = set;
                        ku1ncc8j2 = ku1ncc8j3;
                        linkedHashMap5 = linkedHashMap2;
                        map7 = map2;
                        dlg4i11 = dlg4i7;
                        map8 = map4;
                        set8 = set5;
                        set9 = set6;
                        hZG6iE17 = hZG6iE11;
                        if (size5 < 2) {
                            set10 = set7;
                            de0c1i2 = de0c1i;
                            linkedHashMap6 = linkedHashMap5;
                            vflyhM2 = vflyhM;
                            map10 = map7;
                            dlg4i12 = dlg4i11;
                            map11 = map8;
                            set11 = set8;
                            set12 = set9;
                            hZG6iE18 = hZG6iE17;
                            njgezOm = null;
                        } else {
                            l3yuamda6 = (l3YuaMdA6) ku1ncc8j2.iterator();
                            if (l3yuamda6.hasNext()) {
                                NetworkCallback_dd8298.yzolvGg();
                                return null;
                            }
                            jLongValue = ((Number) ((ghIqyIBc) l3yuamda6.next()).QVd7WzeM).longValue();
                            loop4: while (true) {
                                j2 = jLongValue;
                                while (true) {
                                    if (l3yuamda6.hasNext()) {
                                        break loop4;
                                    }
                                    jLongValue = ((Number) ((ghIqyIBc) l3yuamda6.next()).QVd7WzeM).longValue();
                                    if (j2 > jLongValue) {
                                    }
                                }
                            }
                            l3yuamda7 = (l3YuaMdA6) ku1ncc8j2.iterator();
                            if (l3yuamda7.hasNext()) {
                                NetworkCallback_dd8298.yzolvGg();
                                return null;
                            }
                            jLongValue2 = ((Number) ((ghIqyIBc) l3yuamda7.next()).QVd7WzeM).longValue();
                            loop6: while (true) {
                                j3 = jLongValue2;
                                while (true) {
                                    if (l3yuamda7.hasNext()) {
                                        break loop6;
                                    }
                                    jLongValue2 = ((Number) ((ghIqyIBc) l3yuamda7.next()).QVd7WzeM).longValue();
                                    if (j3 < jLongValue2) {
                                    }
                                }
                            }
                            if (j3 <= j2) {
                                set10 = set7;
                                de0c1i2 = de0c1i;
                                linkedHashMap6 = linkedHashMap5;
                                vflyhM2 = vflyhM;
                                map10 = map7;
                                dlg4i12 = dlg4i11;
                                map11 = map8;
                                set11 = set8;
                                set12 = set9;
                                hZG6iE18 = hZG6iE17;
                            } else {
                                map9 = new HashMap();
                                it10 = ku1ncc8j2.iterator();
                                zoc2e2 = null;
                                zoc2E zoc2e4 = null;
                                while (true) {
                                    l3yuamda8 = (l3YuaMdA6) it10;
                                    if (l3yuamda8.hasNext()) {
                                        break;
                                    }
                                    ghIqyIBc ghiqyibc = (ghIqyIBc) l3yuamda8.next();
                                    Iterator it12 = it10;
                                    str5 = (String) ghiqyibc.f6rOkeW();
                                    Support_420b48 de0c1i4 = de0c1i;
                                    String str9 = (String) ghiqyibc.whjgU();
                                    if (set7.contains(str5) || (zoc2e3 = (zoc2E) linkedHashMap5.get(str5)) == null) {
                                        map12 = map9;
                                        set7 = set7;
                                        linkedHashMap5 = linkedHashMap5;
                                        vflyhM = vflyhM;
                                        map7 = map7;
                                        dlg4i11 = dlg4i11;
                                        map8 = map8;
                                        set8 = set8;
                                        set9 = set9;
                                        hZG6iE17 = hZG6iE17;
                                    } else {
                                        float fUl9uLJUM5 = zoc2e3.ul9uLJUM();
                                        Object obj14 = map9.get(str5);
                                        if (obj14 == null) {
                                            ArrayList arrayListEzDzCv6 = SupportAawjf6fh_221c58.ezDzCv6(map7, dlg4i11, map8, set8, set9, hZG6iE17, str5);
                                            map9.put(str5, arrayListEzDzCv6);
                                            obj14 = arrayListEzDzCv6;
                                        }
                                        Iterator it13 = ((List) obj14).iterator();
                                        int i22 = 0;
                                        while (true) {
                                            if (!it13.hasNext()) {
                                                map12 = map9;
                                                i22 = -1;
                                                break;
                                            }
                                            map12 = map9;
                                            if (NetworkCallback_011370.efpUr(((DYomg81R) it13.next()).whjgU, str9)) {
                                                break;
                                            }
                                            i22++;
                                            map9 = map12;
                                        }
                                        if (i22 >= 0) {
                                            float f22 = fUl9uLJUM5 + 24.0f + (i22 * 24);
                                            zoc2E zoc2eF6rOkeW4 = zoc2e2 != null ? zoc2E.f6rOkeW(zoc2E.f6rOkeW(((zoc2E) SupportA05t2pmh_a7e81a.BeCsUfuE(zoc2E.f6rOkeW(zoc2e2.ul9uLJUM()), zoc2E.f6rOkeW(f22))).ul9uLJUM()).ul9uLJUM()) : zoc2E.f6rOkeW(f22);
                                            if (zoc2e4 != null) {
                                                zoc2E zoc2eF6rOkeW5 = zoc2E.f6rOkeW(zoc2e4.ul9uLJUM());
                                                zoc2E zoc2eF6rOkeW6 = zoc2E.f6rOkeW(f22 + 24.0f);
                                                if (zoc2eF6rOkeW5.compareTo(zoc2eF6rOkeW6) < 0) {
                                                    zoc2eF6rOkeW5 = zoc2eF6rOkeW6;
                                                }
                                                zoc2eF6rOkeW3 = zoc2E.f6rOkeW(zoc2E.f6rOkeW(zoc2eF6rOkeW5.ul9uLJUM()).ul9uLJUM());
                                            } else {
                                                zoc2eF6rOkeW3 = zoc2E.f6rOkeW(f22 + 24.0f);
                                            }
                                            zoc2e4 = zoc2eF6rOkeW3;
                                            zoc2e2 = zoc2eF6rOkeW4;
                                        }
                                    }
                                    set9 = set9;
                                    hZG6iE17 = hZG6iE17;
                                    it10 = it12;
                                    map9 = map12;
                                    set7 = set7;
                                    de0c1i = de0c1i4;
                                    map7 = map7;
                                    dlg4i11 = dlg4i11;
                                    map8 = map8;
                                    set8 = set8;
                                    linkedHashMap5 = linkedHashMap5;
                                    vflyhM = vflyhM;
                                }
                                set10 = set7;
                                de0c1i2 = de0c1i;
                                linkedHashMap6 = linkedHashMap5;
                                vflyhM2 = vflyhM;
                                map10 = map7;
                                dlg4i12 = dlg4i11;
                                map11 = map8;
                                set11 = set8;
                                set12 = set9;
                                hZG6iE18 = hZG6iE17;
                                if (zoc2e2 == null && zoc2e4 != null) {
                                    njgezOm = new NjgezOm(j2, j3, zoc2e2.ul9uLJUM(), zoc2e4.ul9uLJUM());
                                }
                            }
                            njgezOm = null;
                        }
                        Support_d4d68a bcoboemnlNxY6Wnl27 = SupportA05t2pmh_c9af92.nxY6Wnl(njgezOm, a9wpCYS5);
                        Support_d4d68a bcoboemnlWZgCypW = SupportA05t2pmh_c9af92.wZgCypW(JEwy4wf6.f6rOkeW(), a9wpCYS5);
                        k77fg = (K77fg) a9wpCYS5.QVd7WzeM(RyRPy.ETXmI);
                        ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
                        njgezOm2 = njgezOm;
                        Support_1d9714 xxxbs8L844Z = Suki_32756f.l844Z(ag92vGOx1);
                        bcoboemnl30 = bcoboemnlNxY6Wnl27;
                        bcoboemnl31 = bcoboemnlWZgCypW;
                        set13 = set12;
                        uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(NetworkCallback_011370.ezDzCv6, SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS5, 0);
                        iHashCode = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr = a9wpCYS5.efpUr();
                        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8L844Z);
                        kJ6awnFR5QVd7WzeM = H6OWkXZ5h.QVd7WzeM(Support_4c702f.whjgU, a9wpCYS5);
                        if (a9wpCYS5.JDp16()) {
                            a9wpCYS5.ETXmI(kJ6awnFR5QVd7WzeM);
                        } else {
                            a9wpCYS5.tbvUv();
                        }
                        b4nhmkOZiPCMOplmOO = H6OWkXZ5h.pCMOplmOO(a9wpCYS5, utzmxF6rOkeW, a9wpCYS5, sLvc5MhEfpUr);
                        if (a9wpCYS5.JDp16() || !NetworkCallback_011370.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(iHashCode))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS5, iHashCode, b4nhmkOZiPCMOplmOO);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH);
                        Support_1d9714 xxxbs8WhjgU = androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 20.0f), SupportAawjf6fh_53f22f.ADIKda(), SupportA05t2pmh_a6ff8b.l844Z);
                        Object[] objArr = {list5, Float.valueOf(SupportAawjf6fh_221c58.ul9uLJUM(bcoboemnl29)), Long.valueOf(j5)};
                        boolean zADIKda6 = a9wpCYS5.ADIKda(list5) | a9wpCYS5.ul9uLJUM(fJYycKj2) | a9wpCYS5.HFMOOd6dn(oeH2scV0n7) | a9wpCYS5.l844Z(i13) | a9wpCYS5.ul9uLJUM(fJYycKj);
                        dlg4i13 = dlg4i2;
                        zHFMOOd6dn5 = zADIKda6 | a9wpCYS5.HFMOOd6dn(dlg4i13);
                        objNypfFTf32 = a9wpCYS5.NypfFTf();
                        if (!zHFMOOd6dn5 || objNypfFTf32 == ss1Var4) {
                            objNypfFTf32 = new Dt9EQlL(dlg4i13, list5, fJYycKj, fJYycKj2, oeH2scV0n7, i13, bcoboemnl26);
                            list7 = list5;
                            f8 = fJYycKj2;
                            oeH2scV0n8 = oeH2scV0n7;
                            i14 = i13;
                            a9wpCYS5.IlzY9q(objNypfFTf32);
                        } else {
                            f8 = fJYycKj2;
                            oeH2scV0n8 = oeH2scV0n7;
                            i14 = i13;
                            list7 = list5;
                        }
                        Support_1d9714 xxxbs8EzDzCv6 = xSvDYbMr.ezDzCv6(xxxbs8WhjgU, objArr, (PointerInputEventHandler) objNypfFTf32);
                        Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                        iHashCode2 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr2 = a9wpCYS5.efpUr();
                        Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8EzDzCv6);
                        kJ6awnFR5F6rOkeW = SupportF6rokew_5c7f72.f6rOkeW();
                        a9wpCYS5.WfEYtijf();
                        if (a9wpCYS5.JDp16()) {
                            a9wpCYS5.ETXmI(kJ6awnFR5F6rOkeW);
                        } else {
                            a9wpCYS5.tbvUv();
                        }
                        b4nhmkOZiADIKda = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7vUl9uLJUM, a9wpCYS5, sLvc5MhEfpUr2);
                        if (a9wpCYS5.JDp16() || !NetworkCallback_011370.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(iHashCode2))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS5, iHashCode2, b4nhmkOZiADIKda);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH2);
                        Support_1d9714 xxxbs8U7AVZt5 = SupportA05t2pmh_8603db.u7AVZt5(Suki_32756f.l844Z(ag92vGOx1));
                        Support_2ada6a brWb7vUl9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                        iHashCode3 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr3 = a9wpCYS5.efpUr();
                        Support_1d9714 xxxbs8HnbcH3 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8U7AVZt5);
                        kJ6awnFR5F6rOkeW2 = SupportF6rokew_5c7f72.f6rOkeW();
                        a9wpCYS5.WfEYtijf();
                        if (a9wpCYS5.JDp16()) {
                            a9wpCYS5.ETXmI(kJ6awnFR5F6rOkeW2);
                        } else {
                            a9wpCYS5.tbvUv();
                        }
                        b4nhmkOZiADIKda2 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7vUl9uLJUM2, a9wpCYS5, sLvc5MhEfpUr3);
                        if (a9wpCYS5.JDp16() || !NetworkCallback_011370.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(iHashCode3))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode3, a9wpCYS5, iHashCode3, b4nhmkOZiADIKda2);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH3);
                        zUl9uLJUM2 = a9wpCYS5.ul9uLJUM(f8) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(fJYycKj) | a9wpCYS5.ul9uLJUM(fYjE2wtb2);
                        objNypfFTf33 = a9wpCYS5.NypfFTf();
                        if (zUl9uLJUM2 || objNypfFTf33 == ss1Var4) {
                            objNypfFTf33 = new Z7J1k(fYjE2wtb2, f8, fJYycKj, oeH2scV0n8, i14, bcoboemnl26, 1);
                            a9wpCYS5.IlzY9q(objNypfFTf33);
                        }
                        Support_1d9714 xxxbs8LyrUgTu = Suki_32756f.LyrUgTu(Suki_32756f.ezDzCv6(SupportEzdzcv6_eee0ac.AAWjF6fH(ag92vGOx1, (Support_c5689e) objNypfFTf33), 1.0f), fLyrUgTu);
                        oeH2scV0n9 = oeH2scV0n2;
                        boolean zHFMOOd6dn20 = a9wpCYS5.HFMOOd6dn(oeH2scV0n9) | a9wpCYS5.ul9uLJUM(fJYycKj);
                        oeH2scV0n10 = oeH2scV0n3;
                        boolean zHFMOOd6dn21 = zHFMOOd6dn20 | a9wpCYS5.HFMOOd6dn(oeH2scV0n10);
                        oeH2scV0n11 = oeH2scV0n4;
                        zHFMOOd6dn6 = zHFMOOd6dn21 | a9wpCYS5.HFMOOd6dn(oeH2scV0n11) | a9wpCYS5.l844Z(i14) | a9wpCYS5.l844Z(i12) | a9wpCYS5.ADIKda(list6) | a9wpCYS5.ADIKda(list7) | a9wpCYS5.HFMOOd6dn(de0c1i2) | a9wpCYS5.ADIKda(map6);
                        objNypfFTf34 = a9wpCYS5.NypfFTf();
                        if (zHFMOOd6dn6 || objNypfFTf34 == ss1Var4) {
                            final List list10 = list7;
                            final int i23 = i14;
                            final int i24 = i12;
                            final List list11 = list6;
                            objNypfFTf34 = new Support_c5689e() { // from class: lGdo9
                                /* JADX WARN: Code duplicated, block: B:73:0x03cc  */
                                @Override // support.Support_c5689e
                                public final Object invoke(Object obj15) {
                                    char c;
                                    float f23;
                                    float f24;
                                    float f25;
                                    float f26;
                                    float f27;
                                    float f28;
                                    xG1gGP xg1ggp;
                                    float f29;
                                    int i25;
                                    int i26;
                                    lGdo9 lgdo9 = this;
                                    Support_9a0988 gH189hEdB = (Support_9a0988) obj15;
                                    gH189hEdB.getClass();
                                    long j6 = 4294967295L;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                    List<SupportEtxmi_e99cb3> list12 = (List) oeH2scV0n9.f6rOkeW();
                                    boolean zIsEmpty = list12.isEmpty();
                                    float f30 = fJYycKj;
                                    float f31 = 3.0f;
                                    float f32 = 1000.0f;
                                    float f33 = 0.0f;
                                    if (!zIsEmpty) {
                                        float fJYycKj5 = gH189hEdB.JYycKj(3.0f);
                                        for (SupportEtxmi_e99cb3 wgml1v : list12) {
                                            float f34 = (wgml1v.ADIKda / f32) * f30;
                                            float f35 = (wgml1v.AAWjF6fH / f32) * f30;
                                            long jResolveSliderAccentComposeColor = ThemeColorManager.resolveSliderAccentComposeColor(SupportAawjf6fh_53f22f.LjzdkTaiR);
                                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f33)) & j6) | (((long) Float.floatToRawIntBits(f34)) << 32);
                                            float f36 = f35 - f34;
                                            if (f36 < 1.0f) {
                                                f36 = 1.0f;
                                            }
                                            Support_9a0988.IexGxNR(gH189hEdB, jResolveSliderAccentComposeColor, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f36)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj5)) & j6), 0.0f, null, 120);
                                            f31 = 3.0f;
                                            f32 = 1000.0f;
                                            f33 = 0.0f;
                                            j6 = j6;
                                        }
                                    }
                                    float f37 = f33;
                                    long j7 = j6;
                                    float f38 = f31;
                                    float f39 = f32;
                                    SupportEtxmi_e99cb3 wgml1v2 = (SupportEtxmi_e99cb3) oeH2scV0n10.f6rOkeW();
                                    if (wgml1v2 != null) {
                                        long j8 = wgml1v2.AAWjF6fH;
                                        float f40 = (wgml1v2.ADIKda / f39) * f30;
                                        float f41 = (j8 / f39) * f30;
                                        float f42 = f41 - f40;
                                        if (f42 < 1.0f) {
                                            f42 = 1.0f;
                                        }
                                        long jResolveSliderAccentComposeColor2 = ThemeColorManager.resolveSliderAccentComposeColor(SupportAawjf6fh_53f22f.LjzdkTaiR);
                                        f23 = f39;
                                        f24 = fIntBitsToFloat;
                                        c = 0;
                                        gH189hEdB = gH189hEdB;
                                        f25 = 2.0f;
                                        Support_9a0988.IexGxNR(gH189hEdB, SupportAawjf6fh_e30dd9.ezDzCv6(jResolveSliderAccentComposeColor2, 0.18f), (((long) Float.floatToRawIntBits(f37)) & j7) | (((long) Float.floatToRawIntBits(f40)) << 32), (((long) Float.floatToRawIntBits(f24)) & j7) | (((long) Float.floatToRawIntBits(f42)) << 32), 0.0f, null, 120);
                                        float fJYycKj6 = gH189hEdB.JYycKj(2.0f);
                                        Support_9a0988.IexGxNR(gH189hEdB, jResolveSliderAccentComposeColor2, (((long) Float.floatToRawIntBits(f37)) & j7) | (((long) Float.floatToRawIntBits(f40)) << 32), (((long) Float.floatToRawIntBits(f24)) & j7) | (((long) Float.floatToRawIntBits(fJYycKj6)) << 32), 0.0f, null, 120);
                                        Long l = (Long) oeH2scV0n11.f6rOkeW();
                                        Long l2 = (l == null || l.longValue() >= j8) ? null : l;
                                        if (l2 != null) {
                                            float fMax = Math.max(f40, (l2.longValue() / f23) * f30);
                                            long jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(SupportAawjf6fh_53f22f.JDp16, 0.22f);
                                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(f37)) & j7);
                                            float f43 = f41 - fMax;
                                            if (f43 < 1.0f) {
                                                f43 = 1.0f;
                                            }
                                            Support_9a0988.IexGxNR(gH189hEdB, jEzDzCv6, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f43)) << 32) | (((long) Float.floatToRawIntBits(f24)) & j7), 0.0f, null, 120);
                                        }
                                        Support_9a0988.IexGxNR(gH189hEdB, l2 != null ? SupportAawjf6fh_53f22f.JDp16 : jResolveSliderAccentComposeColor2, (((long) Float.floatToRawIntBits(f41 - fJYycKj6)) << 32) | (((long) Float.floatToRawIntBits(f37)) & j7), (((long) Float.floatToRawIntBits(fJYycKj6)) << 32) | (((long) Float.floatToRawIntBits(f24)) & j7), 0.0f, null, 120);
                                    } else {
                                        c = 0;
                                        f23 = f39;
                                        f24 = fIntBitsToFloat;
                                        f25 = 2.0f;
                                    }
                                    float f44 = f30;
                                    Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.rGxYDgGQl, (((long) Float.floatToRawIntBits(f37)) << 32) | (((long) Float.floatToRawIntBits(f24)) & j7), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f24)) & j7), 0.0f, 0, null, 0.0f, 504);
                                    int i27 = i23;
                                    int i28 = 1;
                                    float f45 = f44 / (i27 < 1 ? 1 : i27);
                                    int i29 = 0;
                                    boolean z8 = f45 >= f38;
                                    int i30 = i24;
                                    if (i30 >= 1 && i30 >= 0) {
                                        while (true) {
                                            float f46 = i29 * f44;
                                            int i31 = i28;
                                            int i32 = i29;
                                            int i33 = i27;
                                            Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.nxY6Wnl, (((long) Float.floatToRawIntBits(f46)) << 32) | (((long) Float.floatToRawIntBits(f24)) & j7), (((long) Float.floatToRawIntBits(f46)) << 32) | (((long) Float.floatToRawIntBits(f24 - gH189hEdB.JYycKj(6.0f))) & j7), 0.0f, 0, null, 0.0f, 504);
                                            QM13DLl5f qM13DLl5f = (QM13DLl5f) list11.get(i32);
                                            SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f, 0L, (((long) Float.floatToRawIntBits(f46 - (((int) (qM13DLl5f.ezDzCv6 >> 32)) / 2))) << 32) | (((long) Float.floatToRawIntBits(gH189hEdB.JYycKj(f25))) & j7), 0.0f, null, 0, 250);
                                            int i34 = i30;
                                            if (i32 >= i34) {
                                                f26 = f44;
                                                f27 = f25;
                                                f28 = 4.0f;
                                                i25 = i34;
                                            } else if (z8) {
                                                int i35 = i31;
                                                while (true) {
                                                    i26 = i33;
                                                    if (i35 >= i26) {
                                                        break;
                                                    }
                                                    float f47 = (i35 * f45) + f46;
                                                    int i36 = i34;
                                                    int i37 = i35;
                                                    i33 = i26;
                                                    Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.O6GpiiET, (((long) Float.floatToRawIntBits(f47)) << 32) | (((long) Float.floatToRawIntBits(f24)) & j7), (((long) Float.floatToRawIntBits(f47)) << 32) | (((long) Float.floatToRawIntBits(f24 - (i35 % (i26 / 2) == 0 ? gH189hEdB.JYycKj(4.0f) : gH189hEdB.JYycKj(2.5f)))) & j7), 0.0f, 0, null, 0.0f, 504);
                                                    i35 = i37 + 1;
                                                    i34 = i36;
                                                    f44 = f44;
                                                    f25 = f25;
                                                }
                                                i33 = i26;
                                                f26 = f44;
                                                f27 = f25;
                                                f28 = 4.0f;
                                                i25 = i34;
                                            } else {
                                                f26 = f44;
                                                f27 = f25;
                                                f28 = 4.0f;
                                                i25 = i34;
                                                float f48 = f26 / 4.0f;
                                                int i38 = i31;
                                                while (i38 < 4) {
                                                    float f49 = (i38 * f48) + f46;
                                                    Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.rj2oTU, (((long) Float.floatToRawIntBits(f49)) << 32) | (((long) Float.floatToRawIntBits(f24)) & j7), (((long) Float.floatToRawIntBits(f49)) << 32) | (((long) Float.floatToRawIntBits(f24 - gH189hEdB.JYycKj(f38))) & j7), 0.0f, 0, null, 0.0f, 504);
                                                    i38++;
                                                    f38 = 3.0f;
                                                }
                                            }
                                            if (i32 == i25) {
                                                break;
                                            }
                                            i29 = i32 + 1;
                                            i30 = i25;
                                            i28 = i31;
                                            f44 = f26;
                                            i27 = i33;
                                            f38 = 3.0f;
                                            f25 = f27;
                                        }
                                    } else {
                                        f26 = f44;
                                        f27 = f25;
                                        f28 = 4.0f;
                                    }
                                    List list13 = list10;
                                    if (!list13.isEmpty()) {
                                        List<xG1gGP> listPKfbhz1 = BVWVeKmIb.pKfbhz1(list13, new hmdnWs(3));
                                        long j9 = SupportAawjf6fh_53f22f.lfEweIeJ;
                                        float fJYycKj7 = gH189hEdB.JYycKj(f28);
                                        float fJYycKj8 = gH189hEdB.JYycKj(3.0f);
                                        float fJYycKj9 = (gH189hEdB.JYycKj(12.0f) / f27) - gH189hEdB.JYycKj(1.0f);
                                        xG1gGP xg1ggp2 = (xG1gGP) de0c1i2.getValue();
                                        for (xG1gGP xg1ggp3 : listPKfbhz1) {
                                            if (NetworkCallback_011370.efpUr(xg1ggp3, xg1ggp2)) {
                                                xg1ggp = xg1ggp2;
                                                f29 = f26;
                                            } else {
                                                QM13DLl5f qM13DLl5f2 = (QM13DLl5f) map6.get(xg1ggp3.whjgU);
                                                if (qM13DLl5f2 == null) {
                                                    xg1ggp = xg1ggp2;
                                                    f29 = f26;
                                                } else {
                                                    long j10 = qM13DLl5f2.ezDzCv6;
                                                    float f50 = f26;
                                                    float fEzDzCv7 = H6OWkXZ5h.ezDzCv6(xg1ggp3.f6rOkeW, f23, f50, fJYycKj9);
                                                    float f51 = (int) (j10 >> 32);
                                                    float fJYycKj10 = fJYycKj7 - gH189hEdB.JYycKj(f27);
                                                    float fJYycKj11 = gH189hEdB.JYycKj(f28) + ((int) (j10 & j7));
                                                    long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fEzDzCv7)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10)) & j7);
                                                    long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(fJYycKj11)) & j7) | (((long) Float.floatToRawIntBits((fJYycKj8 * 2.0f) + f51)) << 32);
                                                    float fJYycKj12 = gH189hEdB.JYycKj(2.0f);
                                                    long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(fJYycKj12)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj12)) & j7);
                                                    f29 = f50;
                                                    xg1ggp = xg1ggp2;
                                                    gH189hEdB = gH189hEdB;
                                                    Support_9a0988.u7AVZt5(gH189hEdB, j9, jFloatToRawIntBits3, jFloatToRawIntBits4, jFloatToRawIntBits5, null, 0.0f, 240);
                                                    Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.QVd7WzeM, (((long) Float.floatToRawIntBits(fEzDzCv7)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10)) & j7), (((long) Float.floatToRawIntBits(fEzDzCv7)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10 + fJYycKj11)) & j7), gH189hEdB.JYycKj(1.0f), 0, null, 0.0f, 496);
                                                    SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f2, 0L, (((long) Float.floatToRawIntBits(fEzDzCv7 + fJYycKj8)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj7)) & j7), 0.0f, null, 0, 250);
                                                }
                                            }
                                            fJYycKj9 = fJYycKj9;
                                            xg1ggp2 = xg1ggp;
                                            list13 = list13;
                                            f26 = f29;
                                            j9 = j9;
                                            f27 = 2.0f;
                                            f28 = 4.0f;
                                            f23 = 1000.0f;
                                            lgdo9 = this;
                                        }
                                    }
                                    List list14 = list13;
                                    float f52 = f26;
                                    if (!list14.isEmpty()) {
                                        long j11 = SupportAawjf6fh_53f22f.lfEweIeJ;
                                        Iterator it14 = list14.iterator();
                                        while (it14.hasNext()) {
                                            float f53 = (((xG1gGP) it14.next()).f6rOkeW / 1000.0f) * f52;
                                            long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(f53)) << 32) | (((long) Float.floatToRawIntBits(f37)) & j7);
                                            long jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits(f53)) << 32) | (((long) Float.floatToRawIntBits(f24)) & j7);
                                            float fJYycKj13 = gH189hEdB.JYycKj(1.5f);
                                            Support_9a0988 gH189hEdB2 = gH189hEdB;
                                            long j12 = j11;
                                            Support_9a0988.rGxYDgGQl(gH189hEdB2, j12, jFloatToRawIntBits6, jFloatToRawIntBits7, fJYycKj13, 0, null, 0.0f, 496);
                                            j11 = j12;
                                            float fJYycKj14 = gH189hEdB2.JYycKj(12.0f);
                                            float fJYycKj15 = gH189hEdB2.JYycKj(8.0f);
                                            SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
                                            float f54 = fJYycKj14 / 2.0f;
                                            oEaADF6rOkeW.AAWjF6fH(f53 - f54, f37);
                                            oEaADF6rOkeW.ADIKda(f54 + f53, f37);
                                            oEaADF6rOkeW.ADIKda(f53, fJYycKj15);
                                            oEaADF6rOkeW.UgSSdblux();
                                            Support_9a0988.vw9q9qHLp(gH189hEdB2, oEaADF6rOkeW, j11, 0.0f, null, 60);
                                            gH189hEdB = gH189hEdB2;
                                        }
                                    }
                                    return SupportTostring_a86e5b.f6rOkeW;
                                }
                            };
                            a9wpCYS5.IlzY9q(objNypfFTf34);
                        }
                        wUzRf.f6rOkeW(xxxbs8LyrUgTu, (Support_c5689e) objNypfFTf34, a9wpCYS5, 0);
                        a9wpCYS5.rGxYDgGQl();
                        a9wpCYS5.rGxYDgGQl();
                        Support_1d9714 xxxbs8UgSSdblux2 = Suki_32756f.UgSSdblux(new LayoutWeightElement(1.0f, true), 1.0f);
                        objNypfFTf35 = a9wpCYS5.NypfFTf();
                        if (objNypfFTf35 == ss1Var4) {
                            i15 = 4;
                            objNypfFTf35 = new fOPxr3O(rdgezzxe, 4);
                            a9wpCYS5.IlzY9q(objNypfFTf35);
                        } else {
                            i15 = 4;
                        }
                        TsukiUiKit.setTimelineViewportHeightPx(rdgezzxe.HFMOOd6dn());
                        SupportEzdzcv6_de577c i54hsdt5 = i54hsdt;
                        Support_1d9714 xxxbs8K9OlLG = SupportAawjf6fh_8b5e3d.K9OlLG(PickWhipManager.attachTimelineViewportModifier(androidx.compose.p003ui.layout.SupportEzdzcv6_eee0ac.l844Z(xxxbs8UgSSdblux2, (Support_c5689e) objNypfFTf35)), i54hsdt5);
                        objNypfFTf36 = a9wpCYS5.NypfFTf();
                        if (objNypfFTf36 == ss1Var4) {
                            j7erpf11 = j7erpf10;
                            objNypfFTf36 = new RqU3d4l(j7erpf11, i15);
                            a9wpCYS5.IlzY9q(objNypfFTf36);
                        } else {
                            j7erpf11 = j7erpf10;
                        }
                        Support_1d9714 xxxbs8AAWjF6fH = SupportEzdzcv6_eee0ac.AAWjF6fH(xxxbs8K9OlLG, (Support_c5689e) objNypfFTf36);
                        zHFMOOd6dn7 = a9wpCYS5.HFMOOd6dn(bcoboemnlNxY6Wnl23) | a9wpCYS5.ADIKda(umloksz) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8);
                        objNypfFTf37 = a9wpCYS5.NypfFTf();
                        oeH2scV0n12 = oeH2scV0n8;
                        bcoboemnl32 = bcoboemnl11;
                        if (!zHFMOOd6dn7 || objNypfFTf37 == ss1Var4) {
                            bcoboemnl33 = bcoboemnl32;
                            objNypfFTf37 = new OXLWpvpDx(bcoboemnl27, bcoboemnlNxY6Wnl23, bcoboemnl29, bcoboemnl33, umloksz, oeH2scV0n12, bcoboemnl26);
                            oeH2scV0n13 = oeH2scV0n12;
                            a9wpCYS5.IlzY9q(objNypfFTf37);
                        } else {
                            bcoboemnl33 = bcoboemnl32;
                            oeH2scV0n13 = oeH2scV0n12;
                        }
                        j7erpf12 = j7erpf11;
                        rHta768t = rHta768t2;
                        Support_1d9714 xxxbs8F6rOkeW = xSvDYbMr.f6rOkeW(xxxbs8AAWjF6fH, rHta768t, (PointerInputEventHandler) objNypfFTf37);
                        bcoboemnl34 = bcoboemnlNxY6Wnl16;
                        zHFMOOd6dn8 = a9wpCYS5.HFMOOd6dn(bcoboemnl34);
                        i54hsdt2 = i54hsdt5;
                        objNypfFTf38 = a9wpCYS5.NypfFTf();
                        if (zHFMOOd6dn8 || objNypfFTf38 == ss1Var4) {
                            objNypfFTf38 = new qV9PEI7(bcoboemnl34, 1);
                            a9wpCYS5.IlzY9q(objNypfFTf38);
                        }
                        Support_1d9714 xxxbs8F6rOkeW2 = xSvDYbMr.f6rOkeW(xxxbs8F6rOkeW, rHta768t, (PointerInputEventHandler) objNypfFTf38);
                        Long lValueOf3 = Long.valueOf(j5);
                        Float fValueOf5 = Float.valueOf(SupportAawjf6fh_221c58.ul9uLJUM(bcoboemnl29));
                        i16 = i14;
                        oeH2scV0n14 = oeH2scV0n13;
                        boolean zHFMOOd6dn22 = a9wpCYS5.HFMOOd6dn(oeH2scV0n13) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(r53) | a9wpCYS5.ADIKda(umloksz) | a9wpCYS5.UgSSdblux(j5);
                        bcoboemnl35 = bcoboemnl34;
                        dlg4i14 = dlg4i;
                        zHFMOOd6dn9 = zHFMOOd6dn22 | a9wpCYS5.HFMOOd6dn(dlg4i14);
                        objNypfFTf39 = a9wpCYS5.NypfFTf();
                        if (!zHFMOOd6dn9 || objNypfFTf39 == ss1Var4) {
                            j4 = j5;
                            objNypfFTf39 = new y7uCuVbb(bcoboemnl27, oeH2scV0n14, i16, bcoboemnl26, bcoboemnl28, r53, j4, umloksz, dlg4i14);
                            oeH2scV0n15 = oeH2scV0n14;
                            i17 = i16;
                            a9wpCYS5.IlzY9q(objNypfFTf39);
                        } else {
                            j4 = j5;
                            oeH2scV0n15 = oeH2scV0n14;
                            i17 = i16;
                        }
                        Support_1d9714 xxxbs8WhjgU2 = xSvDYbMr.whjgU(xxxbs8F6rOkeW2, lValueOf3, fValueOf5, (PointerInputEventHandler) objNypfFTf39);
                        Support_2ada6a brWb7vUl9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                        iHashCode4 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr4 = a9wpCYS5.efpUr();
                        Support_1d9714 xxxbs8HnbcH4 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8WhjgU2);
                        kJ6awnFR5F6rOkeW3 = SupportF6rokew_5c7f72.f6rOkeW();
                        a9wpCYS5.WfEYtijf();
                        if (a9wpCYS5.JDp16()) {
                            a9wpCYS5.ETXmI(kJ6awnFR5F6rOkeW3);
                        } else {
                            a9wpCYS5.tbvUv();
                        }
                        b4nhmkOZiADIKda3 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7vUl9uLJUM3, a9wpCYS5, sLvc5MhEfpUr4);
                        if (a9wpCYS5.JDp16() || !NetworkCallback_011370.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(iHashCode4))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode4, a9wpCYS5, iHashCode4, b4nhmkOZiADIKda3);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH4);
                        Support_1d9714 xxxbs8U7AVZt6 = SupportA05t2pmh_8603db.u7AVZt5(Suki_32756f.l844Z(ag92vGOx1));
                        Support_2ada6a brWb7vUl9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                        iHashCode5 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr5 = a9wpCYS5.efpUr();
                        Support_1d9714 xxxbs8HnbcH5 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8U7AVZt6);
                        kJ6awnFR5F6rOkeW4 = SupportF6rokew_5c7f72.f6rOkeW();
                        a9wpCYS5.WfEYtijf();
                        if (a9wpCYS5.JDp16()) {
                            a9wpCYS5.ETXmI(kJ6awnFR5F6rOkeW4);
                        } else {
                            a9wpCYS5.tbvUv();
                        }
                        b4nhmkOZiADIKda4 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7vUl9uLJUM4, a9wpCYS5, sLvc5MhEfpUr5);
                        if (a9wpCYS5.JDp16() || !NetworkCallback_011370.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(iHashCode5))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode5, a9wpCYS5, iHashCode5, b4nhmkOZiADIKda4);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH5);
                        zUl9uLJUM3 = a9wpCYS5.ul9uLJUM(f8) | a9wpCYS5.HFMOOd6dn(oeH2scV0n15) | a9wpCYS5.l844Z(i17) | a9wpCYS5.ul9uLJUM(r53) | a9wpCYS5.ul9uLJUM(fYjE2wtb2);
                        objNypfFTf40 = a9wpCYS5.NypfFTf();
                        if (!zUl9uLJUM3 || objNypfFTf40 == ss1Var4) {
                            f9 = f8;
                            f10 = r53;
                            f11 = fYjE2wtb2;
                            objNypfFTf40 = new Z7J1k(f11, f9, f10, oeH2scV0n15, i17, bcoboemnl26, 2);
                            a9wpCYS5.IlzY9q(objNypfFTf40);
                        } else {
                            f9 = f8;
                            f10 = fJYycKj;
                            f11 = fYjE2wtb2;
                        }
                        Support_1d9714 xxxbs8AAWjF6fH2 = SupportEzdzcv6_eee0ac.AAWjF6fH(ag92vGOx1, (Support_c5689e) objNypfFTf40);
                        boolean zUl9uLJUM5 = a9wpCYS5.ul9uLJUM(fLyrUgTu);
                        f12 = fUl9uLJUM3;
                        zUl9uLJUM4 = zUl9uLJUM5 | a9wpCYS5.ul9uLJUM(f12);
                        objNypfFTf41 = a9wpCYS5.NypfFTf();
                        if (zUl9uLJUM4 || objNypfFTf41 == ss1Var4) {
                            objNypfFTf41 = new XwVwXF(fLyrUgTu, f12);
                            a9wpCYS5.IlzY9q(objNypfFTf41);
                        }
                        Support_2ada6a brWb7v = (Support_2ada6a) objNypfFTf41;
                        iHashCode6 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr6 = a9wpCYS5.efpUr();
                        Support_1d9714 xxxbs8HnbcH6 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8AAWjF6fH2);
                        kJ6awnFR5F6rOkeW5 = SupportF6rokew_5c7f72.f6rOkeW();
                        a9wpCYS5.WfEYtijf();
                        if (a9wpCYS5.JDp16()) {
                            a9wpCYS5.ETXmI(kJ6awnFR5F6rOkeW5);
                        } else {
                            a9wpCYS5.tbvUv();
                        }
                        b4nhmkOZiADIKda5 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7v, a9wpCYS5, sLvc5MhEfpUr6);
                        if (a9wpCYS5.JDp16() || !NetworkCallback_011370.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(iHashCode6))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode6, a9wpCYS5, iHashCode6, b4nhmkOZiADIKda5);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH6);
                        a9wpCYS5.rinpGNjq6(91875092);
                        arrayList12 = arrayList2;
                        size6 = arrayList12.size();
                        djrprtrj = djrprtrj3;
                        i18 = 0;
                        a9wpCYS2 = a9wpCYS5;
                        while (true) {
                            list8 = list2;
                            f13 = f12;
                            bcoboemnl36 = bcoboemnl9;
                            oeH2scV0n16 = oeH2scV0n15;
                            bcoboemnl37 = bcoboemnlNxY6Wnl22;
                            bcoboemnl38 = bcoboemnlNxY6Wnl15;
                            bcoboemnl39 = bcoboemnlNxY6Wnl11;
                            bcoboemnl40 = bcoboemnlNxY6Wnl8;
                            bcoboemnl41 = bcoboemnlNxY6Wnl19;
                            if (i18 < size6) {
                                break;
                            }
                            int i25 = i18 + 1;
                            SupportAawjf6fh_a5fdc0 mnRVUi5 = (SupportAawjf6fh_a5fdc0) arrayList12.get(i18);
                            int i26 = size6;
                            a9wpCYS2.QsFrG(53368520, mnRVUi5.l844Z());
                            float f23 = f11;
                            ArrayList arrayList14 = arrayList12;
                            ss1 ss1Var5 = ss1Var4;
                            SupportF6rokew_26d7e9 ag92vGOx2 = ag92vGOx1;
                            Support_d4d68a bcoboemnl67 = bcoboemnl23;
                            List[] listArr12 = listArr8;
                            float f24 = f6;
                            Set set16 = set11;
                            int i27 = i17;
                            Support_d4d68a bcoboemnl68 = bcoboemnl24;
                            Support_d4d68a bcoboemnl69 = bcoboemnl63;
                            Set set17 = set10;
                            Support_d4d68a bcoboemnl70 = bcoboemnl35;
                            Support_d4d68a bcoboemnl71 = bcoboemnl31;
                            Set set18 = set13;
                            float f25 = fEzDzCv6;
                            SupportF6rokew_c7bf0d vflyhM3 = vflyhM2;
                            dJrprtRJ djrprtrj4 = djrprtrj;
                            RIs4oPKOG rIs4oPKOG7 = rIs4oPKOG3;
                            LinkedHashMap linkedHashMap8 = linkedHashMap6;
                            SupportUhkhm3qdn_117c78 a9wpCYS6 = a9wpCYS2;
                            Support_c5689e dlg4i15 = dlg4i12;
                            Map map14 = map11;
                            String str10 = str8;
                            SupportEtxmi_4a4f7d ku1ncc8j4 = ku1ncc8j2;
                            Support_d4d68a bcoboemnl72 = bcoboemnl13;
                            Support_d4d68a bcoboemnl73 = bcoboemnl29;
                            Support_d4d68a bcoboemnl74 = bcoboemnl33;
                            float f26 = f9;
                            Support_d4d68a bcoboemnl75 = bcoboemnl30;
                            float f27 = f7;
                            SupportTostring_a86e5b rHta768t3 = rHta768t;
                            Map map15 = map10;
                            float f28 = f10;
                            Support_d4d68a bcoboemnl76 = bcoboemnl18;
                            long j6 = j4;
                            SupportAawjf6fh_221c58.UgSSdblux(str10, list8, set17, bcoboemnl36, linkedHashMap8, bcoboemnl67, rIs4oPKOG7, bcoboemnl68, bcoboemnl37, map15, dlg4i15, map14, set16, set18, hZG6iE18, bcoboemnl72, bcoboemnl76, map3, str2, bcoboemnl38, bcoboemnl39, bcoboemnl40, bcoboemnl69, f28, bcoboemnlNxY6Wnl3, dlg4i4, bcoboemnlNxY6Wnl2, i27, bcoboemnlNxY6Wnl4, f24, bcoboemnl73, map, set2, bcoboemnlNxY6Wnl9, bcoboemnlNxY6Wnl10, bcoboemnlNxY6Wnl12, j6, bcoboemnlNxY6Wnl6, bcoboemnlNxY6Wnl5, bcoboemnl71, bcoboemnl74, f26, oeH2scV0n16, f27, bcoboemnl26, set3, set4, bcoboemnl70, dlg4i5, bcoboemnl75, bcoboemnl41, vflyhM3, ku1ncc8j4, f25, f23, i2, hZG6iE15, hZG6iE16, dlg4i8, dlg4i9, dlg4i6, hZG6iE13, hZG6iE14, bcoboemnlNxY6Wnl13, mnRVUi5, a9wpCYS6);
                            set10 = set17;
                            bcoboemnl24 = bcoboemnl68;
                            dlg4i12 = dlg4i15;
                            set11 = set16;
                            f10 = f28;
                            i17 = i27;
                            j4 = j6;
                            bcoboemnl35 = bcoboemnl70;
                            bcoboemnl30 = bcoboemnl75;
                            ku1ncc8j2 = ku1ncc8j4;
                            fEzDzCv6 = f25;
                            f11 = f23;
                            SupportUhkhm3qdn_117c78 a9wpCYS7 = a9wpCYS6;
                            linkedHashMap6 = linkedHashMap8;
                            bcoboemnl23 = bcoboemnl67;
                            f9 = f26;
                            bcoboemnl33 = bcoboemnl74;
                            bcoboemnl29 = bcoboemnl73;
                            a9wpCYS7.rj2oTU();
                            str8 = str10;
                            map11 = map14;
                            bcoboemnl13 = bcoboemnl72;
                            rIs4oPKOG3 = rIs4oPKOG7;
                            bcoboemnl18 = bcoboemnl76;
                            bcoboemnl63 = bcoboemnl69;
                            f6 = f24;
                            f7 = f27;
                            map10 = map15;
                            oeH2scV0n15 = oeH2scV0n16;
                            i54hsdt2 = i54hsdt2;
                            j7erpf12 = j7erpf12;
                            i18 = i25;
                            size6 = i26;
                            djrprtrj = djrprtrj4;
                            f12 = f13;
                            rHta768t = rHta768t3;
                            de0c1i2 = de0c1i2;
                            listArr8 = listArr12;
                            ss1Var4 = ss1Var5;
                            ag92vGOx1 = ag92vGOx2;
                            vflyhM2 = vflyhM3;
                            hZG6iE18 = hZG6iE18;
                            bcoboemnl31 = bcoboemnl71;
                            set13 = set18;
                            arrayList12 = arrayList14;
                            a9wpCYS2 = a9wpCYS7;
                        }
                        arrayList13 = arrayList12;
                        dJrprtRJ djrprtrj5 = djrprtrj;
                        ss1Var = ss1Var4;
                        bcoboemnl42 = bcoboemnl37;
                        SupportTostring_a86e5b rHta768t4 = rHta768t;
                        SupportF6rokew_26d7e9 ag92vGOx3 = ag92vGOx1;
                        bcoboemnl43 = bcoboemnl39;
                        hZG6iE19 = hZG6iE18;
                        list9 = list8;
                        List[] listArr13 = listArr8;
                        bcoboemnl44 = bcoboemnl13;
                        f14 = f6;
                        bcoboemnl45 = bcoboemnl63;
                        i54hsdt3 = i54hsdt2;
                        de0c1i3 = de0c1i2;
                        rIs4oPKOG4 = rIs4oPKOG3;
                        map13 = map10;
                        set14 = set13;
                        bcoboemnl46 = bcoboemnl36;
                        j7erpf13 = j7erpf12;
                        a9wpCYS2.O6GpiiET();
                        if (njgezOm2 == null) {
                            a9wpCYS2.rinpGNjq6(-1446591319);
                        } else {
                            a9wpCYS2.rinpGNjq6(-1446591318);
                            int i28 = i17;
                            SupportAawjf6fh_221c58.l844Z(f10, f14, i28, bcoboemnl45, j4, bcoboemnlNxY6Wnl14, bcoboemnl29, ku1ncc8j2, njgezOm2, a9wpCYS2);
                            i17 = i28;
                        }
                        a9wpCYS2.O6GpiiET();
                        a9wpCYS2.rGxYDgGQl();
                        a9wpCYS2.rGxYDgGQl();
                        f15 = 54.0f;
                        f16 = f13;
                        Support_1d9714 xxxbs8PCMOplmOO = Suki_32756f.pCMOplmOO(Suki_32756f.rj2oTU(ag92vGOx3, PickWhipManager.getTimelineLeftGutterWidthDp()), f16);
                        int i29 = SupportAawjf6fh_e30dd9.LyrUgTu;
                        Support_1d9714 xxxbs8WhjgU3 = androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(xxxbs8PCMOplmOO, SupportLjzdktair_ea712e.VqSO4Lt(), SupportA05t2pmh_a6ff8b.l844Z);
                        bJ6if9D7 = Suki_930144.f6rOkeW;
                        djrprtrj2 = djrprtrj5;
                        Support_1d9714 xxxbs9 = PickWhipManager.setupTimelineGutter(bJ6if9D7.f6rOkeW(xxxbs8WhjgU3, djrprtrj2), i54hsdt3, arrayList13, a9wpCYS2);
                        Support_2ada6a brWb7vUl9uLJUM5 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                        iHashCode7 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS2));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr7 = a9wpCYS2.efpUr();
                        Support_1d9714 xxxbs8HnbcH7 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs9);
                        kJ6awnFR5QVd7WzeM2 = H6OWkXZ5h.QVd7WzeM(Support_4c702f.whjgU, a9wpCYS2);
                        if (a9wpCYS2.JDp16()) {
                            a9wpCYS2.ETXmI(kJ6awnFR5QVd7WzeM2);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        b4nhmkOZiADIKda6 = H6OWkXZ5h.ADIKda(a9wpCYS2, brWb7vUl9uLJUM5, a9wpCYS2, sLvc5MhEfpUr7);
                        if (a9wpCYS2.JDp16() || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode7))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode7, a9wpCYS2, iHashCode7, b4nhmkOZiADIKda6);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH7);
                        Support_1d9714 xxxbs8L844Z2 = Suki_32756f.l844Z(ag92vGOx3);
                        Support_2ada6a brWb7vUl9uLJUM6 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                        iHashCode8 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS2));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr8 = a9wpCYS2.efpUr();
                        Support_1d9714 xxxbs8HnbcH8 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8L844Z2);
                        kJ6awnFR5F6rOkeW6 = SupportF6rokew_5c7f72.f6rOkeW();
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.JDp16()) {
                            a9wpCYS2.ETXmI(kJ6awnFR5F6rOkeW6);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        b4nhmkOZiADIKda7 = H6OWkXZ5h.ADIKda(a9wpCYS2, brWb7vUl9uLJUM6, a9wpCYS2, sLvc5MhEfpUr8);
                        if (a9wpCYS2.JDp16() || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode8))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode8, a9wpCYS2, iHashCode8, b4nhmkOZiADIKda7);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH8);
                        a9wpCYS2.rinpGNjq6(-134061114);
                        size7 = arrayList13.size();
                        i19 = 0;
                        a9wpCYS3 = a9wpCYS2;
                        while (i19 < size7) {
                            int i30 = i19 + 1;
                            SupportAawjf6fh_a5fdc0 mnRVUi6 = (SupportAawjf6fh_a5fdc0) arrayList13.get(i19);
                            a9wpCYS3.QsFrG(38688394, mnRVUi6.l844Z());
                            SupportF6rokew_5b3fe0 jal4kp1rj2 = jal4kp1rj;
                            Support_d4d68a bcoboemnl77 = bcoboemnlNxY6Wnl17;
                            SupportAdikda_b88db5 j7erpf21 = j7erpf2;
                            float f29 = f15;
                            float f30 = f16;
                            Suki_930144 bJ6if9D8 = bJ6if9D7;
                            dJrprtRJ djrprtrj6 = djrprtrj2;
                            RIs4oPKOG rIs4oPKOG8 = rIs4oPKOG4;
                            List list12 = list9;
                            Support_d4d68a bcoboemnl78 = bcoboemnl42;
                            Support_d4d68a bcoboemnl79 = bcoboemnl43;
                            Support_d4d68a bcoboemnl80 = bcoboemnl45;
                            Support_d4d68a bcoboemnl81 = bcoboemnl23;
                            Support_d4d68a bcoboemnl82 = bcoboemnl24;
                            Set set19 = set10;
                            Support_d4d68a bcoboemnl83 = bcoboemnl18;
                            boolean[] zArr5 = zArr3;
                            String[] strArr5 = strArr4;
                            List[] listArr14 = listArr11;
                            Support_d4d68a bcoboemnl84 = bcoboemnl22;
                            SupportEzdzcv6_de577c i54hsdt6 = i54hsdt3;
                            SupportUhkhm3qdn_117c78 a9wpCYS8 = a9wpCYS3;
                            SupportAawjf6fh_221c58.ADIKda(set19, linkedHashMap6, bcoboemnl81, rIs4oPKOG8, bcoboemnl82, bcoboemnl78, map13, dlg4i12, map11, set11, set14, hZG6iE19, bcoboemnl44, bcoboemnl83, jal4kp1rj2, list12, bcoboemnl46, bcoboemnl38, bcoboemnl79, k77fg, bcoboemnl77, bcoboemnl40, listArr14, zArr5, strArr5, bcoboemnl41, i54hsdt6, bcoboemnl84, bcoboemnl21, j7erpf13, j7erpf8, j7erpf21, mnRVUi6, a9wpCYS8);
                            bcoboemnl43 = bcoboemnl79;
                            SupportUhkhm3qdn_117c78 a9wpCYS9 = a9wpCYS8;
                            a9wpCYS9.rj2oTU();
                            set10 = set19;
                            i54hsdt3 = i54hsdt6;
                            zArr3 = zArr5;
                            list9 = list12;
                            bcoboemnl18 = bcoboemnl83;
                            strArr4 = strArr5;
                            listArr11 = listArr14;
                            bcoboemnl22 = bcoboemnl84;
                            size7 = size7;
                            bcoboemnl45 = bcoboemnl80;
                            i17 = i17;
                            oeH2scV0n16 = oeH2scV0n16;
                            f15 = f29;
                            bcoboemnl23 = bcoboemnl81;
                            bcoboemnl46 = bcoboemnl46;
                            bcoboemnl24 = bcoboemnl82;
                            bcoboemnl42 = bcoboemnl78;
                            rIs4oPKOG4 = rIs4oPKOG8;
                            bcoboemnl44 = bcoboemnl44;
                            i19 = i30;
                            djrprtrj2 = djrprtrj6;
                            f16 = f30;
                            bJ6if9D7 = bJ6if9D8;
                            wzpfXCJ2 = this;
                            a9wpCYS3 = a9wpCYS9;
                        }
                        float f31 = f15;
                        float f32 = f16;
                        Suki_930144 bJ6if9D9 = bJ6if9D7;
                        dJrprtRJ djrprtrj7 = djrprtrj2;
                        i20 = i17;
                        bcoboemnl47 = bcoboemnl44;
                        rIs4oPKOG5 = rIs4oPKOG4;
                        bcoboemnl48 = bcoboemnl42;
                        Support_d4d68a bcoboemnl85 = bcoboemnl45;
                        bcoboemnl49 = bcoboemnl23;
                        bcoboemnl50 = bcoboemnl24;
                        set15 = set10;
                        bcoboemnl51 = bcoboemnl18;
                        f17 = f10;
                        oeH2scV0n17 = oeH2scV0n16;
                        linkedHashMap7 = linkedHashMap6;
                        SupportEzdzcv6_de577c i54hsdt7 = i54hsdt3;
                        a9wpCYS3.O6GpiiET();
                        a9wpCYS3.rGxYDgGQl();
                        a9wpCYS3.rGxYDgGQl();
                        Support_1d9714 xxxbs8PCMOplmOO2 = Suki_32756f.pCMOplmOO(Suki_32756f.rj2oTU(ag92vGOx3, f31), f32);
                        int i31 = SupportAawjf6fh_e30dd9.LyrUgTu;
                        Support_1d9714 xxxbs8F6rOkeW3 = bJ6if9D9.f6rOkeW(androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(xxxbs8PCMOplmOO2, SupportLjzdktair_ea712e.VqSO4Lt(), SupportA05t2pmh_a6ff8b.l844Z), SupportA05t2pmh_dab2b6.yzolvGg);
                        Support_2ada6a brWb7vUl9uLJUM7 = wu3fxQOM.ul9uLJUM(djrprtrj7, false);
                        iHashCode9 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS3));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr9 = a9wpCYS3.efpUr();
                        Support_1d9714 xxxbs8HnbcH9 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS3, xxxbs8F6rOkeW3);
                        kJ6awnFR5QVd7WzeM3 = H6OWkXZ5h.QVd7WzeM(Support_4c702f.whjgU, a9wpCYS3);
                        if (a9wpCYS3.JDp16()) {
                            a9wpCYS3.ETXmI(kJ6awnFR5QVd7WzeM3);
                        } else {
                            a9wpCYS3.tbvUv();
                        }
                        b4nhmkOZiADIKda8 = H6OWkXZ5h.ADIKda(a9wpCYS3, brWb7vUl9uLJUM7, a9wpCYS3, sLvc5MhEfpUr9);
                        if (a9wpCYS3.JDp16() || !NetworkCallback_011370.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(iHashCode9))) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode9, a9wpCYS3, iHashCode9, b4nhmkOZiADIKda8);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS3, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH9);
                        Support_1d9714 xxxbs8PCMOplmOO3 = Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx3, 1.0f), f32);
                        Support_d4d68a bcoboemnl86 = bcoboemnl20;
                        zHFMOOd6dn10 = a9wpCYS3.HFMOOd6dn(rIs4oPKOG5) | a9wpCYS3.HFMOOd6dn(bcoboemnl49) | a9wpCYS3.HFMOOd6dn(bcoboemnl50) | a9wpCYS3.ADIKda(listArr13) | a9wpCYS3.HFMOOd6dn(i54hsdt7) | a9wpCYS3.HFMOOd6dn(bcoboemnl85) | a9wpCYS3.HFMOOd6dn(bcoboemnl86);
                        objNypfFTf42 = a9wpCYS3.NypfFTf();
                        if (!zHFMOOd6dn10) {
                            ss1Var2 = ss1Var;
                            if (objNypfFTf42 == ss1Var2) {
                                bcoboemnl52 = bcoboemnl49;
                                bcoboemnl53 = bcoboemnl50;
                                bcoboemnl54 = bcoboemnl47;
                                wzpfXCJ = this;
                            }
                            Support_1d9714 xxxbs8F6rOkeW4 = xSvDYbMr.f6rOkeW(xxxbs8PCMOplmOO3, rIs4oPKOG5, (PointerInputEventHandler) objNypfFTf42);
                            Support_2ada6a brWb7vUl9uLJUM8 = wu3fxQOM.ul9uLJUM(djrprtrj7, false);
                            iHashCode10 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS3));
                            SupportUgssdblux_0b671b sLvc5MhEfpUr10 = a9wpCYS3.efpUr();
                            Support_1d9714 xxxbs8HnbcH10 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS3, xxxbs8F6rOkeW4);
                            kJ6awnFR5F6rOkeW7 = SupportF6rokew_5c7f72.f6rOkeW();
                            a9wpCYS3.WfEYtijf();
                            if (a9wpCYS3.JDp16()) {
                                a9wpCYS3.ETXmI(kJ6awnFR5F6rOkeW7);
                            } else {
                                a9wpCYS3.tbvUv();
                            }
                            b4nhmkOZiADIKda9 = H6OWkXZ5h.ADIKda(a9wpCYS3, brWb7vUl9uLJUM8, a9wpCYS3, sLvc5MhEfpUr10);
                            if (a9wpCYS3.JDp16() || !NetworkCallback_011370.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(iHashCode10))) {
                                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode10, a9wpCYS3, iHashCode10, b4nhmkOZiADIKda9);
                            }
                            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS3, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH10);
                            a9wpCYS3.rinpGNjq6(-1954085153);
                            size8 = arrayList13.size();
                            i21 = 0;
                            a9wpCYS4 = a9wpCYS3;
                            while (i21 < size8) {
                                SupportAawjf6fh_a5fdc0 mnRVUi7 = (SupportAawjf6fh_a5fdc0) arrayList13.get(i21);
                                a9wpCYS4.QsFrG(-1781335645, mnRVUi7.l844Z());
                                SupportUhkhm3qdn_117c78 a9wpCYS10 = a9wpCYS4;
                                RIs4oPKOG rIs4oPKOG9 = rIs4oPKOG5;
                                SupportAawjf6fh_221c58.HFMOOd6dn(set15, linkedHashMap7, bcoboemnl52, rIs4oPKOG9, bcoboemnl53, bcoboemnl48, map13, dlg4i12, map11, set11, set14, hZG6iE19, bcoboemnl54, bcoboemnl51, mnRVUi7, a9wpCYS10);
                                SupportUhkhm3qdn_117c78 a9wpCYS11 = a9wpCYS10;
                                rIs4oPKOG5 = rIs4oPKOG9;
                                a9wpCYS11.rj2oTU();
                                ss1Var2 = ss1Var2;
                                i21++;
                                size8 = size8;
                                a9wpCYS4 = a9wpCYS11;
                            }
                            ss1Var3 = ss1Var2;
                            a9wpCYS4.O6GpiiET();
                            a9wpCYS4.rGxYDgGQl();
                            a9wpCYS4.rGxYDgGQl();
                            a9wpCYS4.rGxYDgGQl();
                            a9wpCYS4.rGxYDgGQl();
                            Support_1d9714 xxxbs8L844Z3 = Suki_32756f.l844Z(ag92vGOx3);
                            objNypfFTf43 = a9wpCYS4.NypfFTf();
                            if (objNypfFTf43 == ss1Var3) {
                                objNypfFTf43 = new efpfma(26);
                                a9wpCYS4.IlzY9q(objNypfFTf43);
                            }
                            Support_1d9714 xxxbs8F6rOkeW5 = androidx.compose.p003ui.graphics.SupportEzdzcv6_eee0ac.f6rOkeW(xxxbs8L844Z3, (Support_c5689e) objNypfFTf43);
                            boolean zHFMOOd6dn23 = a9wpCYS4.HFMOOd6dn(oeH2scV0n17) | a9wpCYS4.l844Z(i20) | a9wpCYS4.HFMOOd6dn(de0c1i3) | a9wpCYS4.ADIKda(wfzqu);
                            oeH2scV0n18 = oeH2scV0n5;
                            zHFMOOd6dn11 = zHFMOOd6dn23 | a9wpCYS4.HFMOOd6dn(oeH2scV0n18) | a9wpCYS4.ul9uLJUM(f17);
                            objNypfFTf44 = a9wpCYS4.NypfFTf();
                            if (zHFMOOd6dn11 || objNypfFTf44 == ss1Var3) {
                                objNypfFTf44 = new Support_c5689e() { // from class: aihgf
                                    @Override // support.Support_c5689e
                                    public final Object invoke(Object obj15) {
                                        long j7;
                                        long j8;
                                        QM13DLl5f qM13DLl5f;
                                        Support_9a0988 gH189hEdB = (Support_9a0988) obj15;
                                        gH189hEdB.getClass();
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                        Support_7dc2da oeH2scV0n19 = oeH2scV0n17;
                                        long jLongValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                        xG1gGP xg1ggp = (xG1gGP) de0c1i3.getValue();
                                        int i32 = i20;
                                        RunnableTask_1abf78 c1164xmRDKpR1 = SupportAawjf6fh_221c58.rDKpR1(i32, jLongValue4);
                                        String str11 = (String) c1164xmRDKpR1.AAWjF6fH;
                                        Set set20 = (Set) c1164xmRDKpR1.QVd7WzeM;
                                        long j9 = xg1ggp != null ? SupportAawjf6fh_53f22f.lfEweIeJ : SupportAawjf6fh_53f22f.LjzdkTaiR;
                                        long j10 = SupportAawjf6fh_53f22f.QVd7WzeM;
                                        float fJYycKj5 = gH189hEdB.JYycKj(6.0f);
                                        float fJYycKj6 = gH189hEdB.JYycKj(6.0f);
                                        float fJYycKj7 = gH189hEdB.JYycKj(4.0f);
                                        float fJYycKj8 = gH189hEdB.JYycKj(4.0f);
                                        wfZqu wfzqu3 = wfzqu;
                                        QM13DLl5f qM13DLl5f2 = null;
                                        if (xg1ggp != null) {
                                            xG1gGP xg1ggp2 = !SupportA05t2pmh_43dce3.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                            if (xg1ggp2 != null) {
                                                qM13DLl5f2 = (QM13DLl5f) wfzqu3.ezDzCv6.get(xg1ggp2.whjgU);
                                            }
                                        }
                                        float length = str11.length();
                                        float f33 = wfzqu3.ul9uLJUM;
                                        QM13DLl5f qM13DLl5f3 = wfzqu3.whjgU;
                                        float f34 = wfzqu3.l844Z;
                                        long j11 = qM13DLl5f3.ezDzCv6;
                                        float size9 = (fJYycKj5 * 2.0f) + (length * f33) + (((int) (j11 >> 32)) * set20.size());
                                        if (xg1ggp != null) {
                                            size9 += fJYycKj6 + fJYycKj7;
                                        }
                                        if (qM13DLl5f2 != null) {
                                            size9 += gH189hEdB.JYycKj(1.0f) + (fJYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                        }
                                        float f35 = size9;
                                        float fJYycKj9 = gH189hEdB.JYycKj(4.0f) + f34;
                                        float fJYycKj10 = gH189hEdB.JYycKj(1.5f);
                                        float f36 = fIntBitsToFloat - (f35 / 2.0f);
                                        float fJYycKj11 = gH189hEdB.JYycKj(1.5f);
                                        float fJYycKj12 = gH189hEdB.JYycKj(4.0f);
                                        float f37 = fJYycKj10 + fJYycKj9;
                                        long j12 = j9;
                                        QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                        Set set21 = set20;
                                        QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                        Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_e30dd9.l844Z, (((long) Float.floatToRawIntBits(f37)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, 0.0f, 496);
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fJYycKj10 - fJYycKj11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f36 - fJYycKj11)) << 32);
                                        float f38 = fJYycKj11 * 2.0f;
                                        float f39 = fJYycKj9 / 2.0f;
                                        float f40 = f39 + fJYycKj11;
                                        Support_9a0988.u7AVZt5(gH189hEdB, j10, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f35 + f38)) << 32) | (((long) Float.floatToRawIntBits(f38 + fJYycKj9)) & 4294967295L), (((long) Float.floatToRawIntBits(f40)) & 4294967295L) | (((long) Float.floatToRawIntBits(f40)) << 32), null, 0.0f, 240);
                                        Support_9a0988.u7AVZt5(gH189hEdB, j12, (((long) Float.floatToRawIntBits(fJYycKj10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f36)) << 32), (((long) Float.floatToRawIntBits(fJYycKj9)) & 4294967295L) | (((long) Float.floatToRawIntBits(f35)) << 32), (((long) Float.floatToRawIntBits(f39)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39)) << 32), null, 0.0f, 240);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
                                        float f41 = f37 - 0.5f;
                                        oEaADF6rOkeW.AAWjF6fH(fIntBitsToFloat - fJYycKj12, f41);
                                        oEaADF6rOkeW.ADIKda(fIntBitsToFloat + fJYycKj12, f41);
                                        oEaADF6rOkeW.ADIKda(fIntBitsToFloat, f37 + fJYycKj12);
                                        oEaADF6rOkeW.UgSSdblux();
                                        Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW, j12, 0.0f, null, 60);
                                        long jResolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j12);
                                        float f42 = f36 + fJYycKj5;
                                        if (xg1ggp != null) {
                                            float fJYycKj13 = gH189hEdB.JYycKj(8.0f);
                                            float fNccOKIk2y = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, fJYycKj13, 2.0f, fJYycKj10);
                                            SupportEzdzcv6_5fa930 oEaADF6rOkeW2 = Z4fwu.f6rOkeW();
                                            oEaADF6rOkeW2.AAWjF6fH(f42, fNccOKIk2y);
                                            float f43 = f42 + fJYycKj6;
                                            oEaADF6rOkeW2.ADIKda(f43, fNccOKIk2y);
                                            float f44 = fNccOKIk2y + fJYycKj13;
                                            oEaADF6rOkeW2.ADIKda(f43, f44);
                                            oEaADF6rOkeW2.ADIKda((fJYycKj6 / 2.0f) + f42, (0.72f * fJYycKj13) + fNccOKIk2y);
                                            oEaADF6rOkeW2.ADIKda(f42, f44);
                                            oEaADF6rOkeW2.UgSSdblux();
                                            j7 = jResolveContrastComposeColor;
                                            Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW2, j7, 0.0f, null, 60);
                                            f42 = fJYycKj6 + fJYycKj7 + f42;
                                        } else {
                                            j7 = jResolveContrastComposeColor;
                                        }
                                        float fJYycKj14 = f42;
                                        Support_47ebd7 ytmfren3v = Support_47ebd7.f6rOkeW;
                                        if (qM13DLl5f4 != null) {
                                            long j13 = qM13DLl5f4.ezDzCv6;
                                            gH189hEdB = gH189hEdB;
                                            SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f4, j7, (((long) Float.floatToRawIntBits(SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, (int) (j13 & 4294967295L), 2.0f, fJYycKj10))) & 4294967295L) | (((long) Float.floatToRawIntBits(fJYycKj14)) << 32), 0.0f, ytmfren3v, 0, 184);
                                            long j14 = j7;
                                            float f45 = fJYycKj14 + ((int) (j13 >> 32)) + fJYycKj8;
                                            float fJYycKj15 = gH189hEdB.JYycKj(3.5f);
                                            j8 = j14;
                                            Support_9a0988.IexGxNR(gH189hEdB, SupportAawjf6fh_e30dd9.ezDzCv6(j14, 0.35f), (((long) Float.floatToRawIntBits(f45)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10 + fJYycKj15)) & 4294967295L), (((long) Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f))) << 32) | (((long) Float.floatToRawIntBits(fJYycKj9 - (fJYycKj15 * 2.0f))) & 4294967295L), 0.0f, null, 120);
                                            fJYycKj14 = f45 + gH189hEdB.JYycKj(1.0f) + fJYycKj8;
                                        } else {
                                            j8 = j7;
                                        }
                                        float fNccOKIk2y2 = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, f34, 2.0f, fJYycKj10);
                                        int i33 = 0;
                                        int i34 = 0;
                                        while (i33 < str11.length()) {
                                            int i35 = i34 + 1;
                                            QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu3.f6rOkeW.get(str11.charAt(i33) - '0');
                                            long jFloatToRawIntBits2 = Float.floatToRawIntBits(((f33 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + fJYycKj14);
                                            Support_47ebd7 ytmfren3v2 = ytmfren3v;
                                            long j15 = j8;
                                            SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f6, j15, (jFloatToRawIntBits2 << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                            fJYycKj14 += f33;
                                            Set set22 = set21;
                                            if (set22.contains(Integer.valueOf(i34))) {
                                                qM13DLl5f = qM13DLl5f5;
                                                SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f, j15, (((long) Float.floatToRawIntBits(fJYycKj14)) << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                                fJYycKj14 += (int) (j11 >> 32);
                                            } else {
                                                qM13DLl5f = qM13DLl5f5;
                                            }
                                            i33++;
                                            qM13DLl5f5 = qM13DLl5f;
                                            j8 = j15;
                                            set21 = set22;
                                            i34 = i35;
                                            ytmfren3v = ytmfren3v2;
                                        }
                                        Long l = (Long) oeH2scV0n18.f6rOkeW();
                                        if (l != null) {
                                            float fLongValue = (((l.longValue() - SupportAawjf6fh_221c58.AAWjF6fH(i32, oeH2scV0n19, bcoboemnl26)) / 1000.0f) * f17) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                            float fJYycKj16 = gH189hEdB.JYycKj(7.0f);
                                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - fJYycKj16;
                                            if (fIntBitsToFloat2 < fJYycKj16) {
                                                fIntBitsToFloat2 = fJYycKj16;
                                            }
                                            float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(fLongValue, fJYycKj16, fIntBitsToFloat2);
                                            long j16 = SupportAawjf6fh_53f22f.IexGxNR;
                                            Support_9a0988 gH189hEdB2 = gH189hEdB;
                                            Support_9a0988.rGxYDgGQl(gH189hEdB2, j16, (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Support_8c5676(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, 0.0f)), 0.0f, 464);
                                            float fJYycKj17 = gH189hEdB2.JYycKj(5.0f);
                                            SupportEzdzcv6_5fa930 oEaADF6rOkeW3 = Z4fwu.f6rOkeW();
                                            if (fLongValue < fJYycKj16) {
                                                oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                                oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                                oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc - fJYycKj17, fJYycKj17);
                                            } else if (fLongValue > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - fJYycKj16) {
                                                oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                                oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                                oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, fJYycKj17);
                                            } else {
                                                oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc - fJYycKj17, 0.0f);
                                                oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, 0.0f);
                                                oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 1.4f);
                                            }
                                            oEaADF6rOkeW3.UgSSdblux();
                                            Support_9a0988.vw9q9qHLp(gH189hEdB2, oEaADF6rOkeW3, j16, 0.0f, null, 60);
                                        }
                                        return SupportTostring_a86e5b.f6rOkeW;
                                    }
                                };
                                a9wpCYS4.IlzY9q(objNypfFTf44);
                            }
                            wUzRf.f6rOkeW(xxxbs8F6rOkeW5, (Support_c5689e) objNypfFTf44, a9wpCYS4, 6);
                            return rHta768t4;
                        }
                        ss1Var2 = ss1Var;
                        wzpfXCJ = this;
                        objNypfFTf42 = new fuwnNdoA(rIs4oPKOG5, listArr13, i54hsdt7, bcoboemnl49, bcoboemnl50, bcoboemnl51, j7erpf13, j7erpf7, j7erpf4, bcoboemnl14, bcoboemnl47, bcoboemnl85, bcoboemnl86);
                        bcoboemnl52 = bcoboemnl49;
                        bcoboemnl53 = bcoboemnl50;
                        bcoboemnl51 = bcoboemnl51;
                        bcoboemnl54 = bcoboemnl47;
                        a9wpCYS3.IlzY9q(objNypfFTf42);
                        Support_1d9714 xxxbs8F6rOkeW6 = xSvDYbMr.f6rOkeW(xxxbs8PCMOplmOO3, rIs4oPKOG5, (PointerInputEventHandler) objNypfFTf42);
                        Support_2ada6a brWb7vUl9uLJUM9 = wu3fxQOM.ul9uLJUM(djrprtrj7, false);
                        iHashCode10 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS3));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr11 = a9wpCYS3.efpUr();
                        Support_1d9714 xxxbs8HnbcH11 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS3, xxxbs8F6rOkeW6);
                        kJ6awnFR5F6rOkeW7 = SupportF6rokew_5c7f72.f6rOkeW();
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.JDp16()) {
                            a9wpCYS3.ETXmI(kJ6awnFR5F6rOkeW7);
                        } else {
                            a9wpCYS3.tbvUv();
                        }
                        b4nhmkOZiADIKda9 = H6OWkXZ5h.ADIKda(a9wpCYS3, brWb7vUl9uLJUM9, a9wpCYS3, sLvc5MhEfpUr11);
                        if (a9wpCYS3.JDp16()) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode10, a9wpCYS3, iHashCode10, b4nhmkOZiADIKda9);
                        } else {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode10, a9wpCYS3, iHashCode10, b4nhmkOZiADIKda9);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS3, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH11);
                        a9wpCYS3.rinpGNjq6(-1954085153);
                        size8 = arrayList13.size();
                        i21 = 0;
                        a9wpCYS4 = a9wpCYS3;
                        while (i21 < size8) {
                            SupportAawjf6fh_a5fdc0 mnRVUi8 = (SupportAawjf6fh_a5fdc0) arrayList13.get(i21);
                            a9wpCYS4.QsFrG(-1781335645, mnRVUi8.l844Z());
                            SupportUhkhm3qdn_117c78 a9wpCYS12 = a9wpCYS4;
                            RIs4oPKOG rIs4oPKOG10 = rIs4oPKOG5;
                            SupportAawjf6fh_221c58.HFMOOd6dn(set15, linkedHashMap7, bcoboemnl52, rIs4oPKOG10, bcoboemnl53, bcoboemnl48, map13, dlg4i12, map11, set11, set14, hZG6iE19, bcoboemnl54, bcoboemnl51, mnRVUi8, a9wpCYS12);
                            SupportUhkhm3qdn_117c78 a9wpCYS13 = a9wpCYS12;
                            rIs4oPKOG5 = rIs4oPKOG10;
                            a9wpCYS13.rj2oTU();
                            ss1Var2 = ss1Var2;
                            i21++;
                            size8 = size8;
                            a9wpCYS4 = a9wpCYS13;
                        }
                        ss1Var3 = ss1Var2;
                        a9wpCYS4.O6GpiiET();
                        a9wpCYS4.rGxYDgGQl();
                        a9wpCYS4.rGxYDgGQl();
                        a9wpCYS4.rGxYDgGQl();
                        a9wpCYS4.rGxYDgGQl();
                        Support_1d9714 xxxbs8L844Z4 = Suki_32756f.l844Z(ag92vGOx3);
                        objNypfFTf43 = a9wpCYS4.NypfFTf();
                        if (objNypfFTf43 == ss1Var3) {
                            objNypfFTf43 = new efpfma(26);
                            a9wpCYS4.IlzY9q(objNypfFTf43);
                        }
                        Support_1d9714 xxxbs8F6rOkeW7 = androidx.compose.p003ui.graphics.SupportEzdzcv6_eee0ac.f6rOkeW(xxxbs8L844Z4, (Support_c5689e) objNypfFTf43);
                        boolean zHFMOOd6dn24 = a9wpCYS4.HFMOOd6dn(oeH2scV0n17) | a9wpCYS4.l844Z(i20) | a9wpCYS4.HFMOOd6dn(de0c1i3) | a9wpCYS4.ADIKda(wfzqu);
                        oeH2scV0n18 = oeH2scV0n5;
                        zHFMOOd6dn11 = zHFMOOd6dn24 | a9wpCYS4.HFMOOd6dn(oeH2scV0n18) | a9wpCYS4.ul9uLJUM(f17);
                        objNypfFTf44 = a9wpCYS4.NypfFTf();
                        if (zHFMOOd6dn11) {
                            objNypfFTf44 = new Support_c5689e() { // from class: aihgf
                                @Override // support.Support_c5689e
                                public final Object invoke(Object obj15) {
                                    long j7;
                                    long j8;
                                    QM13DLl5f qM13DLl5f;
                                    Support_9a0988 gH189hEdB = (Support_9a0988) obj15;
                                    gH189hEdB.getClass();
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                    Support_7dc2da oeH2scV0n19 = oeH2scV0n17;
                                    long jLongValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                    xG1gGP xg1ggp = (xG1gGP) de0c1i3.getValue();
                                    int i32 = i20;
                                    RunnableTask_1abf78 c1164xmRDKpR1 = SupportAawjf6fh_221c58.rDKpR1(i32, jLongValue4);
                                    String str11 = (String) c1164xmRDKpR1.AAWjF6fH;
                                    Set set20 = (Set) c1164xmRDKpR1.QVd7WzeM;
                                    long j9 = xg1ggp != null ? SupportAawjf6fh_53f22f.lfEweIeJ : SupportAawjf6fh_53f22f.LjzdkTaiR;
                                    long j10 = SupportAawjf6fh_53f22f.QVd7WzeM;
                                    float fJYycKj5 = gH189hEdB.JYycKj(6.0f);
                                    float fJYycKj6 = gH189hEdB.JYycKj(6.0f);
                                    float fJYycKj7 = gH189hEdB.JYycKj(4.0f);
                                    float fJYycKj8 = gH189hEdB.JYycKj(4.0f);
                                    wfZqu wfzqu3 = wfzqu;
                                    QM13DLl5f qM13DLl5f2 = null;
                                    if (xg1ggp != null) {
                                        xG1gGP xg1ggp2 = !SupportA05t2pmh_43dce3.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                        if (xg1ggp2 != null) {
                                            qM13DLl5f2 = (QM13DLl5f) wfzqu3.ezDzCv6.get(xg1ggp2.whjgU);
                                        }
                                    }
                                    float length = str11.length();
                                    float f33 = wfzqu3.ul9uLJUM;
                                    QM13DLl5f qM13DLl5f3 = wfzqu3.whjgU;
                                    float f34 = wfzqu3.l844Z;
                                    long j11 = qM13DLl5f3.ezDzCv6;
                                    float size9 = (fJYycKj5 * 2.0f) + (length * f33) + (((int) (j11 >> 32)) * set20.size());
                                    if (xg1ggp != null) {
                                        size9 += fJYycKj6 + fJYycKj7;
                                    }
                                    if (qM13DLl5f2 != null) {
                                        size9 += gH189hEdB.JYycKj(1.0f) + (fJYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                    }
                                    float f35 = size9;
                                    float fJYycKj9 = gH189hEdB.JYycKj(4.0f) + f34;
                                    float fJYycKj10 = gH189hEdB.JYycKj(1.5f);
                                    float f36 = fIntBitsToFloat - (f35 / 2.0f);
                                    float fJYycKj11 = gH189hEdB.JYycKj(1.5f);
                                    float fJYycKj12 = gH189hEdB.JYycKj(4.0f);
                                    float f37 = fJYycKj10 + fJYycKj9;
                                    long j12 = j9;
                                    QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                    Set set21 = set20;
                                    QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                    Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_e30dd9.l844Z, (((long) Float.floatToRawIntBits(f37)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, 0.0f, 496);
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fJYycKj10 - fJYycKj11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f36 - fJYycKj11)) << 32);
                                    float f38 = fJYycKj11 * 2.0f;
                                    float f39 = fJYycKj9 / 2.0f;
                                    float f40 = f39 + fJYycKj11;
                                    Support_9a0988.u7AVZt5(gH189hEdB, j10, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f35 + f38)) << 32) | (((long) Float.floatToRawIntBits(f38 + fJYycKj9)) & 4294967295L), (((long) Float.floatToRawIntBits(f40)) & 4294967295L) | (((long) Float.floatToRawIntBits(f40)) << 32), null, 0.0f, 240);
                                    Support_9a0988.u7AVZt5(gH189hEdB, j12, (((long) Float.floatToRawIntBits(fJYycKj10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f36)) << 32), (((long) Float.floatToRawIntBits(fJYycKj9)) & 4294967295L) | (((long) Float.floatToRawIntBits(f35)) << 32), (((long) Float.floatToRawIntBits(f39)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39)) << 32), null, 0.0f, 240);
                                    SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
                                    float f41 = f37 - 0.5f;
                                    oEaADF6rOkeW.AAWjF6fH(fIntBitsToFloat - fJYycKj12, f41);
                                    oEaADF6rOkeW.ADIKda(fIntBitsToFloat + fJYycKj12, f41);
                                    oEaADF6rOkeW.ADIKda(fIntBitsToFloat, f37 + fJYycKj12);
                                    oEaADF6rOkeW.UgSSdblux();
                                    Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW, j12, 0.0f, null, 60);
                                    long jResolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j12);
                                    float f42 = f36 + fJYycKj5;
                                    if (xg1ggp != null) {
                                        float fJYycKj13 = gH189hEdB.JYycKj(8.0f);
                                        float fNccOKIk2y = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, fJYycKj13, 2.0f, fJYycKj10);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW2 = Z4fwu.f6rOkeW();
                                        oEaADF6rOkeW2.AAWjF6fH(f42, fNccOKIk2y);
                                        float f43 = f42 + fJYycKj6;
                                        oEaADF6rOkeW2.ADIKda(f43, fNccOKIk2y);
                                        float f44 = fNccOKIk2y + fJYycKj13;
                                        oEaADF6rOkeW2.ADIKda(f43, f44);
                                        oEaADF6rOkeW2.ADIKda((fJYycKj6 / 2.0f) + f42, (0.72f * fJYycKj13) + fNccOKIk2y);
                                        oEaADF6rOkeW2.ADIKda(f42, f44);
                                        oEaADF6rOkeW2.UgSSdblux();
                                        j7 = jResolveContrastComposeColor;
                                        Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW2, j7, 0.0f, null, 60);
                                        f42 = fJYycKj6 + fJYycKj7 + f42;
                                    } else {
                                        j7 = jResolveContrastComposeColor;
                                    }
                                    float fJYycKj14 = f42;
                                    Support_47ebd7 ytmfren3v = Support_47ebd7.f6rOkeW;
                                    if (qM13DLl5f4 != null) {
                                        long j13 = qM13DLl5f4.ezDzCv6;
                                        gH189hEdB = gH189hEdB;
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f4, j7, (((long) Float.floatToRawIntBits(SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, (int) (j13 & 4294967295L), 2.0f, fJYycKj10))) & 4294967295L) | (((long) Float.floatToRawIntBits(fJYycKj14)) << 32), 0.0f, ytmfren3v, 0, 184);
                                        long j14 = j7;
                                        float f45 = fJYycKj14 + ((int) (j13 >> 32)) + fJYycKj8;
                                        float fJYycKj15 = gH189hEdB.JYycKj(3.5f);
                                        j8 = j14;
                                        Support_9a0988.IexGxNR(gH189hEdB, SupportAawjf6fh_e30dd9.ezDzCv6(j14, 0.35f), (((long) Float.floatToRawIntBits(f45)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10 + fJYycKj15)) & 4294967295L), (((long) Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f))) << 32) | (((long) Float.floatToRawIntBits(fJYycKj9 - (fJYycKj15 * 2.0f))) & 4294967295L), 0.0f, null, 120);
                                        fJYycKj14 = f45 + gH189hEdB.JYycKj(1.0f) + fJYycKj8;
                                    } else {
                                        j8 = j7;
                                    }
                                    float fNccOKIk2y2 = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, f34, 2.0f, fJYycKj10);
                                    int i33 = 0;
                                    int i34 = 0;
                                    while (i33 < str11.length()) {
                                        int i35 = i34 + 1;
                                        QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu3.f6rOkeW.get(str11.charAt(i33) - '0');
                                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(((f33 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + fJYycKj14);
                                        Support_47ebd7 ytmfren3v2 = ytmfren3v;
                                        long j15 = j8;
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f6, j15, (jFloatToRawIntBits2 << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                        fJYycKj14 += f33;
                                        Set set22 = set21;
                                        if (set22.contains(Integer.valueOf(i34))) {
                                            qM13DLl5f = qM13DLl5f5;
                                            SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f, j15, (((long) Float.floatToRawIntBits(fJYycKj14)) << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                            fJYycKj14 += (int) (j11 >> 32);
                                        } else {
                                            qM13DLl5f = qM13DLl5f5;
                                        }
                                        i33++;
                                        qM13DLl5f5 = qM13DLl5f;
                                        j8 = j15;
                                        set21 = set22;
                                        i34 = i35;
                                        ytmfren3v = ytmfren3v2;
                                    }
                                    Long l = (Long) oeH2scV0n18.f6rOkeW();
                                    if (l != null) {
                                        float fLongValue = (((l.longValue() - SupportAawjf6fh_221c58.AAWjF6fH(i32, oeH2scV0n19, bcoboemnl26)) / 1000.0f) * f17) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                        float fJYycKj16 = gH189hEdB.JYycKj(7.0f);
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - fJYycKj16;
                                        if (fIntBitsToFloat2 < fJYycKj16) {
                                            fIntBitsToFloat2 = fJYycKj16;
                                        }
                                        float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(fLongValue, fJYycKj16, fIntBitsToFloat2);
                                        long j16 = SupportAawjf6fh_53f22f.IexGxNR;
                                        Support_9a0988 gH189hEdB2 = gH189hEdB;
                                        Support_9a0988.rGxYDgGQl(gH189hEdB2, j16, (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Support_8c5676(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, 0.0f)), 0.0f, 464);
                                        float fJYycKj17 = gH189hEdB2.JYycKj(5.0f);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW3 = Z4fwu.f6rOkeW();
                                        if (fLongValue < fJYycKj16) {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc - fJYycKj17, fJYycKj17);
                                        } else if (fLongValue > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - fJYycKj16) {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, fJYycKj17);
                                        } else {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc - fJYycKj17, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 1.4f);
                                        }
                                        oEaADF6rOkeW3.UgSSdblux();
                                        Support_9a0988.vw9q9qHLp(gH189hEdB2, oEaADF6rOkeW3, j16, 0.0f, null, 60);
                                    }
                                    return SupportTostring_a86e5b.f6rOkeW;
                                }
                            };
                            a9wpCYS4.IlzY9q(objNypfFTf44);
                        } else {
                            objNypfFTf44 = new Support_c5689e() { // from class: aihgf
                                @Override // support.Support_c5689e
                                public final Object invoke(Object obj15) {
                                    long j7;
                                    long j8;
                                    QM13DLl5f qM13DLl5f;
                                    Support_9a0988 gH189hEdB = (Support_9a0988) obj15;
                                    gH189hEdB.getClass();
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                    Support_7dc2da oeH2scV0n19 = oeH2scV0n17;
                                    long jLongValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                    xG1gGP xg1ggp = (xG1gGP) de0c1i3.getValue();
                                    int i32 = i20;
                                    RunnableTask_1abf78 c1164xmRDKpR1 = SupportAawjf6fh_221c58.rDKpR1(i32, jLongValue4);
                                    String str11 = (String) c1164xmRDKpR1.AAWjF6fH;
                                    Set set20 = (Set) c1164xmRDKpR1.QVd7WzeM;
                                    long j9 = xg1ggp != null ? SupportAawjf6fh_53f22f.lfEweIeJ : SupportAawjf6fh_53f22f.LjzdkTaiR;
                                    long j10 = SupportAawjf6fh_53f22f.QVd7WzeM;
                                    float fJYycKj5 = gH189hEdB.JYycKj(6.0f);
                                    float fJYycKj6 = gH189hEdB.JYycKj(6.0f);
                                    float fJYycKj7 = gH189hEdB.JYycKj(4.0f);
                                    float fJYycKj8 = gH189hEdB.JYycKj(4.0f);
                                    wfZqu wfzqu3 = wfzqu;
                                    QM13DLl5f qM13DLl5f2 = null;
                                    if (xg1ggp != null) {
                                        xG1gGP xg1ggp2 = !SupportA05t2pmh_43dce3.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                        if (xg1ggp2 != null) {
                                            qM13DLl5f2 = (QM13DLl5f) wfzqu3.ezDzCv6.get(xg1ggp2.whjgU);
                                        }
                                    }
                                    float length = str11.length();
                                    float f33 = wfzqu3.ul9uLJUM;
                                    QM13DLl5f qM13DLl5f3 = wfzqu3.whjgU;
                                    float f34 = wfzqu3.l844Z;
                                    long j11 = qM13DLl5f3.ezDzCv6;
                                    float size9 = (fJYycKj5 * 2.0f) + (length * f33) + (((int) (j11 >> 32)) * set20.size());
                                    if (xg1ggp != null) {
                                        size9 += fJYycKj6 + fJYycKj7;
                                    }
                                    if (qM13DLl5f2 != null) {
                                        size9 += gH189hEdB.JYycKj(1.0f) + (fJYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                    }
                                    float f35 = size9;
                                    float fJYycKj9 = gH189hEdB.JYycKj(4.0f) + f34;
                                    float fJYycKj10 = gH189hEdB.JYycKj(1.5f);
                                    float f36 = fIntBitsToFloat - (f35 / 2.0f);
                                    float fJYycKj11 = gH189hEdB.JYycKj(1.5f);
                                    float fJYycKj12 = gH189hEdB.JYycKj(4.0f);
                                    float f37 = fJYycKj10 + fJYycKj9;
                                    long j12 = j9;
                                    QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                    Set set21 = set20;
                                    QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                    Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_e30dd9.l844Z, (((long) Float.floatToRawIntBits(f37)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, 0.0f, 496);
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fJYycKj10 - fJYycKj11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f36 - fJYycKj11)) << 32);
                                    float f38 = fJYycKj11 * 2.0f;
                                    float f39 = fJYycKj9 / 2.0f;
                                    float f40 = f39 + fJYycKj11;
                                    Support_9a0988.u7AVZt5(gH189hEdB, j10, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f35 + f38)) << 32) | (((long) Float.floatToRawIntBits(f38 + fJYycKj9)) & 4294967295L), (((long) Float.floatToRawIntBits(f40)) & 4294967295L) | (((long) Float.floatToRawIntBits(f40)) << 32), null, 0.0f, 240);
                                    Support_9a0988.u7AVZt5(gH189hEdB, j12, (((long) Float.floatToRawIntBits(fJYycKj10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f36)) << 32), (((long) Float.floatToRawIntBits(fJYycKj9)) & 4294967295L) | (((long) Float.floatToRawIntBits(f35)) << 32), (((long) Float.floatToRawIntBits(f39)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39)) << 32), null, 0.0f, 240);
                                    SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
                                    float f41 = f37 - 0.5f;
                                    oEaADF6rOkeW.AAWjF6fH(fIntBitsToFloat - fJYycKj12, f41);
                                    oEaADF6rOkeW.ADIKda(fIntBitsToFloat + fJYycKj12, f41);
                                    oEaADF6rOkeW.ADIKda(fIntBitsToFloat, f37 + fJYycKj12);
                                    oEaADF6rOkeW.UgSSdblux();
                                    Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW, j12, 0.0f, null, 60);
                                    long jResolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j12);
                                    float f42 = f36 + fJYycKj5;
                                    if (xg1ggp != null) {
                                        float fJYycKj13 = gH189hEdB.JYycKj(8.0f);
                                        float fNccOKIk2y = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, fJYycKj13, 2.0f, fJYycKj10);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW2 = Z4fwu.f6rOkeW();
                                        oEaADF6rOkeW2.AAWjF6fH(f42, fNccOKIk2y);
                                        float f43 = f42 + fJYycKj6;
                                        oEaADF6rOkeW2.ADIKda(f43, fNccOKIk2y);
                                        float f44 = fNccOKIk2y + fJYycKj13;
                                        oEaADF6rOkeW2.ADIKda(f43, f44);
                                        oEaADF6rOkeW2.ADIKda((fJYycKj6 / 2.0f) + f42, (0.72f * fJYycKj13) + fNccOKIk2y);
                                        oEaADF6rOkeW2.ADIKda(f42, f44);
                                        oEaADF6rOkeW2.UgSSdblux();
                                        j7 = jResolveContrastComposeColor;
                                        Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW2, j7, 0.0f, null, 60);
                                        f42 = fJYycKj6 + fJYycKj7 + f42;
                                    } else {
                                        j7 = jResolveContrastComposeColor;
                                    }
                                    float fJYycKj14 = f42;
                                    Support_47ebd7 ytmfren3v = Support_47ebd7.f6rOkeW;
                                    if (qM13DLl5f4 != null) {
                                        long j13 = qM13DLl5f4.ezDzCv6;
                                        gH189hEdB = gH189hEdB;
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f4, j7, (((long) Float.floatToRawIntBits(SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, (int) (j13 & 4294967295L), 2.0f, fJYycKj10))) & 4294967295L) | (((long) Float.floatToRawIntBits(fJYycKj14)) << 32), 0.0f, ytmfren3v, 0, 184);
                                        long j14 = j7;
                                        float f45 = fJYycKj14 + ((int) (j13 >> 32)) + fJYycKj8;
                                        float fJYycKj15 = gH189hEdB.JYycKj(3.5f);
                                        j8 = j14;
                                        Support_9a0988.IexGxNR(gH189hEdB, SupportAawjf6fh_e30dd9.ezDzCv6(j14, 0.35f), (((long) Float.floatToRawIntBits(f45)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10 + fJYycKj15)) & 4294967295L), (((long) Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f))) << 32) | (((long) Float.floatToRawIntBits(fJYycKj9 - (fJYycKj15 * 2.0f))) & 4294967295L), 0.0f, null, 120);
                                        fJYycKj14 = f45 + gH189hEdB.JYycKj(1.0f) + fJYycKj8;
                                    } else {
                                        j8 = j7;
                                    }
                                    float fNccOKIk2y2 = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, f34, 2.0f, fJYycKj10);
                                    int i33 = 0;
                                    int i34 = 0;
                                    while (i33 < str11.length()) {
                                        int i35 = i34 + 1;
                                        QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu3.f6rOkeW.get(str11.charAt(i33) - '0');
                                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(((f33 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + fJYycKj14);
                                        Support_47ebd7 ytmfren3v2 = ytmfren3v;
                                        long j15 = j8;
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f6, j15, (jFloatToRawIntBits2 << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                        fJYycKj14 += f33;
                                        Set set22 = set21;
                                        if (set22.contains(Integer.valueOf(i34))) {
                                            qM13DLl5f = qM13DLl5f5;
                                            SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f, j15, (((long) Float.floatToRawIntBits(fJYycKj14)) << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                            fJYycKj14 += (int) (j11 >> 32);
                                        } else {
                                            qM13DLl5f = qM13DLl5f5;
                                        }
                                        i33++;
                                        qM13DLl5f5 = qM13DLl5f;
                                        j8 = j15;
                                        set21 = set22;
                                        i34 = i35;
                                        ytmfren3v = ytmfren3v2;
                                    }
                                    Long l = (Long) oeH2scV0n18.f6rOkeW();
                                    if (l != null) {
                                        float fLongValue = (((l.longValue() - SupportAawjf6fh_221c58.AAWjF6fH(i32, oeH2scV0n19, bcoboemnl26)) / 1000.0f) * f17) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                        float fJYycKj16 = gH189hEdB.JYycKj(7.0f);
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - fJYycKj16;
                                        if (fIntBitsToFloat2 < fJYycKj16) {
                                            fIntBitsToFloat2 = fJYycKj16;
                                        }
                                        float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(fLongValue, fJYycKj16, fIntBitsToFloat2);
                                        long j16 = SupportAawjf6fh_53f22f.IexGxNR;
                                        Support_9a0988 gH189hEdB2 = gH189hEdB;
                                        Support_9a0988.rGxYDgGQl(gH189hEdB2, j16, (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Support_8c5676(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, 0.0f)), 0.0f, 464);
                                        float fJYycKj17 = gH189hEdB2.JYycKj(5.0f);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW3 = Z4fwu.f6rOkeW();
                                        if (fLongValue < fJYycKj16) {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc - fJYycKj17, fJYycKj17);
                                        } else if (fLongValue > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - fJYycKj16) {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, fJYycKj17);
                                        } else {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc - fJYycKj17, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 1.4f);
                                        }
                                        oEaADF6rOkeW3.UgSSdblux();
                                        Support_9a0988.vw9q9qHLp(gH189hEdB2, oEaADF6rOkeW3, j16, 0.0f, null, 60);
                                    }
                                    return SupportTostring_a86e5b.f6rOkeW;
                                }
                            };
                            a9wpCYS4.IlzY9q(objNypfFTf44);
                        }
                        wUzRf.f6rOkeW(xxxbs8F6rOkeW7, (Support_c5689e) objNypfFTf44, a9wpCYS4, 6);
                        return rHta768t4;
                    }
                    listArr8 = listArr7;
                    f3 = 400.0f;
                    bcoboemnlNxY6Wnl23 = SupportA05t2pmh_c9af92.nxY6Wnl(Float.valueOf(f3), a9wpCYS5);
                    bcoboemnl25 = bcoboemnl10;
                    fUl9uLJUM4 = SupportAawjf6fh_221c58.ul9uLJUM(bcoboemnl25);
                    if (fUl9uLJUM4 > f3) {
                        f4 = f3;
                    } else {
                        f4 = fUl9uLJUM4;
                    }
                    Float fValueOf6 = Float.valueOf(f3);
                    zUl9uLJUM = a9wpCYS5.ul9uLJUM(f3);
                    j7erpf10 = j7erpf9;
                    objNypfFTf24 = a9wpCYS5.NypfFTf();
                    if (zUl9uLJUM) {
                        objNypfFTf24 = new f65mcqRT(f3, bcoboemnl25, null, 2);
                        a9wpCYS5.IlzY9q(objNypfFTf24);
                    } else {
                        objNypfFTf24 = new f65mcqRT(f3, bcoboemnl25, null, 2);
                        a9wpCYS5.IlzY9q(objNypfFTf24);
                    }
                    SupportA05t2pmh_673af7.HyZdy(a9wpCYS5, (Support_340a26) objNypfFTf24, fValueOf6);
                    fJYycKj = rIs4oPKOG3.JYycKj(f4);
                    fLyrUgTu = SupportAawjf6fh_221c58.LyrUgTu(jMax, f4);
                    float fWZgCypW2 = SupportAawjf6fh_221c58.wZgCypW(jMax, fJYycKj);
                    fJYycKj2 = rIs4oPKOG3.JYycKj(fEzDzCv6);
                    float f210 = fJYycKj2 * 2.0f;
                    fYjE2wtb2 = p54LN8d.YjE2wtb2(fWZgCypW2 - f210, 0.0f) / 2.0f;
                    objNypfFTf25 = a9wpCYS5.NypfFTf();
                    if (objNypfFTf25 == ss1Var4) {
                        obj12 = null;
                        objNypfFTf25 = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                        a9wpCYS5.IlzY9q(objNypfFTf25);
                    } else {
                        obj12 = null;
                    }
                    bcoboemnl26 = (Support_d4d68a) objNypfFTf25;
                    objNypfFTf26 = a9wpCYS5.NypfFTf();
                    if (objNypfFTf26 == ss1Var4) {
                        objNypfFTf26 = SupportA05t2pmh_c9af92.Nz1TwXGk(obj12);
                        a9wpCYS5.IlzY9q(objNypfFTf26);
                    }
                    bcoboemnl27 = (Support_d4d68a) objNypfFTf26;
                    objNypfFTf27 = a9wpCYS5.NypfFTf();
                    if (objNypfFTf27 == ss1Var4) {
                        objNypfFTf27 = SupportA05t2pmh_673af7.bZnQgG(a9wpCYS5);
                        a9wpCYS5.IlzY9q(objNypfFTf27);
                    }
                    umloksz = (umLoksz) objNypfFTf27;
                    objNypfFTf28 = a9wpCYS5.NypfFTf();
                    if (objNypfFTf28 == ss1Var4) {
                        objNypfFTf28 = SupportA05t2pmh_c9af92.Nz1TwXGk(Float.valueOf(0.0f));
                        a9wpCYS5.IlzY9q(objNypfFTf28);
                    }
                    bcoboemnl28 = (Support_d4d68a) objNypfFTf28;
                    f5 = f210;
                    bcoboemnl29 = bcoboemnl25;
                    i11 = (int) (j5 / 1000);
                    zL844Z = a9wpCYS5.l844Z(i11) | a9wpCYS5.HFMOOd6dn(vflyhMKYyJL6z);
                    objNypfFTf29 = a9wpCYS5.NypfFTf();
                    f6 = f4;
                    if (zL844Z) {
                        k9asaxlaz = new k9aSAXlAz(SupportAawjf6fh_53f22f.yzolvGg(), SupportBecsufue_41d3a8.kYyJL6z(8), SupportEquals_1a8804.yzolvGg, null, null, null, 0L, 0, 0L, null, 16777208);
                        yLL1s yll1s2 = new yLL1s(0, i11);
                        arrayList9 = new ArrayList(vughN.nRQYckxJL(yll1s2, 10));
                        it5 = yll1s2.iterator();
                        while (true) {
                            vga4y9fVar = (vga4y9f) it5;
                            if (!vga4y9fVar.hasNext()) {
                                break;
                                break;
                            }
                            arrayList9.add(SupportF6rokew_c7bf0d.f6rOkeW(vflyhMKYyJL6z, String.valueOf(vga4y9fVar.nextInt()), k9asaxlaz, 0L, 1020));
                        }
                        a9wpCYS5.IlzY9q(arrayList9);
                        objNypfFTf29 = arrayList9;
                    } else {
                        k9asaxlaz = new k9aSAXlAz(SupportAawjf6fh_53f22f.yzolvGg(), SupportBecsufue_41d3a8.kYyJL6z(8), SupportEquals_1a8804.yzolvGg, null, null, null, 0L, 0, 0L, null, 16777208);
                        yLL1s yll1s3 = new yLL1s(0, i11);
                        arrayList9 = new ArrayList(vughN.nRQYckxJL(yll1s3, 10));
                        it5 = yll1s3.iterator();
                        while (true) {
                            vga4y9fVar = (vga4y9f) it5;
                            if (!vga4y9fVar.hasNext()) {
                                break;
                                break;
                            }
                            arrayList9.add(SupportF6rokew_c7bf0d.f6rOkeW(vflyhMKYyJL6z, String.valueOf(vga4y9fVar.nextInt()), k9asaxlaz, 0L, 1020));
                        }
                        a9wpCYS5.IlzY9q(arrayList9);
                        objNypfFTf29 = arrayList9;
                    }
                    list4 = (List) objNypfFTf29;
                    arrayList10 = new ArrayList();
                    list5 = list;
                    it6 = list5.iterator();
                    while (it6.hasNext()) {
                        float f211 = f5;
                        str6 = ((xG1gGP) it6.next()).whjgU;
                        if (SupportA05t2pmh_43dce3.M2b6zB(str6)) {
                            str6 = null;
                        }
                        if (str6 != null) {
                            arrayList10.add(str6);
                        }
                        f5 = f211;
                    }
                    f7 = f5;
                    listBZnQgG = BVWVeKmIb.bZnQgG(arrayList10);
                    zHFMOOd6dn3 = a9wpCYS5.HFMOOd6dn(listBZnQgG) | a9wpCYS5.HFMOOd6dn(r16);
                    Object objNypfFTf53 = a9wpCYS5.NypfFTf();
                    if (zHFMOOd6dn3) {
                        long jADIKda2 = SupportAawjf6fh_53f22f.ADIKda();
                        long jKYyJL6z2 = SupportBecsufue_41d3a8.kYyJL6z(8);
                        SupportEquals_1a8804 zSYDwg7 = SupportEquals_1a8804.AAWjF6fH;
                        k9asaxlaz2 = new k9aSAXlAz(jADIKda2, jKYyJL6z2, SupportA05t2pmh_bd99de.UhKhm3qDn(), null, null, null, 0L, 0, 0L, null, 16777208);
                        linkedHashMap3 = new LinkedHashMap(p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(listBZnQgG, 10)), 16));
                        it7 = listBZnQgG.iterator();
                        while (it7.hasNext()) {
                            Object next4 = it7.next();
                            linkedHashMap3.put(next4, SupportF6rokew_c7bf0d.f6rOkeW(vflyhMKYyJL6z, (String) next4, k9asaxlaz2, 0L, 1020));
                            it7 = it7;
                            list4 = list4;
                        }
                        list6 = list4;
                        a9wpCYS5.IlzY9q(linkedHashMap3);
                        obj13 = linkedHashMap3;
                    } else {
                        long jADIKda3 = SupportAawjf6fh_53f22f.ADIKda();
                        long jKYyJL6z3 = SupportBecsufue_41d3a8.kYyJL6z(8);
                        SupportEquals_1a8804 zSYDwg8 = SupportEquals_1a8804.AAWjF6fH;
                        k9asaxlaz2 = new k9aSAXlAz(jADIKda3, jKYyJL6z3, SupportA05t2pmh_bd99de.UhKhm3qDn(), null, null, null, 0L, 0, 0L, null, 16777208);
                        linkedHashMap3 = new LinkedHashMap(p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(listBZnQgG, 10)), 16));
                        it7 = listBZnQgG.iterator();
                        while (it7.hasNext()) {
                            Object next5 = it7.next();
                            linkedHashMap3.put(next5, SupportF6rokew_c7bf0d.f6rOkeW(vflyhMKYyJL6z, (String) next5, k9asaxlaz2, 0L, 1020));
                            it7 = it7;
                            list4 = list4;
                        }
                        list6 = list4;
                        a9wpCYS5.IlzY9q(linkedHashMap3);
                        obj13 = linkedHashMap3;
                    }
                    map6 = (Map) obj13;
                    zHFMOOd6dn4 = a9wpCYS5.HFMOOd6dn(listBZnQgG) | a9wpCYS5.HFMOOd6dn(r16) | a9wpCYS5.HFMOOd6dn(rIs4oPKOG3);
                    objNypfFTf30 = a9wpCYS5.NypfFTf();
                    if (zHFMOOd6dn4) {
                        k9asaxlaz3 = new k9aSAXlAz(SupportAawjf6fh_53f22f.ADIKda(), SupportBecsufue_41d3a8.kYyJL6z(9), SupportEquals_1a8804.wZgCypW, null, null, null, 0L, 0, 0L, null, 16777208);
                        k9asaxlaz4 = new k9aSAXlAz(SupportAawjf6fh_53f22f.ADIKda(), SupportBecsufue_41d3a8.kYyJL6z(9), SupportA05t2pmh_bd99de.UhKhm3qDn(), null, null, null, 0L, 0, 0L, null, 16777208);
                        iTbvUv = rIs4oPKOG3.tbvUv(110.0f);
                        vflyhM = r16;
                        nAWvZYE nawvzye2 = new nAWvZYE('0', '9');
                        arrayList11 = new ArrayList(vughN.nRQYckxJL(nawvzye2, 10));
                        it8 = nawvzye2.iterator();
                        while (((OO6ss) it8).hasNext()) {
                            arrayList11.add(SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, String.valueOf(((Pmd0mgK) it8).f6rOkeW()), k9asaxlaz3, 0L, 1020));
                        }
                        QM13DLl5f qM13DLl5fF6rOkeW2 = SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, ":", k9asaxlaz3, 0L, 1020);
                        linkedHashMap4 = new LinkedHashMap(p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(listBZnQgG, 10)), 16));
                        it9 = listBZnQgG.iterator();
                        while (it9.hasNext()) {
                            Object next6 = it9.next();
                            linkedHashMap4.put(next6, SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, (String) next6, k9asaxlaz4, WbezOwy.whjgU(0, iTbvUv, 0, 13), 968));
                            it9 = it9;
                            i11 = i11;
                        }
                        i12 = i11;
                        wfZqu wfzqu3 = new wfZqu(arrayList11, qM13DLl5fF6rOkeW2, linkedHashMap4);
                        a9wpCYS5.IlzY9q(wfzqu3);
                        objNypfFTf30 = wfzqu3;
                    } else {
                        k9asaxlaz3 = new k9aSAXlAz(SupportAawjf6fh_53f22f.ADIKda(), SupportBecsufue_41d3a8.kYyJL6z(9), SupportEquals_1a8804.wZgCypW, null, null, null, 0L, 0, 0L, null, 16777208);
                        k9asaxlaz4 = new k9aSAXlAz(SupportAawjf6fh_53f22f.ADIKda(), SupportBecsufue_41d3a8.kYyJL6z(9), SupportA05t2pmh_bd99de.UhKhm3qDn(), null, null, null, 0L, 0, 0L, null, 16777208);
                        iTbvUv = rIs4oPKOG3.tbvUv(110.0f);
                        vflyhM = r16;
                        nAWvZYE nawvzye3 = new nAWvZYE('0', '9');
                        arrayList11 = new ArrayList(vughN.nRQYckxJL(nawvzye3, 10));
                        it8 = nawvzye3.iterator();
                        while (((OO6ss) it8).hasNext()) {
                            arrayList11.add(SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, String.valueOf(((Pmd0mgK) it8).f6rOkeW()), k9asaxlaz3, 0L, 1020));
                        }
                        QM13DLl5f qM13DLl5fF6rOkeW3 = SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, ":", k9asaxlaz3, 0L, 1020);
                        linkedHashMap4 = new LinkedHashMap(p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(listBZnQgG, 10)), 16));
                        it9 = listBZnQgG.iterator();
                        while (it9.hasNext()) {
                            Object next7 = it9.next();
                            linkedHashMap4.put(next7, SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, (String) next7, k9asaxlaz4, WbezOwy.whjgU(0, iTbvUv, 0, 13), 968));
                            it9 = it9;
                            i11 = i11;
                        }
                        i12 = i11;
                        wfZqu wfzqu4 = new wfZqu(arrayList11, qM13DLl5fF6rOkeW3, linkedHashMap4);
                        a9wpCYS5.IlzY9q(wfzqu4);
                        objNypfFTf30 = wfzqu4;
                    }
                    wfzqu = (wfZqu) objNypfFTf30;
                    boolean zHFMOOd6dn110 = a9wpCYS5.HFMOOd6dn(list5);
                    i13 = i;
                    zL844Z2 = zHFMOOd6dn110 | a9wpCYS5.l844Z(i13);
                    objNypfFTf31 = a9wpCYS5.NypfFTf();
                    oeH2scV0n7 = oeH2scV0n;
                    if (zL844Z2) {
                        objNypfFTf31 = SupportA05t2pmh_c9af92.rj2oTU(new tnOsXP9a(i13, oeH2scV0n7, list5, 0));
                        a9wpCYS5.IlzY9q(objNypfFTf31);
                    } else {
                        objNypfFTf31 = SupportA05t2pmh_c9af92.rj2oTU(new tnOsXP9a(i13, oeH2scV0n7, list5, 0));
                        a9wpCYS5.IlzY9q(objNypfFTf31);
                    }
                    de0c1i = (Support_420b48) objNypfFTf31;
                    SupportEtxmi_4a4f7d ku1ncc8j5 = ku1ncc8j;
                    size5 = ku1ncc8j5.size();
                    set7 = set;
                    ku1ncc8j2 = ku1ncc8j5;
                    linkedHashMap5 = linkedHashMap2;
                    map7 = map2;
                    dlg4i11 = dlg4i7;
                    map8 = map4;
                    set8 = set5;
                    set9 = set6;
                    hZG6iE17 = hZG6iE11;
                    if (size5 < 2) {
                        set10 = set7;
                        de0c1i2 = de0c1i;
                        linkedHashMap6 = linkedHashMap5;
                        vflyhM2 = vflyhM;
                        map10 = map7;
                        dlg4i12 = dlg4i11;
                        map11 = map8;
                        set11 = set8;
                        set12 = set9;
                        hZG6iE18 = hZG6iE17;
                        njgezOm = null;
                    } else {
                        l3yuamda6 = (l3YuaMdA6) ku1ncc8j2.iterator();
                        if (l3yuamda6.hasNext()) {
                            NetworkCallback_dd8298.yzolvGg();
                            return null;
                        }
                        jLongValue = ((Number) ((ghIqyIBc) l3yuamda6.next()).QVd7WzeM).longValue();
                        loop4: while (true) {
                            j2 = jLongValue;
                            while (true) {
                                if (l3yuamda6.hasNext()) {
                                    break loop4;
                                    break loop4;
                                }
                                jLongValue = ((Number) ((ghIqyIBc) l3yuamda6.next()).QVd7WzeM).longValue();
                                if (j2 > jLongValue) {
                                }
                            }
                        }
                        l3yuamda7 = (l3YuaMdA6) ku1ncc8j2.iterator();
                        if (l3yuamda7.hasNext()) {
                            NetworkCallback_dd8298.yzolvGg();
                            return null;
                        }
                        jLongValue2 = ((Number) ((ghIqyIBc) l3yuamda7.next()).QVd7WzeM).longValue();
                        loop6: while (true) {
                            j3 = jLongValue2;
                            while (true) {
                                if (l3yuamda7.hasNext()) {
                                    break loop6;
                                    break loop6;
                                }
                                jLongValue2 = ((Number) ((ghIqyIBc) l3yuamda7.next()).QVd7WzeM).longValue();
                                if (j3 < jLongValue2) {
                                }
                            }
                        }
                        if (j3 <= j2) {
                            set10 = set7;
                            de0c1i2 = de0c1i;
                            linkedHashMap6 = linkedHashMap5;
                            vflyhM2 = vflyhM;
                            map10 = map7;
                            dlg4i12 = dlg4i11;
                            map11 = map8;
                            set11 = set8;
                            set12 = set9;
                            hZG6iE18 = hZG6iE17;
                        } else {
                            map9 = new HashMap();
                            it10 = ku1ncc8j2.iterator();
                            zoc2e2 = null;
                            zoc2E zoc2e5 = null;
                            while (true) {
                                l3yuamda8 = (l3YuaMdA6) it10;
                                if (l3yuamda8.hasNext()) {
                                    break;
                                    break;
                                }
                                ghIqyIBc ghiqyibc2 = (ghIqyIBc) l3yuamda8.next();
                                Iterator it14 = it10;
                                str5 = (String) ghiqyibc2.f6rOkeW();
                                Support_420b48 de0c1i5 = de0c1i;
                                String str11 = (String) ghiqyibc2.whjgU();
                                if (set7.contains(str5)) {
                                    map12 = map9;
                                    set7 = set7;
                                    linkedHashMap5 = linkedHashMap5;
                                    vflyhM = vflyhM;
                                    map7 = map7;
                                    dlg4i11 = dlg4i11;
                                    map8 = map8;
                                    set8 = set8;
                                    set9 = set9;
                                    hZG6iE17 = hZG6iE17;
                                } else {
                                    map12 = map9;
                                    set7 = set7;
                                    linkedHashMap5 = linkedHashMap5;
                                    vflyhM = vflyhM;
                                    map7 = map7;
                                    dlg4i11 = dlg4i11;
                                    map8 = map8;
                                    set8 = set8;
                                    set9 = set9;
                                    hZG6iE17 = hZG6iE17;
                                }
                                set9 = set9;
                                hZG6iE17 = hZG6iE17;
                                it10 = it14;
                                map9 = map12;
                                set7 = set7;
                                de0c1i = de0c1i5;
                                map7 = map7;
                                dlg4i11 = dlg4i11;
                                map8 = map8;
                                set8 = set8;
                                linkedHashMap5 = linkedHashMap5;
                                vflyhM = vflyhM;
                            }
                            set10 = set7;
                            de0c1i2 = de0c1i;
                            linkedHashMap6 = linkedHashMap5;
                            vflyhM2 = vflyhM;
                            map10 = map7;
                            dlg4i12 = dlg4i11;
                            map11 = map8;
                            set11 = set8;
                            set12 = set9;
                            hZG6iE18 = hZG6iE17;
                            if (zoc2e2 == null) {
                            }
                        }
                        njgezOm = null;
                    }
                    Support_d4d68a bcoboemnlNxY6Wnl28 = SupportA05t2pmh_c9af92.nxY6Wnl(njgezOm, a9wpCYS5);
                    Support_d4d68a bcoboemnlWZgCypW2 = SupportA05t2pmh_c9af92.wZgCypW(JEwy4wf6.f6rOkeW(), a9wpCYS5);
                    k77fg = (K77fg) a9wpCYS5.QVd7WzeM(RyRPy.ETXmI);
                    ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
                    njgezOm2 = njgezOm;
                    Support_1d9714 xxxbs8L844Z5 = Suki_32756f.l844Z(ag92vGOx1);
                    bcoboemnl30 = bcoboemnlNxY6Wnl28;
                    bcoboemnl31 = bcoboemnlWZgCypW2;
                    set13 = set12;
                    uTZMx utzmxF6rOkeW2 = f5wae.f6rOkeW(NetworkCallback_011370.ezDzCv6, SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS5, 0);
                    iHashCode = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                    SupportUgssdblux_0b671b sLvc5MhEfpUr12 = a9wpCYS5.efpUr();
                    Support_1d9714 xxxbs8HnbcH12 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8L844Z5);
                    kJ6awnFR5QVd7WzeM = H6OWkXZ5h.QVd7WzeM(Support_4c702f.whjgU, a9wpCYS5);
                    if (a9wpCYS5.JDp16()) {
                        a9wpCYS5.ETXmI(kJ6awnFR5QVd7WzeM);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    b4nhmkOZiPCMOplmOO = H6OWkXZ5h.pCMOplmOO(a9wpCYS5, utzmxF6rOkeW2, a9wpCYS5, sLvc5MhEfpUr12);
                    if (a9wpCYS5.JDp16()) {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS5, iHashCode, b4nhmkOZiPCMOplmOO);
                    } else {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS5, iHashCode, b4nhmkOZiPCMOplmOO);
                    }
                    SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH12);
                    Support_1d9714 xxxbs8WhjgU4 = androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 20.0f), SupportAawjf6fh_53f22f.ADIKda(), SupportA05t2pmh_a6ff8b.l844Z);
                    Object[] objArr2 = {list5, Float.valueOf(SupportAawjf6fh_221c58.ul9uLJUM(bcoboemnl29)), Long.valueOf(j5)};
                    boolean zADIKda7 = a9wpCYS5.ADIKda(list5) | a9wpCYS5.ul9uLJUM(fJYycKj2) | a9wpCYS5.HFMOOd6dn(oeH2scV0n7) | a9wpCYS5.l844Z(i13) | a9wpCYS5.ul9uLJUM(fJYycKj);
                    dlg4i13 = dlg4i2;
                    zHFMOOd6dn5 = zADIKda7 | a9wpCYS5.HFMOOd6dn(dlg4i13);
                    objNypfFTf32 = a9wpCYS5.NypfFTf();
                    if (zHFMOOd6dn5) {
                        objNypfFTf32 = new Dt9EQlL(dlg4i13, list5, fJYycKj, fJYycKj2, oeH2scV0n7, i13, bcoboemnl26);
                        list7 = list5;
                        f8 = fJYycKj2;
                        oeH2scV0n8 = oeH2scV0n7;
                        i14 = i13;
                        a9wpCYS5.IlzY9q(objNypfFTf32);
                    } else {
                        objNypfFTf32 = new Dt9EQlL(dlg4i13, list5, fJYycKj, fJYycKj2, oeH2scV0n7, i13, bcoboemnl26);
                        list7 = list5;
                        f8 = fJYycKj2;
                        oeH2scV0n8 = oeH2scV0n7;
                        i14 = i13;
                        a9wpCYS5.IlzY9q(objNypfFTf32);
                    }
                    Support_1d9714 xxxbs8EzDzCv7 = xSvDYbMr.ezDzCv6(xxxbs8WhjgU4, objArr2, (PointerInputEventHandler) objNypfFTf32);
                    Support_2ada6a brWb7vUl9uLJUM10 = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                    iHashCode2 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                    SupportUgssdblux_0b671b sLvc5MhEfpUr13 = a9wpCYS5.efpUr();
                    Support_1d9714 xxxbs8HnbcH13 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8EzDzCv7);
                    kJ6awnFR5F6rOkeW = SupportF6rokew_5c7f72.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                        a9wpCYS5.ETXmI(kJ6awnFR5F6rOkeW);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    b4nhmkOZiADIKda = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7vUl9uLJUM10, a9wpCYS5, sLvc5MhEfpUr13);
                    if (a9wpCYS5.JDp16()) {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS5, iHashCode2, b4nhmkOZiADIKda);
                    } else {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS5, iHashCode2, b4nhmkOZiADIKda);
                    }
                    SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH13);
                    Support_1d9714 xxxbs8U7AVZt7 = SupportA05t2pmh_8603db.u7AVZt5(Suki_32756f.l844Z(ag92vGOx1));
                    Support_2ada6a brWb7vUl9uLJUM11 = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                    iHashCode3 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                    SupportUgssdblux_0b671b sLvc5MhEfpUr14 = a9wpCYS5.efpUr();
                    Support_1d9714 xxxbs8HnbcH14 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8U7AVZt7);
                    kJ6awnFR5F6rOkeW2 = SupportF6rokew_5c7f72.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                        a9wpCYS5.ETXmI(kJ6awnFR5F6rOkeW2);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    b4nhmkOZiADIKda2 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7vUl9uLJUM11, a9wpCYS5, sLvc5MhEfpUr14);
                    if (a9wpCYS5.JDp16()) {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode3, a9wpCYS5, iHashCode3, b4nhmkOZiADIKda2);
                    } else {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode3, a9wpCYS5, iHashCode3, b4nhmkOZiADIKda2);
                    }
                    SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH14);
                    zUl9uLJUM2 = a9wpCYS5.ul9uLJUM(f8) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(fJYycKj) | a9wpCYS5.ul9uLJUM(fYjE2wtb2);
                    objNypfFTf33 = a9wpCYS5.NypfFTf();
                    if (zUl9uLJUM2) {
                        objNypfFTf33 = new Z7J1k(fYjE2wtb2, f8, fJYycKj, oeH2scV0n8, i14, bcoboemnl26, 1);
                        a9wpCYS5.IlzY9q(objNypfFTf33);
                    } else {
                        objNypfFTf33 = new Z7J1k(fYjE2wtb2, f8, fJYycKj, oeH2scV0n8, i14, bcoboemnl26, 1);
                        a9wpCYS5.IlzY9q(objNypfFTf33);
                    }
                    Support_1d9714 xxxbs8LyrUgTu2 = Suki_32756f.LyrUgTu(Suki_32756f.ezDzCv6(SupportEzdzcv6_eee0ac.AAWjF6fH(ag92vGOx1, (Support_c5689e) objNypfFTf33), 1.0f), fLyrUgTu);
                    oeH2scV0n9 = oeH2scV0n2;
                    boolean zHFMOOd6dn25 = a9wpCYS5.HFMOOd6dn(oeH2scV0n9) | a9wpCYS5.ul9uLJUM(fJYycKj);
                    oeH2scV0n10 = oeH2scV0n3;
                    boolean zHFMOOd6dn26 = zHFMOOd6dn25 | a9wpCYS5.HFMOOd6dn(oeH2scV0n10);
                    oeH2scV0n11 = oeH2scV0n4;
                    zHFMOOd6dn6 = zHFMOOd6dn26 | a9wpCYS5.HFMOOd6dn(oeH2scV0n11) | a9wpCYS5.l844Z(i14) | a9wpCYS5.l844Z(i12) | a9wpCYS5.ADIKda(list6) | a9wpCYS5.ADIKda(list7) | a9wpCYS5.HFMOOd6dn(de0c1i2) | a9wpCYS5.ADIKda(map6);
                    objNypfFTf34 = a9wpCYS5.NypfFTf();
                    if (zHFMOOd6dn6) {
                        final List list13 = list7;
                        final int i210 = i14;
                        final int i211 = i12;
                        final List list14 = list6;
                        objNypfFTf34 = new Support_c5689e() { // from class: lGdo9
                            /* JADX WARN: Code duplicated, block: B:73:0x03cc  */
                            @Override // support.Support_c5689e
                            public final Object invoke(Object obj15) {
                                char c;
                                float f212;
                                float f213;
                                float f214;
                                float f215;
                                float f216;
                                float f217;
                                xG1gGP xg1ggp;
                                float f218;
                                int i212;
                                int i213;
                                lGdo9 lgdo9 = this;
                                Support_9a0988 gH189hEdB = (Support_9a0988) obj15;
                                gH189hEdB.getClass();
                                long j7 = 4294967295L;
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                List<SupportEtxmi_e99cb3> list15 = (List) oeH2scV0n9.f6rOkeW();
                                boolean zIsEmpty = list15.isEmpty();
                                float f33 = fJYycKj;
                                float f34 = 3.0f;
                                float f35 = 1000.0f;
                                float f36 = 0.0f;
                                if (!zIsEmpty) {
                                    float fJYycKj5 = gH189hEdB.JYycKj(3.0f);
                                    for (SupportEtxmi_e99cb3 wgml1v : list15) {
                                        float f37 = (wgml1v.ADIKda / f35) * f33;
                                        float f38 = (wgml1v.AAWjF6fH / f35) * f33;
                                        long jResolveSliderAccentComposeColor = ThemeColorManager.resolveSliderAccentComposeColor(SupportAawjf6fh_53f22f.LjzdkTaiR);
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f36)) & j7) | (((long) Float.floatToRawIntBits(f37)) << 32);
                                        float f39 = f38 - f37;
                                        if (f39 < 1.0f) {
                                            f39 = 1.0f;
                                        }
                                        Support_9a0988.IexGxNR(gH189hEdB, jResolveSliderAccentComposeColor, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f39)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj5)) & j7), 0.0f, null, 120);
                                        f34 = 3.0f;
                                        f35 = 1000.0f;
                                        f36 = 0.0f;
                                        j7 = j7;
                                    }
                                }
                                float f310 = f36;
                                long j8 = j7;
                                float f311 = f34;
                                float f312 = f35;
                                SupportEtxmi_e99cb3 wgml1v2 = (SupportEtxmi_e99cb3) oeH2scV0n10.f6rOkeW();
                                if (wgml1v2 != null) {
                                    long j9 = wgml1v2.AAWjF6fH;
                                    float f40 = (wgml1v2.ADIKda / f312) * f33;
                                    float f41 = (j9 / f312) * f33;
                                    float f42 = f41 - f40;
                                    if (f42 < 1.0f) {
                                        f42 = 1.0f;
                                    }
                                    long jResolveSliderAccentComposeColor2 = ThemeColorManager.resolveSliderAccentComposeColor(SupportAawjf6fh_53f22f.LjzdkTaiR);
                                    f212 = f312;
                                    f213 = fIntBitsToFloat;
                                    c = 0;
                                    gH189hEdB = gH189hEdB;
                                    f214 = 2.0f;
                                    Support_9a0988.IexGxNR(gH189hEdB, SupportAawjf6fh_e30dd9.ezDzCv6(jResolveSliderAccentComposeColor2, 0.18f), (((long) Float.floatToRawIntBits(f310)) & j8) | (((long) Float.floatToRawIntBits(f40)) << 32), (((long) Float.floatToRawIntBits(f213)) & j8) | (((long) Float.floatToRawIntBits(f42)) << 32), 0.0f, null, 120);
                                    float fJYycKj6 = gH189hEdB.JYycKj(2.0f);
                                    Support_9a0988.IexGxNR(gH189hEdB, jResolveSliderAccentComposeColor2, (((long) Float.floatToRawIntBits(f310)) & j8) | (((long) Float.floatToRawIntBits(f40)) << 32), (((long) Float.floatToRawIntBits(f213)) & j8) | (((long) Float.floatToRawIntBits(fJYycKj6)) << 32), 0.0f, null, 120);
                                    Long l = (Long) oeH2scV0n11.f6rOkeW();
                                    Long l2 = (l == null || l.longValue() >= j9) ? null : l;
                                    if (l2 != null) {
                                        float fMax = Math.max(f40, (l2.longValue() / f212) * f33);
                                        long jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(SupportAawjf6fh_53f22f.JDp16, 0.22f);
                                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(f310)) & j8);
                                        float f43 = f41 - fMax;
                                        if (f43 < 1.0f) {
                                            f43 = 1.0f;
                                        }
                                        Support_9a0988.IexGxNR(gH189hEdB, jEzDzCv6, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f43)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), 0.0f, null, 120);
                                    }
                                    Support_9a0988.IexGxNR(gH189hEdB, l2 != null ? SupportAawjf6fh_53f22f.JDp16 : jResolveSliderAccentComposeColor2, (((long) Float.floatToRawIntBits(f41 - fJYycKj6)) << 32) | (((long) Float.floatToRawIntBits(f310)) & j8), (((long) Float.floatToRawIntBits(fJYycKj6)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), 0.0f, null, 120);
                                } else {
                                    c = 0;
                                    f212 = f312;
                                    f213 = fIntBitsToFloat;
                                    f214 = 2.0f;
                                }
                                float f44 = f33;
                                Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.rGxYDgGQl, (((long) Float.floatToRawIntBits(f310)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), 0.0f, 0, null, 0.0f, 504);
                                int i214 = i210;
                                int i215 = 1;
                                float f45 = f44 / (i214 < 1 ? 1 : i214);
                                int i216 = 0;
                                boolean z8 = f45 >= f311;
                                int i32 = i211;
                                if (i32 >= 1 && i32 >= 0) {
                                    while (true) {
                                        float f46 = i216 * f44;
                                        int i33 = i215;
                                        int i34 = i216;
                                        int i35 = i214;
                                        Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.nxY6Wnl, (((long) Float.floatToRawIntBits(f46)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), (((long) Float.floatToRawIntBits(f46)) << 32) | (((long) Float.floatToRawIntBits(f213 - gH189hEdB.JYycKj(6.0f))) & j8), 0.0f, 0, null, 0.0f, 504);
                                        QM13DLl5f qM13DLl5f = (QM13DLl5f) list14.get(i34);
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f, 0L, (((long) Float.floatToRawIntBits(f46 - (((int) (qM13DLl5f.ezDzCv6 >> 32)) / 2))) << 32) | (((long) Float.floatToRawIntBits(gH189hEdB.JYycKj(f214))) & j8), 0.0f, null, 0, 250);
                                        int i36 = i32;
                                        if (i34 >= i36) {
                                            f215 = f44;
                                            f216 = f214;
                                            f217 = 4.0f;
                                            i212 = i36;
                                        } else if (z8) {
                                            int i37 = i33;
                                            while (true) {
                                                i213 = i35;
                                                if (i37 >= i213) {
                                                    break;
                                                }
                                                float f47 = (i37 * f45) + f46;
                                                int i38 = i36;
                                                int i39 = i37;
                                                i35 = i213;
                                                Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.O6GpiiET, (((long) Float.floatToRawIntBits(f47)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), (((long) Float.floatToRawIntBits(f47)) << 32) | (((long) Float.floatToRawIntBits(f213 - (i37 % (i213 / 2) == 0 ? gH189hEdB.JYycKj(4.0f) : gH189hEdB.JYycKj(2.5f)))) & j8), 0.0f, 0, null, 0.0f, 504);
                                                i37 = i39 + 1;
                                                i36 = i38;
                                                f44 = f44;
                                                f214 = f214;
                                            }
                                            i35 = i213;
                                            f215 = f44;
                                            f216 = f214;
                                            f217 = 4.0f;
                                            i212 = i36;
                                        } else {
                                            f215 = f44;
                                            f216 = f214;
                                            f217 = 4.0f;
                                            i212 = i36;
                                            float f48 = f215 / 4.0f;
                                            int i310 = i33;
                                            while (i310 < 4) {
                                                float f49 = (i310 * f48) + f46;
                                                Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.rj2oTU, (((long) Float.floatToRawIntBits(f49)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), (((long) Float.floatToRawIntBits(f49)) << 32) | (((long) Float.floatToRawIntBits(f213 - gH189hEdB.JYycKj(f311))) & j8), 0.0f, 0, null, 0.0f, 504);
                                                i310++;
                                                f311 = 3.0f;
                                            }
                                        }
                                        if (i34 == i212) {
                                            break;
                                        }
                                        i216 = i34 + 1;
                                        i32 = i212;
                                        i215 = i33;
                                        f44 = f215;
                                        i214 = i35;
                                        f311 = 3.0f;
                                        f214 = f216;
                                    }
                                } else {
                                    f215 = f44;
                                    f216 = f214;
                                    f217 = 4.0f;
                                }
                                List list16 = list13;
                                if (!list16.isEmpty()) {
                                    List<xG1gGP> listPKfbhz1 = BVWVeKmIb.pKfbhz1(list16, new hmdnWs(3));
                                    long j10 = SupportAawjf6fh_53f22f.lfEweIeJ;
                                    float fJYycKj7 = gH189hEdB.JYycKj(f217);
                                    float fJYycKj8 = gH189hEdB.JYycKj(3.0f);
                                    float fJYycKj9 = (gH189hEdB.JYycKj(12.0f) / f216) - gH189hEdB.JYycKj(1.0f);
                                    xG1gGP xg1ggp2 = (xG1gGP) de0c1i2.getValue();
                                    for (xG1gGP xg1ggp3 : listPKfbhz1) {
                                        if (NetworkCallback_011370.efpUr(xg1ggp3, xg1ggp2)) {
                                            xg1ggp = xg1ggp2;
                                            f218 = f215;
                                        } else {
                                            QM13DLl5f qM13DLl5f2 = (QM13DLl5f) map6.get(xg1ggp3.whjgU);
                                            if (qM13DLl5f2 == null) {
                                                xg1ggp = xg1ggp2;
                                                f218 = f215;
                                            } else {
                                                long j11 = qM13DLl5f2.ezDzCv6;
                                                float f50 = f215;
                                                float fEzDzCv7 = H6OWkXZ5h.ezDzCv6(xg1ggp3.f6rOkeW, f212, f50, fJYycKj9);
                                                float f51 = (int) (j11 >> 32);
                                                float fJYycKj10 = fJYycKj7 - gH189hEdB.JYycKj(f216);
                                                float fJYycKj11 = gH189hEdB.JYycKj(f217) + ((int) (j11 & j8));
                                                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fEzDzCv7)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10)) & j8);
                                                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(fJYycKj11)) & j8) | (((long) Float.floatToRawIntBits((fJYycKj8 * 2.0f) + f51)) << 32);
                                                float fJYycKj12 = gH189hEdB.JYycKj(2.0f);
                                                long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(fJYycKj12)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj12)) & j8);
                                                f218 = f50;
                                                xg1ggp = xg1ggp2;
                                                gH189hEdB = gH189hEdB;
                                                Support_9a0988.u7AVZt5(gH189hEdB, j10, jFloatToRawIntBits3, jFloatToRawIntBits4, jFloatToRawIntBits5, null, 0.0f, 240);
                                                Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.QVd7WzeM, (((long) Float.floatToRawIntBits(fEzDzCv7)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10)) & j8), (((long) Float.floatToRawIntBits(fEzDzCv7)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10 + fJYycKj11)) & j8), gH189hEdB.JYycKj(1.0f), 0, null, 0.0f, 496);
                                                SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f2, 0L, (((long) Float.floatToRawIntBits(fEzDzCv7 + fJYycKj8)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj7)) & j8), 0.0f, null, 0, 250);
                                            }
                                        }
                                        fJYycKj9 = fJYycKj9;
                                        xg1ggp2 = xg1ggp;
                                        list16 = list16;
                                        f215 = f218;
                                        j10 = j10;
                                        f216 = 2.0f;
                                        f217 = 4.0f;
                                        f212 = 1000.0f;
                                        lgdo9 = this;
                                    }
                                }
                                List list17 = list16;
                                float f52 = f215;
                                if (!list17.isEmpty()) {
                                    long j12 = SupportAawjf6fh_53f22f.lfEweIeJ;
                                    Iterator it15 = list17.iterator();
                                    while (it15.hasNext()) {
                                        float f53 = (((xG1gGP) it15.next()).f6rOkeW / 1000.0f) * f52;
                                        long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(f53)) << 32) | (((long) Float.floatToRawIntBits(f310)) & j8);
                                        long jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits(f53)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8);
                                        float fJYycKj13 = gH189hEdB.JYycKj(1.5f);
                                        Support_9a0988 gH189hEdB2 = gH189hEdB;
                                        long j13 = j12;
                                        Support_9a0988.rGxYDgGQl(gH189hEdB2, j13, jFloatToRawIntBits6, jFloatToRawIntBits7, fJYycKj13, 0, null, 0.0f, 496);
                                        j12 = j13;
                                        float fJYycKj14 = gH189hEdB2.JYycKj(12.0f);
                                        float fJYycKj15 = gH189hEdB2.JYycKj(8.0f);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
                                        float f54 = fJYycKj14 / 2.0f;
                                        oEaADF6rOkeW.AAWjF6fH(f53 - f54, f310);
                                        oEaADF6rOkeW.ADIKda(f54 + f53, f310);
                                        oEaADF6rOkeW.ADIKda(f53, fJYycKj15);
                                        oEaADF6rOkeW.UgSSdblux();
                                        Support_9a0988.vw9q9qHLp(gH189hEdB2, oEaADF6rOkeW, j12, 0.0f, null, 60);
                                        gH189hEdB = gH189hEdB2;
                                    }
                                }
                                return SupportTostring_a86e5b.f6rOkeW;
                            }
                        };
                        a9wpCYS5.IlzY9q(objNypfFTf34);
                    } else {
                        final List list15 = list7;
                        final int i212 = i14;
                        final int i213 = i12;
                        final List list16 = list6;
                        objNypfFTf34 = new Support_c5689e() { // from class: lGdo9
                            /* JADX WARN: Code duplicated, block: B:73:0x03cc  */
                            @Override // support.Support_c5689e
                            public final Object invoke(Object obj15) {
                                char c;
                                float f212;
                                float f213;
                                float f214;
                                float f215;
                                float f216;
                                float f217;
                                xG1gGP xg1ggp;
                                float f218;
                                int i214;
                                int i215;
                                lGdo9 lgdo9 = this;
                                Support_9a0988 gH189hEdB = (Support_9a0988) obj15;
                                gH189hEdB.getClass();
                                long j7 = 4294967295L;
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                List<SupportEtxmi_e99cb3> list17 = (List) oeH2scV0n9.f6rOkeW();
                                boolean zIsEmpty = list17.isEmpty();
                                float f33 = fJYycKj;
                                float f34 = 3.0f;
                                float f35 = 1000.0f;
                                float f36 = 0.0f;
                                if (!zIsEmpty) {
                                    float fJYycKj5 = gH189hEdB.JYycKj(3.0f);
                                    for (SupportEtxmi_e99cb3 wgml1v : list17) {
                                        float f37 = (wgml1v.ADIKda / f35) * f33;
                                        float f38 = (wgml1v.AAWjF6fH / f35) * f33;
                                        long jResolveSliderAccentComposeColor = ThemeColorManager.resolveSliderAccentComposeColor(SupportAawjf6fh_53f22f.LjzdkTaiR);
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f36)) & j7) | (((long) Float.floatToRawIntBits(f37)) << 32);
                                        float f39 = f38 - f37;
                                        if (f39 < 1.0f) {
                                            f39 = 1.0f;
                                        }
                                        Support_9a0988.IexGxNR(gH189hEdB, jResolveSliderAccentComposeColor, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f39)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj5)) & j7), 0.0f, null, 120);
                                        f34 = 3.0f;
                                        f35 = 1000.0f;
                                        f36 = 0.0f;
                                        j7 = j7;
                                    }
                                }
                                float f310 = f36;
                                long j8 = j7;
                                float f311 = f34;
                                float f312 = f35;
                                SupportEtxmi_e99cb3 wgml1v2 = (SupportEtxmi_e99cb3) oeH2scV0n10.f6rOkeW();
                                if (wgml1v2 != null) {
                                    long j9 = wgml1v2.AAWjF6fH;
                                    float f40 = (wgml1v2.ADIKda / f312) * f33;
                                    float f41 = (j9 / f312) * f33;
                                    float f42 = f41 - f40;
                                    if (f42 < 1.0f) {
                                        f42 = 1.0f;
                                    }
                                    long jResolveSliderAccentComposeColor2 = ThemeColorManager.resolveSliderAccentComposeColor(SupportAawjf6fh_53f22f.LjzdkTaiR);
                                    f212 = f312;
                                    f213 = fIntBitsToFloat;
                                    c = 0;
                                    gH189hEdB = gH189hEdB;
                                    f214 = 2.0f;
                                    Support_9a0988.IexGxNR(gH189hEdB, SupportAawjf6fh_e30dd9.ezDzCv6(jResolveSliderAccentComposeColor2, 0.18f), (((long) Float.floatToRawIntBits(f310)) & j8) | (((long) Float.floatToRawIntBits(f40)) << 32), (((long) Float.floatToRawIntBits(f213)) & j8) | (((long) Float.floatToRawIntBits(f42)) << 32), 0.0f, null, 120);
                                    float fJYycKj6 = gH189hEdB.JYycKj(2.0f);
                                    Support_9a0988.IexGxNR(gH189hEdB, jResolveSliderAccentComposeColor2, (((long) Float.floatToRawIntBits(f310)) & j8) | (((long) Float.floatToRawIntBits(f40)) << 32), (((long) Float.floatToRawIntBits(f213)) & j8) | (((long) Float.floatToRawIntBits(fJYycKj6)) << 32), 0.0f, null, 120);
                                    Long l = (Long) oeH2scV0n11.f6rOkeW();
                                    Long l2 = (l == null || l.longValue() >= j9) ? null : l;
                                    if (l2 != null) {
                                        float fMax = Math.max(f40, (l2.longValue() / f212) * f33);
                                        long jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(SupportAawjf6fh_53f22f.JDp16, 0.22f);
                                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(f310)) & j8);
                                        float f43 = f41 - fMax;
                                        if (f43 < 1.0f) {
                                            f43 = 1.0f;
                                        }
                                        Support_9a0988.IexGxNR(gH189hEdB, jEzDzCv6, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f43)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), 0.0f, null, 120);
                                    }
                                    Support_9a0988.IexGxNR(gH189hEdB, l2 != null ? SupportAawjf6fh_53f22f.JDp16 : jResolveSliderAccentComposeColor2, (((long) Float.floatToRawIntBits(f41 - fJYycKj6)) << 32) | (((long) Float.floatToRawIntBits(f310)) & j8), (((long) Float.floatToRawIntBits(fJYycKj6)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), 0.0f, null, 120);
                                } else {
                                    c = 0;
                                    f212 = f312;
                                    f213 = fIntBitsToFloat;
                                    f214 = 2.0f;
                                }
                                float f44 = f33;
                                Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.rGxYDgGQl, (((long) Float.floatToRawIntBits(f310)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), 0.0f, 0, null, 0.0f, 504);
                                int i216 = i212;
                                int i217 = 1;
                                float f45 = f44 / (i216 < 1 ? 1 : i216);
                                int i218 = 0;
                                boolean z8 = f45 >= f311;
                                int i32 = i213;
                                if (i32 >= 1 && i32 >= 0) {
                                    while (true) {
                                        float f46 = i218 * f44;
                                        int i33 = i217;
                                        int i34 = i218;
                                        int i35 = i216;
                                        Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.nxY6Wnl, (((long) Float.floatToRawIntBits(f46)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), (((long) Float.floatToRawIntBits(f46)) << 32) | (((long) Float.floatToRawIntBits(f213 - gH189hEdB.JYycKj(6.0f))) & j8), 0.0f, 0, null, 0.0f, 504);
                                        QM13DLl5f qM13DLl5f = (QM13DLl5f) list16.get(i34);
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f, 0L, (((long) Float.floatToRawIntBits(f46 - (((int) (qM13DLl5f.ezDzCv6 >> 32)) / 2))) << 32) | (((long) Float.floatToRawIntBits(gH189hEdB.JYycKj(f214))) & j8), 0.0f, null, 0, 250);
                                        int i36 = i32;
                                        if (i34 >= i36) {
                                            f215 = f44;
                                            f216 = f214;
                                            f217 = 4.0f;
                                            i214 = i36;
                                        } else if (z8) {
                                            int i37 = i33;
                                            while (true) {
                                                i215 = i35;
                                                if (i37 >= i215) {
                                                    break;
                                                }
                                                float f47 = (i37 * f45) + f46;
                                                int i38 = i36;
                                                int i39 = i37;
                                                i35 = i215;
                                                Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.O6GpiiET, (((long) Float.floatToRawIntBits(f47)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), (((long) Float.floatToRawIntBits(f47)) << 32) | (((long) Float.floatToRawIntBits(f213 - (i37 % (i215 / 2) == 0 ? gH189hEdB.JYycKj(4.0f) : gH189hEdB.JYycKj(2.5f)))) & j8), 0.0f, 0, null, 0.0f, 504);
                                                i37 = i39 + 1;
                                                i36 = i38;
                                                f44 = f44;
                                                f214 = f214;
                                            }
                                            i35 = i215;
                                            f215 = f44;
                                            f216 = f214;
                                            f217 = 4.0f;
                                            i214 = i36;
                                        } else {
                                            f215 = f44;
                                            f216 = f214;
                                            f217 = 4.0f;
                                            i214 = i36;
                                            float f48 = f215 / 4.0f;
                                            int i310 = i33;
                                            while (i310 < 4) {
                                                float f49 = (i310 * f48) + f46;
                                                Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.rj2oTU, (((long) Float.floatToRawIntBits(f49)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8), (((long) Float.floatToRawIntBits(f49)) << 32) | (((long) Float.floatToRawIntBits(f213 - gH189hEdB.JYycKj(f311))) & j8), 0.0f, 0, null, 0.0f, 504);
                                                i310++;
                                                f311 = 3.0f;
                                            }
                                        }
                                        if (i34 == i214) {
                                            break;
                                        }
                                        i218 = i34 + 1;
                                        i32 = i214;
                                        i217 = i33;
                                        f44 = f215;
                                        i216 = i35;
                                        f311 = 3.0f;
                                        f214 = f216;
                                    }
                                } else {
                                    f215 = f44;
                                    f216 = f214;
                                    f217 = 4.0f;
                                }
                                List list18 = list15;
                                if (!list18.isEmpty()) {
                                    List<xG1gGP> listPKfbhz1 = BVWVeKmIb.pKfbhz1(list18, new hmdnWs(3));
                                    long j10 = SupportAawjf6fh_53f22f.lfEweIeJ;
                                    float fJYycKj7 = gH189hEdB.JYycKj(f217);
                                    float fJYycKj8 = gH189hEdB.JYycKj(3.0f);
                                    float fJYycKj9 = (gH189hEdB.JYycKj(12.0f) / f216) - gH189hEdB.JYycKj(1.0f);
                                    xG1gGP xg1ggp2 = (xG1gGP) de0c1i2.getValue();
                                    for (xG1gGP xg1ggp3 : listPKfbhz1) {
                                        if (NetworkCallback_011370.efpUr(xg1ggp3, xg1ggp2)) {
                                            xg1ggp = xg1ggp2;
                                            f218 = f215;
                                        } else {
                                            QM13DLl5f qM13DLl5f2 = (QM13DLl5f) map6.get(xg1ggp3.whjgU);
                                            if (qM13DLl5f2 == null) {
                                                xg1ggp = xg1ggp2;
                                                f218 = f215;
                                            } else {
                                                long j11 = qM13DLl5f2.ezDzCv6;
                                                float f50 = f215;
                                                float fEzDzCv7 = H6OWkXZ5h.ezDzCv6(xg1ggp3.f6rOkeW, f212, f50, fJYycKj9);
                                                float f51 = (int) (j11 >> 32);
                                                float fJYycKj10 = fJYycKj7 - gH189hEdB.JYycKj(f216);
                                                float fJYycKj11 = gH189hEdB.JYycKj(f217) + ((int) (j11 & j8));
                                                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fEzDzCv7)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10)) & j8);
                                                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(fJYycKj11)) & j8) | (((long) Float.floatToRawIntBits((fJYycKj8 * 2.0f) + f51)) << 32);
                                                float fJYycKj12 = gH189hEdB.JYycKj(2.0f);
                                                long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(fJYycKj12)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj12)) & j8);
                                                f218 = f50;
                                                xg1ggp = xg1ggp2;
                                                gH189hEdB = gH189hEdB;
                                                Support_9a0988.u7AVZt5(gH189hEdB, j10, jFloatToRawIntBits3, jFloatToRawIntBits4, jFloatToRawIntBits5, null, 0.0f, 240);
                                                Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_53f22f.QVd7WzeM, (((long) Float.floatToRawIntBits(fEzDzCv7)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10)) & j8), (((long) Float.floatToRawIntBits(fEzDzCv7)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10 + fJYycKj11)) & j8), gH189hEdB.JYycKj(1.0f), 0, null, 0.0f, 496);
                                                SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f2, 0L, (((long) Float.floatToRawIntBits(fEzDzCv7 + fJYycKj8)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj7)) & j8), 0.0f, null, 0, 250);
                                            }
                                        }
                                        fJYycKj9 = fJYycKj9;
                                        xg1ggp2 = xg1ggp;
                                        list18 = list18;
                                        f215 = f218;
                                        j10 = j10;
                                        f216 = 2.0f;
                                        f217 = 4.0f;
                                        f212 = 1000.0f;
                                        lgdo9 = this;
                                    }
                                }
                                List list19 = list18;
                                float f52 = f215;
                                if (!list19.isEmpty()) {
                                    long j12 = SupportAawjf6fh_53f22f.lfEweIeJ;
                                    Iterator it15 = list19.iterator();
                                    while (it15.hasNext()) {
                                        float f53 = (((xG1gGP) it15.next()).f6rOkeW / 1000.0f) * f52;
                                        long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(f53)) << 32) | (((long) Float.floatToRawIntBits(f310)) & j8);
                                        long jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits(f53)) << 32) | (((long) Float.floatToRawIntBits(f213)) & j8);
                                        float fJYycKj13 = gH189hEdB.JYycKj(1.5f);
                                        Support_9a0988 gH189hEdB2 = gH189hEdB;
                                        long j13 = j12;
                                        Support_9a0988.rGxYDgGQl(gH189hEdB2, j13, jFloatToRawIntBits6, jFloatToRawIntBits7, fJYycKj13, 0, null, 0.0f, 496);
                                        j12 = j13;
                                        float fJYycKj14 = gH189hEdB2.JYycKj(12.0f);
                                        float fJYycKj15 = gH189hEdB2.JYycKj(8.0f);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
                                        float f54 = fJYycKj14 / 2.0f;
                                        oEaADF6rOkeW.AAWjF6fH(f53 - f54, f310);
                                        oEaADF6rOkeW.ADIKda(f54 + f53, f310);
                                        oEaADF6rOkeW.ADIKda(f53, fJYycKj15);
                                        oEaADF6rOkeW.UgSSdblux();
                                        Support_9a0988.vw9q9qHLp(gH189hEdB2, oEaADF6rOkeW, j12, 0.0f, null, 60);
                                        gH189hEdB = gH189hEdB2;
                                    }
                                }
                                return SupportTostring_a86e5b.f6rOkeW;
                            }
                        };
                        a9wpCYS5.IlzY9q(objNypfFTf34);
                    }
                    wUzRf.f6rOkeW(xxxbs8LyrUgTu2, (Support_c5689e) objNypfFTf34, a9wpCYS5, 0);
                    a9wpCYS5.rGxYDgGQl();
                    a9wpCYS5.rGxYDgGQl();
                    Support_1d9714 xxxbs8UgSSdblux3 = Suki_32756f.UgSSdblux(new LayoutWeightElement(1.0f, true), 1.0f);
                    objNypfFTf35 = a9wpCYS5.NypfFTf();
                    if (objNypfFTf35 == ss1Var4) {
                        i15 = 4;
                        objNypfFTf35 = new fOPxr3O(rdgezzxe, 4);
                        a9wpCYS5.IlzY9q(objNypfFTf35);
                    } else {
                        i15 = 4;
                    }
                    TsukiUiKit.setTimelineViewportHeightPx(rdgezzxe.HFMOOd6dn());
                    SupportEzdzcv6_de577c i54hsdt8 = i54hsdt;
                    Support_1d9714 xxxbs8K9OlLG2 = SupportAawjf6fh_8b5e3d.K9OlLG(PickWhipManager.attachTimelineViewportModifier(androidx.compose.p003ui.layout.SupportEzdzcv6_eee0ac.l844Z(xxxbs8UgSSdblux3, (Support_c5689e) objNypfFTf35)), i54hsdt8);
                    objNypfFTf36 = a9wpCYS5.NypfFTf();
                    if (objNypfFTf36 == ss1Var4) {
                        j7erpf11 = j7erpf10;
                        objNypfFTf36 = new RqU3d4l(j7erpf11, i15);
                        a9wpCYS5.IlzY9q(objNypfFTf36);
                    } else {
                        j7erpf11 = j7erpf10;
                    }
                    Support_1d9714 xxxbs8AAWjF6fH3 = SupportEzdzcv6_eee0ac.AAWjF6fH(xxxbs8K9OlLG2, (Support_c5689e) objNypfFTf36);
                    zHFMOOd6dn7 = a9wpCYS5.HFMOOd6dn(bcoboemnlNxY6Wnl23) | a9wpCYS5.ADIKda(umloksz) | a9wpCYS5.HFMOOd6dn(oeH2scV0n8);
                    objNypfFTf37 = a9wpCYS5.NypfFTf();
                    oeH2scV0n12 = oeH2scV0n8;
                    bcoboemnl32 = bcoboemnl11;
                    if (zHFMOOd6dn7) {
                        bcoboemnl33 = bcoboemnl32;
                        objNypfFTf37 = new OXLWpvpDx(bcoboemnl27, bcoboemnlNxY6Wnl23, bcoboemnl29, bcoboemnl33, umloksz, oeH2scV0n12, bcoboemnl26);
                        oeH2scV0n13 = oeH2scV0n12;
                        a9wpCYS5.IlzY9q(objNypfFTf37);
                    } else {
                        bcoboemnl33 = bcoboemnl32;
                        objNypfFTf37 = new OXLWpvpDx(bcoboemnl27, bcoboemnlNxY6Wnl23, bcoboemnl29, bcoboemnl33, umloksz, oeH2scV0n12, bcoboemnl26);
                        oeH2scV0n13 = oeH2scV0n12;
                        a9wpCYS5.IlzY9q(objNypfFTf37);
                    }
                    j7erpf12 = j7erpf11;
                    rHta768t = rHta768t2;
                    Support_1d9714 xxxbs8F6rOkeW8 = xSvDYbMr.f6rOkeW(xxxbs8AAWjF6fH3, rHta768t, (PointerInputEventHandler) objNypfFTf37);
                    bcoboemnl34 = bcoboemnlNxY6Wnl16;
                    zHFMOOd6dn8 = a9wpCYS5.HFMOOd6dn(bcoboemnl34);
                    i54hsdt2 = i54hsdt8;
                    objNypfFTf38 = a9wpCYS5.NypfFTf();
                    if (zHFMOOd6dn8) {
                        objNypfFTf38 = new qV9PEI7(bcoboemnl34, 1);
                        a9wpCYS5.IlzY9q(objNypfFTf38);
                    } else {
                        objNypfFTf38 = new qV9PEI7(bcoboemnl34, 1);
                        a9wpCYS5.IlzY9q(objNypfFTf38);
                    }
                    Support_1d9714 xxxbs8F6rOkeW9 = xSvDYbMr.f6rOkeW(xxxbs8F6rOkeW8, rHta768t, (PointerInputEventHandler) objNypfFTf38);
                    Long lValueOf4 = Long.valueOf(j5);
                    Float fValueOf7 = Float.valueOf(SupportAawjf6fh_221c58.ul9uLJUM(bcoboemnl29));
                    i16 = i14;
                    oeH2scV0n14 = oeH2scV0n13;
                    boolean zHFMOOd6dn27 = a9wpCYS5.HFMOOd6dn(oeH2scV0n13) | a9wpCYS5.l844Z(i14) | a9wpCYS5.ul9uLJUM(r53) | a9wpCYS5.ADIKda(umloksz) | a9wpCYS5.UgSSdblux(j5);
                    bcoboemnl35 = bcoboemnl34;
                    dlg4i14 = dlg4i;
                    zHFMOOd6dn9 = zHFMOOd6dn27 | a9wpCYS5.HFMOOd6dn(dlg4i14);
                    objNypfFTf39 = a9wpCYS5.NypfFTf();
                    if (zHFMOOd6dn9) {
                        j4 = j5;
                        objNypfFTf39 = new y7uCuVbb(bcoboemnl27, oeH2scV0n14, i16, bcoboemnl26, bcoboemnl28, r53, j4, umloksz, dlg4i14);
                        oeH2scV0n15 = oeH2scV0n14;
                        i17 = i16;
                        a9wpCYS5.IlzY9q(objNypfFTf39);
                    } else {
                        j4 = j5;
                        objNypfFTf39 = new y7uCuVbb(bcoboemnl27, oeH2scV0n14, i16, bcoboemnl26, bcoboemnl28, r53, j4, umloksz, dlg4i14);
                        oeH2scV0n15 = oeH2scV0n14;
                        i17 = i16;
                        a9wpCYS5.IlzY9q(objNypfFTf39);
                    }
                    Support_1d9714 xxxbs8WhjgU5 = xSvDYbMr.whjgU(xxxbs8F6rOkeW9, lValueOf4, fValueOf7, (PointerInputEventHandler) objNypfFTf39);
                    Support_2ada6a brWb7vUl9uLJUM12 = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                    iHashCode4 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                    SupportUgssdblux_0b671b sLvc5MhEfpUr15 = a9wpCYS5.efpUr();
                    Support_1d9714 xxxbs8HnbcH15 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8WhjgU5);
                    kJ6awnFR5F6rOkeW3 = SupportF6rokew_5c7f72.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                        a9wpCYS5.ETXmI(kJ6awnFR5F6rOkeW3);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    b4nhmkOZiADIKda3 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7vUl9uLJUM12, a9wpCYS5, sLvc5MhEfpUr15);
                    if (a9wpCYS5.JDp16()) {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode4, a9wpCYS5, iHashCode4, b4nhmkOZiADIKda3);
                    } else {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode4, a9wpCYS5, iHashCode4, b4nhmkOZiADIKda3);
                    }
                    SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH15);
                    Support_1d9714 xxxbs8U7AVZt8 = SupportA05t2pmh_8603db.u7AVZt5(Suki_32756f.l844Z(ag92vGOx1));
                    Support_2ada6a brWb7vUl9uLJUM13 = wu3fxQOM.ul9uLJUM(djrprtrj3, false);
                    iHashCode5 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                    SupportUgssdblux_0b671b sLvc5MhEfpUr16 = a9wpCYS5.efpUr();
                    Support_1d9714 xxxbs8HnbcH16 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8U7AVZt8);
                    kJ6awnFR5F6rOkeW4 = SupportF6rokew_5c7f72.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                        a9wpCYS5.ETXmI(kJ6awnFR5F6rOkeW4);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    b4nhmkOZiADIKda4 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7vUl9uLJUM13, a9wpCYS5, sLvc5MhEfpUr16);
                    if (a9wpCYS5.JDp16()) {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode5, a9wpCYS5, iHashCode5, b4nhmkOZiADIKda4);
                    } else {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode5, a9wpCYS5, iHashCode5, b4nhmkOZiADIKda4);
                    }
                    SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH16);
                    zUl9uLJUM3 = a9wpCYS5.ul9uLJUM(f8) | a9wpCYS5.HFMOOd6dn(oeH2scV0n15) | a9wpCYS5.l844Z(i17) | a9wpCYS5.ul9uLJUM(r53) | a9wpCYS5.ul9uLJUM(fYjE2wtb2);
                    objNypfFTf40 = a9wpCYS5.NypfFTf();
                    if (zUl9uLJUM3) {
                        f9 = f8;
                        f10 = r53;
                        f11 = fYjE2wtb2;
                        objNypfFTf40 = new Z7J1k(f11, f9, f10, oeH2scV0n15, i17, bcoboemnl26, 2);
                        a9wpCYS5.IlzY9q(objNypfFTf40);
                    } else {
                        f9 = f8;
                        f10 = r53;
                        f11 = fYjE2wtb2;
                        objNypfFTf40 = new Z7J1k(f11, f9, f10, oeH2scV0n15, i17, bcoboemnl26, 2);
                        a9wpCYS5.IlzY9q(objNypfFTf40);
                    }
                    Support_1d9714 xxxbs8AAWjF6fH4 = SupportEzdzcv6_eee0ac.AAWjF6fH(ag92vGOx1, (Support_c5689e) objNypfFTf40);
                    boolean zUl9uLJUM6 = a9wpCYS5.ul9uLJUM(fLyrUgTu);
                    f12 = fUl9uLJUM3;
                    zUl9uLJUM4 = zUl9uLJUM6 | a9wpCYS5.ul9uLJUM(f12);
                    objNypfFTf41 = a9wpCYS5.NypfFTf();
                    if (zUl9uLJUM4) {
                        objNypfFTf41 = new XwVwXF(fLyrUgTu, f12);
                        a9wpCYS5.IlzY9q(objNypfFTf41);
                    } else {
                        objNypfFTf41 = new XwVwXF(fLyrUgTu, f12);
                        a9wpCYS5.IlzY9q(objNypfFTf41);
                    }
                    Support_2ada6a brWb7v2 = (Support_2ada6a) objNypfFTf41;
                    iHashCode6 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS5));
                    SupportUgssdblux_0b671b sLvc5MhEfpUr17 = a9wpCYS5.efpUr();
                    Support_1d9714 xxxbs8HnbcH17 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS5, xxxbs8AAWjF6fH4);
                    kJ6awnFR5F6rOkeW5 = SupportF6rokew_5c7f72.f6rOkeW();
                    a9wpCYS5.WfEYtijf();
                    if (a9wpCYS5.JDp16()) {
                        a9wpCYS5.ETXmI(kJ6awnFR5F6rOkeW5);
                    } else {
                        a9wpCYS5.tbvUv();
                    }
                    b4nhmkOZiADIKda5 = H6OWkXZ5h.ADIKda(a9wpCYS5, brWb7v2, a9wpCYS5, sLvc5MhEfpUr17);
                    if (a9wpCYS5.JDp16()) {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode6, a9wpCYS5, iHashCode6, b4nhmkOZiADIKda5);
                    } else {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode6, a9wpCYS5, iHashCode6, b4nhmkOZiADIKda5);
                    }
                    SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS5, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH17);
                    a9wpCYS5.rinpGNjq6(91875092);
                    arrayList12 = arrayList2;
                    size6 = arrayList12.size();
                    djrprtrj = djrprtrj3;
                    i18 = 0;
                    a9wpCYS2 = a9wpCYS5;
                    while (true) {
                        list8 = list2;
                        f13 = f12;
                        bcoboemnl36 = bcoboemnl9;
                        oeH2scV0n16 = oeH2scV0n15;
                        bcoboemnl37 = bcoboemnlNxY6Wnl22;
                        bcoboemnl38 = bcoboemnlNxY6Wnl15;
                        bcoboemnl39 = bcoboemnlNxY6Wnl11;
                        bcoboemnl40 = bcoboemnlNxY6Wnl8;
                        bcoboemnl41 = bcoboemnlNxY6Wnl19;
                        if (i18 < size6) {
                            break;
                            break;
                        }
                        int i214 = i18 + 1;
                        SupportAawjf6fh_a5fdc0 mnRVUi9 = (SupportAawjf6fh_a5fdc0) arrayList12.get(i18);
                        int i215 = size6;
                        a9wpCYS2.QsFrG(53368520, mnRVUi9.l844Z());
                        float f212 = f11;
                        ArrayList arrayList15 = arrayList12;
                        ss1 ss1Var6 = ss1Var4;
                        SupportF6rokew_26d7e9 ag92vGOx4 = ag92vGOx1;
                        Support_d4d68a bcoboemnl610 = bcoboemnl23;
                        List[] listArr15 = listArr8;
                        float f213 = f6;
                        Set set110 = set11;
                        int i216 = i17;
                        Support_d4d68a bcoboemnl611 = bcoboemnl24;
                        Support_d4d68a bcoboemnl612 = bcoboemnl63;
                        Set set111 = set10;
                        Support_d4d68a bcoboemnl710 = bcoboemnl35;
                        Support_d4d68a bcoboemnl711 = bcoboemnl31;
                        Set set112 = set13;
                        float f214 = fEzDzCv6;
                        SupportF6rokew_c7bf0d vflyhM4 = vflyhM2;
                        dJrprtRJ djrprtrj8 = djrprtrj;
                        RIs4oPKOG rIs4oPKOG11 = rIs4oPKOG3;
                        LinkedHashMap linkedHashMap9 = linkedHashMap6;
                        SupportUhkhm3qdn_117c78 a9wpCYS14 = a9wpCYS2;
                        Support_c5689e dlg4i16 = dlg4i12;
                        Map map16 = map11;
                        String str12 = str8;
                        SupportEtxmi_4a4f7d ku1ncc8j6 = ku1ncc8j2;
                        Support_d4d68a bcoboemnl712 = bcoboemnl13;
                        Support_d4d68a bcoboemnl713 = bcoboemnl29;
                        Support_d4d68a bcoboemnl714 = bcoboemnl33;
                        float f215 = f9;
                        Support_d4d68a bcoboemnl715 = bcoboemnl30;
                        float f216 = f7;
                        SupportTostring_a86e5b rHta768t5 = rHta768t;
                        Map map17 = map10;
                        float f217 = f10;
                        Support_d4d68a bcoboemnl716 = bcoboemnl18;
                        long j7 = j4;
                        SupportAawjf6fh_221c58.UgSSdblux(str12, list8, set111, bcoboemnl36, linkedHashMap9, bcoboemnl610, rIs4oPKOG11, bcoboemnl611, bcoboemnl37, map17, dlg4i16, map16, set110, set112, hZG6iE18, bcoboemnl712, bcoboemnl716, map3, str2, bcoboemnl38, bcoboemnl39, bcoboemnl40, bcoboemnl612, f217, bcoboemnlNxY6Wnl3, dlg4i4, bcoboemnlNxY6Wnl2, i216, bcoboemnlNxY6Wnl4, f213, bcoboemnl713, map, set2, bcoboemnlNxY6Wnl9, bcoboemnlNxY6Wnl10, bcoboemnlNxY6Wnl12, j7, bcoboemnlNxY6Wnl6, bcoboemnlNxY6Wnl5, bcoboemnl711, bcoboemnl714, f215, oeH2scV0n16, f216, bcoboemnl26, set3, set4, bcoboemnl710, dlg4i5, bcoboemnl715, bcoboemnl41, vflyhM4, ku1ncc8j6, f214, f212, i2, hZG6iE15, hZG6iE16, dlg4i8, dlg4i9, dlg4i6, hZG6iE13, hZG6iE14, bcoboemnlNxY6Wnl13, mnRVUi9, a9wpCYS14);
                        set10 = set111;
                        bcoboemnl24 = bcoboemnl611;
                        dlg4i12 = dlg4i16;
                        set11 = set110;
                        f10 = f217;
                        i17 = i216;
                        j4 = j7;
                        bcoboemnl35 = bcoboemnl710;
                        bcoboemnl30 = bcoboemnl715;
                        ku1ncc8j2 = ku1ncc8j6;
                        fEzDzCv6 = f214;
                        f11 = f212;
                        SupportUhkhm3qdn_117c78 a9wpCYS15 = a9wpCYS14;
                        linkedHashMap6 = linkedHashMap9;
                        bcoboemnl23 = bcoboemnl610;
                        f9 = f215;
                        bcoboemnl33 = bcoboemnl714;
                        bcoboemnl29 = bcoboemnl713;
                        a9wpCYS15.rj2oTU();
                        str8 = str12;
                        map11 = map16;
                        bcoboemnl13 = bcoboemnl712;
                        rIs4oPKOG3 = rIs4oPKOG11;
                        bcoboemnl18 = bcoboemnl716;
                        bcoboemnl63 = bcoboemnl612;
                        f6 = f213;
                        f7 = f216;
                        map10 = map17;
                        oeH2scV0n15 = oeH2scV0n16;
                        i54hsdt2 = i54hsdt2;
                        j7erpf12 = j7erpf12;
                        i18 = i214;
                        size6 = i215;
                        djrprtrj = djrprtrj8;
                        f12 = f13;
                        rHta768t = rHta768t5;
                        de0c1i2 = de0c1i2;
                        listArr8 = listArr15;
                        ss1Var4 = ss1Var6;
                        ag92vGOx1 = ag92vGOx4;
                        vflyhM2 = vflyhM4;
                        hZG6iE18 = hZG6iE18;
                        bcoboemnl31 = bcoboemnl711;
                        set13 = set112;
                        arrayList12 = arrayList15;
                        a9wpCYS2 = a9wpCYS15;
                    }
                    arrayList13 = arrayList12;
                    dJrprtRJ djrprtrj9 = djrprtrj;
                    ss1Var = ss1Var4;
                    bcoboemnl42 = bcoboemnl37;
                    SupportTostring_a86e5b rHta768t6 = rHta768t;
                    SupportF6rokew_26d7e9 ag92vGOx5 = ag92vGOx1;
                    bcoboemnl43 = bcoboemnl39;
                    hZG6iE19 = hZG6iE18;
                    list9 = list8;
                    List[] listArr16 = listArr8;
                    bcoboemnl44 = bcoboemnl13;
                    f14 = f6;
                    bcoboemnl45 = bcoboemnl63;
                    i54hsdt3 = i54hsdt2;
                    de0c1i3 = de0c1i2;
                    rIs4oPKOG4 = rIs4oPKOG3;
                    map13 = map10;
                    set14 = set13;
                    bcoboemnl46 = bcoboemnl36;
                    j7erpf13 = j7erpf12;
                    a9wpCYS2.O6GpiiET();
                    if (njgezOm2 == null) {
                        a9wpCYS2.rinpGNjq6(-1446591319);
                    } else {
                        a9wpCYS2.rinpGNjq6(-1446591318);
                        int i217 = i17;
                        SupportAawjf6fh_221c58.l844Z(f10, f14, i217, bcoboemnl45, j4, bcoboemnlNxY6Wnl14, bcoboemnl29, ku1ncc8j2, njgezOm2, a9wpCYS2);
                        i17 = i217;
                    }
                    a9wpCYS2.O6GpiiET();
                    a9wpCYS2.rGxYDgGQl();
                    a9wpCYS2.rGxYDgGQl();
                    f15 = 54.0f;
                    f16 = f13;
                    Support_1d9714 xxxbs8PCMOplmOO4 = Suki_32756f.pCMOplmOO(Suki_32756f.rj2oTU(ag92vGOx5, PickWhipManager.getTimelineLeftGutterWidthDp()), f16);
                    int i218 = SupportAawjf6fh_e30dd9.LyrUgTu;
                    Support_1d9714 xxxbs8WhjgU6 = androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(xxxbs8PCMOplmOO4, SupportLjzdktair_ea712e.VqSO4Lt(), SupportA05t2pmh_a6ff8b.l844Z);
                    bJ6if9D7 = Suki_930144.f6rOkeW;
                    djrprtrj2 = djrprtrj9;
                    Support_1d9714 xxxbs10 = PickWhipManager.setupTimelineGutter(bJ6if9D7.f6rOkeW(xxxbs8WhjgU6, djrprtrj2), i54hsdt3, arrayList13, a9wpCYS2);
                    Support_2ada6a brWb7vUl9uLJUM14 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                    iHashCode7 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS2));
                    SupportUgssdblux_0b671b sLvc5MhEfpUr18 = a9wpCYS2.efpUr();
                    Support_1d9714 xxxbs8HnbcH18 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs10);
                    kJ6awnFR5QVd7WzeM2 = H6OWkXZ5h.QVd7WzeM(Support_4c702f.whjgU, a9wpCYS2);
                    if (a9wpCYS2.JDp16()) {
                        a9wpCYS2.ETXmI(kJ6awnFR5QVd7WzeM2);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    b4nhmkOZiADIKda6 = H6OWkXZ5h.ADIKda(a9wpCYS2, brWb7vUl9uLJUM14, a9wpCYS2, sLvc5MhEfpUr18);
                    if (a9wpCYS2.JDp16()) {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode7, a9wpCYS2, iHashCode7, b4nhmkOZiADIKda6);
                    } else {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode7, a9wpCYS2, iHashCode7, b4nhmkOZiADIKda6);
                    }
                    SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH18);
                    Support_1d9714 xxxbs8L844Z6 = Suki_32756f.l844Z(ag92vGOx5);
                    Support_2ada6a brWb7vUl9uLJUM15 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                    iHashCode8 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS2));
                    SupportUgssdblux_0b671b sLvc5MhEfpUr19 = a9wpCYS2.efpUr();
                    Support_1d9714 xxxbs8HnbcH19 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8L844Z6);
                    kJ6awnFR5F6rOkeW6 = SupportF6rokew_5c7f72.f6rOkeW();
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.JDp16()) {
                        a9wpCYS2.ETXmI(kJ6awnFR5F6rOkeW6);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    b4nhmkOZiADIKda7 = H6OWkXZ5h.ADIKda(a9wpCYS2, brWb7vUl9uLJUM15, a9wpCYS2, sLvc5MhEfpUr19);
                    if (a9wpCYS2.JDp16()) {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode8, a9wpCYS2, iHashCode8, b4nhmkOZiADIKda7);
                    } else {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode8, a9wpCYS2, iHashCode8, b4nhmkOZiADIKda7);
                    }
                    SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH19);
                    a9wpCYS2.rinpGNjq6(-134061114);
                    size7 = arrayList13.size();
                    i19 = 0;
                    a9wpCYS3 = a9wpCYS2;
                    while (i19 < size7) {
                        int i32 = i19 + 1;
                        SupportAawjf6fh_a5fdc0 mnRVUi10 = (SupportAawjf6fh_a5fdc0) arrayList13.get(i19);
                        a9wpCYS3.QsFrG(38688394, mnRVUi10.l844Z());
                        SupportF6rokew_5b3fe0 jal4kp1rj3 = jal4kp1rj;
                        Support_d4d68a bcoboemnl717 = bcoboemnlNxY6Wnl17;
                        SupportAdikda_b88db5 j7erpf22 = j7erpf2;
                        float f218 = f15;
                        float f33 = f16;
                        Suki_930144 bJ6if9D10 = bJ6if9D7;
                        dJrprtRJ djrprtrj10 = djrprtrj2;
                        RIs4oPKOG rIs4oPKOG12 = rIs4oPKOG4;
                        List list17 = list9;
                        Support_d4d68a bcoboemnl718 = bcoboemnl42;
                        Support_d4d68a bcoboemnl719 = bcoboemnl43;
                        Support_d4d68a bcoboemnl87 = bcoboemnl45;
                        Support_d4d68a bcoboemnl88 = bcoboemnl23;
                        Support_d4d68a bcoboemnl89 = bcoboemnl24;
                        Set set113 = set10;
                        Support_d4d68a bcoboemnl810 = bcoboemnl18;
                        boolean[] zArr6 = zArr3;
                        String[] strArr6 = strArr4;
                        List[] listArr17 = listArr11;
                        Support_d4d68a bcoboemnl811 = bcoboemnl22;
                        SupportEzdzcv6_de577c i54hsdt9 = i54hsdt3;
                        SupportUhkhm3qdn_117c78 a9wpCYS16 = a9wpCYS3;
                        SupportAawjf6fh_221c58.ADIKda(set113, linkedHashMap6, bcoboemnl88, rIs4oPKOG12, bcoboemnl89, bcoboemnl718, map13, dlg4i12, map11, set11, set14, hZG6iE19, bcoboemnl44, bcoboemnl810, jal4kp1rj3, list17, bcoboemnl46, bcoboemnl38, bcoboemnl719, k77fg, bcoboemnl717, bcoboemnl40, listArr17, zArr6, strArr6, bcoboemnl41, i54hsdt9, bcoboemnl811, bcoboemnl21, j7erpf13, j7erpf8, j7erpf22, mnRVUi10, a9wpCYS16);
                        bcoboemnl43 = bcoboemnl719;
                        SupportUhkhm3qdn_117c78 a9wpCYS17 = a9wpCYS16;
                        a9wpCYS17.rj2oTU();
                        set10 = set113;
                        i54hsdt3 = i54hsdt9;
                        zArr3 = zArr6;
                        list9 = list17;
                        bcoboemnl18 = bcoboemnl810;
                        strArr4 = strArr6;
                        listArr11 = listArr17;
                        bcoboemnl22 = bcoboemnl811;
                        size7 = size7;
                        bcoboemnl45 = bcoboemnl87;
                        i17 = i17;
                        oeH2scV0n16 = oeH2scV0n16;
                        f15 = f218;
                        bcoboemnl23 = bcoboemnl88;
                        bcoboemnl46 = bcoboemnl46;
                        bcoboemnl24 = bcoboemnl89;
                        bcoboemnl42 = bcoboemnl718;
                        rIs4oPKOG4 = rIs4oPKOG12;
                        bcoboemnl44 = bcoboemnl44;
                        i19 = i32;
                        djrprtrj2 = djrprtrj10;
                        f16 = f33;
                        bJ6if9D7 = bJ6if9D10;
                        wzpfXCJ2 = this;
                        a9wpCYS3 = a9wpCYS17;
                    }
                    float f34 = f15;
                    float f35 = f16;
                    Suki_930144 bJ6if9D11 = bJ6if9D7;
                    dJrprtRJ djrprtrj11 = djrprtrj2;
                    i20 = i17;
                    bcoboemnl47 = bcoboemnl44;
                    rIs4oPKOG5 = rIs4oPKOG4;
                    bcoboemnl48 = bcoboemnl42;
                    Support_d4d68a bcoboemnl812 = bcoboemnl45;
                    bcoboemnl49 = bcoboemnl23;
                    bcoboemnl50 = bcoboemnl24;
                    set15 = set10;
                    bcoboemnl51 = bcoboemnl18;
                    f17 = f10;
                    oeH2scV0n17 = oeH2scV0n16;
                    linkedHashMap7 = linkedHashMap6;
                    SupportEzdzcv6_de577c i54hsdt10 = i54hsdt3;
                    a9wpCYS3.O6GpiiET();
                    a9wpCYS3.rGxYDgGQl();
                    a9wpCYS3.rGxYDgGQl();
                    Support_1d9714 xxxbs8PCMOplmOO5 = Suki_32756f.pCMOplmOO(Suki_32756f.rj2oTU(ag92vGOx5, f34), f35);
                    int i33 = SupportAawjf6fh_e30dd9.LyrUgTu;
                    Support_1d9714 xxxbs8F6rOkeW10 = bJ6if9D11.f6rOkeW(androidx.compose.foundation.SupportEzdzcv6_eee0ac.whjgU(xxxbs8PCMOplmOO5, SupportLjzdktair_ea712e.VqSO4Lt(), SupportA05t2pmh_a6ff8b.l844Z), SupportA05t2pmh_dab2b6.yzolvGg);
                    Support_2ada6a brWb7vUl9uLJUM16 = wu3fxQOM.ul9uLJUM(djrprtrj11, false);
                    iHashCode9 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS3));
                    SupportUgssdblux_0b671b sLvc5MhEfpUr20 = a9wpCYS3.efpUr();
                    Support_1d9714 xxxbs8HnbcH20 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS3, xxxbs8F6rOkeW10);
                    kJ6awnFR5QVd7WzeM3 = H6OWkXZ5h.QVd7WzeM(Support_4c702f.whjgU, a9wpCYS3);
                    if (a9wpCYS3.JDp16()) {
                        a9wpCYS3.ETXmI(kJ6awnFR5QVd7WzeM3);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    b4nhmkOZiADIKda8 = H6OWkXZ5h.ADIKda(a9wpCYS3, brWb7vUl9uLJUM16, a9wpCYS3, sLvc5MhEfpUr20);
                    if (a9wpCYS3.JDp16()) {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode9, a9wpCYS3, iHashCode9, b4nhmkOZiADIKda8);
                    } else {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode9, a9wpCYS3, iHashCode9, b4nhmkOZiADIKda8);
                    }
                    SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS3, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH20);
                    Support_1d9714 xxxbs8PCMOplmOO6 = Suki_32756f.pCMOplmOO(Suki_32756f.UgSSdblux(ag92vGOx5, 1.0f), f35);
                    Support_d4d68a bcoboemnl813 = bcoboemnl20;
                    zHFMOOd6dn10 = a9wpCYS3.HFMOOd6dn(rIs4oPKOG5) | a9wpCYS3.HFMOOd6dn(bcoboemnl49) | a9wpCYS3.HFMOOd6dn(bcoboemnl50) | a9wpCYS3.ADIKda(listArr16) | a9wpCYS3.HFMOOd6dn(i54hsdt10) | a9wpCYS3.HFMOOd6dn(bcoboemnl812) | a9wpCYS3.HFMOOd6dn(bcoboemnl813);
                    objNypfFTf42 = a9wpCYS3.NypfFTf();
                    if (!zHFMOOd6dn10) {
                        ss1Var2 = ss1Var;
                        if (objNypfFTf42 == ss1Var2) {
                            bcoboemnl52 = bcoboemnl49;
                            bcoboemnl53 = bcoboemnl50;
                            bcoboemnl54 = bcoboemnl47;
                            wzpfXCJ = this;
                        }
                        Support_1d9714 xxxbs8F6rOkeW11 = xSvDYbMr.f6rOkeW(xxxbs8PCMOplmOO6, rIs4oPKOG5, (PointerInputEventHandler) objNypfFTf42);
                        Support_2ada6a brWb7vUl9uLJUM17 = wu3fxQOM.ul9uLJUM(djrprtrj11, false);
                        iHashCode10 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS3));
                        SupportUgssdblux_0b671b sLvc5MhEfpUr110 = a9wpCYS3.efpUr();
                        Support_1d9714 xxxbs8HnbcH110 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS3, xxxbs8F6rOkeW11);
                        kJ6awnFR5F6rOkeW7 = SupportF6rokew_5c7f72.f6rOkeW();
                        a9wpCYS3.WfEYtijf();
                        if (a9wpCYS3.JDp16()) {
                            a9wpCYS3.ETXmI(kJ6awnFR5F6rOkeW7);
                        } else {
                            a9wpCYS3.tbvUv();
                        }
                        b4nhmkOZiADIKda9 = H6OWkXZ5h.ADIKda(a9wpCYS3, brWb7vUl9uLJUM17, a9wpCYS3, sLvc5MhEfpUr110);
                        if (a9wpCYS3.JDp16()) {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode10, a9wpCYS3, iHashCode10, b4nhmkOZiADIKda9);
                        } else {
                            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode10, a9wpCYS3, iHashCode10, b4nhmkOZiADIKda9);
                        }
                        SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS3, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH110);
                        a9wpCYS3.rinpGNjq6(-1954085153);
                        size8 = arrayList13.size();
                        i21 = 0;
                        a9wpCYS4 = a9wpCYS3;
                        while (i21 < size8) {
                            SupportAawjf6fh_a5fdc0 mnRVUi11 = (SupportAawjf6fh_a5fdc0) arrayList13.get(i21);
                            a9wpCYS4.QsFrG(-1781335645, mnRVUi11.l844Z());
                            SupportUhkhm3qdn_117c78 a9wpCYS18 = a9wpCYS4;
                            RIs4oPKOG rIs4oPKOG13 = rIs4oPKOG5;
                            SupportAawjf6fh_221c58.HFMOOd6dn(set15, linkedHashMap7, bcoboemnl52, rIs4oPKOG13, bcoboemnl53, bcoboemnl48, map13, dlg4i12, map11, set11, set14, hZG6iE19, bcoboemnl54, bcoboemnl51, mnRVUi11, a9wpCYS18);
                            SupportUhkhm3qdn_117c78 a9wpCYS19 = a9wpCYS18;
                            rIs4oPKOG5 = rIs4oPKOG13;
                            a9wpCYS19.rj2oTU();
                            ss1Var2 = ss1Var2;
                            i21++;
                            size8 = size8;
                            a9wpCYS4 = a9wpCYS19;
                        }
                        ss1Var3 = ss1Var2;
                        a9wpCYS4.O6GpiiET();
                        a9wpCYS4.rGxYDgGQl();
                        a9wpCYS4.rGxYDgGQl();
                        a9wpCYS4.rGxYDgGQl();
                        a9wpCYS4.rGxYDgGQl();
                        Support_1d9714 xxxbs8L844Z7 = Suki_32756f.l844Z(ag92vGOx5);
                        objNypfFTf43 = a9wpCYS4.NypfFTf();
                        if (objNypfFTf43 == ss1Var3) {
                            objNypfFTf43 = new efpfma(26);
                            a9wpCYS4.IlzY9q(objNypfFTf43);
                        }
                        Support_1d9714 xxxbs8F6rOkeW12 = androidx.compose.p003ui.graphics.SupportEzdzcv6_eee0ac.f6rOkeW(xxxbs8L844Z7, (Support_c5689e) objNypfFTf43);
                        boolean zHFMOOd6dn28 = a9wpCYS4.HFMOOd6dn(oeH2scV0n17) | a9wpCYS4.l844Z(i20) | a9wpCYS4.HFMOOd6dn(de0c1i3) | a9wpCYS4.ADIKda(wfzqu);
                        oeH2scV0n18 = oeH2scV0n5;
                        zHFMOOd6dn11 = zHFMOOd6dn28 | a9wpCYS4.HFMOOd6dn(oeH2scV0n18) | a9wpCYS4.ul9uLJUM(f17);
                        objNypfFTf44 = a9wpCYS4.NypfFTf();
                        if (zHFMOOd6dn11) {
                            objNypfFTf44 = new Support_c5689e() { // from class: aihgf
                                @Override // support.Support_c5689e
                                public final Object invoke(Object obj15) {
                                    long j8;
                                    long j9;
                                    QM13DLl5f qM13DLl5f;
                                    Support_9a0988 gH189hEdB = (Support_9a0988) obj15;
                                    gH189hEdB.getClass();
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                    Support_7dc2da oeH2scV0n19 = oeH2scV0n17;
                                    long jLongValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                    xG1gGP xg1ggp = (xG1gGP) de0c1i3.getValue();
                                    int i34 = i20;
                                    RunnableTask_1abf78 c1164xmRDKpR1 = SupportAawjf6fh_221c58.rDKpR1(i34, jLongValue4);
                                    String str13 = (String) c1164xmRDKpR1.AAWjF6fH;
                                    Set set20 = (Set) c1164xmRDKpR1.QVd7WzeM;
                                    long j10 = xg1ggp != null ? SupportAawjf6fh_53f22f.lfEweIeJ : SupportAawjf6fh_53f22f.LjzdkTaiR;
                                    long j11 = SupportAawjf6fh_53f22f.QVd7WzeM;
                                    float fJYycKj5 = gH189hEdB.JYycKj(6.0f);
                                    float fJYycKj6 = gH189hEdB.JYycKj(6.0f);
                                    float fJYycKj7 = gH189hEdB.JYycKj(4.0f);
                                    float fJYycKj8 = gH189hEdB.JYycKj(4.0f);
                                    wfZqu wfzqu5 = wfzqu;
                                    QM13DLl5f qM13DLl5f2 = null;
                                    if (xg1ggp != null) {
                                        xG1gGP xg1ggp2 = !SupportA05t2pmh_43dce3.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                        if (xg1ggp2 != null) {
                                            qM13DLl5f2 = (QM13DLl5f) wfzqu5.ezDzCv6.get(xg1ggp2.whjgU);
                                        }
                                    }
                                    float length = str13.length();
                                    float f36 = wfzqu5.ul9uLJUM;
                                    QM13DLl5f qM13DLl5f3 = wfzqu5.whjgU;
                                    float f37 = wfzqu5.l844Z;
                                    long j12 = qM13DLl5f3.ezDzCv6;
                                    float size9 = (fJYycKj5 * 2.0f) + (length * f36) + (((int) (j12 >> 32)) * set20.size());
                                    if (xg1ggp != null) {
                                        size9 += fJYycKj6 + fJYycKj7;
                                    }
                                    if (qM13DLl5f2 != null) {
                                        size9 += gH189hEdB.JYycKj(1.0f) + (fJYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                    }
                                    float f38 = size9;
                                    float fJYycKj9 = gH189hEdB.JYycKj(4.0f) + f37;
                                    float fJYycKj10 = gH189hEdB.JYycKj(1.5f);
                                    float f39 = fIntBitsToFloat - (f38 / 2.0f);
                                    float fJYycKj11 = gH189hEdB.JYycKj(1.5f);
                                    float fJYycKj12 = gH189hEdB.JYycKj(4.0f);
                                    float f310 = fJYycKj10 + fJYycKj9;
                                    long j13 = j10;
                                    QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                    Set set21 = set20;
                                    QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                    Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_e30dd9.l844Z, (((long) Float.floatToRawIntBits(f310)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, 0.0f, 496);
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fJYycKj10 - fJYycKj11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39 - fJYycKj11)) << 32);
                                    float f311 = fJYycKj11 * 2.0f;
                                    float f312 = fJYycKj9 / 2.0f;
                                    float f40 = f312 + fJYycKj11;
                                    Support_9a0988.u7AVZt5(gH189hEdB, j11, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f38 + f311)) << 32) | (((long) Float.floatToRawIntBits(f311 + fJYycKj9)) & 4294967295L), (((long) Float.floatToRawIntBits(f40)) & 4294967295L) | (((long) Float.floatToRawIntBits(f40)) << 32), null, 0.0f, 240);
                                    Support_9a0988.u7AVZt5(gH189hEdB, j13, (((long) Float.floatToRawIntBits(fJYycKj10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39)) << 32), (((long) Float.floatToRawIntBits(fJYycKj9)) & 4294967295L) | (((long) Float.floatToRawIntBits(f38)) << 32), (((long) Float.floatToRawIntBits(f312)) & 4294967295L) | (((long) Float.floatToRawIntBits(f312)) << 32), null, 0.0f, 240);
                                    SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
                                    float f41 = f310 - 0.5f;
                                    oEaADF6rOkeW.AAWjF6fH(fIntBitsToFloat - fJYycKj12, f41);
                                    oEaADF6rOkeW.ADIKda(fIntBitsToFloat + fJYycKj12, f41);
                                    oEaADF6rOkeW.ADIKda(fIntBitsToFloat, f310 + fJYycKj12);
                                    oEaADF6rOkeW.UgSSdblux();
                                    Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW, j13, 0.0f, null, 60);
                                    long jResolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j13);
                                    float f42 = f39 + fJYycKj5;
                                    if (xg1ggp != null) {
                                        float fJYycKj13 = gH189hEdB.JYycKj(8.0f);
                                        float fNccOKIk2y = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, fJYycKj13, 2.0f, fJYycKj10);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW2 = Z4fwu.f6rOkeW();
                                        oEaADF6rOkeW2.AAWjF6fH(f42, fNccOKIk2y);
                                        float f43 = f42 + fJYycKj6;
                                        oEaADF6rOkeW2.ADIKda(f43, fNccOKIk2y);
                                        float f44 = fNccOKIk2y + fJYycKj13;
                                        oEaADF6rOkeW2.ADIKda(f43, f44);
                                        oEaADF6rOkeW2.ADIKda((fJYycKj6 / 2.0f) + f42, (0.72f * fJYycKj13) + fNccOKIk2y);
                                        oEaADF6rOkeW2.ADIKda(f42, f44);
                                        oEaADF6rOkeW2.UgSSdblux();
                                        j8 = jResolveContrastComposeColor;
                                        Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW2, j8, 0.0f, null, 60);
                                        f42 = fJYycKj6 + fJYycKj7 + f42;
                                    } else {
                                        j8 = jResolveContrastComposeColor;
                                    }
                                    float fJYycKj14 = f42;
                                    Support_47ebd7 ytmfren3v = Support_47ebd7.f6rOkeW;
                                    if (qM13DLl5f4 != null) {
                                        long j14 = qM13DLl5f4.ezDzCv6;
                                        gH189hEdB = gH189hEdB;
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f4, j8, (((long) Float.floatToRawIntBits(SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, (int) (j14 & 4294967295L), 2.0f, fJYycKj10))) & 4294967295L) | (((long) Float.floatToRawIntBits(fJYycKj14)) << 32), 0.0f, ytmfren3v, 0, 184);
                                        long j15 = j8;
                                        float f45 = fJYycKj14 + ((int) (j14 >> 32)) + fJYycKj8;
                                        float fJYycKj15 = gH189hEdB.JYycKj(3.5f);
                                        j9 = j15;
                                        Support_9a0988.IexGxNR(gH189hEdB, SupportAawjf6fh_e30dd9.ezDzCv6(j15, 0.35f), (((long) Float.floatToRawIntBits(f45)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10 + fJYycKj15)) & 4294967295L), (((long) Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f))) << 32) | (((long) Float.floatToRawIntBits(fJYycKj9 - (fJYycKj15 * 2.0f))) & 4294967295L), 0.0f, null, 120);
                                        fJYycKj14 = f45 + gH189hEdB.JYycKj(1.0f) + fJYycKj8;
                                    } else {
                                        j9 = j8;
                                    }
                                    float fNccOKIk2y2 = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, f37, 2.0f, fJYycKj10);
                                    int i35 = 0;
                                    int i36 = 0;
                                    while (i35 < str13.length()) {
                                        int i37 = i36 + 1;
                                        QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu5.f6rOkeW.get(str13.charAt(i35) - '0');
                                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(((f36 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + fJYycKj14);
                                        Support_47ebd7 ytmfren3v2 = ytmfren3v;
                                        long j16 = j9;
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f6, j16, (jFloatToRawIntBits2 << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                        fJYycKj14 += f36;
                                        Set set22 = set21;
                                        if (set22.contains(Integer.valueOf(i36))) {
                                            qM13DLl5f = qM13DLl5f5;
                                            SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f, j16, (((long) Float.floatToRawIntBits(fJYycKj14)) << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                            fJYycKj14 += (int) (j12 >> 32);
                                        } else {
                                            qM13DLl5f = qM13DLl5f5;
                                        }
                                        i35++;
                                        qM13DLl5f5 = qM13DLl5f;
                                        j9 = j16;
                                        set21 = set22;
                                        i36 = i37;
                                        ytmfren3v = ytmfren3v2;
                                    }
                                    Long l = (Long) oeH2scV0n18.f6rOkeW();
                                    if (l != null) {
                                        float fLongValue = (((l.longValue() - SupportAawjf6fh_221c58.AAWjF6fH(i34, oeH2scV0n19, bcoboemnl26)) / 1000.0f) * f17) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                        float fJYycKj16 = gH189hEdB.JYycKj(7.0f);
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - fJYycKj16;
                                        if (fIntBitsToFloat2 < fJYycKj16) {
                                            fIntBitsToFloat2 = fJYycKj16;
                                        }
                                        float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(fLongValue, fJYycKj16, fIntBitsToFloat2);
                                        long j17 = SupportAawjf6fh_53f22f.IexGxNR;
                                        Support_9a0988 gH189hEdB2 = gH189hEdB;
                                        Support_9a0988.rGxYDgGQl(gH189hEdB2, j17, (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Support_8c5676(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, 0.0f)), 0.0f, 464);
                                        float fJYycKj17 = gH189hEdB2.JYycKj(5.0f);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW3 = Z4fwu.f6rOkeW();
                                        if (fLongValue < fJYycKj16) {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc - fJYycKj17, fJYycKj17);
                                        } else if (fLongValue > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - fJYycKj16) {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, fJYycKj17);
                                        } else {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc - fJYycKj17, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 1.4f);
                                        }
                                        oEaADF6rOkeW3.UgSSdblux();
                                        Support_9a0988.vw9q9qHLp(gH189hEdB2, oEaADF6rOkeW3, j17, 0.0f, null, 60);
                                    }
                                    return SupportTostring_a86e5b.f6rOkeW;
                                }
                            };
                            a9wpCYS4.IlzY9q(objNypfFTf44);
                        } else {
                            objNypfFTf44 = new Support_c5689e() { // from class: aihgf
                                @Override // support.Support_c5689e
                                public final Object invoke(Object obj15) {
                                    long j8;
                                    long j9;
                                    QM13DLl5f qM13DLl5f;
                                    Support_9a0988 gH189hEdB = (Support_9a0988) obj15;
                                    gH189hEdB.getClass();
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                    Support_7dc2da oeH2scV0n19 = oeH2scV0n17;
                                    long jLongValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                    xG1gGP xg1ggp = (xG1gGP) de0c1i3.getValue();
                                    int i34 = i20;
                                    RunnableTask_1abf78 c1164xmRDKpR1 = SupportAawjf6fh_221c58.rDKpR1(i34, jLongValue4);
                                    String str13 = (String) c1164xmRDKpR1.AAWjF6fH;
                                    Set set20 = (Set) c1164xmRDKpR1.QVd7WzeM;
                                    long j10 = xg1ggp != null ? SupportAawjf6fh_53f22f.lfEweIeJ : SupportAawjf6fh_53f22f.LjzdkTaiR;
                                    long j11 = SupportAawjf6fh_53f22f.QVd7WzeM;
                                    float fJYycKj5 = gH189hEdB.JYycKj(6.0f);
                                    float fJYycKj6 = gH189hEdB.JYycKj(6.0f);
                                    float fJYycKj7 = gH189hEdB.JYycKj(4.0f);
                                    float fJYycKj8 = gH189hEdB.JYycKj(4.0f);
                                    wfZqu wfzqu5 = wfzqu;
                                    QM13DLl5f qM13DLl5f2 = null;
                                    if (xg1ggp != null) {
                                        xG1gGP xg1ggp2 = !SupportA05t2pmh_43dce3.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                        if (xg1ggp2 != null) {
                                            qM13DLl5f2 = (QM13DLl5f) wfzqu5.ezDzCv6.get(xg1ggp2.whjgU);
                                        }
                                    }
                                    float length = str13.length();
                                    float f36 = wfzqu5.ul9uLJUM;
                                    QM13DLl5f qM13DLl5f3 = wfzqu5.whjgU;
                                    float f37 = wfzqu5.l844Z;
                                    long j12 = qM13DLl5f3.ezDzCv6;
                                    float size9 = (fJYycKj5 * 2.0f) + (length * f36) + (((int) (j12 >> 32)) * set20.size());
                                    if (xg1ggp != null) {
                                        size9 += fJYycKj6 + fJYycKj7;
                                    }
                                    if (qM13DLl5f2 != null) {
                                        size9 += gH189hEdB.JYycKj(1.0f) + (fJYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                    }
                                    float f38 = size9;
                                    float fJYycKj9 = gH189hEdB.JYycKj(4.0f) + f37;
                                    float fJYycKj10 = gH189hEdB.JYycKj(1.5f);
                                    float f39 = fIntBitsToFloat - (f38 / 2.0f);
                                    float fJYycKj11 = gH189hEdB.JYycKj(1.5f);
                                    float fJYycKj12 = gH189hEdB.JYycKj(4.0f);
                                    float f310 = fJYycKj10 + fJYycKj9;
                                    long j13 = j10;
                                    QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                    Set set21 = set20;
                                    QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                    Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_e30dd9.l844Z, (((long) Float.floatToRawIntBits(f310)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, 0.0f, 496);
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fJYycKj10 - fJYycKj11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39 - fJYycKj11)) << 32);
                                    float f311 = fJYycKj11 * 2.0f;
                                    float f312 = fJYycKj9 / 2.0f;
                                    float f40 = f312 + fJYycKj11;
                                    Support_9a0988.u7AVZt5(gH189hEdB, j11, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f38 + f311)) << 32) | (((long) Float.floatToRawIntBits(f311 + fJYycKj9)) & 4294967295L), (((long) Float.floatToRawIntBits(f40)) & 4294967295L) | (((long) Float.floatToRawIntBits(f40)) << 32), null, 0.0f, 240);
                                    Support_9a0988.u7AVZt5(gH189hEdB, j13, (((long) Float.floatToRawIntBits(fJYycKj10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39)) << 32), (((long) Float.floatToRawIntBits(fJYycKj9)) & 4294967295L) | (((long) Float.floatToRawIntBits(f38)) << 32), (((long) Float.floatToRawIntBits(f312)) & 4294967295L) | (((long) Float.floatToRawIntBits(f312)) << 32), null, 0.0f, 240);
                                    SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
                                    float f41 = f310 - 0.5f;
                                    oEaADF6rOkeW.AAWjF6fH(fIntBitsToFloat - fJYycKj12, f41);
                                    oEaADF6rOkeW.ADIKda(fIntBitsToFloat + fJYycKj12, f41);
                                    oEaADF6rOkeW.ADIKda(fIntBitsToFloat, f310 + fJYycKj12);
                                    oEaADF6rOkeW.UgSSdblux();
                                    Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW, j13, 0.0f, null, 60);
                                    long jResolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j13);
                                    float f42 = f39 + fJYycKj5;
                                    if (xg1ggp != null) {
                                        float fJYycKj13 = gH189hEdB.JYycKj(8.0f);
                                        float fNccOKIk2y = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, fJYycKj13, 2.0f, fJYycKj10);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW2 = Z4fwu.f6rOkeW();
                                        oEaADF6rOkeW2.AAWjF6fH(f42, fNccOKIk2y);
                                        float f43 = f42 + fJYycKj6;
                                        oEaADF6rOkeW2.ADIKda(f43, fNccOKIk2y);
                                        float f44 = fNccOKIk2y + fJYycKj13;
                                        oEaADF6rOkeW2.ADIKda(f43, f44);
                                        oEaADF6rOkeW2.ADIKda((fJYycKj6 / 2.0f) + f42, (0.72f * fJYycKj13) + fNccOKIk2y);
                                        oEaADF6rOkeW2.ADIKda(f42, f44);
                                        oEaADF6rOkeW2.UgSSdblux();
                                        j8 = jResolveContrastComposeColor;
                                        Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW2, j8, 0.0f, null, 60);
                                        f42 = fJYycKj6 + fJYycKj7 + f42;
                                    } else {
                                        j8 = jResolveContrastComposeColor;
                                    }
                                    float fJYycKj14 = f42;
                                    Support_47ebd7 ytmfren3v = Support_47ebd7.f6rOkeW;
                                    if (qM13DLl5f4 != null) {
                                        long j14 = qM13DLl5f4.ezDzCv6;
                                        gH189hEdB = gH189hEdB;
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f4, j8, (((long) Float.floatToRawIntBits(SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, (int) (j14 & 4294967295L), 2.0f, fJYycKj10))) & 4294967295L) | (((long) Float.floatToRawIntBits(fJYycKj14)) << 32), 0.0f, ytmfren3v, 0, 184);
                                        long j15 = j8;
                                        float f45 = fJYycKj14 + ((int) (j14 >> 32)) + fJYycKj8;
                                        float fJYycKj15 = gH189hEdB.JYycKj(3.5f);
                                        j9 = j15;
                                        Support_9a0988.IexGxNR(gH189hEdB, SupportAawjf6fh_e30dd9.ezDzCv6(j15, 0.35f), (((long) Float.floatToRawIntBits(f45)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10 + fJYycKj15)) & 4294967295L), (((long) Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f))) << 32) | (((long) Float.floatToRawIntBits(fJYycKj9 - (fJYycKj15 * 2.0f))) & 4294967295L), 0.0f, null, 120);
                                        fJYycKj14 = f45 + gH189hEdB.JYycKj(1.0f) + fJYycKj8;
                                    } else {
                                        j9 = j8;
                                    }
                                    float fNccOKIk2y2 = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, f37, 2.0f, fJYycKj10);
                                    int i35 = 0;
                                    int i36 = 0;
                                    while (i35 < str13.length()) {
                                        int i37 = i36 + 1;
                                        QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu5.f6rOkeW.get(str13.charAt(i35) - '0');
                                        long jFloatToRawIntBits2 = Float.floatToRawIntBits(((f36 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + fJYycKj14);
                                        Support_47ebd7 ytmfren3v2 = ytmfren3v;
                                        long j16 = j9;
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f6, j16, (jFloatToRawIntBits2 << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                        fJYycKj14 += f36;
                                        Set set22 = set21;
                                        if (set22.contains(Integer.valueOf(i36))) {
                                            qM13DLl5f = qM13DLl5f5;
                                            SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f, j16, (((long) Float.floatToRawIntBits(fJYycKj14)) << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                            fJYycKj14 += (int) (j12 >> 32);
                                        } else {
                                            qM13DLl5f = qM13DLl5f5;
                                        }
                                        i35++;
                                        qM13DLl5f5 = qM13DLl5f;
                                        j9 = j16;
                                        set21 = set22;
                                        i36 = i37;
                                        ytmfren3v = ytmfren3v2;
                                    }
                                    Long l = (Long) oeH2scV0n18.f6rOkeW();
                                    if (l != null) {
                                        float fLongValue = (((l.longValue() - SupportAawjf6fh_221c58.AAWjF6fH(i34, oeH2scV0n19, bcoboemnl26)) / 1000.0f) * f17) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                        float fJYycKj16 = gH189hEdB.JYycKj(7.0f);
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - fJYycKj16;
                                        if (fIntBitsToFloat2 < fJYycKj16) {
                                            fIntBitsToFloat2 = fJYycKj16;
                                        }
                                        float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(fLongValue, fJYycKj16, fIntBitsToFloat2);
                                        long j17 = SupportAawjf6fh_53f22f.IexGxNR;
                                        Support_9a0988 gH189hEdB2 = gH189hEdB;
                                        Support_9a0988.rGxYDgGQl(gH189hEdB2, j17, (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Support_8c5676(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, 0.0f)), 0.0f, 464);
                                        float fJYycKj17 = gH189hEdB2.JYycKj(5.0f);
                                        SupportEzdzcv6_5fa930 oEaADF6rOkeW3 = Z4fwu.f6rOkeW();
                                        if (fLongValue < fJYycKj16) {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc - fJYycKj17, fJYycKj17);
                                        } else if (fLongValue > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - fJYycKj16) {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, fJYycKj17);
                                        } else {
                                            oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc - fJYycKj17, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, 0.0f);
                                            oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 1.4f);
                                        }
                                        oEaADF6rOkeW3.UgSSdblux();
                                        Support_9a0988.vw9q9qHLp(gH189hEdB2, oEaADF6rOkeW3, j17, 0.0f, null, 60);
                                    }
                                    return SupportTostring_a86e5b.f6rOkeW;
                                }
                            };
                            a9wpCYS4.IlzY9q(objNypfFTf44);
                        }
                        wUzRf.f6rOkeW(xxxbs8F6rOkeW12, (Support_c5689e) objNypfFTf44, a9wpCYS4, 6);
                        return rHta768t6;
                    }
                    ss1Var2 = ss1Var;
                    wzpfXCJ = this;
                    objNypfFTf42 = new fuwnNdoA(rIs4oPKOG5, listArr16, i54hsdt10, bcoboemnl49, bcoboemnl50, bcoboemnl51, j7erpf13, j7erpf7, j7erpf4, bcoboemnl14, bcoboemnl47, bcoboemnl812, bcoboemnl813);
                    bcoboemnl52 = bcoboemnl49;
                    bcoboemnl53 = bcoboemnl50;
                    bcoboemnl51 = bcoboemnl51;
                    bcoboemnl54 = bcoboemnl47;
                    a9wpCYS3.IlzY9q(objNypfFTf42);
                    Support_1d9714 xxxbs8F6rOkeW13 = xSvDYbMr.f6rOkeW(xxxbs8PCMOplmOO6, rIs4oPKOG5, (PointerInputEventHandler) objNypfFTf42);
                    Support_2ada6a brWb7vUl9uLJUM18 = wu3fxQOM.ul9uLJUM(djrprtrj11, false);
                    iHashCode10 = Long.hashCode(lEaEuxc.wDcZsq(a9wpCYS3));
                    SupportUgssdblux_0b671b sLvc5MhEfpUr111 = a9wpCYS3.efpUr();
                    Support_1d9714 xxxbs8HnbcH111 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS3, xxxbs8F6rOkeW13);
                    kJ6awnFR5F6rOkeW7 = SupportF6rokew_5c7f72.f6rOkeW();
                    a9wpCYS3.WfEYtijf();
                    if (a9wpCYS3.JDp16()) {
                        a9wpCYS3.ETXmI(kJ6awnFR5F6rOkeW7);
                    } else {
                        a9wpCYS3.tbvUv();
                    }
                    b4nhmkOZiADIKda9 = H6OWkXZ5h.ADIKda(a9wpCYS3, brWb7vUl9uLJUM18, a9wpCYS3, sLvc5MhEfpUr111);
                    if (a9wpCYS3.JDp16()) {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode10, a9wpCYS3, iHashCode10, b4nhmkOZiADIKda9);
                    } else {
                        SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode10, a9wpCYS3, iHashCode10, b4nhmkOZiADIKda9);
                    }
                    SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS3, SupportF6rokew_5c7f72.whjgU(), xxxbs8HnbcH111);
                    a9wpCYS3.rinpGNjq6(-1954085153);
                    size8 = arrayList13.size();
                    i21 = 0;
                    a9wpCYS4 = a9wpCYS3;
                    while (i21 < size8) {
                        SupportAawjf6fh_a5fdc0 mnRVUi12 = (SupportAawjf6fh_a5fdc0) arrayList13.get(i21);
                        a9wpCYS4.QsFrG(-1781335645, mnRVUi12.l844Z());
                        SupportUhkhm3qdn_117c78 a9wpCYS110 = a9wpCYS4;
                        RIs4oPKOG rIs4oPKOG14 = rIs4oPKOG5;
                        SupportAawjf6fh_221c58.HFMOOd6dn(set15, linkedHashMap7, bcoboemnl52, rIs4oPKOG14, bcoboemnl53, bcoboemnl48, map13, dlg4i12, map11, set11, set14, hZG6iE19, bcoboemnl54, bcoboemnl51, mnRVUi12, a9wpCYS110);
                        SupportUhkhm3qdn_117c78 a9wpCYS111 = a9wpCYS110;
                        rIs4oPKOG5 = rIs4oPKOG14;
                        a9wpCYS111.rj2oTU();
                        ss1Var2 = ss1Var2;
                        i21++;
                        size8 = size8;
                        a9wpCYS4 = a9wpCYS111;
                    }
                    ss1Var3 = ss1Var2;
                    a9wpCYS4.O6GpiiET();
                    a9wpCYS4.rGxYDgGQl();
                    a9wpCYS4.rGxYDgGQl();
                    a9wpCYS4.rGxYDgGQl();
                    a9wpCYS4.rGxYDgGQl();
                    Support_1d9714 xxxbs8L844Z8 = Suki_32756f.l844Z(ag92vGOx5);
                    objNypfFTf43 = a9wpCYS4.NypfFTf();
                    if (objNypfFTf43 == ss1Var3) {
                        objNypfFTf43 = new efpfma(26);
                        a9wpCYS4.IlzY9q(objNypfFTf43);
                    }
                    Support_1d9714 xxxbs8F6rOkeW14 = androidx.compose.p003ui.graphics.SupportEzdzcv6_eee0ac.f6rOkeW(xxxbs8L844Z8, (Support_c5689e) objNypfFTf43);
                    boolean zHFMOOd6dn29 = a9wpCYS4.HFMOOd6dn(oeH2scV0n17) | a9wpCYS4.l844Z(i20) | a9wpCYS4.HFMOOd6dn(de0c1i3) | a9wpCYS4.ADIKda(wfzqu);
                    oeH2scV0n18 = oeH2scV0n5;
                    zHFMOOd6dn11 = zHFMOOd6dn29 | a9wpCYS4.HFMOOd6dn(oeH2scV0n18) | a9wpCYS4.ul9uLJUM(f17);
                    objNypfFTf44 = a9wpCYS4.NypfFTf();
                    if (zHFMOOd6dn11) {
                        objNypfFTf44 = new Support_c5689e() { // from class: aihgf
                            @Override // support.Support_c5689e
                            public final Object invoke(Object obj15) {
                                long j8;
                                long j9;
                                QM13DLl5f qM13DLl5f;
                                Support_9a0988 gH189hEdB = (Support_9a0988) obj15;
                                gH189hEdB.getClass();
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                Support_7dc2da oeH2scV0n19 = oeH2scV0n17;
                                long jLongValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                xG1gGP xg1ggp = (xG1gGP) de0c1i3.getValue();
                                int i34 = i20;
                                RunnableTask_1abf78 c1164xmRDKpR1 = SupportAawjf6fh_221c58.rDKpR1(i34, jLongValue4);
                                String str13 = (String) c1164xmRDKpR1.AAWjF6fH;
                                Set set20 = (Set) c1164xmRDKpR1.QVd7WzeM;
                                long j10 = xg1ggp != null ? SupportAawjf6fh_53f22f.lfEweIeJ : SupportAawjf6fh_53f22f.LjzdkTaiR;
                                long j11 = SupportAawjf6fh_53f22f.QVd7WzeM;
                                float fJYycKj5 = gH189hEdB.JYycKj(6.0f);
                                float fJYycKj6 = gH189hEdB.JYycKj(6.0f);
                                float fJYycKj7 = gH189hEdB.JYycKj(4.0f);
                                float fJYycKj8 = gH189hEdB.JYycKj(4.0f);
                                wfZqu wfzqu5 = wfzqu;
                                QM13DLl5f qM13DLl5f2 = null;
                                if (xg1ggp != null) {
                                    xG1gGP xg1ggp2 = !SupportA05t2pmh_43dce3.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                    if (xg1ggp2 != null) {
                                        qM13DLl5f2 = (QM13DLl5f) wfzqu5.ezDzCv6.get(xg1ggp2.whjgU);
                                    }
                                }
                                float length = str13.length();
                                float f36 = wfzqu5.ul9uLJUM;
                                QM13DLl5f qM13DLl5f3 = wfzqu5.whjgU;
                                float f37 = wfzqu5.l844Z;
                                long j12 = qM13DLl5f3.ezDzCv6;
                                float size9 = (fJYycKj5 * 2.0f) + (length * f36) + (((int) (j12 >> 32)) * set20.size());
                                if (xg1ggp != null) {
                                    size9 += fJYycKj6 + fJYycKj7;
                                }
                                if (qM13DLl5f2 != null) {
                                    size9 += gH189hEdB.JYycKj(1.0f) + (fJYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                }
                                float f38 = size9;
                                float fJYycKj9 = gH189hEdB.JYycKj(4.0f) + f37;
                                float fJYycKj10 = gH189hEdB.JYycKj(1.5f);
                                float f39 = fIntBitsToFloat - (f38 / 2.0f);
                                float fJYycKj11 = gH189hEdB.JYycKj(1.5f);
                                float fJYycKj12 = gH189hEdB.JYycKj(4.0f);
                                float f310 = fJYycKj10 + fJYycKj9;
                                long j13 = j10;
                                QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                Set set21 = set20;
                                QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_e30dd9.l844Z, (((long) Float.floatToRawIntBits(f310)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, 0.0f, 496);
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fJYycKj10 - fJYycKj11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39 - fJYycKj11)) << 32);
                                float f311 = fJYycKj11 * 2.0f;
                                float f312 = fJYycKj9 / 2.0f;
                                float f40 = f312 + fJYycKj11;
                                Support_9a0988.u7AVZt5(gH189hEdB, j11, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f38 + f311)) << 32) | (((long) Float.floatToRawIntBits(f311 + fJYycKj9)) & 4294967295L), (((long) Float.floatToRawIntBits(f40)) & 4294967295L) | (((long) Float.floatToRawIntBits(f40)) << 32), null, 0.0f, 240);
                                Support_9a0988.u7AVZt5(gH189hEdB, j13, (((long) Float.floatToRawIntBits(fJYycKj10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39)) << 32), (((long) Float.floatToRawIntBits(fJYycKj9)) & 4294967295L) | (((long) Float.floatToRawIntBits(f38)) << 32), (((long) Float.floatToRawIntBits(f312)) & 4294967295L) | (((long) Float.floatToRawIntBits(f312)) << 32), null, 0.0f, 240);
                                SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
                                float f41 = f310 - 0.5f;
                                oEaADF6rOkeW.AAWjF6fH(fIntBitsToFloat - fJYycKj12, f41);
                                oEaADF6rOkeW.ADIKda(fIntBitsToFloat + fJYycKj12, f41);
                                oEaADF6rOkeW.ADIKda(fIntBitsToFloat, f310 + fJYycKj12);
                                oEaADF6rOkeW.UgSSdblux();
                                Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW, j13, 0.0f, null, 60);
                                long jResolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j13);
                                float f42 = f39 + fJYycKj5;
                                if (xg1ggp != null) {
                                    float fJYycKj13 = gH189hEdB.JYycKj(8.0f);
                                    float fNccOKIk2y = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, fJYycKj13, 2.0f, fJYycKj10);
                                    SupportEzdzcv6_5fa930 oEaADF6rOkeW2 = Z4fwu.f6rOkeW();
                                    oEaADF6rOkeW2.AAWjF6fH(f42, fNccOKIk2y);
                                    float f43 = f42 + fJYycKj6;
                                    oEaADF6rOkeW2.ADIKda(f43, fNccOKIk2y);
                                    float f44 = fNccOKIk2y + fJYycKj13;
                                    oEaADF6rOkeW2.ADIKda(f43, f44);
                                    oEaADF6rOkeW2.ADIKda((fJYycKj6 / 2.0f) + f42, (0.72f * fJYycKj13) + fNccOKIk2y);
                                    oEaADF6rOkeW2.ADIKda(f42, f44);
                                    oEaADF6rOkeW2.UgSSdblux();
                                    j8 = jResolveContrastComposeColor;
                                    Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW2, j8, 0.0f, null, 60);
                                    f42 = fJYycKj6 + fJYycKj7 + f42;
                                } else {
                                    j8 = jResolveContrastComposeColor;
                                }
                                float fJYycKj14 = f42;
                                Support_47ebd7 ytmfren3v = Support_47ebd7.f6rOkeW;
                                if (qM13DLl5f4 != null) {
                                    long j14 = qM13DLl5f4.ezDzCv6;
                                    gH189hEdB = gH189hEdB;
                                    SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f4, j8, (((long) Float.floatToRawIntBits(SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, (int) (j14 & 4294967295L), 2.0f, fJYycKj10))) & 4294967295L) | (((long) Float.floatToRawIntBits(fJYycKj14)) << 32), 0.0f, ytmfren3v, 0, 184);
                                    long j15 = j8;
                                    float f45 = fJYycKj14 + ((int) (j14 >> 32)) + fJYycKj8;
                                    float fJYycKj15 = gH189hEdB.JYycKj(3.5f);
                                    j9 = j15;
                                    Support_9a0988.IexGxNR(gH189hEdB, SupportAawjf6fh_e30dd9.ezDzCv6(j15, 0.35f), (((long) Float.floatToRawIntBits(f45)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10 + fJYycKj15)) & 4294967295L), (((long) Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f))) << 32) | (((long) Float.floatToRawIntBits(fJYycKj9 - (fJYycKj15 * 2.0f))) & 4294967295L), 0.0f, null, 120);
                                    fJYycKj14 = f45 + gH189hEdB.JYycKj(1.0f) + fJYycKj8;
                                } else {
                                    j9 = j8;
                                }
                                float fNccOKIk2y2 = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, f37, 2.0f, fJYycKj10);
                                int i35 = 0;
                                int i36 = 0;
                                while (i35 < str13.length()) {
                                    int i37 = i36 + 1;
                                    QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu5.f6rOkeW.get(str13.charAt(i35) - '0');
                                    long jFloatToRawIntBits2 = Float.floatToRawIntBits(((f36 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + fJYycKj14);
                                    Support_47ebd7 ytmfren3v2 = ytmfren3v;
                                    long j16 = j9;
                                    SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f6, j16, (jFloatToRawIntBits2 << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                    fJYycKj14 += f36;
                                    Set set22 = set21;
                                    if (set22.contains(Integer.valueOf(i36))) {
                                        qM13DLl5f = qM13DLl5f5;
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f, j16, (((long) Float.floatToRawIntBits(fJYycKj14)) << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                        fJYycKj14 += (int) (j12 >> 32);
                                    } else {
                                        qM13DLl5f = qM13DLl5f5;
                                    }
                                    i35++;
                                    qM13DLl5f5 = qM13DLl5f;
                                    j9 = j16;
                                    set21 = set22;
                                    i36 = i37;
                                    ytmfren3v = ytmfren3v2;
                                }
                                Long l = (Long) oeH2scV0n18.f6rOkeW();
                                if (l != null) {
                                    float fLongValue = (((l.longValue() - SupportAawjf6fh_221c58.AAWjF6fH(i34, oeH2scV0n19, bcoboemnl26)) / 1000.0f) * f17) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                    float fJYycKj16 = gH189hEdB.JYycKj(7.0f);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - fJYycKj16;
                                    if (fIntBitsToFloat2 < fJYycKj16) {
                                        fIntBitsToFloat2 = fJYycKj16;
                                    }
                                    float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(fLongValue, fJYycKj16, fIntBitsToFloat2);
                                    long j17 = SupportAawjf6fh_53f22f.IexGxNR;
                                    Support_9a0988 gH189hEdB2 = gH189hEdB;
                                    Support_9a0988.rGxYDgGQl(gH189hEdB2, j17, (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Support_8c5676(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, 0.0f)), 0.0f, 464);
                                    float fJYycKj17 = gH189hEdB2.JYycKj(5.0f);
                                    SupportEzdzcv6_5fa930 oEaADF6rOkeW3 = Z4fwu.f6rOkeW();
                                    if (fLongValue < fJYycKj16) {
                                        oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc - fJYycKj17, fJYycKj17);
                                    } else if (fLongValue > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - fJYycKj16) {
                                        oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, fJYycKj17);
                                    } else {
                                        oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc - fJYycKj17, 0.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, 0.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 1.4f);
                                    }
                                    oEaADF6rOkeW3.UgSSdblux();
                                    Support_9a0988.vw9q9qHLp(gH189hEdB2, oEaADF6rOkeW3, j17, 0.0f, null, 60);
                                }
                                return SupportTostring_a86e5b.f6rOkeW;
                            }
                        };
                        a9wpCYS4.IlzY9q(objNypfFTf44);
                    } else {
                        objNypfFTf44 = new Support_c5689e() { // from class: aihgf
                            @Override // support.Support_c5689e
                            public final Object invoke(Object obj15) {
                                long j8;
                                long j9;
                                QM13DLl5f qM13DLl5f;
                                Support_9a0988 gH189hEdB = (Support_9a0988) obj15;
                                gH189hEdB.getClass();
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                                Support_7dc2da oeH2scV0n19 = oeH2scV0n17;
                                long jLongValue4 = ((Number) oeH2scV0n19.f6rOkeW()).longValue();
                                xG1gGP xg1ggp = (xG1gGP) de0c1i3.getValue();
                                int i34 = i20;
                                RunnableTask_1abf78 c1164xmRDKpR1 = SupportAawjf6fh_221c58.rDKpR1(i34, jLongValue4);
                                String str13 = (String) c1164xmRDKpR1.AAWjF6fH;
                                Set set20 = (Set) c1164xmRDKpR1.QVd7WzeM;
                                long j10 = xg1ggp != null ? SupportAawjf6fh_53f22f.lfEweIeJ : SupportAawjf6fh_53f22f.LjzdkTaiR;
                                long j11 = SupportAawjf6fh_53f22f.QVd7WzeM;
                                float fJYycKj5 = gH189hEdB.JYycKj(6.0f);
                                float fJYycKj6 = gH189hEdB.JYycKj(6.0f);
                                float fJYycKj7 = gH189hEdB.JYycKj(4.0f);
                                float fJYycKj8 = gH189hEdB.JYycKj(4.0f);
                                wfZqu wfzqu5 = wfzqu;
                                QM13DLl5f qM13DLl5f2 = null;
                                if (xg1ggp != null) {
                                    xG1gGP xg1ggp2 = !SupportA05t2pmh_43dce3.M2b6zB(xg1ggp.whjgU) ? xg1ggp : null;
                                    if (xg1ggp2 != null) {
                                        qM13DLl5f2 = (QM13DLl5f) wfzqu5.ezDzCv6.get(xg1ggp2.whjgU);
                                    }
                                }
                                float length = str13.length();
                                float f36 = wfzqu5.ul9uLJUM;
                                QM13DLl5f qM13DLl5f3 = wfzqu5.whjgU;
                                float f37 = wfzqu5.l844Z;
                                long j12 = qM13DLl5f3.ezDzCv6;
                                float size9 = (fJYycKj5 * 2.0f) + (length * f36) + (((int) (j12 >> 32)) * set20.size());
                                if (xg1ggp != null) {
                                    size9 += fJYycKj6 + fJYycKj7;
                                }
                                if (qM13DLl5f2 != null) {
                                    size9 += gH189hEdB.JYycKj(1.0f) + (fJYycKj8 * 2.0f) + ((int) (qM13DLl5f2.ezDzCv6 >> 32));
                                }
                                float f38 = size9;
                                float fJYycKj9 = gH189hEdB.JYycKj(4.0f) + f37;
                                float fJYycKj10 = gH189hEdB.JYycKj(1.5f);
                                float f39 = fIntBitsToFloat - (f38 / 2.0f);
                                float fJYycKj11 = gH189hEdB.JYycKj(1.5f);
                                float fJYycKj12 = gH189hEdB.JYycKj(4.0f);
                                float f310 = fJYycKj10 + fJYycKj9;
                                long j13 = j10;
                                QM13DLl5f qM13DLl5f4 = qM13DLl5f2;
                                Set set21 = set20;
                                QM13DLl5f qM13DLl5f5 = qM13DLl5f3;
                                Support_9a0988.rGxYDgGQl(gH189hEdB, SupportAawjf6fh_e30dd9.l844Z, (((long) Float.floatToRawIntBits(f310)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, null, 0.0f, 496);
                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fJYycKj10 - fJYycKj11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39 - fJYycKj11)) << 32);
                                float f311 = fJYycKj11 * 2.0f;
                                float f312 = fJYycKj9 / 2.0f;
                                float f40 = f312 + fJYycKj11;
                                Support_9a0988.u7AVZt5(gH189hEdB, j11, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f38 + f311)) << 32) | (((long) Float.floatToRawIntBits(f311 + fJYycKj9)) & 4294967295L), (((long) Float.floatToRawIntBits(f40)) & 4294967295L) | (((long) Float.floatToRawIntBits(f40)) << 32), null, 0.0f, 240);
                                Support_9a0988.u7AVZt5(gH189hEdB, j13, (((long) Float.floatToRawIntBits(fJYycKj10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f39)) << 32), (((long) Float.floatToRawIntBits(fJYycKj9)) & 4294967295L) | (((long) Float.floatToRawIntBits(f38)) << 32), (((long) Float.floatToRawIntBits(f312)) & 4294967295L) | (((long) Float.floatToRawIntBits(f312)) << 32), null, 0.0f, 240);
                                SupportEzdzcv6_5fa930 oEaADF6rOkeW = Z4fwu.f6rOkeW();
                                float f41 = f310 - 0.5f;
                                oEaADF6rOkeW.AAWjF6fH(fIntBitsToFloat - fJYycKj12, f41);
                                oEaADF6rOkeW.ADIKda(fIntBitsToFloat + fJYycKj12, f41);
                                oEaADF6rOkeW.ADIKda(fIntBitsToFloat, f310 + fJYycKj12);
                                oEaADF6rOkeW.UgSSdblux();
                                Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW, j13, 0.0f, null, 60);
                                long jResolveContrastComposeColor = ThemeColorManager.resolveContrastComposeColor(j13);
                                float f42 = f39 + fJYycKj5;
                                if (xg1ggp != null) {
                                    float fJYycKj13 = gH189hEdB.JYycKj(8.0f);
                                    float fNccOKIk2y = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, fJYycKj13, 2.0f, fJYycKj10);
                                    SupportEzdzcv6_5fa930 oEaADF6rOkeW2 = Z4fwu.f6rOkeW();
                                    oEaADF6rOkeW2.AAWjF6fH(f42, fNccOKIk2y);
                                    float f43 = f42 + fJYycKj6;
                                    oEaADF6rOkeW2.ADIKda(f43, fNccOKIk2y);
                                    float f44 = fNccOKIk2y + fJYycKj13;
                                    oEaADF6rOkeW2.ADIKda(f43, f44);
                                    oEaADF6rOkeW2.ADIKda((fJYycKj6 / 2.0f) + f42, (0.72f * fJYycKj13) + fNccOKIk2y);
                                    oEaADF6rOkeW2.ADIKda(f42, f44);
                                    oEaADF6rOkeW2.UgSSdblux();
                                    j8 = jResolveContrastComposeColor;
                                    Support_9a0988.vw9q9qHLp(gH189hEdB, oEaADF6rOkeW2, j8, 0.0f, null, 60);
                                    f42 = fJYycKj6 + fJYycKj7 + f42;
                                } else {
                                    j8 = jResolveContrastComposeColor;
                                }
                                float fJYycKj14 = f42;
                                Support_47ebd7 ytmfren3v = Support_47ebd7.f6rOkeW;
                                if (qM13DLl5f4 != null) {
                                    long j14 = qM13DLl5f4.ezDzCv6;
                                    gH189hEdB = gH189hEdB;
                                    SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f4, j8, (((long) Float.floatToRawIntBits(SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, (int) (j14 & 4294967295L), 2.0f, fJYycKj10))) & 4294967295L) | (((long) Float.floatToRawIntBits(fJYycKj14)) << 32), 0.0f, ytmfren3v, 0, 184);
                                    long j15 = j8;
                                    float f45 = fJYycKj14 + ((int) (j14 >> 32)) + fJYycKj8;
                                    float fJYycKj15 = gH189hEdB.JYycKj(3.5f);
                                    j9 = j15;
                                    Support_9a0988.IexGxNR(gH189hEdB, SupportAawjf6fh_e30dd9.ezDzCv6(j15, 0.35f), (((long) Float.floatToRawIntBits(f45)) << 32) | (((long) Float.floatToRawIntBits(fJYycKj10 + fJYycKj15)) & 4294967295L), (((long) Float.floatToRawIntBits(gH189hEdB.JYycKj(1.0f))) << 32) | (((long) Float.floatToRawIntBits(fJYycKj9 - (fJYycKj15 * 2.0f))) & 4294967295L), 0.0f, null, 120);
                                    fJYycKj14 = f45 + gH189hEdB.JYycKj(1.0f) + fJYycKj8;
                                } else {
                                    j9 = j8;
                                }
                                float fNccOKIk2y2 = SupportAawjf6fh_94613f.nccOKIk2y(fJYycKj9, f37, 2.0f, fJYycKj10);
                                int i35 = 0;
                                int i36 = 0;
                                while (i35 < str13.length()) {
                                    int i37 = i36 + 1;
                                    QM13DLl5f qM13DLl5f6 = (QM13DLl5f) wfzqu5.f6rOkeW.get(str13.charAt(i35) - '0');
                                    long jFloatToRawIntBits2 = Float.floatToRawIntBits(((f36 - ((int) (qM13DLl5f6.ezDzCv6 >> 32))) / 2.0f) + fJYycKj14);
                                    Support_47ebd7 ytmfren3v2 = ytmfren3v;
                                    long j16 = j9;
                                    SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f6, j16, (jFloatToRawIntBits2 << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                    fJYycKj14 += f36;
                                    Set set22 = set21;
                                    if (set22.contains(Integer.valueOf(i36))) {
                                        qM13DLl5f = qM13DLl5f5;
                                        SupportA05t2pmh_c9af92.v1apS(gH189hEdB, qM13DLl5f, j16, (((long) Float.floatToRawIntBits(fJYycKj14)) << 32) | (((long) Float.floatToRawIntBits(fNccOKIk2y2)) & 4294967295L), 0.0f, ytmfren3v2, 0, 184);
                                        fJYycKj14 += (int) (j12 >> 32);
                                    } else {
                                        qM13DLl5f = qM13DLl5f5;
                                    }
                                    i35++;
                                    qM13DLl5f5 = qM13DLl5f;
                                    j9 = j16;
                                    set21 = set22;
                                    i36 = i37;
                                    ytmfren3v = ytmfren3v2;
                                }
                                Long l = (Long) oeH2scV0n18.f6rOkeW();
                                if (l != null) {
                                    float fLongValue = (((l.longValue() - SupportAawjf6fh_221c58.AAWjF6fH(i34, oeH2scV0n19, bcoboemnl26)) / 1000.0f) * f17) + (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f);
                                    float fJYycKj16 = gH189hEdB.JYycKj(7.0f);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - fJYycKj16;
                                    if (fIntBitsToFloat2 < fJYycKj16) {
                                        fIntBitsToFloat2 = fJYycKj16;
                                    }
                                    float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(fLongValue, fJYycKj16, fIntBitsToFloat2);
                                    long j17 = SupportAawjf6fh_53f22f.IexGxNR;
                                    Support_9a0988 gH189hEdB2 = gH189hEdB;
                                    Support_9a0988.rGxYDgGQl(gH189hEdB2, j17, (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(fJ8bBm6Bc)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)))) & 4294967295L), gH189hEdB.JYycKj(1.5f), 0, new Support_8c5676(new DashPathEffect(new float[]{gH189hEdB.JYycKj(5.0f), gH189hEdB.JYycKj(4.0f)}, 0.0f)), 0.0f, 464);
                                    float fJYycKj17 = gH189hEdB2.JYycKj(5.0f);
                                    SupportEzdzcv6_5fa930 oEaADF6rOkeW3 = Z4fwu.f6rOkeW();
                                    if (fLongValue < fJYycKj16) {
                                        oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc - fJYycKj17, fJYycKj17);
                                    } else if (fLongValue > Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - fJYycKj16) {
                                        oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc, 0.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 2.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, fJYycKj17);
                                    } else {
                                        oEaADF6rOkeW3.AAWjF6fH(fJ8bBm6Bc - fJYycKj17, 0.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc + fJYycKj17, 0.0f);
                                        oEaADF6rOkeW3.ADIKda(fJ8bBm6Bc, fJYycKj17 * 1.4f);
                                    }
                                    oEaADF6rOkeW3.UgSSdblux();
                                    Support_9a0988.vw9q9qHLp(gH189hEdB2, oEaADF6rOkeW3, j17, 0.0f, null, 60);
                                }
                                return SupportTostring_a86e5b.f6rOkeW;
                            }
                        };
                        a9wpCYS4.IlzY9q(objNypfFTf44);
                    }
                    wUzRf.f6rOkeW(xxxbs8F6rOkeW14, (Support_c5689e) objNypfFTf44, a9wpCYS4, 6);
                    return rHta768t6;
                }
            }, a9wpCYS), a9wpCYS, 3072, 6);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.l844Z(new Support_340a26(dlg4i, j, i, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, list, dlg4i2, oeH2scV0n5, f, oeH2scV0n6, list2, dlg4i3, hZG6iE9, z, list3, jal4kp1rj, str, dlg4i4, set, gDlMcAC, vcdmtr, hZG6iE10, kmkb5mu2w, map, map2, hZG6iE11, dlg4i5, hZG6iE12, hZG6iE13, hZG6iE14, dlg4i6, set2, set3, dlg4i7, hZG6iE15, i2, hZG6iE16, dlg4i8, dlg4i9, dlg4i10, map3, map4, str2, set4, str3, set5, set6, xxxbs8, i3) { // from class: wviU0LZL
                public final /* synthetic */ Support_c5689e A05T2PMh;
                public final /* synthetic */ Support_c5689e AAWjF6fH;
                public final /* synthetic */ Support_c5689e ABtCvv;
                public final /* synthetic */ Support_c5689e BeCsUfuE;
                public final /* synthetic */ String CaRhJh1;
                public final /* synthetic */ Support_340a26 DeqBrqJkz;
                public final /* synthetic */ int ETXmI;
                public final /* synthetic */ Support_340a26 EdgpIq;
                public final /* synthetic */ Support_340a26 HyZdy;
                public final /* synthetic */ Support_340a26 IexGxNR;
                public final /* synthetic */ vcdmTr JDp16;
                public final /* synthetic */ Map Je7HgT;
                public final /* synthetic */ List K9OlLG;
                public final /* synthetic */ Support_340a26 LjzdkTaiR;
                public final /* synthetic */ Support_7dc2da LyrUgTu;
                public final /* synthetic */ Support_c5689e NypfFTf;
                public final /* synthetic */ Map Nz1TwXGk;
                public final /* synthetic */ List O6GpiiET;
                public final /* synthetic */ long QVd7WzeM;
                public final /* synthetic */ Set QsFrG;
                public final /* synthetic */ int UhKhm3qDn;
                public final /* synthetic */ Support_c5689e VIhQS3;
                public final /* synthetic */ Support_c5689e VqSO4Lt;
                public final /* synthetic */ Set YjE2wtb2;
                public final /* synthetic */ String efpUr;
                public final /* synthetic */ Map j8bBm6Bc;
                public final /* synthetic */ Support_340a26 jFnKp;
                public final /* synthetic */ boolean kYyJL6z;
                public final /* synthetic */ kmkB5Mu2w lfEweIeJ;
                public final /* synthetic */ Map nRQYckxJL;
                public final /* synthetic */ SupportF6rokew_5b3fe0 nccOKIk2y;
                public final /* synthetic */ Support_c5689e nxY6Wnl;
                public final /* synthetic */ Set oi1me3gJ;
                public final /* synthetic */ Support_7dc2da qLct9R1Ik;
                public final /* synthetic */ Support_340a26 rDKpR1;
                public final /* synthetic */ Support_7dc2da rGxYDgGQl;
                public final /* synthetic */ Set rinpGNjq6;
                public final /* synthetic */ float rj2oTU;
                public final /* synthetic */ Support_1d9714 tGbU5au;
                public final /* synthetic */ List u7AVZt5;
                public final /* synthetic */ Set udFZ2CUi;
                public final /* synthetic */ Support_c5689e v1apS;
                public final /* synthetic */ String vm8bbaTX;
                public final /* synthetic */ Set vnhhF08tq;
                public final /* synthetic */ Support_340a26 w1oFEcp8;
                public final /* synthetic */ GDlMcAC wDcZsq;
                public final /* synthetic */ Support_c5689e wG8XtF;
                public final /* synthetic */ Support_7dc2da wZgCypW;
                public final /* synthetic */ Support_7dc2da yzolvGg;

                @Override // support.Support_340a26
                public final Object invoke(Object obj9, Object obj10) {
                    ((Integer) obj10).getClass();
                    int iYjE2wtb2 = m6rBuRHqC.YjE2wtb2(1794055);
                    SupportAawjf6fh_221c58.f6rOkeW(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1, this.lfEweIeJ, this.j8bBm6Bc, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, this.jFnKp, this.HyZdy, this.DeqBrqJkz, this.nxY6Wnl, this.vnhhF08tq, this.udFZ2CUi, this.NypfFTf, this.w1oFEcp8, this.UhKhm3qDn, this.EdgpIq, this.ABtCvv, this.A05T2PMh, this.VIhQS3, this.Je7HgT, this.nRQYckxJL, this.vm8bbaTX, this.QsFrG, this.CaRhJh1, this.rinpGNjq6, this.oi1me3gJ, this.tGbU5au, (SupportUhkhm3qdn_117c78) obj9, iYjE2wtb2);
                    return SupportTostring_a86e5b.f6rOkeW;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object kYyJL6z(Support_7dc2da oeH2scV0n, Support_d4d68a bcoboemnl, ZoQjxgQI zoQjxgQI) {
        wBGV0ia wbgv0ia;
        if (zoQjxgQI instanceof wBGV0ia) {
            wbgv0ia = (wBGV0ia) zoQjxgQI;
            int i = wbgv0ia.QVd7WzeM;
            if ((i & Integer.MIN_VALUE) != 0) {
                wbgv0ia.QVd7WzeM = i - Integer.MIN_VALUE;
            } else {
                wbgv0ia = new wBGV0ia(zoQjxgQI);
            }
        } else {
            wbgv0ia = new wBGV0ia(zoQjxgQI);
        }
        wBGV0ia wbgv0ia2 = wbgv0ia;
        Object obj = wbgv0ia2.AAWjF6fH;
        int i2 = wbgv0ia2.QVd7WzeM;
        SupportTostring_a86e5b rHta768t = SupportTostring_a86e5b.f6rOkeW;
        if (i2 == 0) {
            SupportAawjf6fh_730b25.rGxYDgGQl(obj);
            Float f = (Float) bcoboemnl.getValue();
            if (f != null) {
                float fFloatValue = f.floatValue();
                float fLongValue = ((Number) oeH2scV0n.f6rOkeW()).longValue();
                vMk1WY vmk1wyJYycKj = SupportA05t2pmh_a6ff8b.JYycKj(120, 6, null);
                xiegq xiegqVar = new xiegq(bcoboemnl, 3);
                wbgv0ia2.ADIKda = bcoboemnl;
                wbgv0ia2.QVd7WzeM = 1;
                Object objV1apS = L2rF0s4.v1apS(fFloatValue, fLongValue, vmk1wyJYycKj, xiegqVar, wbgv0ia2, 4);
                cHVQD chvqd = cHVQD.ADIKda;
                if (objV1apS == chvqd) {
                    return chvqd;
                }
            }
            return rHta768t;
        }
        if (i2 != 1) {
            xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bcoboemnl = wbgv0ia2.ADIKda;
        SupportAawjf6fh_730b25.rGxYDgGQl(obj);
        bcoboemnl.setValue(null);
        return rHta768t;
    }

    public static final void l844Z(float f, float f2, int i, Support_d4d68a bcoboemnl, long j, Support_d4d68a bcoboemnl2, Support_d4d68a bcoboemnl3, SupportEtxmi_4a4f7d ku1ncc8j, NjgezOm njgezOm, SupportUhkhm3qdn_117c78 a9wpCYS) {
        Support_1d9714 xxxbs8;
        float f3 = f;
        Object objNypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = Support_67dc41.f6rOkeW;
        if (objNypfFTf == ss1Var) {
            objNypfFTf = SupportA05t2pmh_c9af92.Nz1TwXGk(0);
            a9wpCYS.IlzY9q(objNypfFTf);
        }
        Support_d4d68a bcoboemnl4 = (Support_d4d68a) objNypfFTf;
        SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
        Support_1d9714 xxxbs8EzDzCv6 = androidx.compose.p003ui.layout.SupportEzdzcv6_eee0ac.ezDzCv6(ag92vGOx1, "kfSelectionBox");
        boolean zUl9uLJUM = a9wpCYS.ul9uLJUM(f3) | a9wpCYS.HFMOOd6dn(njgezOm);
        Object objNypfFTf2 = a9wpCYS.NypfFTf();
        if (zUl9uLJUM || objNypfFTf2 == ss1Var) {
            objNypfFTf2 = new PIA2h9l(njgezOm, f3, 2);
            a9wpCYS.IlzY9q(objNypfFTf2);
        }
        Support_1d9714 xxxbs8K9OlLG = Suki_32756f.K9OlLG(SupportEzdzcv6_eee0ac.ul9uLJUM(xxxbs8EzDzCv6, (Support_c5689e) objNypfFTf2), LyrUgTu(njgezOm.whjgU - njgezOm.f6rOkeW, f2) + 64.0f, (njgezOm.ul9uLJUM - njgezOm.ezDzCv6) + 12.0f);
        Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.QVd7WzeM, false);
        int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
        SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
        Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8K9OlLG);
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
        FillElement fillElement = Suki_32756f.ezDzCv6;
        Object objNypfFTf3 = a9wpCYS.NypfFTf();
        if (objNypfFTf3 == ss1Var) {
            objNypfFTf3 = new vQg7V(bcoboemnl4, 16);
            a9wpCYS.IlzY9q(objNypfFTf3);
        }
        wUzRf.f6rOkeW(fillElement, (Support_c5689e) objNypfFTf3, a9wpCYS, 54);
        a9wpCYS.rinpGNjq6(-1330389783);
        Iterator it = oq9Xze3p.w1oFEcp8(-1, 1).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Support_1d9714 xxxbs8EzDzCv7 = Suki_32756f.ezDzCv6(Suki_32756f.rj2oTU(Suki_930144.f6rOkeW.f6rOkeW(ag92vGOx1, iIntValue < 0 ? SupportA05t2pmh_dab2b6.LyrUgTu : SupportA05t2pmh_dab2b6.K9OlLG), 23.0f), 1.0f);
            Object[] objArr = {Integer.valueOf(iIntValue), Float.valueOf(((Number) bcoboemnl3.getValue()).floatValue()), Integer.valueOf(i)};
            Iterator it2 = it;
            boolean zL844Z = a9wpCYS.l844Z(iIntValue) | a9wpCYS.ul9uLJUM(f3) | a9wpCYS.l844Z(i) | a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.UgSSdblux(j) | a9wpCYS.HFMOOd6dn(bcoboemnl2);
            Object objNypfFTf4 = a9wpCYS.NypfFTf();
            if (zL844Z || objNypfFTf4 == ss1Var) {
                xxxbs8 = xxxbs8EzDzCv7;
                TqtFD6N tqtFD6N = new TqtFD6N(ku1ncc8j, iIntValue, bcoboemnl4, f3, i, j, bcoboemnl, bcoboemnl2);
                a9wpCYS.IlzY9q(tqtFD6N);
                objNypfFTf4 = tqtFD6N;
            } else {
                xxxbs8 = xxxbs8EzDzCv7;
            }
            wu3fxQOM.f6rOkeW(xSvDYbMr.ezDzCv6(xxxbs8, objArr, (PointerInputEventHandler) objNypfFTf4), a9wpCYS, 0);
            f3 = f;
            it = it2;
        }
        a9wpCYS.VqSO4Lt(false);
        a9wpCYS.VqSO4Lt(true);
    }

    public static final long nccOKIk2y(float f, int i) {
        float f2 = i;
        return QJYaQJypl.RJNeFuOXC((((float) Math.rint((f * f2) / 1000.0f)) * 1000.0f) / f2);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:295)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static final void pCMOplmOO(float r33, support.Support_7dc2da r34, int r35, support.Support_d4d68a r36, java.util.Set r37, float r38, support.Support_d4d68a r39, support.Support_d4d68a r40, support.Support_d4d68a r41, support.Support_d4d68a r42, support.Support_d4d68a r43, support.Support_d4d68a r44, support.Support_d4d68a r45, support.Support_d4d68a r46, long r47, support.Support_d4d68a r49, support.Support_d4d68a r50, support.Support_d4d68a r51, support.SupportAawjf6fh_a5fdc0 r52, java.util.List r53, java.util.Set r54, support.SupportUhkhm3qdn_117c78 r55) {
        /*
            Method dump skipped, instruction units count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: support.SupportAawjf6fh_221c58.pCMOplmOO(float, Support_7dc2da, int, Support_d4d68a, java.util.Set, float, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, Support_d4d68a, long, Support_d4d68a, Support_d4d68a, Support_d4d68a, SupportAawjf6fh_a5fdc0, java.util.List, java.util.Set, SupportUhkhm3qdn_117c78):void");
    }

    public static final float qLct9R1Ik(Support_d4d68a bcoboemnl, String str) {
        zoc2E zoc2e = (zoc2E) ((Map) bcoboemnl.getValue()).get(str);
        if (zoc2e != null) {
            return zoc2e.ADIKda;
        }
        return 24.0f;
    }

    public static final RunnableTask_1abf78 rDKpR1(int i, long j) {
        if (i < 1) {
            i = 1;
        }
        if (j < 0) {
            j = 0;
        }
        long j2 = i;
        long jRJNeFuOXC = QJYaQJypl.RJNeFuOXC((j * j2) / 1000.0d);
        long j3 = jRJNeFuOXC / j2;
        int iMax = Math.max(2, String.valueOf(i - 1).length());
        String strETXmI = SupportAawjf6fh_94613f.ETXmI(SupportA05t2pmh_43dce3.RJNeFuOXC(2, String.valueOf(j3 / 60)), SupportA05t2pmh_43dce3.RJNeFuOXC(2, String.valueOf(j3 % 60)), SupportA05t2pmh_43dce3.RJNeFuOXC(iMax, String.valueOf(jRJNeFuOXC % j2)));
        return new RunnableTask_1abf78(strETXmI, 8, L8WylxF6.v1apS(Integer.valueOf((strETXmI.length() - iMax) - 3), Integer.valueOf((strETXmI.length() - iMax) - 1)));
    }

    public static final void rGxYDgGQl(final String str, final Support_7dc2da oeH2scV0n, final Support_1d9714 xxxbs8, SupportUhkhm3qdn_117c78 a9wpCYS, final int i) {
        final Support_7dc2da oeH2scV0n2;
        final Support_1d9714 xxxbs9;
        Q4i0V2 q4i0V2;
        a9wpCYS.tGbU5au(-594262662);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            int i3 = 6;
            int i4 = (i2 & 14) ^ 6;
            boolean z = (i4 > 4 && a9wpCYS.HFMOOd6dn(str)) || (i2 & 6) == 4;
            Object objNypfFTf = a9wpCYS.NypfFTf();
            if (z || objNypfFTf == Support_67dc41.f6rOkeW) {
                ZiYF2Xle ziYF2Xle = jYbosTTwe.f6rOkeW;
                synchronized (ziYF2Xle) {
                    q4i0V2 = (Q4i0V2) ziYF2Xle.get(str);
                }
                objNypfFTf = SupportA05t2pmh_c9af92.Nz1TwXGk(q4i0V2 != null ? q4i0V2.f6rOkeW : null);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
            boolean zHFMOOd6dn = ((i4 > 4 && a9wpCYS.HFMOOd6dn(str)) || (i2 & 6) == 4) | a9wpCYS.HFMOOd6dn(bcoboemnl);
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn || objNypfFTf2 == Support_67dc41.f6rOkeW) {
                objNypfFTf2 = new SYh6MeMC(str, bcoboemnl, (Support_205ba0) null);
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            SupportA05t2pmh_673af7.HyZdy(a9wpCYS, (Support_340a26) objNypfFTf2, str);
            boolean zHFMOOd6dn2 = a9wpCYS.HFMOOd6dn((Bitmap) bcoboemnl.getValue());
            Object objNypfFTf3 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn2 || objNypfFTf3 == Support_67dc41.f6rOkeW) {
                Bitmap bitmap = (Bitmap) bcoboemnl.getValue();
                Object d1cbl = bitmap != null ? new d1CbL(bitmap) : null;
                a9wpCYS.IlzY9q(d1cbl);
                objNypfFTf3 = d1cbl;
            }
            Object obj = (d1CbL) objNypfFTf3;
            if (obj == null) {
                SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
                if (d1j8kzvblVarV1apS != null) {
                    final int i5 = 0;
                    d1j8kzvblVarV1apS.ul9uLJUM = new Support_340a26(str, oeH2scV0n, xxxbs8, i, i5) { // from class: O3pNC
                        public final /* synthetic */ String AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ Support_1d9714 ETXmI;
                        public final /* synthetic */ Support_7dc2da QVd7WzeM;

                        {
                            this.ADIKda = i5;
                        }

                        @Override // support.Support_340a26
                        public final Object invoke(Object obj2, Object obj3) {
                            int i6 = this.ADIKda;
                            SupportTostring_a86e5b rHta768t = SupportTostring_a86e5b.f6rOkeW;
                            Support_1d9714 xxxbs10 = this.ETXmI;
                            Support_7dc2da oeH2scV0n3 = this.QVd7WzeM;
                            String str2 = this.AAWjF6fH;
                            SupportUhkhm3qdn_117c78 a9wpCYS2 = (SupportUhkhm3qdn_117c78) obj2;
                            ((Integer) obj3).getClass();
                            switch (i6) {
                                case 0:
                                    SupportAawjf6fh_221c58.rGxYDgGQl(str2, oeH2scV0n3, xxxbs10, a9wpCYS2, m6rBuRHqC.YjE2wtb2(385));
                                    break;
                                default:
                                    SupportAawjf6fh_221c58.rGxYDgGQl(str2, oeH2scV0n3, xxxbs10, a9wpCYS2, m6rBuRHqC.YjE2wtb2(385));
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    return;
                }
                return;
            }
            xxxbs9 = xxxbs8;
            oeH2scV0n2 = oeH2scV0n;
            boolean z2 = false;
            boolean zADIKda = a9wpCYS.ADIKda(obj);
            if ((i2 & Token.DOT) == 32) {
                z2 = true;
            }
            boolean z3 = zADIKda | z2;
            Object objNypfFTf4 = a9wpCYS.NypfFTf();
            if (z3 || objNypfFTf4 == Support_67dc41.f6rOkeW) {
                objNypfFTf4 = new LOUczobE(obj, i3, oeH2scV0n2);
                a9wpCYS.IlzY9q(objNypfFTf4);
            }
            wUzRf.f6rOkeW(xxxbs9, (Support_c5689e) objNypfFTf4, a9wpCYS, 6);
        } else {
            oeH2scV0n2 = oeH2scV0n;
            xxxbs9 = xxxbs8;
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS2 = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS2 != null) {
            final int i6 = 1;
            d1j8kzvblVarV1apS2.ul9uLJUM = new Support_340a26(str, oeH2scV0n2, xxxbs9, i, i6) { // from class: O3pNC
                public final /* synthetic */ String AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ Support_1d9714 ETXmI;
                public final /* synthetic */ Support_7dc2da QVd7WzeM;

                {
                    this.ADIKda = i6;
                }

                @Override // support.Support_340a26
                public final Object invoke(Object obj2, Object obj3) {
                    int i7 = this.ADIKda;
                    SupportTostring_a86e5b rHta768t = SupportTostring_a86e5b.f6rOkeW;
                    Support_1d9714 xxxbs10 = this.ETXmI;
                    Support_7dc2da oeH2scV0n3 = this.QVd7WzeM;
                    String str2 = this.AAWjF6fH;
                    SupportUhkhm3qdn_117c78 a9wpCYS2 = (SupportUhkhm3qdn_117c78) obj2;
                    ((Integer) obj3).getClass();
                    switch (i7) {
                        case 0:
                            SupportAawjf6fh_221c58.rGxYDgGQl(str2, oeH2scV0n3, xxxbs10, a9wpCYS2, m6rBuRHqC.YjE2wtb2(385));
                            break;
                        default:
                            SupportAawjf6fh_221c58.rGxYDgGQl(str2, oeH2scV0n3, xxxbs10, a9wpCYS2, m6rBuRHqC.YjE2wtb2(385));
                            break;
                    }
                    return rHta768t;
                }
            };
        }
    }

    public static final long rj2oTU(RIs4oPKOG rIs4oPKOG, Support_d4d68a bcoboemnl, Support_d4d68a bcoboemnl2, RIs4oPKOG rIs4oPKOG2, Support_d4d68a bcoboemnl3, Support_d4d68a bcoboemnl4, Support_d4d68a bcoboemnl5, boolean z, float f, float f2) {
        int iTbvUv;
        if (z) {
            float fJYycKj = rIs4oPKOG.JYycKj(f);
            float fJ8bBm6Bc = 0.0f;
            if (((String) bcoboemnl.getValue()) != null) {
                float f3 = -1.0f;
                float f4 = 0.0f;
                float f5 = 0.0f;
                for (SupportAawjf6fh_a5fdc0 mnRVUi : (List) bcoboemnl2.getValue()) {
                    float fJYycKj2 = rIs4oPKOG2.JYycKj(qLct9R1Ik(bcoboemnl3, mnRVUi.f6rOkeW));
                    if (((Set) bcoboemnl4.getValue()).contains(mnRVUi.f6rOkeW)) {
                        if (f3 < 0.0f) {
                            f3 = f4;
                        }
                        f5 = f4 + fJYycKj2;
                    }
                    f4 += fJYycKj2;
                }
                if (f3 >= 0.0f) {
                    fJ8bBm6Bc = p54LN8d.j8bBm6Bc(((Number) bcoboemnl5.getValue()).floatValue(), -f3, f4 - f5);
                }
            }
            iTbvUv = QJYaQJypl.JYycKj(fJYycKj + fJ8bBm6Bc);
        } else {
            iTbvUv = rIs4oPKOG.tbvUv(f2);
        }
        return ((long) iTbvUv) & 4294967295L;
    }

    public static final float u7AVZt5(SupportEzdzcv6_de577c i54hsdt, SupportAdikda_b88db5 j7erpf, SupportAdikda_b88db5 j7erpf2, float f) {
        float fL844Z = i54hsdt.UgSSdblux.l844Z(f);
        float f2 = f - fL844Z;
        if (f2 >= 0.0f || j7erpf.HFMOOd6dn() >= 0.0f) {
            return fL844Z;
        }
        float fHFMOOd6dn = j7erpf.HFMOOd6dn() - f2;
        float f3 = fHFMOOd6dn <= 0.0f ? fHFMOOd6dn : 0.0f;
        float fHFMOOd6dn2 = (j7erpf.HFMOOd6dn() - f3) + fL844Z;
        j7erpf.ADIKda(f3);
        j7erpf2.ADIKda(f3);
        return fHFMOOd6dn2;
    }

    public static final float ul9uLJUM(Support_d4d68a bcoboemnl) {
        return ((Number) bcoboemnl.getValue()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    public static final void v1apS(List[] listArr, RIs4oPKOG rIs4oPKOG, Support_d4d68a bcoboemnl, Support_d4d68a bcoboemnl2, Support_d4d68a bcoboemnl3, Support_d4d68a bcoboemnl4, Support_d4d68a bcoboemnl5, String str) {
        Object next;
        String str2;
        Object next2;
        SupportAawjf6fh_a5fdc0 mnRVUi;
        Object next3;
        float fQLct9R1Ik;
        float fQLct9R1Ik2 = 0.0f;
        if (((Number) bcoboemnl.getValue()).floatValue() == 0.0f || ((List) bcoboemnl2.getValue()) == listArr[0]) {
            return;
        }
        boolean z = ((Number) bcoboemnl.getValue()).floatValue() > 0.0f;
        List<SupportAawjf6fh_a5fdc0> list = (List) bcoboemnl2.getValue();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (SupportAawjf6fh_a5fdc0 mnRVUi2 : list) {
            arrayList.add(new I4m96r(mnRVUi2.f6rOkeW, mnRVUi2.LyrUgTu));
        }
        List list2 = (List) bcoboemnl3.getValue();
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hashSet.add(((SupportAawjf6fh_a5fdc0) it.next()).f6rOkeW);
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (NetworkCallback_011370.efpUr(((I4m96r) obj).f6rOkeW, str)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            str2 = null;
        } else {
            String str3 = ((I4m96r) arrayList.get(i)).whjgU;
            Iterator it2 = (z ? p54LN8d.rinpGNjq6(i + 1, arrayList.size()) : p54LN8d.udFZ2CUi(i - 1, 0)).iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it2;
                if (!vga4y9fVar.QVd7WzeM) {
                    next = null;
                    break;
                }
                next = vga4y9fVar.next();
                I4m96r i4m96r = (I4m96r) arrayList.get(((Number) next).intValue());
                if (hashSet.contains(i4m96r.f6rOkeW) && (NetworkCallback_011370.efpUr(i4m96r.whjgU, str3) || (!z && NetworkCallback_011370.efpUr(i4m96r.f6rOkeW, str3)))) {
                    break;
                }
            }
            Integer num = (Integer) next;
            if (num != null) {
                str2 = ((I4m96r) arrayList.get(num.intValue())).f6rOkeW;
            } else {
                str2 = null;
            }
        }
        if (str2 == null) {
            mnRVUi = null;
        } else {
            Iterator it3 = list.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (!NetworkCallback_011370.efpUr(((SupportAawjf6fh_a5fdc0) next2).f6rOkeW, str2));
            mnRVUi = (SupportAawjf6fh_a5fdc0) next2;
        }
        if (mnRVUi == null) {
            return;
        }
        String str4 = mnRVUi.f6rOkeW;
        List<SupportAawjf6fh_a5fdc0> list3 = (List) bcoboemnl2.getValue();
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list3, 10));
        for (SupportAawjf6fh_a5fdc0 mnRVUi3 : list3) {
            arrayList2.add(new I4m96r(mnRVUi3.f6rOkeW, mnRVUi3.LyrUgTu));
        }
        LinkedHashSet linkedHashSetNypfFTf = lEaEuxc.NypfFTf(str4, arrayList2);
        Iterator it4 = ((List) bcoboemnl2.getValue()).iterator();
        do {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
        } while (!NetworkCallback_011370.efpUr(((SupportAawjf6fh_a5fdc0) next3).f6rOkeW, str));
        SupportAawjf6fh_a5fdc0 mnRVUi4 = (SupportAawjf6fh_a5fdc0) next3;
        if (NetworkCallback_011370.efpUr(mnRVUi4 != null ? mnRVUi4.LyrUgTu : null, str4)) {
            fQLct9R1Ik = qLct9R1Ik(bcoboemnl4, str4);
        } else {
            List list4 = (List) bcoboemnl3.getValue();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list4) {
                if (linkedHashSetNypfFTf.contains(((SupportAawjf6fh_a5fdc0) obj2).f6rOkeW)) {
                    arrayList3.add(obj2);
                }
            }
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                fQLct9R1Ik2 += qLct9R1Ik(bcoboemnl4, ((SupportAawjf6fh_a5fdc0) obj3).f6rOkeW);
            }
            fQLct9R1Ik = fQLct9R1Ik2;
        }
        float fJYycKj = rIs4oPKOG.JYycKj(fQLct9R1Ik / 2.0f);
        if (z) {
            if (((Number) bcoboemnl.getValue()).floatValue() <= fJYycKj) {
                return;
            }
        } else if (((Number) bcoboemnl.getValue()).floatValue() >= (-fJYycKj)) {
            return;
        }
        listArr[0] = (List) bcoboemnl2.getValue();
        if (((Boolean) ((GDlMcAC) bcoboemnl5.getValue()).whjgU(str, str4, Boolean.valueOf(z))).booleanValue()) {
            float fJYycKj2 = rIs4oPKOG.JYycKj(fQLct9R1Ik);
            float fFloatValue = ((Number) bcoboemnl.getValue()).floatValue();
            if (z) {
                fJYycKj2 = -fJYycKj2;
            }
            bcoboemnl.setValue(Float.valueOf(fFloatValue + fJYycKj2));
        }
    }

    public static final k9aSAXlAz wDcZsq() {
        return (k9aSAXlAz) whjgU.getValue();
    }

    public static final String wG8XtF(Support_d4d68a bcoboemnl, RIs4oPKOG rIs4oPKOG, Support_d4d68a bcoboemnl2, float f) {
        List<SupportAawjf6fh_a5fdc0> list = (List) bcoboemnl.getValue();
        float fJYycKj = 0.0f;
        for (SupportAawjf6fh_a5fdc0 mnRVUi : list) {
            fJYycKj += rIs4oPKOG.JYycKj(qLct9R1Ik(bcoboemnl2, mnRVUi.f6rOkeW));
            if (f < fJYycKj) {
                return mnRVUi.f6rOkeW;
            }
        }
        SupportAawjf6fh_a5fdc0 mnRVUi2 = (SupportAawjf6fh_a5fdc0) BVWVeKmIb.NrZbcH(list);
        if (mnRVUi2 != null) {
            return mnRVUi2.f6rOkeW;
        }
        return null;
    }

    public static final float wZgCypW(long j, float f) {
        return (j / 1000.0f) * f;
    }

    public static final int whjgU(Map map, Support_c5689e dlg4i, Map map2, Set set, Set set2, Support_340a26 hZG6iE9, String str) {
        return ezDzCv6(map, dlg4i, map2, set, set2, hZG6iE9, str).size() * 24;
    }

    public static final float yzolvGg(float f, float f2, Support_7dc2da oeH2scV0n, int i, Support_d4d68a bcoboemnl) {
        return f - ((AAWjF6fH(i, oeH2scV0n, bcoboemnl) / 1000.0f) * f2);
    }
}
