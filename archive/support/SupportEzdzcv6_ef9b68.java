package support;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class SupportEzdzcv6_ef9b68 {
    public static final ArrayList f6rOkeW;
    public static final Map whjgU;

    static {
        ArrayList arrayList = new ArrayList();
        OymPr oymPr = SupportValueof_900921.O6GpiiET;
        oymPr.getClass();
        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
        while (bkdhlj.hasNext()) {
            Object next = bkdhlj.next();
            if (((SupportValueof_900921) next) != SupportValueof_900921.rj2oTU) {
                arrayList.add(next);
            }
        }
        f6rOkeW = arrayList;
        whjgU = P70L5.VIhQS3(new SupportEquals_80e020(SupportValueof_900921.ADIKda, new SupportEquals_80e020(oq9Xze3p.w1oFEcp8(PiPCnBQ.POSITION_X, PiPCnBQ.POSITION_Y, PiPCnBQ.POSITION_Z), SupportAawjf6fh_913689.LjzdkTaiR(BeBZNROm.yzolvGg))), new SupportEquals_80e020(SupportValueof_900921.AAWjF6fH, new SupportEquals_80e020(oq9Xze3p.w1oFEcp8(PiPCnBQ.SCALE_X, PiPCnBQ.SCALE_Y), SupportAawjf6fh_913689.LjzdkTaiR(BeBZNROm.LyrUgTu))), new SupportEquals_80e020(SupportValueof_900921.QVd7WzeM, new SupportEquals_80e020(oq9Xze3p.w1oFEcp8(PiPCnBQ.ROTATION, PiPCnBQ.ROTATION_X, PiPCnBQ.ROTATION_Y), oq9Xze3p.w1oFEcp8(BeBZNROm.K9OlLG, BeBZNROm.VqSO4Lt, BeBZNROm.qLct9R1Ik))), new SupportEquals_80e020(SupportValueof_900921.ETXmI, new SupportEquals_80e020(oq9Xze3p.w1oFEcp8(PiPCnBQ.ANCHOR_X, PiPCnBQ.ANCHOR_Y), SupportAawjf6fh_913689.LjzdkTaiR(BeBZNROm.wZgCypW))), new SupportEquals_80e020(SupportValueof_900921.yzolvGg, new SupportEquals_80e020(SupportAawjf6fh_913689.LjzdkTaiR(PiPCnBQ.OPACITY), SupportAawjf6fh_913689.LjzdkTaiR(BeBZNROm.rj2oTU))));
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0328  */
    /* JADX WARN: Code duplicated, block: B:130:0x032d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0377  */
    /* JADX WARN: Code duplicated, block: B:140:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:149:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:155:0x0415  */
    /* JADX WARN: Code duplicated, block: B:156:0x041a  */
    /* JADX WARN: Code duplicated, block: B:158:0x041e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0423  */
    /* JADX WARN: Code duplicated, block: B:161:0x0427  */
    /* JADX WARN: Code duplicated, block: B:162:0x042c  */
    /* JADX WARN: Code duplicated, block: B:164:0x0430  */
    /* JADX WARN: Code duplicated, block: B:165:0x0435  */
    /* JADX WARN: Code duplicated, block: B:190:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0371 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static SupportF6rokew_086466 ezDzCv6(SupportF6rokew_086466 vjwzdu, Set set) {
        Map map;
        List list;
        List list2;
        boolean z;
        HashSet hashSet;
        String str;
        String str2;
        Support_dd467b osrqzj57Var;
        et8I6 et8i6;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        String str3;
        Float f;
        Float f2;
        String str4;
        String str5;
        List list3;
        SupportF6rokew_b7d4f2 ib3ryy;
        SupportWhjgu_4e0584 wrzndvw = vjwzdu.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = whjgU;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            if (map.containsKey((SupportValueof_900921) next)) {
                arrayList.add(next);
            }
        }
        Set setF14kZkD = BVWVeKmIb.f14kZkD(arrayList);
        Set setQVd7WzeM = setF14kZkD.contains(SupportValueof_900921.ADIKda) ? L8WylxF6.QVd7WzeM(setF14kZkD, SupportValueof_900921.ETXmI) : setF14kZkD;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = setQVd7WzeM.iterator();
        while (it2.hasNext()) {
            kD6XDyk.rinpGNjq6((Iterable) ((SupportEquals_80e020) P70L5.EdgpIq((SupportValueof_900921) it2.next(), map)).ADIKda, arrayList2);
        }
        Set<PiPCnBQ> setVeVFw0SX = BVWVeKmIb.veVFw0SX(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = setF14kZkD.iterator();
        while (it3.hasNext()) {
            kD6XDyk.rinpGNjq6((Iterable) ((SupportEquals_80e020) P70L5.EdgpIq((SupportValueof_900921) it3.next(), map)).AAWjF6fH, arrayList3);
        }
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList4.add(((BeBZNROm) obj).ADIKda);
        }
        Set setF14kZkD2 = BVWVeKmIb.f14kZkD(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        for (PiPCnBQ piPCnBQ : setVeVFw0SX) {
            hdYbi.QVd7WzeM.getClass();
            arrayList5.add(SupportLjzdktair_ea712e.yzolvGg(piPCnBQ).ADIKda);
        }
        Set setF14kZkD3 = BVWVeKmIb.f14kZkD(arrayList5);
        boolean zContains = set.contains(SupportValueof_900921.LyrUgTu);
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        if (zContains) {
            List list4 = vjwzdu.l844Z;
            ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(list4, 10));
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList6.add(SupportWhjgu_76cf8f.whjgU((SupportWhjgu_76cf8f) it4.next(), null, false, null, LQieKsISC.ADIKda, null, 47));
            }
            list = arrayList6;
        } else {
            list = isrlw8zyg;
        }
        HashSet hashSet2 = new HashSet();
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            hashSet2.add(((SupportWhjgu_76cf8f) it5.next()).f6rOkeW);
        }
        if (set.contains(SupportValueof_900921.K9OlLG)) {
            List list5 = wrzndvw.wZgCypW;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj2 : list5) {
                if (!((l7wYZH) obj2).ul9uLJUM()) {
                    arrayList7.add(obj2);
                }
            }
            list2 = arrayList7;
        } else {
            list2 = isrlw8zyg;
        }
        Iterator it6 = list2.iterator();
        while (it6.hasNext()) {
            String str6 = ((l7wYZH) it6.next()).f6rOkeW;
            str6.getClass();
            Da39ps da39psWhjgU = VYOb3qYYf.whjgU();
            ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(da39psWhjgU, 10));
            Iterator<E> it7 = da39psWhjgU.iterator();
            while (it7.hasNext()) {
                arrayList8.add(SupportA05t2pmh_a6ff8b.rGxYDgGQl(str6, (VYOb3qYYf) it7.next()));
            }
            kD6XDyk.rinpGNjq6(arrayList8, setF14kZkD3);
        }
        SupportF6rokew_b7d4f2 ib3ryyF6rOkeW = (!set.contains(SupportValueof_900921.VqSO4Lt) || (ib3ryy = wrzndvw.K9OlLG) == null) ? null : SupportF6rokew_b7d4f2.f6rOkeW(ib3ryy, false, null, 0.0f, 0, null, 0L, 0L, null, null, 445);
        if (ib3ryyF6rOkeW != null && (list3 = ib3ryyF6rOkeW.pCMOplmOO) != null) {
            Iterator it8 = list3.iterator();
            while (it8.hasNext()) {
                for (String str7 : SupportA05t2pmh_8603db.LjzdkTaiR(((u6rhnCywH) it8.next()).f6rOkeW)) {
                    setF14kZkD3.add(str7);
                    setF14kZkD2.add(str7);
                }
            }
        }
        SupportValueof_900921 opptp4jub = SupportValueof_900921.wZgCypW;
        if (set.contains(opptp4jub)) {
            for (String str8 : aLKkE.f6rOkeW) {
                setF14kZkD3.add(str8);
                setF14kZkD2.add(str8);
            }
        }
        if (set.contains(SupportValueof_900921.qLct9R1Ik)) {
            kD6XDyk.rinpGNjq6(m89cWBg3t.f6rOkeW, setF14kZkD3);
        }
        boolean zContains2 = set.contains(opptp4jub);
        String strUhKhm3qDn = AbstractC1199yk.UhKhm3qDn();
        String str9 = wrzndvw.whjgU;
        Support_dd467b cHcog = wrzndvw.ul9uLJUM;
        boolean z2 = cHcog instanceof SupportF6rokew_2b18f4;
        SupportValueof_705905 rminpd = (z2 || (cHcog instanceof WqvhZ9) || (cHcog instanceof SupportF6rokew_96768f) || (cHcog instanceof p1HJVeMJ1) || (cHcog instanceof Support_2bf7b6) || (cHcog instanceof CHcog)) ? wrzndvw.ezDzCv6 : SupportValueof_705905.SOLID;
        k2Ltq k2ltqF6rOkeW = wrzndvw.f6rOkeW();
        if (!z2) {
            z = zContains2;
            hashSet = hashSet2;
            str = null;
            str2 = str9;
            if (cHcog instanceof WqvhZ9) {
                WqvhZ9 wqvhZ9 = (WqvhZ9) cHcog;
                osrqzj57Var = new WqvhZ9(null, wqvhZ9.whjgU, wqvhZ9.ezDzCv6, wqvhZ9.ul9uLJUM, null, 17);
            } else if (cHcog instanceof SupportF6rokew_96768f) {
                osrqzj57Var = new SupportF6rokew_96768f(((SupportF6rokew_96768f) cHcog).f6rOkeW, 6, str);
            } else if (!(cHcog instanceof p1HJVeMJ1) && !(cHcog instanceof Support_2bf7b6)) {
                if (cHcog instanceof CHcog) {
                    cHcog = new CHcog(3);
                } else {
                    float fWhjgU = k2ltqF6rOkeW.whjgU();
                    float f3 = fWhjgU < 1.0f ? 1.0f : fWhjgU;
                    float fF6rOkeW = k2ltqF6rOkeW.f6rOkeW();
                    osrqzj57Var = new osrqzj57(4294967295L, f3, fF6rOkeW < 1.0f ? 1.0f : fF6rOkeW, null);
                }
            }
            long j = wrzndvw.pCMOplmOO;
            if (z) {
                et8i6 = wrzndvw.HFMOOd6dn;
            } else {
                et8i6 = et8I6.NORMAL;
            }
            SupportWhjgu_4e0584 wrzndvw2 = new SupportWhjgu_4e0584(strUhKhm3qDn, str2, rminpd, osrqzj57Var, null, false, et8i6, j, 0L, null, null, wrzndvw.ETXmI, wrzndvw.yzolvGg, wrzndvw.LyrUgTu, list2, ib3ryyF6rOkeW, null, null, null, false, null, 2033200);
            Map map2 = vjwzdu.whjgU;
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map2.entrySet()) {
                if (setVeVFw0SX.contains((PiPCnBQ) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Map map3 = vjwzdu.ezDzCv6;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry2 : map3.entrySet()) {
                String str10 = (String) entry2.getKey();
                HashSet hashSet3 = hashSet;
                if (((List) entry2.getValue()).isEmpty() && ul9uLJUM(setF14kZkD3, hashSet3, str10)) {
                    linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                }
                hashSet = hashSet3;
            }
            HashSet hashSet4 = hashSet;
            Map map4 = vjwzdu.ul9uLJUM;
            linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry3 : map4.entrySet()) {
                str5 = (String) entry3.getKey();
                if (!setF14kZkD2.contains(str5) || ul9uLJUM(setF14kZkD3, hashSet4, str5)) {
                    linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                }
            }
            if (z) {
                str3 = vjwzdu.HFMOOd6dn;
            } else {
                str3 = str;
            }
            if (z) {
                f = vjwzdu.pCMOplmOO;
            } else {
                f = str;
            }
            if (z) {
                f2 = vjwzdu.ADIKda;
            } else {
                f2 = str;
            }
            if (z) {
                str4 = vjwzdu.AAWjF6fH;
            } else {
                str4 = str;
            }
            return new SupportF6rokew_086466(wrzndvw2, linkedHashMap, linkedHashMap3, linkedHashMap2, list, true, str3, f, f2, str4, null, null);
        }
        str2 = str9;
        z = zContains2;
        str = null;
        hashSet = hashSet2;
        cHcog = SupportF6rokew_2b18f4.f6rOkeW((SupportF6rokew_2b18f4) cHcog, "Aa", 0.0f, 0L, 0L, 0.0f, null, null, 0.0f, 0.0f, null, 0.0f, 0.0f, null, isrlw8zyg, null, null, null, null, null, null, null, 2056190);
        osrqzj57Var = cHcog;
        long j2 = wrzndvw.pCMOplmOO;
        if (z) {
            et8i6 = wrzndvw.HFMOOd6dn;
        } else {
            et8i6 = et8I6.NORMAL;
        }
        SupportWhjgu_4e0584 wrzndvw3 = new SupportWhjgu_4e0584(strUhKhm3qDn, str2, rminpd, osrqzj57Var, null, false, et8i6, j2, 0L, null, null, wrzndvw.ETXmI, wrzndvw.yzolvGg, wrzndvw.LyrUgTu, list2, ib3ryyF6rOkeW, null, null, null, false, null, 2033200);
        Map map5 = vjwzdu.whjgU;
        linkedHashMap = new LinkedHashMap();
        while (r2.hasNext()) {
            if (setVeVFw0SX.contains((PiPCnBQ) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map map6 = vjwzdu.ezDzCv6;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        while (r2.hasNext()) {
            String str11 = (String) entry2.getKey();
            HashSet hashSet5 = hashSet;
            if (((List) entry2.getValue()).isEmpty()) {
            }
            hashSet = hashSet5;
        }
        HashSet hashSet6 = hashSet;
        Map map7 = vjwzdu.ul9uLJUM;
        linkedHashMap2 = new LinkedHashMap();
        while (r2.hasNext()) {
            str5 = (String) entry3.getKey();
            if (!setF14kZkD2.contains(str5)) {
            }
            linkedHashMap2.put(entry3.getKey(), entry3.getValue());
        }
        if (z) {
            str3 = vjwzdu.HFMOOd6dn;
        } else {
            str3 = str;
        }
        if (z) {
            f = vjwzdu.pCMOplmOO;
        } else {
            f = str;
        }
        if (z) {
            f2 = vjwzdu.ADIKda;
        } else {
            f2 = str;
        }
        if (z) {
            str4 = vjwzdu.AAWjF6fH;
        } else {
            str4 = str;
        }
        return new SupportF6rokew_086466(wrzndvw3, linkedHashMap, linkedHashMap4, linkedHashMap2, list, true, str3, f, f2, str4, null, null);
    }

    public static String f6rOkeW(String str, String str2) {
        str.getClass();
        str2.getClass();
        Pattern patternCompile = Pattern.compile("[\\p{Cntrl}]");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll(" ");
        strReplaceAll.getClass();
        String strDVehOvVpO = SupportA05t2pmh_43dce3.DVehOvVpO(60, SupportA05t2pmh_43dce3.KGq6Kc274(strReplaceAll).toString());
        if (strDVehOvVpO.length() != 0) {
            return strDVehOvVpO;
        }
        String strDVehOvVpO2 = SupportA05t2pmh_43dce3.DVehOvVpO(60, SupportA05t2pmh_43dce3.KGq6Kc274(str2).toString());
        return strDVehOvVpO2.length() == 0 ? "Preset" : strDVehOvVpO2;
    }

    public static final boolean ul9uLJUM(Set set, HashSet hashSet, String str) {
        String strRB9Whqf;
        if (set.contains(str)) {
            return true;
        }
        str.getClass();
        if (!str.startsWith("fx:")) {
            return false;
        }
        if (str.startsWith("fx:")) {
            String strIlzY9q = SupportA05t2pmh_43dce3.IlzY9q(str, "fx:");
            strRB9Whqf = SupportA05t2pmh_43dce3.RB9Whqf(strIlzY9q, ':', strIlzY9q);
        } else {
            strRB9Whqf = null;
        }
        return BVWVeKmIb.IlzY9q(hashSet, strRB9Whqf);
    }

    public static boolean whjgU(SupportValueof_900921 opptp4jub, SupportF6rokew_086466 vjwzdu) {
        opptp4jub.getClass();
        vjwzdu.getClass();
        if (opptp4jub == SupportValueof_900921.rj2oTU || vjwzdu.f6rOkeW.ezDzCv6 == SupportValueof_705905.AUDIO) {
            return false;
        }
        Map map = lIfAVD.f6rOkeW;
        return lIfAVD.ETXmI(opptp4jub, vjwzdu);
    }
}
