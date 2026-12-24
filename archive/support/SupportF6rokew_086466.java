package support;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class SupportF6rokew_086466 {
    public final String AAWjF6fH;
    public final Float ADIKda;
    public final Float ETXmI;
    public final String HFMOOd6dn;
    public final Boolean QVd7WzeM;
    public final boolean UgSSdblux;
    public final Map ezDzCv6;
    public final SupportWhjgu_4e0584 f6rOkeW;
    public final List l844Z;
    public final Float pCMOplmOO;
    public final Map ul9uLJUM;
    public final Map whjgU;

    public SupportF6rokew_086466(SupportWhjgu_4e0584 wrzndvw, Map map, Map map2, Map map3, List list, boolean z, String str, Float f, Float f2, String str2, Boolean bool, Float f3) {
        wrzndvw.getClass();
        this.f6rOkeW = wrzndvw;
        this.whjgU = map;
        this.ezDzCv6 = map2;
        this.ul9uLJUM = map3;
        this.l844Z = list;
        this.UgSSdblux = z;
        this.HFMOOd6dn = str;
        this.pCMOplmOO = f;
        this.ADIKda = f2;
        this.AAWjF6fH = str2;
        this.QVd7WzeM = bool;
        this.ETXmI = f3;
    }

    public static SupportF6rokew_086466 f6rOkeW(SupportF6rokew_086466 vjwzdu, SupportWhjgu_4e0584 wrzndvw, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList, int i) {
        if ((i & 1) != 0) {
            wrzndvw = vjwzdu.f6rOkeW;
        }
        SupportWhjgu_4e0584 wrzndvw2 = wrzndvw;
        Map map = vjwzdu.whjgU;
        Map map2 = (i & 4) != 0 ? vjwzdu.ezDzCv6 : linkedHashMap;
        Map map3 = (i & 8) != 0 ? vjwzdu.ul9uLJUM : linkedHashMap2;
        List list = (i & 16) != 0 ? vjwzdu.l844Z : arrayList;
        boolean z = vjwzdu.UgSSdblux;
        String str = vjwzdu.HFMOOd6dn;
        Float f = vjwzdu.pCMOplmOO;
        Float f2 = vjwzdu.ADIKda;
        String str2 = vjwzdu.AAWjF6fH;
        Boolean bool = vjwzdu.QVd7WzeM;
        Float f3 = vjwzdu.ETXmI;
        vjwzdu.getClass();
        wrzndvw2.getClass();
        return new SupportF6rokew_086466(wrzndvw2, map, map2, map3, list, z, str, f, f2, str2, bool, f3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportF6rokew_086466)) {
            return false;
        }
        SupportF6rokew_086466 vjwzdu = (SupportF6rokew_086466) obj;
        return NetworkCallback_011370.efpUr(this.f6rOkeW, vjwzdu.f6rOkeW) && this.whjgU.equals(vjwzdu.whjgU) && this.ezDzCv6.equals(vjwzdu.ezDzCv6) && this.ul9uLJUM.equals(vjwzdu.ul9uLJUM) && this.l844Z.equals(vjwzdu.l844Z) && this.UgSSdblux == vjwzdu.UgSSdblux && NetworkCallback_011370.efpUr(this.HFMOOd6dn, vjwzdu.HFMOOd6dn) && NetworkCallback_011370.efpUr(this.pCMOplmOO, vjwzdu.pCMOplmOO) && NetworkCallback_011370.efpUr(this.ADIKda, vjwzdu.ADIKda) && NetworkCallback_011370.efpUr(this.AAWjF6fH, vjwzdu.AAWjF6fH) && NetworkCallback_011370.efpUr(this.QVd7WzeM, vjwzdu.QVd7WzeM) && NetworkCallback_011370.efpUr(this.ETXmI, vjwzdu.ETXmI);
    }

    public final int hashCode() {
        int iYzolvGg = cJndfciT.yzolvGg(x81uH1X.l844Z(cJndfciT.LyrUgTu(this.ul9uLJUM, cJndfciT.LyrUgTu(this.ezDzCv6, cJndfciT.LyrUgTu(this.whjgU, this.f6rOkeW.hashCode() * 31, 31), 31), 31), this.l844Z, 31), 31, this.UgSSdblux);
        String str = this.HFMOOd6dn;
        int iHashCode = (iYzolvGg + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.pCMOplmOO;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.ADIKda;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.AAWjF6fH;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.QVd7WzeM;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f3 = this.ETXmI;
        return iHashCode5 + (f3 != null ? f3.hashCode() : 0);
    }

    public final String toString() {
        return "CopiedLayer(layer=" + this.f6rOkeW + ", transforms=" + this.whjgU + ", keyframes=" + this.ezDzCv6 + ", expressions=" + this.ul9uLJUM + ", effects=" + this.l844Z + ", visible=" + this.UgSSdblux + ", blendMode=" + this.HFMOOd6dn + ", blendOpacity=" + this.pCMOplmOO + ", blendStrength=" + this.ADIKda + ", maskMode=" + this.AAWjF6fH + ", motionBlur=" + this.QVd7WzeM + ", volume=" + this.ETXmI + ")";
    }
}
