package support;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class SupportF6rokew_af3f92 {
    public final List ezDzCv6;
    public final String f6rOkeW;
    public final Map ul9uLJUM;
    public final Map whjgU;

    public SupportF6rokew_af3f92(String str, List list, Map map, Map map2) {
        str.getClass();
        map.getClass();
        map2.getClass();
        this.f6rOkeW = str;
        this.whjgU = map;
        this.ezDzCv6 = list;
        this.ul9uLJUM = map2;
    }

    public static SupportF6rokew_af3f92 f6rOkeW(SupportF6rokew_af3f92 xke4AdRM, Map map) {
        String str = xke4AdRM.f6rOkeW;
        List list = xke4AdRM.ezDzCv6;
        Map map2 = xke4AdRM.ul9uLJUM;
        str.getClass();
        map2.getClass();
        return new SupportF6rokew_af3f92(str, list, map, map2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportF6rokew_af3f92)) {
            return false;
        }
        SupportF6rokew_af3f92 xke4AdRM = (SupportF6rokew_af3f92) obj;
        return NetworkCallback_011370.efpUr(this.f6rOkeW, xke4AdRM.f6rOkeW) && NetworkCallback_011370.efpUr(this.whjgU, xke4AdRM.whjgU) && NetworkCallback_011370.efpUr(this.ezDzCv6, xke4AdRM.ezDzCv6) && NetworkCallback_011370.efpUr(this.ul9uLJUM, xke4AdRM.ul9uLJUM);
    }

    public final Map ezDzCv6() {
        return this.whjgU;
    }

    public final int hashCode() {
        int iLyrUgTu = cJndfciT.LyrUgTu(this.whjgU, this.f6rOkeW.hashCode() * 31, 31);
        List list = this.ezDzCv6;
        return this.ul9uLJUM.hashCode() + ((iLyrUgTu + (list == null ? 0 : list.hashCode())) * 31);
    }

    public final String toString() {
        return "ResolvedEffect(specId=" + this.f6rOkeW + ", values=" + this.whjgU + ", series=" + this.ezDzCv6 + ", refs=" + this.ul9uLJUM + ")";
    }

    public final String whjgU() {
        return this.f6rOkeW;
    }
}
