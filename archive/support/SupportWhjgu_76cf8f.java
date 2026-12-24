package support;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class SupportWhjgu_76cf8f {
    public final String UgSSdblux;
    public final boolean ezDzCv6;
    public final String f6rOkeW;
    public final Map l844Z;
    public final Map ul9uLJUM;
    public final String whjgU;

    public SupportWhjgu_76cf8f(String str, String str2, boolean z, Map map, Map map2, String str3) {
        str2.getClass();
        map.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = z;
        this.ul9uLJUM = map;
        this.l844Z = map2;
        this.UgSSdblux = str3;
    }

    public static SupportWhjgu_76cf8f whjgU(SupportWhjgu_76cf8f hyAptSK, String str, boolean z, Map map, Map map2, String str2, int i) {
        if ((i & 1) != 0) {
            str = hyAptSK.f6rOkeW;
        }
        String str3 = str;
        String str4 = hyAptSK.whjgU;
        if ((i & 4) != 0) {
            z = hyAptSK.ezDzCv6;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            map = hyAptSK.ul9uLJUM;
        }
        Map map3 = map;
        if ((i & 16) != 0) {
            map2 = hyAptSK.l844Z;
        }
        Map map4 = map2;
        if ((i & 32) != 0) {
            str2 = hyAptSK.UgSSdblux;
        }
        hyAptSK.getClass();
        str3.getClass();
        str4.getClass();
        map3.getClass();
        map4.getClass();
        return new SupportWhjgu_76cf8f(str3, str4, z2, map3, map4, str2);
    }

    public final String HFMOOd6dn() {
        return this.whjgU;
    }

    public final SupportF6rokew_4f2a9e UgSSdblux() {
        List list = X5eGk7w.f6rOkeW;
        return X5eGk7w.whjgU(this.whjgU);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportWhjgu_76cf8f)) {
            return false;
        }
        SupportWhjgu_76cf8f hyAptSK = (SupportWhjgu_76cf8f) obj;
        return NetworkCallback_011370.efpUr(this.f6rOkeW, hyAptSK.f6rOkeW) && NetworkCallback_011370.efpUr(this.whjgU, hyAptSK.whjgU) && this.ezDzCv6 == hyAptSK.ezDzCv6 && NetworkCallback_011370.efpUr(this.ul9uLJUM, hyAptSK.ul9uLJUM) && NetworkCallback_011370.efpUr(this.l844Z, hyAptSK.l844Z) && NetworkCallback_011370.efpUr(this.UgSSdblux, hyAptSK.UgSSdblux);
    }

    public final String ezDzCv6() {
        return this.f6rOkeW;
    }

    public final Float f6rOkeW(String str) {
        str.getClass();
        return (Float) this.ul9uLJUM.get(str);
    }

    public final int hashCode() {
        int iLyrUgTu = cJndfciT.LyrUgTu(this.l844Z, cJndfciT.LyrUgTu(this.ul9uLJUM, cJndfciT.yzolvGg(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31, this.ezDzCv6), 31), 31);
        String str = this.UgSSdblux;
        return iLyrUgTu + (str == null ? 0 : str.hashCode());
    }

    public final String l844Z() {
        return this.UgSSdblux;
    }

    public final SupportWhjgu_76cf8f pCMOplmOO(String str, float f) {
        str.getClass();
        return whjgU(this, null, false, H6OWkXZ5h.u7AVZt5(str, Float.valueOf(f), this.ul9uLJUM), null, null, 55);
    }

    public final String toString() {
        StringBuilder sbKYyJL6z = H6OWkXZ5h.kYyJL6z("EffectInstance(instanceId=", this.f6rOkeW, ", specId=", this.whjgU, ", enabled=");
        sbKYyJL6z.append(this.ezDzCv6);
        sbKYyJL6z.append(", values=");
        sbKYyJL6z.append(this.ul9uLJUM);
        sbKYyJL6z.append(", refs=");
        sbKYyJL6z.append(this.l844Z);
        sbKYyJL6z.append(", name=");
        sbKYyJL6z.append(this.UgSSdblux);
        sbKYyJL6z.append(")");
        return sbKYyJL6z.toString();
    }

    public final String ul9uLJUM() {
        String str = this.UgSSdblux;
        if (str == null) {
            SupportF6rokew_4f2a9e obpsHUgSSdblux = UgSSdblux();
            str = obpsHUgSSdblux != null ? obpsHUgSSdblux.whjgU : null;
            if (str == null) {
                return this.whjgU;
            }
        }
        return str;
    }

    public /* synthetic */ SupportWhjgu_76cf8f(String str, Map map, String str2, int i) {
        this(AbstractC1199yk.UhKhm3qDn(), str, true, map, LQieKsISC.ADIKda, (i & 32) != 0 ? null : str2);
    }
}
